<?php
header("Content-Type: application/json");
include "db.php";

$input = file_get_contents("php://input");
$data = json_decode($input, true);

if (!$data) {
    echo json_encode(["status" => "error", "message" => "Invalid JSON"]);
    exit;
}

$id = $data["id"] ?? "";
$name = $data["name"] ?? "";
$email = $data["email"] ?? "";
$password = $data["password"] ?? "";

if ($id == "" || $name == "" || $email == "") {
    echo json_encode(["status" => "error", "message" => "Missing fields"]);
    exit;
}

// Hash password only if provided
$hashed = $password ? password_hash($password, PASSWORD_DEFAULT) : null;

if ($hashed) {
    $stmt = $conn->prepare("UPDATE users SET name=?, email=?, password=? WHERE id=?");
    $stmt->bind_param("sssi", $name, $email, $hashed, $id);
} else {
    $stmt = $conn->prepare("UPDATE users SET name=?, email=? WHERE id=?");
    $stmt->bind_param("ssi", $name, $email, $id);
}

if ($stmt->execute()) {
    echo json_encode(["status" => "success", "message" => "User updated"]);
} else {
    echo json_encode(["status" => "error", "message" => "Update failed"]);
}

$stmt->close();
$conn->close();
?>

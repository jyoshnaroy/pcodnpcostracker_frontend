<?php
header("Content-Type: application/json");
include "db.php";

$input = file_get_contents("php://input");
$data = json_decode($input, true);

if (!$data) {
    echo json_encode(["status" => "error", "message" => "Invalid JSON"]);
    exit;
}

$user_id = $data["user_id"] ?? "";
$period_date = $data["period_date"] ?? "";
$flow_level = $data["flow_level"] ?? "";
$pain_level = $data["pain_level"] ?? "";
$notes = $data["notes"] ?? "";

if ($user_id == "" || $period_date == "") {
    echo json_encode(["status" => "error", "message" => "Missing required fields"]);
    exit;
}

$stmt = $conn->prepare("
    INSERT INTO periods (user_id, period_date, flow_level, pain_level, notes)
    VALUES (?, ?, ?, ?, ?)
");

$stmt->bind_param("issss", $user_id, $period_date, $flow_level, $pain_level, $notes);

if ($stmt->execute()) {
    echo json_encode([
        "status" => "success",
        "message" => "Period added successfully",
        "period_id" => $stmt->insert_id
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to add period"
    ]);
}

$stmt->close();
$conn->close();
?>

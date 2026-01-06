<?php
header("Content-Type: application/json");
include "db.php";

// Read JSON input
$input = file_get_contents("php://input");
$data = json_decode($input, true);

// If JSON is invalid
if (!$data) {
    echo json_encode(["status" => "error", "message" => "Invalid JSON"]);
    exit;
}

// User ID required
$user_id = $data["user_id"] ?? "";

if ($user_id == "") {
    echo json_encode(["status" => "error", "message" => "Missing user_id"]);
    exit;
}

// Fetch periods
$stmt = $conn->prepare("
    SELECT id, period_date, flow_level, pain_level, notes, created_at 
    FROM periods 
    WHERE user_id = ?
    ORDER BY period_date DESC
");

$stmt->bind_param("i", $user_id);
$stmt->execute();
$result = $stmt->get_result();

$periods = [];
while ($row = $result->fetch_assoc()) {
    $periods[] = $row;
}

echo json_encode([
    "status" => "success",
    "count" => count($periods),
    "periods" => $periods
]);

$stmt->close();
$conn->close();
?>
 
<?php
header('Content-Type: application/json');
include 'db.php';

// Read JSON input
$input = json_decode(file_get_contents('php://input'), true);

$user_id = isset($input['user_id']) ? $input['user_id'] : null;
$doctor_name = isset($input['doctor_name']) ? $input['doctor_name'] : null;
$appointment_date = isset($input['appointment_date']) ? $input['appointment_date'] : null;
$notes = isset($input['notes']) ? $input['notes'] : null;

// Validate required fields
if (!$user_id || !$doctor_name || !$appointment_date) {
    echo json_encode([
        "status" => "error",
        "message" => "User ID, doctor name, and appointment date are required."
    ]);
    exit;
}

// Insert appointment into database
$stmt = $conn->prepare("INSERT INTO appointments (user_id, doctor_name, appointment_date, notes) VALUES (?, ?, ?, ?)");
$stmt->bind_param("isss", $user_id, $doctor_name, $appointment_date, $notes);

if ($stmt->execute()) {
    echo json_encode([
        "status" => "success",
        "message" => "Appointment added successfully.",
        "appointment" => [
            "user_id" => $user_id,
            "doctor_name" => $doctor_name,
            "appointment_date" => $appointment_date,
            "notes" => $notes
        ]
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to add appointment."
    ]);
}

$stmt->close();
$conn->close();
?>

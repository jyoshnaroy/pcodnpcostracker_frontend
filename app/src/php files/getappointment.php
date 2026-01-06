<?php
header('Content-Type: application/json');
include 'db.php'; // Make sure this points to your database connection

// Get user_id from GET, POST, or JSON
$input = json_decode(file_get_contents('php://input'), true);
$user_id = isset($_GET['user_id']) ? $_GET['user_id'] : (isset($_POST['user_id']) ? $_POST['user_id'] : (isset($input['user_id']) ? $input['user_id'] : null));

if (!$user_id) {
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required."
    ]);
    exit;
}

// Fetch appointments from database
$stmt = $conn->prepare("SELECT id, doctor_name, appointment_date, notes, created_at FROM appointments WHERE user_id = ? ORDER BY appointment_date ASC");
$stmt->bind_param("i", $user_id);
$stmt->execute();
$result = $stmt->get_result();

$appointments = [];
while ($row = $result->fetch_assoc()) {
    $appointments[] = [
        "id" => $row['id'],
        "doctor_name" => $row['doctor_name'],
        "appointment_date" => $row['appointment_date'],
        "notes" => $row['notes'],
        "created_at" => $row['created_at']
    ];
}

$stmt->close();
$conn->close();

if (count($appointments) > 0) {
    echo json_encode([
        "status" => "success",
        "appointments" => $appointments
    ]);
} else {
    echo json_encode([
        "status" => "success",
        "appointments" => [],
        "message" => "No appointments found for this user."
    ]);
}
?>

<?php
header('Content-Type: application/json');
include 'db.php'; // Make sure your DB connection is correct

// Get user_id from GET or POST
$user_id = isset($_GET['user_id']) ? $_GET['user_id'] : (isset($_POST['user_id']) ? $_POST['user_id'] : null);

if (!$user_id) {
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required."
    ]);
    exit;
}

// Fetch symptoms from database
$stmt = $conn->prepare("SELECT symptom, severity, notes, date_recorded FROM symptoms WHERE user_id = ? ORDER BY date_recorded DESC");
$stmt->bind_param("i", $user_id);
$stmt->execute();
$result = $stmt->get_result();

$symptoms = [];
while ($row = $result->fetch_assoc()) {
    $symptoms[] = [
        "symptom" => $row['symptom'],
        "severity" => $row['severity'],
        "notes" => $row['notes'],
        "date_recorded" => $row['date_recorded']
    ];
}

$stmt->close();
$conn->close();

if (count($symptoms) > 0) {
    echo json_encode([
        "status" => "success",
        "data" => $symptoms
    ]);
} else {
    echo json_encode([
        "status" => "success",
        "data" => [],
        "message" => "No symptoms found for this user."
    ]);
}
?>

<?php
header('Content-Type: application/json');
include 'db.php';

// Read raw JSON input
$input = json_decode(file_get_contents('php://input'), true);

if (!$input || !isset($input['user_id']) || !isset($input['symptoms'])) {
    echo json_encode([
        "status" => "error",
        "message" => "User ID and symptoms array are required."
    ]);
    exit;
}

$user_id = $input['user_id'];
$symptoms = $input['symptoms']; // array of symptoms
$inserted = [];

$stmt = $conn->prepare("INSERT INTO symptoms (user_id, symptom, severity, notes) VALUES (?, ?, ?, ?)");

foreach ($symptoms as $s) {
    $symptom = isset($s['symptom']) ? $s['symptom'] : null;
    $severity = isset($s['severity']) ? $s['severity'] : null;
    $notes = isset($s['notes']) ? $s['notes'] : null;

    if (!$symptom || !$severity) {
        continue; // skip invalid entries
    }

    $stmt->bind_param("isss", $user_id, $symptom, $severity, $notes);
    if ($stmt->execute()) {
        $inserted[] = [
            "symptom" => $symptom,
            "severity" => $severity,
            "notes" => $notes,
            "date_recorded" => date("Y-m-d H:i:s")
        ];
    }
}

$stmt->close();
$conn->close();

if (count($inserted) > 0) {
    echo json_encode([
        "status" => "success",
        "message" => "Symptoms added successfully.",
        "data" => $inserted
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "No valid symptoms to insert."
    ]);
}
?>

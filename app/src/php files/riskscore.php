<?php
header('Content-Type: application/json');
include 'db.php'; // Make sure this points to your DB connection file

// Get user_id from GET, POST, or JSON body
$input = json_decode(file_get_contents('php://input'), true);
$user_id = isset($_GET['user_id']) ? $_GET['user_id'] : (isset($_POST['user_id']) ? $_POST['user_id'] : (isset($input['user_id']) ? $input['user_id'] : null));

if (!$user_id) {
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required."
    ]);
    exit;
}

// Fetch symptoms for the user
$stmt = $conn->prepare("SELECT symptom, severity FROM symptoms WHERE user_id = ?");
$stmt->bind_param("i", $user_id);
$stmt->execute();
$result = $stmt->get_result();

$symptoms = [];
while ($row = $result->fetch_assoc()) {
    $symptoms[] = [
        "symptom" => strtolower($row['symptom']),
        "severity" => strtolower($row['severity'])
    ];
}

$stmt->close();

if (count($symptoms) == 0) {
    echo json_encode([
        "status" => "error",
        "message" => "No symptoms found to calculate risk score."
    ]);
    exit;
}

// --- Risk Score Logic ---
$risk_score = 0;
foreach ($symptoms as $s) {
    $weight = ($s['severity'] == 'mild') ? 1 : (($s['severity'] == 'moderate') ? 2 : 3);
    
    if (strpos($s['symptom'], 'period') !== false) $risk_score += $weight * 2;
    if (strpos($s['symptom'], 'weight') !== false) $risk_score += $weight;
    if (strpos($s['symptom'], 'acne') !== false) $risk_score += $weight;
    if (strpos($s['symptom'], 'hair') !== false || strpos($s['symptom'], 'hirsutism') !== false) $risk_score += $weight * 2;
}

// Determine risk level
if ($risk_score >= 7) $risk_level = "High";
elseif ($risk_score >= 4) $risk_level = "Moderate";
else $risk_level = "Low";

// Save risk score in database
$details = json_encode($symptoms);
$stmt2 = $conn->prepare("INSERT INTO risk_scores (user_id, risk_score, risk_level, details) VALUES (?, ?, ?, ?)");
$stmt2->bind_param("iiss", $user_id, $risk_score, $risk_level, $details);
$stmt2->execute();
$stmt2->close();
$conn->close();

// Return JSON response
echo json_encode([
    "status" => "success",
    "risk_score" => $risk_score,
    "risk_level" => $risk_level,
    "symptoms" => $symptoms,
    "suggestion" => ($risk_level == "High") ? "Consult a gynecologist and monitor hormone levels." : "Maintain healthy lifestyle and track symptoms."
]);
?>

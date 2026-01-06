<?php
header("Content-Type: application/json");
include "db.php";

// Read input
$input = file_get_contents("php://input");
$data = json_decode($input, true);

// Validate
if (!$data || !isset($data["user_id"])) {
    echo json_encode([
        "status" => "error",
        "message" => "user_id required"
    ]);
    exit;
}

$user_id = $data["user_id"];

// Fetch latest 30 symptoms
$stmt = $conn->prepare("
    SELECT symptoms, severity 
    FROM symptoms 
    WHERE user_id = ? 
    ORDER BY created_at DESC 
    LIMIT 30
");
$stmt->bind_param("i", $user_id);
$stmt->execute();
$result = $stmt->get_result();

if ($result->num_rows == 0) {
    echo json_encode([
        "status" => "error",
        "message" => "No symptoms found for this user"
    ]);
    exit;
}

// Convert to array
$symptoms = [];
while ($row = $result->fetch_assoc()) {
    $symptoms[] = $row;
}

// AI LOGIC (Rule-Based)
$risk_score = 0;

// Risk factors list
$pcod_pcos_signals = [
    "irregular periods",
    "missed period",
    "weight gain",
    "hair loss",
    "acne",
    "oily skin",
    "pelvic pain",
    "hair growth",
    "mood swings"
];

// Score symptoms
foreach ($symptoms as $s) {
    $symptom = strtolower($s["symptoms"]);
    $severity = strtolower($s["severity"]);

    if (in_array($symptom, $pcod_pcos_signals)) {
        if ($severity == "high") {
            $risk_score += 10;
        } elseif ($severity == "medium") {
            $risk_score += 5;
        } else {
            $risk_score += 2;
        }
    }
}

// Determine risk level
if ($risk_score >= 40) {
    $risk_level = "High Risk";
    $summary = "Your symptoms show a strong pattern typical of PCOD/PCOS. A medical check-up is recommended.";
} elseif ($risk_score >= 20) {
    $risk_level = "Moderate Risk";
    $summary = "Some symptoms suggest PCOD/PCOS. Tracking consistency is important.";
} else {
    $risk_level = "Low Risk";
    $summary = "No significant PCOD/PCOS indicators detected. Keep tracking regularly.";
}

// Save prediction to DB
$save = $conn->prepare("
    INSERT INTO ai_predictions (user_id, risk_level, risk_score, summary) 
    VALUES (?, ?, ?, ?)
");
$save->bind_param("isis", $user_id, $risk_level, $risk_score, $summary);
$save->execute();

// Final response
echo json_encode([
    "status" => "success",
    "risk_level" => $risk_level,
    "risk_score" => $risk_score,
    "summary" => $summary,
    "symptom_count" => count($symptoms)
]);

$conn->close();
?>

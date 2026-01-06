<?php
header('Content-Type: application/json');
include 'db.php';

// Get user_id from GET or POST or JSON
$input = json_decode(file_get_contents('php://input'), true);
$user_id = isset($_GET['user_id']) ? $_GET['user_id'] : (isset($_POST['user_id']) ? $_POST['user_id'] : (isset($input['user_id']) ? $input['user_id'] : null));

if (!$user_id) {
    echo json_encode([
        "status" => "error",
        "message" => "User ID is required."
    ]);
    exit;
}

// Fetch symptoms from DB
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
$conn->close();

if (count($symptoms) == 0) {
    echo json_encode([
        "status" => "error",
        "message" => "No symptoms found for analysis."
    ]);
    exit;
}

// --- Simple Analysis Logic ---
$analysis = [
    "irregular_periods" => false,
    "acne" => false,
    "weight_gain" => false,
    "hair_growth" => false,
    "risk_level" => "Low",
    "suggestion" => ""
];

foreach ($symptoms as $s) {
    if (strpos($s['symptom'], 'period') !== false && $s['severity'] != 'mild') {
        $analysis['irregular_periods'] = true;
    }
    if (strpos($s['symptom'], 'acne') !== false) {
        $analysis['acne'] = true;
    }
    if (strpos($s['symptom'], 'weight') !== false || strpos($s['symptom'], 'gain') !== false) {
        $analysis['weight_gain'] = true;
    }
    if (strpos($s['symptom'], 'hair') !== false || strpos($s['symptom'], 'hirsutism') !== false) {
        $analysis['hair_growth'] = true;
    }
}

// Determine risk level
$risk_count = count(array_filter($analysis, function($v, $k) { return $k != 'risk_level' && $k != 'suggestion' && $v; }, ARRAY_FILTER_USE_BOTH));

if ($risk_count >= 3) {
    $analysis['risk_level'] = "High";
    $analysis['suggestion'] = "Consult a gynecologist and monitor insulin and hormone levels.";
} elseif ($risk_count == 2) {
    $analysis['risk_level'] = "Moderate";
    $analysis['suggestion'] = "Monitor symptoms and maintain a healthy lifestyle.";
} else {
    $analysis['risk_level'] = "Low";
    $analysis['suggestion'] = "Maintain a healthy routine; regular checkups recommended.";
}

// Return JSON
echo json_encode([
    "status" => "success",
    "symptoms" => $symptoms,
    "analysis" => $analysis
]);
?>

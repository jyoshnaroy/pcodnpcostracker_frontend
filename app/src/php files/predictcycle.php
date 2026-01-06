<?php
header('Content-Type: application/json');
include 'db.php'; // Make sure $conn is your MySQLi connection

// Function to send JSON response
function sendResponse($status, $message, $data = null){
    $response = ["status" => $status, "message" => $message];
    if($data !== null){
        $response['data'] = $data;
    }
    echo json_encode($response);
    exit;
}

// Ensure POST request
if($_SERVER['REQUEST_METHOD'] !== 'POST'){
    sendResponse("error", "Invalid request method. Use POST.");
}

// Read JSON input
$inputJSON = file_get_contents('php://input');
$input = json_decode($inputJSON, true);

// Validate JSON
if(!$input){
    sendResponse("error", "Invalid JSON input.");
}

// Extract input
$user_id = isset($input['user_id']) ? intval($input['user_id']) : null;
$last_period_date = isset($input['last_period_date']) ? trim($input['last_period_date']) : null;
$cycle_length = isset($input['cycle_length']) ? intval($input['cycle_length']) : null;

// Validate required fields
if(empty($user_id) || empty($last_period_date) || empty($cycle_length)){
    sendResponse("error", "All fields are required: user_id, last_period_date, cycle_length");
}

// Validate date format
$dateObj = DateTime::createFromFormat('Y-m-d', $last_period_date);
if(!$dateObj || $dateObj->format('Y-m-d') !== $last_period_date){
    sendResponse("error", "Invalid date format. Use YYYY-MM-DD.");
}

// Validate cycle length
if($cycle_length <= 0){
    sendResponse("error", "Cycle length must be a positive number.");
}

// --- Create table if it does not exist ---
$tableSQL = "
CREATE TABLE IF NOT EXISTS predict_cycle (
    id INT(11) NOT NULL AUTO_INCREMENT PRIMARY KEY,
    user_id INT(11) NOT NULL,
    last_period_date DATE NOT NULL,
    cycle_length INT(3) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
)";
$conn->query($tableSQL);

// --- Insert data ---
$stmt = $conn->prepare("INSERT INTO predict_cycle (user_id, last_period_date, cycle_length) VALUES (?, ?, ?)");
if(!$stmt){
    sendResponse("error", "Database prepare failed: " . $conn->error);
}
$stmt->bind_param("isi", $user_id, $last_period_date, $cycle_length);

if($stmt->execute()){
    $predicted_next = date('Y-m-d', strtotime($last_period_date . " + $cycle_length days"));
    sendResponse("success", "Cycle prediction added successfully", [
        "user_id" => $user_id,
        "last_period_date" => $last_period_date,
        "cycle_length" => $cycle_length,
        "predicted_next_period" => $predicted_next
    ]);
} else {
    sendResponse("error", "Database execution failed: " . $stmt->error);
}

$stmt->close();
$conn->close();
?>





<?php
header('Content-Type: application/json');
include 'db.php';

// Get month and year from input (JSON)
$input = json_decode(file_get_contents('php://input'), true);
$month = $input['month'] ?? date('m'); // Default current month
$year = $input['year'] ?? date('Y');   // Default current year

// Fetch orders and payments for the month
$stmt = $conn->prepare("
    SELECT o.id AS order_id, u.name AS user_name, m.name AS medicine_name, 
           o.quantity, o.total_price, o.status, p.amount, p.payment_method, p.payment_status, o.order_date
    FROM orders o
    JOIN users u ON o.user_id = u.id
    JOIN medicines m ON o.medicine_id = m.id
    LEFT JOIN payments p ON o.id = p.order_id
    WHERE MONTH(o.order_date) = ? AND YEAR(o.order_date) = ?
    ORDER BY o.order_date ASC
");
$stmt->bind_param("ii", $month, $year);
$stmt->execute();
$result = $stmt->get_result();

$report = [];
while($row = $result->fetch_assoc()){
    $report[] = $row;
}

$stmt->close();
$conn->close();

if(count($report) > 0){
    echo json_encode([
        "status" => "success",
        "month" => $month,
        "year" => $year,
        "report" => $report
    ]);
} else {
    echo json_encode([
        "status" => "success",
        "month" => $month,
        "year" => $year,
        "report" => [],
        "message" => "No records found for this month."
    ]);
}
?>

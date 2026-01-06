<?php
header('Content-Type: application/json');
include 'db.php';

$input = json_decode(file_get_contents('php://input'), true);

$order_id = $input['order_id'] ?? null;
$amount = $input['amount'] ?? null;
$payment_method = $input['payment_method'] ?? null;

if(!$order_id || !$amount || !$payment_method){
    echo json_encode([
        "status" => "error",
        "message" => "Order ID, amount, and payment method are required."
    ]);
    exit;
}

// Check if order exists
$stmt = $conn->prepare("SELECT total_price, status FROM orders WHERE id = ?");
$stmt->bind_param("i", $order_id);
$stmt->execute();
$result = $stmt->get_result();
$order = $result->fetch_assoc();
$stmt->close();

if(!$order){
    echo json_encode([
        "status" => "error",
        "message" => "Order not found."
    ]);
    exit;
}

if($order['status'] == 'Paid'){
    echo json_encode([
        "status" => "error",
        "message" => "Order already paid."
    ]);
    exit;
}

// Insert payment
$stmt2 = $conn->prepare("INSERT INTO payments (order_id, amount, payment_method, payment_status) VALUES (?, ?, ?, 'Completed')");
$stmt2->bind_param("ids", $order_id, $amount, $payment_method);
$stmt2->execute();
$stmt2->close();

// Update order status
$stmt3 = $conn->prepare("UPDATE orders SET status='Paid' WHERE id=?");
$stmt3->bind_param("i", $order_id);
$stmt3->execute();
$stmt3->close();

$conn->close();

echo json_encode([
    "status" => "success",
    "message" => "Payment successful.",
    "order_id" => $order_id,
    "amount" => $amount,
    "payment_method" => $payment_method
]);
?>

<?php
header('Content-Type: application/json');
include 'db.php';

$input = json_decode(file_get_contents('php://input'), true);

$user_id = $input['user_id'] ?? null;
$medicine_id = $input['medicine_id'] ?? null;
$quantity = $input['quantity'] ?? 1;

if(!$user_id || !$medicine_id || $quantity < 1){
    echo json_encode([
        "status" => "error",
        "message" => "User ID, medicine ID, and quantity are required."
    ]);
    exit;
}

// Check if medicine exists and has enough stock
$stmt = $conn->prepare("SELECT price, stock FROM medicines WHERE id = ?");
$stmt->bind_param("i", $medicine_id);
$stmt->execute();
$result = $stmt->get_result();
$medicine = $result->fetch_assoc();
$stmt->close();

if(!$medicine){
    echo json_encode([
        "status" => "error",
        "message" => "Medicine not found."
    ]);
    exit;
}

if($medicine['stock'] < $quantity){
    echo json_encode([
        "status" => "error",
        "message" => "Not enough stock available."
    ]);
    exit;
}

$total_price = $medicine['price'] * $quantity;

// Insert order
$stmt2 = $conn->prepare("INSERT INTO orders (user_id, medicine_id, quantity, total_price) VALUES (?, ?, ?, ?)");
$stmt2->bind_param("iiid", $user_id, $medicine_id, $quantity, $total_price);

if($stmt2->execute()){
    $order_id = $stmt2->insert_id;

    // Reduce stock
    $stmt3 = $conn->prepare("UPDATE medicines SET stock = stock - ? WHERE id = ?");
    $stmt3->bind_param("ii", $quantity, $medicine_id);
    $stmt3->execute();
    $stmt3->close();

    echo json_encode([
        "status" => "success",
        "message" => "Order placed successfully.",
        "order_id" => $order_id,
        "total_price" => $total_price
    ]);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Failed to place order."
    ]);
}

$stmt2->close();
$conn->close();
?>

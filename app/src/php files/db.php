<?php
$host = "localhost"; // XAMPP default
$user = "root";      // XAMPP default user
$pass = "";          // usually empty in XAMPP
$dbname = "pcos_tracker"; // your database name

// Create connection
$conn = new mysqli($host, $user, $pass, $dbname);

// Check connection
if ($conn->connect_error) {
    die(json_encode([
        "status" => "error",
        "message" => "Database connection failed: " . $conn->connect_error
    ]));
}
?>

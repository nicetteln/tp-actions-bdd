<?php

function addStudent(PDO $pdo, string $name, float $grade): void {
    $stmt = $pdo->prepare("INSERT INTO students (name, grade) VALUES (:name, :grade)");
    $stmt->execute(['name' => $name, 'grade' => $grade]);
}

function getStudent(PDO $pdo, string $name): ?array {
    $stmt = $pdo->prepare("SELECT name, grade::float FROM students WHERE name = :name");
    $stmt->execute(['name' => $name]);
    $row = $stmt->fetch(PDO::FETCH_ASSOC);
    return $row ?: null;
}

function averageGrade(PDO $pdo): float {
    $stmt = $pdo->query("SELECT AVG(grade)::float FROM students");
    return (float) $stmt->fetchColumn();
}

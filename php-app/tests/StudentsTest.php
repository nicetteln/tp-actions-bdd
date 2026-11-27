<?php
use PHPUnit\Framework\TestCase;

class StudentsTest extends TestCase {
    private PDO $pdo;

    protected function setUp(): void {
        $this->pdo = new PDO('pgsql:host=localhost;dbname=tp', 'postgres', 'postgres');
        $this->pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
        $this->pdo->exec("TRUNCATE TABLE students RESTART IDENTITY;");
    }

    public function testAjouterEtLire(): void {
        addStudent($this->pdo, 'Sami', 16.5);
        $res = getStudent($this->pdo, 'Sami');
        $this->assertSame(['name' => 'Sami', 'grade' => 16.5], $res);
    }

    public function testEtudiantInexistant(): void {
        $this->assertNull(getStudent($this->pdo, 'Inconnu'));
    }

    public function testMoyenne(): void {
        addStudent($this->pdo, 'Amel', 10.0);
        addStudent($this->pdo, 'Karim', 14.0);
        $this->assertSame(12.0, averageGrade($this->pdo));
    }
}

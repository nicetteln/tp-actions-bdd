import pytest
import psycopg2
from students import add_student, get_student, average_grade

@pytest.fixture
def conn():
    connection = psycopg2.connect(host="localhost", dbname="tp", user="postgres", password="postgres")
    with connection.cursor() as cur:
        cur.execute("TRUNCATE TABLE students RESTART IDENTITY;")
    connection.commit()
    yield connection
    connection.close()

def test_ajouter_et_lire(conn):
    add_student(conn, "Sami", 16.5)
    assert get_student(conn, "Sami") == ("Sami", 16.5)

def test_etudiant_inexistant(conn):
    assert get_student(conn, "Inconnu") is None

def test_moyenne(conn):
    add_student(conn, "Amel", 10)
    add_student(conn, "Karim", 14)
    assert average_grade(conn) == 12.0

async function addStudent(client, name, grade) {
  await client.query('INSERT INTO students (name, grade) VALUES ($1, $2)', [name, grade]);
}

async function getStudent(client, name) {
  const res = await client.query('SELECT name, grade::float FROM students WHERE name = $1', [name]);
  return res.rows[0] || null;
}

async function averageGrade(client) {
  const res = await client.query('SELECT AVG(grade)::float AS avg FROM students');
  return res.rows[0].avg;
}

module.exports = { addStudent, getStudent, averageGrade };

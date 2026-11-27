const { Client } = require('pg');
const { addStudent, getStudent, averageGrade } = require('./students');

let client;

beforeEach(async () => {
  client = new Client({ host: 'localhost', database: 'tp', user: 'postgres', password: 'postgres' });
  await client.connect();
  await client.query('TRUNCATE TABLE students RESTART IDENTITY;');
});

afterEach(async () => {
  await client.end();
});

test('ajouter et lire un étudiant', async () => {
  await addStudent(client, 'Sami', 16.5);
  const s = await getStudent(client, 'Sami');
  expect(s).toEqual({ name: 'Sami', grade: 16.5 });
});

test('lire un étudiant inexistant', async () => {
  const s = await getStudent(client, 'Inconnu');
  expect(s).toBeNull();
});

test('calculer la moyenne', async () => {
  await addStudent(client, 'Amel', 10);
  await addStudent(client, 'Karim', 14);
  expect(await averageGrade(client)).toBe(12);
});

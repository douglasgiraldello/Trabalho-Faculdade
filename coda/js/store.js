const API_URL = 'http://localhost:8080/api';

export async function getAllData() {
    const response = await fetch(`${API_URL}/data`);
    if (!response.ok) throw new Error('Erro ao carregar dados do servidor Spring Boot');
    return await response.json();
}

// --- LEITURAS ---
export async function addReading(reading) {
    await fetch(`${API_URL}/readings`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(reading)
    });
}

export async function updateReading(id, updatedFields) {
    await fetch(`${API_URL}/readings/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(updatedFields)
    });
}

export async function deleteReading(id) {
    await fetch(`${API_URL}/readings/${id}`, { method: 'DELETE' });
}

// --- LIVROS ---
export async function addBook(book) {
    await fetch(`${API_URL}/books`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(book)
    });
}

export async function updateBook(id, updatedFields) {
    await fetch(`${API_URL}/books/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(updatedFields)
    });
}

export async function deleteBook(id) {
    await fetch(`${API_URL}/books/${id}`, { method: 'DELETE' });
}

// --- AUTORES ---
export async function addAuthor(author) {
    await fetch(`${API_URL}/authors`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(author)
    });
}

export async function updateAuthor(id, updatedFields) {
    await fetch(`${API_URL}/authors/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(updatedFields)
    });
}

export async function deleteAuthor(id) {
    await fetch(`${API_URL}/authors/${id}`, { method: 'DELETE' });
}

// --- RESETAR BASE DE DADOS ---
export async function resetDatabase() {
    await fetch(`${API_URL}/reset`, { method: 'POST' });
    return await getAllData();
}
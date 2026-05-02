<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Library Management System</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #333; }
        header { background: #2c3e50; color: white; padding: 20px 40px; display: flex; align-items: center; gap: 16px; }
        header h1 { font-size: 1.8rem; }
        nav { background: #34495e; padding: 12px 40px; display: flex; gap: 20px; }
        nav a { color: #ecf0f1; text-decoration: none; font-weight: 600; padding: 6px 14px; border-radius: 4px; transition: background 0.2s; }
        nav a:hover { background: #2c3e50; }
        .hero { background: linear-gradient(135deg, #2c3e50, #3498db); color: white; padding: 60px 40px; text-align: center; }
        .hero h2 { font-size: 2.4rem; margin-bottom: 12px; }
        .hero p { font-size: 1.1rem; opacity: 0.9; }
        .cards { display: flex; gap: 30px; padding: 40px; justify-content: center; flex-wrap: wrap; }
        .card { background: white; border-radius: 12px; padding: 32px; width: 280px; box-shadow: 0 4px 16px rgba(0,0,0,0.1); text-align: center; transition: transform 0.2s; }
        .card:hover { transform: translateY(-4px); }
        .card .icon { font-size: 3rem; margin-bottom: 16px; }
        .card h3 { font-size: 1.3rem; margin-bottom: 10px; color: #2c3e50; }
        .card p { color: #666; margin-bottom: 20px; }
        .btn { display: inline-block; padding: 10px 24px; background: #3498db; color: white; border-radius: 6px; text-decoration: none; font-weight: 600; transition: background 0.2s; }
        .btn:hover { background: #2980b9; }
        footer { text-align: center; padding: 20px; color: #888; background: #ecf0f1; }
    </style>
</head>
<body>
<header>
    <span>📚</span>
    <h1>Library Management System</h1>
</header>
<nav>
    <a href="/">Home</a>
    <a href="/authors">Authors</a>
    <a href="/books">Books</a>
    <a href="/authors/add">Add Author</a>
    <a href="/books/add">Add Book</a>
</nav>
<div class="hero">
    <h2>Welcome to the Library</h2>
    <p>Manage Books and Authors with ease — Create, Read, and Update records seamlessly.</p>
</div>
<div class="cards">
    <div class="card">
        <div class="icon">👤</div>
        <h3>Authors</h3>
        <p>Browse all authors in the system or add a new one to the collection.</p>
        <a href="/authors" class="btn">View Authors</a>
    </div>
    <div class="card">
        <div class="icon">📖</div>
        <h3>Books</h3>
        <p>Explore books with their authors. Each book is linked to an author record.</p>
        <a href="/books" class="btn">View Books</a>
    </div>
    <div class="card">
        <div class="icon">➕</div>
        <h3>Add Records</h3>
        <p>Add a new author or book to expand the library database.</p>
        <a href="/authors/add" class="btn">Add Author</a>
    </div>
</div>
<footer>
    <p>Library Management System &copy; 2024 | Spring Boot + JPA + JSP</p>
</footer>
</body>
</html>

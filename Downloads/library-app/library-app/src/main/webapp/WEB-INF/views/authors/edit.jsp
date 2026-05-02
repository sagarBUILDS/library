<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Author - Library</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #333; }
        header { background: #2c3e50; color: white; padding: 20px 40px; }
        header h1 { font-size: 1.8rem; }
        nav { background: #34495e; padding: 12px 40px; display: flex; gap: 20px; }
        nav a { color: #ecf0f1; text-decoration: none; font-weight: 600; padding: 6px 14px; border-radius: 4px; }
        nav a:hover { background: #2c3e50; }
        .container { padding: 40px; max-width: 600px; }
        h2 { font-size: 1.5rem; color: #2c3e50; margin-bottom: 24px; }
        .form-card { background: white; border-radius: 10px; padding: 32px; box-shadow: 0 2px 12px rgba(0,0,0,0.08); }
        .form-group { margin-bottom: 20px; }
        label { display: block; font-weight: 600; margin-bottom: 6px; color: #444; }
        input[type=text], input[type=number] {
            width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 6px; font-size: 0.95rem;
        }
        input:focus { outline: none; border-color: #3498db; }
        .error { color: #e74c3c; font-size: 0.85rem; margin-top: 4px; }
        .actions { display: flex; gap: 12px; margin-top: 8px; }
        .btn { padding: 10px 24px; border-radius: 6px; font-weight: 600; text-decoration: none; border: none; cursor: pointer; font-size: 0.95rem; }
        .btn-success { background: #27ae60; color: white; }
        .btn-success:hover { background: #229954; }
        .btn-secondary { background: #95a5a6; color: white; }
        .btn-secondary:hover { background: #7f8c8d; }
    </style>
</head>
<body>
<header><h1>📚 Library Management System</h1></header>
<nav>
    <a href="/">Home</a>
    <a href="/authors">Authors</a>
    <a href="/books">Books</a>
    <a href="/authors/add">Add Author</a>
    <a href="/books/add">Add Book</a>
</nav>
<div class="container">
    <h2>✏ Edit Author</h2>
    <div class="form-card">
        <form:form method="post" action="/authors/edit/${author.id}" modelAttribute="author">
            <div class="form-group">
                <label for="name">Author Name *</label>
                <form:input path="name" id="name"/>
                <form:errors path="name" cssClass="error"/>
            </div>
            <div class="form-group">
                <label for="nationality">Nationality *</label>
                <form:input path="nationality" id="nationality"/>
                <form:errors path="nationality" cssClass="error"/>
            </div>
            <div class="form-group">
                <label for="birthYear">Birth Year</label>
                <form:input path="birthYear" id="birthYear" type="number"/>
            </div>
            <div class="actions">
                <button type="submit" class="btn btn-success">✔ Update Author</button>
                <a href="/authors" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>

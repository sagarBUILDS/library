<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Book - Library</title>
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
        input[type=text], input[type=number], select {
            width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 6px; font-size: 0.95rem;
        }
        input:focus, select:focus { outline: none; border-color: #3498db; }
        .error { color: #e74c3c; font-size: 0.85rem; margin-top: 4px; }
        .alert-danger { background: #f8d7da; color: #721c24; padding: 12px 18px; border-radius: 6px; margin-bottom: 16px; }
        .actions { display: flex; gap: 12px; margin-top: 8px; }
        .btn { padding: 10px 24px; border-radius: 6px; font-weight: 600; text-decoration: none; border: none; cursor: pointer; font-size: 0.95rem; }
        .btn-primary { background: #3498db; color: white; }
        .btn-secondary { background: #95a5a6; color: white; }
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
    <h2>➕ Add New Book</h2>
    <c:if test="${not empty error}">
        <div class="alert-danger">${error}</div>
    </c:if>
    <div class="form-card">
        <form:form method="post" action="/books/add" modelAttribute="book">
            <div class="form-group">
                <label for="title">Book Title *</label>
                <form:input path="title" id="title" placeholder="e.g. 1984"/>
                <form:errors path="title" cssClass="error"/>
            </div>
            <div class="form-group">
                <label for="genre">Genre *</label>
                <form:input path="genre" id="genre" placeholder="e.g. Dystopian"/>
                <form:errors path="genre" cssClass="error"/>
            </div>
            <div class="form-group">
                <label for="publishedYear">Published Year</label>
                <form:input path="publishedYear" id="publishedYear" type="number" placeholder="e.g. 1949"/>
            </div>
            <div class="form-group">
                <label for="isbn">ISBN *</label>
                <form:input path="isbn" id="isbn" placeholder="e.g. 978-0451524935"/>
            </div>
            <div class="form-group">
                <label for="authorId">Author *</label>
                <select name="authorId" id="authorId" required>
                    <option value="">-- Select Author --</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}">${author.name}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="actions">
                <button type="submit" class="btn btn-primary">💾 Save Book</button>
                <a href="/books" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>

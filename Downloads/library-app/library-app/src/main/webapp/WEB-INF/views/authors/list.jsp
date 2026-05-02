<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors - Library</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', Arial, sans-serif; background: #f0f4f8; color: #333; }
        header { background: #2c3e50; color: white; padding: 20px 40px; }
        header h1 { font-size: 1.8rem; }
        nav { background: #34495e; padding: 12px 40px; display: flex; gap: 20px; }
        nav a { color: #ecf0f1; text-decoration: none; font-weight: 600; padding: 6px 14px; border-radius: 4px; }
        nav a:hover { background: #2c3e50; }
        .container { padding: 30px 40px; }
        .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
        .page-header h2 { font-size: 1.6rem; color: #2c3e50; }
        .btn { display: inline-block; padding: 9px 20px; border-radius: 6px; text-decoration: none; font-weight: 600; }
        .btn-primary { background: #3498db; color: white; }
        .btn-primary:hover { background: #2980b9; }
        .btn-warning { background: #f39c12; color: white; font-size: 0.85rem; padding: 5px 12px; }
        .btn-warning:hover { background: #d68910; }
        .alert { padding: 12px 18px; border-radius: 6px; margin-bottom: 16px; }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        table { width: 100%; border-collapse: collapse; background: white; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 12px rgba(0,0,0,0.08); }
        th { background: #2c3e50; color: white; padding: 14px 16px; text-align: left; }
        td { padding: 12px 16px; border-bottom: 1px solid #e9ecef; }
        tr:last-child td { border-bottom: none; }
        tr:hover td { background: #f8f9fa; }
        .badge { padding: 4px 10px; border-radius: 20px; font-size: 0.8rem; background: #e8f4fd; color: #2980b9; }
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
    <div class="page-header">
        <h2>👤 All Authors</h2>
        <a href="/authors/add" class="btn btn-primary">+ Add Author</a>
    </div>

    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <table>
        <thead>
            <tr>
                <th>#</th>
                <th>Name</th>
                <th>Nationality</th>
                <th>Birth Year</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="author" items="${authors}" varStatus="status">
                <tr>
                    <td>${status.index + 1}</td>
                    <td><strong>${author.name}</strong></td>
                    <td><span class="badge">${author.nationality}</span></td>
                    <td>${author.birthYear}</td>
                    <td><a href="/authors/edit/${author.id}" class="btn btn-warning">✏ Edit</a></td>
                </tr>
            </c:forEach>
            <c:if test="${empty authors}">
                <tr><td colspan="5" style="text-align:center;color:#888;padding:30px;">No authors found.</td></tr>
            </c:if>
        </tbody>
    </table>
</div>
</body>
</html>


<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 20px;
        }
        .add-button {
            width: 300px;
            display: block;
            margin: 0 auto 20px;
            padding: 10px 15px;
            font-size: 16px;
            color: #fff;
            background-color:blue;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
            text-align: center;
        }
        .add-button:hover {
            background-color: #45a049;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin: 20px 0;
            background-color: #fff;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
        tr:hover {
            background-color: #f1f1f1;
        }
        a {
            color: #ff0000;
            text-decoration: none;
            font-weight: bold;
        }
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<table>
    <thead>
    <tr>
        <th>No</th>
        <th>Catalog Id</th>
        <th>Catalog Name</th>
        <th>Description</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
<c:forEach items="${listCategories}" varStatus = "loop" var = "catalog">
    <tr>
        <td>${loop.index + 1}</td>
        <td>${catalog.catalogId}</td>
        <td>${catalog.catalogName}</td>
        <td>${catalog.description}</td>
        <td>${catalog.status?"Hoạt động":"Không hoạt động"}</td>
        <<td></td>
    </tr>
</c:forEach>
    </tbody>
</table>

<div>
    <c:forEach items="${listPages}" var="page">
        <a href="<%=request.getContextPath()%>/categories/findAll?page=${page}">${page}  </a>
    </c:forEach>
</div>
<div>
    <a href="<%=request.getContextPath()%>/categories/initCreate">Create new catatalog...</a>
</div>
</body>
</html>

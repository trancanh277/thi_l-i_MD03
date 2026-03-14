
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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

        h2 {
            color: #333;
        }

        form {
            background: white;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
            max-width: 400px;
            margin: auto;
        }

        label {
            display: block;
            margin: 10px 0 5px;
            color: #555;
        }

        input[type="text"],
        input[type="email"],
        input[type="date"],
        input[type="number"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            margin-bottom: 15px;
        }

        button {
            background-color: #5cb85c;
            color: white;
            border: none;
            border-radius: 5px;
            padding: 10px 15px;
            cursor: pointer;
            font-size: 16px;
        }

        button:hover {
            background-color: #4cae4c;
        }

        a {
            display: block;
            text-align: center;
            margin-top: 20px;
            text-decoration: none;
            color: #007bff;
        }

        a:hover {
            text-decoration: underline;
        }
        .cssError {
            color: red;
        }
    </style>
</head>
<body>
<h2>Create a new product</h2>
<form:form modelAttribute="productDto" action="${pageContext.request.contextPath}/products/create"
           method="post" enctype="multipart/form-data">
    <form:label path="productId">Product ID</form:label>
    <form:input path="productId"/>
    <form:errors path="productId" cssClass="cssError"/><br>
    <form:label path="productName">Product Name</form:label>
    <form:input path="productName"/>
    <form:errors path="productName" cssClass="cssError"/><br>
    <form:label path="price">Price</form:label>
    <form:input path="price"/>
    <form:errors path="price" cssClass="cssError"/><br>
    <form:label path="title">Title</form:label>
    <form:input path="title"/>
    <form:errors path="title" cssClass="cssError"/><br>
    <form:label path="imageFile">Choice Image</form:label>
    <input type="file" id="imageFile" name="imageFile"/><br>
    <form:label path="created">Created</form:label>
    <input type="date" id="created" name="created"/><br>
    <label for="catalog.catalogId">Choice Catalog</label>
    <form:select path="catalog.catalogId">
        <c:forEach items="${listCategories}" var="catalog">
            <form:option value="${catalog.catalogId}">${catalog.catalogName}</form:option>
        </c:forEach>
    </form:select>
    <input type="submit" value="Create"/>
</form:form>
</body>
</html>

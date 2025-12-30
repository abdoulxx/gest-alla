<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Étudiants</title>
    <style>
        body{font-family:Arial,Helvetica,sans-serif;margin:20px}
        table{border-collapse:collapse;width:100%}
        th,td{border:1px solid #ddd;padding:8px}
        th{background:#f5f5f5}
        form.inline{display:inline}
        .row{margin:10px 0}
    </style>
</head>
<body>
<h1>Gestion des étudiants</h1>

<h3>Ajouter un étudiant</h3>
<form method="post" action="${pageContext.request.contextPath}/etudiants">
    <div class="row">
        <input name="nom" placeholder="Nom" required/>
        <input name="prenom" placeholder="Prénom" required/>
        <input name="email" placeholder="Email"/>
        <button type="submit">Ajouter</button>
    </div>
</form>

<h3>Liste</h3>
<table>
    <thead>
    <tr><th>ID</th><th>Nom</th><th>Prénom</th><th>Email</th><th>Actions</th></tr>
    </thead>
    <tbody>
    <c:forEach var="e" items="${etudiants}">
        <tr>
            <td>${e.id}</td>
            <td>${e.nom}</td>
            <td>${e.prenom}</td>
            <td>${e.email}</td>
            <td>
                <form class="inline" method="get" action="${pageContext.request.contextPath}/notes">
                    <input type="hidden" name="etudiantId" value="${e.id}"/>
                    <button type="submit">Notes</button>
                </form>
                <form class="inline" method="post" action="${pageContext.request.contextPath}/etudiants">
                    <input type="hidden" name="_method" value="DELETE"/>
                    <input type="hidden" name="id" value="${e.id}"/>
                    <button type="submit" onclick="return confirm('Supprimer ?')">Supprimer</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>

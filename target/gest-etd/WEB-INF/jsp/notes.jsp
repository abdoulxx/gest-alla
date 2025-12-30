<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Notes étudiant</title>
    <style>
        body{font-family:Arial,Helvetica,sans-serif;margin:20px}
        table{border-collapse:collapse;width:100%}
        th,td{border:1px solid #ddd;padding:8px}
        th{background:#f5f5f5}
        .row{margin:10px 0}
    </style>
</head>
<body>
<h1>Notes de ${etudiant.prenom} ${etudiant.nom}</h1>
<a href="${pageContext.request.contextPath}/etudiants">← Retour</a>

<h3>Ajouter une note</h3>
<form method="post" action="${pageContext.request.contextPath}/notes">
    <input type="hidden" name="etudiantId" value="${etudiant.id}"/>
    <div class="row">
        <input name="matiere" placeholder="Matière" required/>
        <input name="valeur" type="number" step="0.01" min="0" max="20" placeholder="Valeur" required/>
        <button type="submit">Ajouter</button>
    </div>
</form>

<h3>Liste des notes</h3>
<table>
    <thead>
    <tr><th>ID</th><th>Matière</th><th>Valeur</th></tr>
    </thead>
    <tbody>
    <c:forEach var="n" items="${notes}">
        <tr>
            <td>${n.id}</td>
            <td>${n.matiere}</td>
            <td>${n.valeur}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<h3>Moyenne</h3>
<p>
    <c:choose>
        <c:when test="${moyenne != null}">
            ${moyenne}
        </c:when>
        <c:otherwise>
            Aucune note.
        </c:otherwise>
    </c:choose>
</p>

</body>
</html>

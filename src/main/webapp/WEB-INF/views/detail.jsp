<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>戸籍の附票</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<h1>戸籍の附票</h1>
<p>本籍　<c:out value="${fuhyo.honseki}"/><br>筆頭者　<c:out value="${fuhyo.hittousha}"/></p>
<c:forEach var="p" items="${fuhyo.persons}">
    <h2><c:out value="${p.name}"/></h2>
    <p>生年月日　<c:out value="${p.birthDateText}"/>　性別　<c:out value="${p.sex}"/></p>
    <table>
        <tr><th>住所</th><th>住所を定めた日</th></tr>
        <c:forEach var="h" items="${p.histories}">
            <tr><td><c:out value="${h.address}"/></td><td><c:out value="${h.sinceText}"/></td></tr>
        </c:forEach>
    </table>
</c:forEach>
<p><a href="${pageContext.request.contextPath}/">検索に戻る</a></p>
</body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>附票の検索</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<h1>戸籍の附票を検索</h1>
<form method="post" action="${pageContext.request.contextPath}/search">
    <label>本籍 <input name="honseki" value="<c:out value='${param.honseki}'/>"></label>
    <label>筆頭者 <input name="hittousha" value="<c:out value='${param.hittousha}'/>"></label>
    <button type="submit">検索する</button>
</form>
<c:if test="${not empty error}">
    <p class="error"><c:out value="${error}"/></p>
</c:if>
<c:if test="${results != null}">
    <c:choose>
        <c:when test="${empty results}">
            <p>該当する附票がありません。条件を短くして検索してください。</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr><th>本籍</th><th>筆頭者</th><th>附票</th></tr>
                <c:forEach var="f" items="${results}">
                    <tr>
                        <td><c:out value="${f.honseki}"/></td>
                        <td><c:out value="${f.hittousha}"/></td>
                        <td><a href="${pageContext.request.contextPath}/detail?id=${f.id}">表示する</a></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</c:if>
</body>
</html>

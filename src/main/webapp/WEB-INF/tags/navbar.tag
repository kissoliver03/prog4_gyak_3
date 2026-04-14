<%@ tag dynamic-attributes="params" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="f" uri="/WEB-INF/tlds/favourite.tld" %>

<html>
    <head>
        <title>${params.get("title")}</title>
    </head>
    <body>
        <h1>Welcome here!</h1>
        <div>
            <a href="${pageContext.request.contextPath}/list">List</a><br>
            <a href="${pageContext.request.contextPath}/add">New</a>
        </div>
        <div>
            <jsp:doBody/>
        </div>
        <div>
            <f:favouriteTag/>
        </div>
    </body>
</html>
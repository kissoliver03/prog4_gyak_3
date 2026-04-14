<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="nb" tagdir="/WEB-INF/tags" %>

<nb:navbar title="List">
    <html>
        <body>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Manufacturer</th>
                        <th>Type</th>
                        <th>IMEI</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${phoneList}" var="phone">
                        <tr>
                            <td>
                                <c:out value="${phone.id}"/>
                            </td>
                            <td>
                                <c:out value="${phone.manufacturer}"/>
                            </td>
                            <td>
                                <c:out value="${phone.type}"/>
                            </td>
                            <td>
                                <c:out value="${phone.imei}"/>
                            </td>
                            <td>
                                <form method="post">
                                    <input type="hidden" name="deleteButton" value="${phone.id}"/>
                                    <input type="submit" value="Delete"/>
                                </form>
                                <form method="post">
                                    <input type="hidden" name="favouriteButton" value="${phone.id}"/>
                                    <input type="submit" value="Favourite"/>
                                </form>
                                <form method="get" action="${pageContext.request.contextPath}/add">
                                    <input type="hidden" name="updateButton" value="${phone.id}"/>
                                    <input type="submit" value="Update"/>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </body>
    </html>
</nb:navbar>
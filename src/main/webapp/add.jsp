<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="nb" tagdir="/WEB-INF/tags" %>

<nb:navbar title="New phone">
    <html>
        <body>
            <c:choose>
                <c:when test="${phone == null}">
                    <h2>Create phone</h2>
                    <div>
                        <form method="post">
                            Manufacturer: <input type="text" name="manufacturer"><br>
                            Type: <input type="text" name="type"><br>
                            IMEI: <input type="text" name="imei"><br>
                            <input type="submit" name="submitButton" value="Create phone">
                        </form>
                    </div>
                </c:when>
                <c:otherwise>
                    <h2>Update phone</h2>
                    <div>
                        <form method="post">
                            Manufacturer: <input type="text" name="manufacturer" value="${phone.manufacturer}"><br>
                            Type: <input type="text" name="type" value="${phone.type}"><br>
                            IMEI: <input type="text" name="imei" value="${phone.imei}"><br>
                            <input type="submit" name="submitButton" value="Update phone">
                        </form>
                    </div>
                </c:otherwise>
            </c:choose>
        </body>
    </html>
</nb:navbar>
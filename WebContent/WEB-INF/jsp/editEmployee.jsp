<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Employee</title>
    <link rel="stylesheet" type="text/css" href="../css/style.css">
</head>
<body>
    <div class="container">
        <h1>Edit Employee</h1>
        
        <html:form action="/employee?action=update" method="post">
            <html:hidden property="id"/>
            
            <div class="form-group">
                <label for="name">Name *</label>
                <html:text property="name" maxlength="100" styleClass="form-control"/>
                <html:errors property="name" styleClass="error"/>
            </div>

            <div class="form-group">
                <label for="email">Email *</label>
                <html:text property="email" styleClass="form-control"/>
                <html:errors property="email" styleClass="error"/>
            </div>

            <div class="form-group">
                <label for="department">Department *</label>
                <html:text property="department" styleClass="form-control"/>
                <html:errors property="department" styleClass="error"/>
            </div>

            <div class="form-group">
                <label for="salary">Salary *</label>
                <html:text property="salary" styleClass="form-control"/>
                <html:errors property="salary" styleClass="error"/>
            </div>

            <div class="form-actions">
                <html:submit value="Update Employee" styleClass="btn btn-primary"/>
                <a href="../employeeList.do" class="btn btn-secondary">Cancel</a>
            </div>
        </html:form>
    </div>
</body>
</html>
package com.demo.form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;

public class EmployeeForm extends ActionForm {
    private String id;
    private String name;
    private String email;
    private String department;
    private String salary;

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    @Override
    public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors errors = new ActionErrors();

        if (name == null || name.trim().length() == 0) {
            errors.add("name", new ActionMessage("error.name.required"));
        } else if (name.length() > 100) {
            errors.add("name", new ActionMessage("error.name.maxlength"));
        }

        if (email == null || email.trim().length() == 0) {
            errors.add("email", new ActionMessage("error.email.required"));
        } else if (!isValidEmail(email)) {
            errors.add("email", new ActionMessage("error.email.invalid"));
        }

        if (department == null || department.trim().length() == 0) {
            errors.add("department", new ActionMessage("error.department.required"));
        }

        if (salary == null || salary.trim().length() == 0) {
            errors.add("salary", new ActionMessage("error.salary.required"));
        } else {
            try {
                BigDecimal sal = new BigDecimal(salary);
                if (sal.compareTo(BigDecimal.ZERO) <= 0) {
                    errors.add("salary", new ActionMessage("error.salary.positive"));
                }
            } catch (NumberFormatException e) {
                errors.add("salary", new ActionMessage("error.salary.invalid"));
            }
        }

        return errors;
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    @Override
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        this.id = null;
        this.name = null;
        this.email = null;
        this.department = null;
        this.salary = null;
    }
}
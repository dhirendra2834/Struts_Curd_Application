package com.demo.action;



import org.apache.struts.action.*;

import com.demo.dao.EmployeeDAO;
import com.demo.dao.EmployeeDAOImpl;
import com.demo.form.EmployeeForm;
import com.demo.model.Employee;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;

public class EmployeeAction extends Action {
    private EmployeeDAO employeeDAO = new EmployeeDAOImpl();

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                               HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "add":
                    return addEmployee(mapping, form, request);
                case "edit":
                    return editEmployee(mapping, form, request);
                case "update":
                    return updateEmployee(mapping, form, request);
                case "delete":
                    return deleteEmployee(mapping, request);
                case "export":
                    return exportCSV(mapping, request, response);
                default:
                    return mapping.findForward("list");
            }
        } catch (Exception e) {
            request.setAttribute("errorMessage", "An error occurred: " + e.getMessage());
            return mapping.findForward("error");
        }
    }

    private ActionForward addEmployee(ActionMapping mapping, ActionForm form, 
                                    HttpServletRequest request) throws Exception {
        EmployeeForm employeeForm = (EmployeeForm) form;

        Employee employee = new Employee();
        employee.setName(employeeForm.getName());
        employee.setEmail(employeeForm.getEmail());
        employee.setDepartment(employeeForm.getDepartment());
        employee.setSalary(new BigDecimal(employeeForm.getSalary()));

        employeeDAO.addEmployee(employee);
        request.setAttribute("successMessage", "Employee added successfully!");
        return mapping.findForward("success");
    }

    private ActionForward editEmployee(ActionMapping mapping, ActionForm form,
                                     HttpServletRequest request) throws Exception {
        int id = Integer.parseInt(request.getParameter("id"));
        Employee employee = employeeDAO.getEmployeeById(id);
        
        if (employee != null) {
            EmployeeForm employeeForm = (EmployeeForm) form;
            employeeForm.setId(String.valueOf(employee.getId()));
            employeeForm.setName(employee.getName());
            employeeForm.setEmail(employee.getEmail());
            employeeForm.setDepartment(employee.getDepartment());
            employeeForm.setSalary(employee.getSalary().toString());
        }
        
        return mapping.findForward("edit");
    }

    private ActionForward updateEmployee(ActionMapping mapping, ActionForm form,
                                       HttpServletRequest request) throws Exception {
        EmployeeForm employeeForm = (EmployeeForm) form;

        Employee employee = new Employee();
        employee.setId(Integer.parseInt(employeeForm.getId()));
        employee.setName(employeeForm.getName());
        employee.setEmail(employeeForm.getEmail());
        employee.setDepartment(employeeForm.getDepartment());
        employee.setSalary(new BigDecimal(employeeForm.getSalary()));

        employeeDAO.updateEmployee(employee);
        request.setAttribute("successMessage", "Employee updated successfully!");
        return mapping.findForward("success");
    }

    private ActionForward deleteEmployee(ActionMapping mapping, 
                                       HttpServletRequest request) throws Exception {
        int id = Integer.parseInt(request.getParameter("id"));
        employeeDAO.deleteEmployee(id);
        request.setAttribute("successMessage", "Employee deleted successfully!");
        return mapping.findForward("success");
    }

    private ActionForward exportCSV(ActionMapping mapping, HttpServletRequest request,
                                  HttpServletResponse response) throws Exception {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"employees_report.csv\"");

        java.io.PrintWriter out = response.getWriter();
        out.println("ID,Name,Email,Department,Salary");

        java.util.List<Employee> employees = employeeDAO.getAllEmployees();
        for (Employee emp : employees) {
            out.printf("%d,%s,%s,%s,%.2f%n", 
                emp.getId(), emp.getName(), emp.getEmail(), 
                emp.getDepartment(), emp.getSalary());
        }
        out.flush();
        return null; // No forward needed for direct response
    }
}

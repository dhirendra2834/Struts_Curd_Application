package com.demo.action;


import org.apache.struts.action.*;

import com.demo.dao.EmployeeDAO;
import com.demo.dao.EmployeeDAOImpl;
import com.demo.model.Employee;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

public class EmployeeListAction extends Action {
    private EmployeeDAO employeeDAO = new EmployeeDAOImpl();

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                               HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        try {
            List<Employee> employees = employeeDAO.getAllEmployees();
            request.setAttribute("employees", employees);
            return mapping.findForward("success");
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Error loading employees: " + e.getMessage());
            return mapping.findForward("error");
        }
    }
}

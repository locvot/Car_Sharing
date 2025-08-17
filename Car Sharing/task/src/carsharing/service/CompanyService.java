package carsharing.service;

import carsharing.dao.CompanyDao;
import carsharing.dao.impl.CompanyDaoImpl;
import carsharing.model.Company;
import java.util.List;

public class CompanyService {
    private final CompanyDao companyDao;

    public CompanyService() {
        this.companyDao = new CompanyDaoImpl();
    }

    public List<Company> getAllCompanies() {
        return companyDao.getAllCompanies();
    }

    public void createCompany(String name){
        if (name != null && !name.trim().isEmpty()){
            companyDao.createCompany(name);
        } else {
            System.out.println("Company cannot be empty");
        }
    }
}

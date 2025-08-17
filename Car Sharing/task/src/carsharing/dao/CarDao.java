package carsharing.dao;

import carsharing.model.Car;
import carsharing.model.Company;

import java.util.List;
import java.util.Optional;

public interface CarDao {
    List<Car> getCarsByCompanyId(int companyId);
    void createCar(String name, int companyId);
    List<Car> getAvailableCarsByCompanyId(int companyId);
    Optional<Car> getCarById(int carId);
    Optional<Company> getCompanyByCarId(int carId);
}

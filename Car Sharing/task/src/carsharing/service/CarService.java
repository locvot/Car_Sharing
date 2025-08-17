package carsharing.service;

import carsharing.dao.CarDao;
import carsharing.dao.impl.CarDaoImpl;
import carsharing.model.Car;
import carsharing.model.Company;

import java.util.List;
import java.util.Optional;

public class CarService {
    private final CarDao carDao;

    public CarService() {
        this.carDao = new CarDaoImpl();
    }

    public List<Car> getCarsByCompanyId(int companyId) {
        return carDao.getCarsByCompanyId(companyId);
    }

    public void createCar(String name, int companyId) {
        if (name != null && !name.trim().isEmpty()) {
            carDao.createCar(name, companyId);
        } else {
            System.out.println("Car name cannot be empty.");
        }
    }

    public List<Car> getAvailableCarsByCompanyId(int companyId) {
        return carDao.getAvailableCarsByCompanyId(companyId);
    }

    public Optional<Car> getCarById(int carId) {
        return carDao.getCarById(carId);
    }

    public Optional<Company> getCompanyByCarId(int carId) {
        return carDao.getCompanyByCarId(carId);
    }
}

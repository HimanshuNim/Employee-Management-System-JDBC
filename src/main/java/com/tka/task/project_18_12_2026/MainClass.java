package com.tka.task.project_18_12_2026;

import com.tka.task.project_18_12_2026.dao.VehicleDao;
import com.tka.task.project_18_12_2026.daoimp.VehicleDaoImp;

public class MainClass {

    public static void main(String[] args) {

        VehicleDao vehicleDao = new VehicleDaoImp();

        vehicleDao.startMenu();
    }
}
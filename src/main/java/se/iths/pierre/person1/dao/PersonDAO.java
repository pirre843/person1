package se.iths.pierre.person1.dao;

import se.iths.pierre.person1.model.Person;

import java.sql.SQLException;

public interface PersonDAO {

    /// crudmetoder i interface och i implementerade klasser
    Person findbyid(Integer id) throws SQLException;


}




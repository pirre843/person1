package se.iths.pierre.person1.dao;

import se.iths.pierre.DatabaseManager;
import se.iths.pierre.person1.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public abstract class PersonDAOImpl implements PersonDAO {


    @Override
    public Person findbyid(Integer id) throws SQLException {//kastar SQLException {
        String sql = "SELECT * FROM person WHERE person_id = ?";

        try (Connection connection = DatabaseManager.getInstance().getConnection();) {
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, id);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    Double income = rs.getDouble("income");
                    Integer personid = rs.getObject("person_id", Integer.class);
                    LocalDate date = rs.getDate("dob").toLocalDate();

                    return new Person(personid, firstName, lastName, date, income);


                }
            }
            return null;
        }


    }

}

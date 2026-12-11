package se.iths.pierre.person1;

import se.iths.pierre.DatabaseManager;
import se.iths.pierre.person1.dao.PersonDAO;
import se.iths.pierre.person1.dao.PersonDAOImpl;
import se.iths.pierre.person1.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static void showMenu() {

        IO.println("Press 1 Serch for ID");
        IO.println("Press 2 Create new person in Database ");
        IO.println("Press 3 Show all person in Database");
        IO.println("Press 0 Quit");
    }

    public static void main() throws SQLException {
        PersonDAO personDAO = new PersonDAOImpl() {
            @Override
            public Person findbyid(Integer id) throws SQLException {
                return super.findbyid(id);
            }

        };
        while (true) {//  visar menyn
            showMenu();
            String choice = IO.readln("Menu: ");


            switch (choice) { //val i menyn

                case "1" -> { //val 1 sök hämta id för person
                    String input = IO.readln("Search person ID");// v

                    try {
                        int id = Integer.parseInt(input.trim()); //letar
                        Person person = personDAO.findbyid(id);

                        if (person == null) {
                            IO.println("No person found with ID: " + id); //hittar inte person med id
                        } else {
                            IO.println(person);// hittar hämtar personen med id och skriver ut personen

                        }
                    } catch (NumberFormatException e) {
                        IO.println("Enter a whole number  for the ID: ");
                    } catch (SQLException e) {

                        e.printStackTrace();
                    }
                }
                case "2" -> {
                    String firstName = IO.readln("firstname"); //skapa person i databasen
                    String lastName = IO.readln("lastname");

                    try {
                        double income = Double.parseDouble(IO.readln("Income month: "));
                        LocalDate dob = LocalDate.parse(IO.readln("Birth (ÅÅÅÅ-MM-DD): "));
                        savePerson(firstName, lastName, income, dob);//sparar
                        IO.println("Personen saved");
                    } catch (NumberFormatException | java.time.format.DateTimeParseException e) {
                        IO.println("Your income and Birth ÅÅÅÅ-MM-DD.");

                    }
                }
                case "3" -> {
                    List<Person> persons = getAllPersons();
                    for (Person person : persons) {
                        IO.println();
                        IO.println(person);
                        //
                        //   for loop hämtar alla personer i databasen.

                    }
                }
                case "0" -> {  //avslutar applikationen
                    return;
                }

                default -> IO.println("Choose 1, 2, 3 or 0"); //meny val i menyn
            }

        }
    }


    public static List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person";


        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                String lastName = resultSet.getString("last_name");
                Integer id = resultSet.getObject("person_id", Integer.class);
                LocalDate dob = resultSet.getDate("dob").toLocalDate();
                double income = resultSet.getDouble("income");
                String firstName = resultSet.getString("first_name");


                Person person = new Person(id, firstName, lastName, dob, income);
                IO.println(person);
                //persons.add(person);

            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        return persons;

    }

    public static List<Person> getPersonByIncome(double minIncome) throws SQLException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person WHERE income >?";

        try {
            Connection connection = DatabaseManager.getInstance().getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setDouble(1, minIncome);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Integer id = resultSet.getObject("person_id", Integer.class);
                    String firstName = resultSet.getString("first_name");
                    String lastName = resultSet.getString("last_name");
                    LocalDate dob = resultSet.getDate("dob").toLocalDate();
                    double income = resultSet.getDouble("income");

                    Person person = new Person(id, firstName, lastName, dob, income);
                    persons.add(person);

                }
                IO.println(persons);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return persons;
    }

    private static void savePerson(String firstName, String lastName, Double income, LocalDate dob) throws
            SQLException {

        String sql = """
                
                     INSERT INTO person(first_Name, last_Name, dob, income)
                 VALUES(?, ?, ?, ?)
                
                
                """;

        try (Connection connection = DatabaseManager.getInstance().getConnection
                ();
             PreparedStatement statement = connection.

                     prepareStatement(sql)) {
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.
                    setObject(3, dob, java.sql.Types.DATE);
            statement.

                    setObject(4, income,
                            java.sql.Types.DOUBLE);

            statement.executeUpdate();
        } catch (SQLException e) {

            throw new RuntimeException("Could not saved person", e);

        }

        //String line = Person.getFirstName() + "" + getLastName() + ""

    }
}

//Stängt automatiskt

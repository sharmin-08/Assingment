package bd.edu.seu.bank.interfases;

import bd.edu.seu.bank.models.User;

public interface UserInterface {
    void registration(String name, String mobile ,String pin);
    User login (String mobile , String pin);
}

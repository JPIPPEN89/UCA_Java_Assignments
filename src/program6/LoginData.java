package program6;

import java.awt.*;
import java.io.*;
import java.io.FileWriter;

public class LoginData implements Serializable
{
    // Private data fields for the username and password.
    private String username;
    private String password;
    //private File userFile;

    // Getters for the username and password.
    public String getUsername()
    {
        return username;
    }
    public String getPassword()
    {
        return password;
    }



    // Setters for the username and password.
    public void setUsername(String username)
    {
        this.username = username;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }

    // Constructor that initializes the username and password.
    public LoginData(String username, String password)
    {
        setUsername(username);
        setPassword(password);
    }

    public boolean credentialsAreValid() {
        File file = new File("./program6/users.txt");

        if (!file.exists()) {
            // no accounts yet
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            // read the file line by line
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;


                String[] parts = line.split("\\^");


                String fileUser = parts[0];
                String filePass = parts[1];

                if (fileUser.equals(username) && filePass.equals(password)) {
                    
                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // no match found
        return false;
    }

    public boolean ifUserExists()
    {
        File file = new File("./program6/users.txt");

        if (!file.exists()) {
            // no accounts yet
            return false;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            // read the file line by line
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;


                String[] parts = line.split("\\^");


                String fileUser = parts[0];
                String filePass = parts[1];

                if (fileUser.equals(username)) {

                    return true;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // no match found
        return false;

    }

    public void saveUser()
    {
        //File file = new File("./program6/users.txt");
        {
            try (FileWriter writer = new FileWriter("./program6/users.txt", true))

            {
                writer.write("\n" + username + "^" + password);

            } catch (IOException e)
            {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
}

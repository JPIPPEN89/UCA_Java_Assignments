package program6;

import java.io.*;

public class StationsData
{
    private File file = new File("./program6/stations.txt");
    private Station[] stations;

    public static class Station
    {
        private String amFM;
        private String stationName;
        private String city;

        public Station(String amFM, String stationName, String city)
        {
            this.amFM = amFM;
            this.stationName = stationName;
            this.city = city;
        }

        public String getStationAM() { return amFM; }
        public String getStationName() { return stationName; }
        public String getCity() { return city; }
    }

    public Station[] getStationsData()
    {
        try (BufferedReader read = new BufferedReader(new FileReader(file)))
        {
            Station[] temp = new Station[100];
            String line;
            int count = 0;

            while ((line = read.readLine()) != null)
            {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\^");
                if (parts.length < 3) continue;

                temp[count++] = new Station(parts[0], parts[1], parts[2]);
            }

            // Now copy valid entries into a properly sized array
            stations = new Station[count];
            System.arraycopy(temp, 0, stations, 0, count);

            return stations;
        }
        catch (IOException e)
        {
            e.printStackTrace();
            return new Station[0]; // return empty array instead of null to prevent crashes
        }
    }

    public void addStation(String bandField, String coverLettersField, String cityField)
    {

        {
            try (FileWriter writer = new FileWriter("./program6/stations.txt", true))

            {
                writer.write("\n" + bandField + "^" + coverLettersField + "^" + cityField);

            } catch (IOException e)
            {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }
}

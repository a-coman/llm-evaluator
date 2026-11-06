package es.uma.Checks;

import es.uma.ProjectPaths;
import es.uma.Utils;

public class Extract {
    public static void main(String[] args) {
        String pathFoot = ProjectPaths.datasetTypeRoot("GPT_4O", "CoT") + "football/10-03-2026--18-31-50/";
        String file = Utils.readFile(pathFoot + "metrics.md");
        
        StringBuilder sb = new StringBuilder();

        for (String line : file.split("\n")) {
            if (line.contains(".name")) {
                sb.append(line).append("\n");
            }
        }

        Utils.saveFile(sb.toString(), pathFoot, "names.md", false);


        // Restaurant
        String pathRest = ProjectPaths.datasetTypeRoot("GPT_4O", "Simple") + "restaurant/10-03-2026--00-14-00/";
        file = Utils.readFile(pathRest + "metrics.md");
        
        StringBuilder sbNames = new StringBuilder();
        StringBuilder sbLicenses = new StringBuilder();
        StringBuilder sbFood = new StringBuilder();

        for (String line : file.split("\n")) {
            if (line.contains(".name") && !line.contains("reservation") && !line.contains("banquet") && !line.contains("individual")) {
                sbNames.append(line).append("\n");
            }
            if (line.contains(".driverLicenseNr")) {
                sbLicenses.append(line).append("\n");
            }
            if (line.contains(".description") && !line.contains("table")) {
                sbFood.append(line).append("\n");
            }
        }

        Utils.saveFile(sbNames.toString(), pathRest, "names.md", false);
        Utils.saveFile(sbLicenses.toString(), pathRest, "licenses.md", false);
        Utils.saveFile(sbFood.toString(), pathRest, "food.md", false);
    }
}

package Task1;

import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        for (Regions r:Regions.values()){
            System.out.println();
            System.out.print(r+": ");
            switch (r) {
                case CHUY:
                    System.out.println("Borborgo zakyn, ecannomicasy onuccon, ayil charba zakshy onuccon,ozgocho parktar cop.");
                    break;
                case OSH:
                    System.out.println("Tushtuktun borboru, bayyrki Osh shaary, bazarlar zhana tarykhy zhailar kop.");
                    break;
                case JALALABAD:
                    System.out.println("Zher semirtkichterge bai, momo-zhemish kop, resort bar.");
                    break;
                case BATKEN:
                    System.out.println("Zhemishteri menen belgiluү, orguk, check araga zhakyn.");
                    break;
                case NARYN:
                    System.out.println("Tooluu aimak, mal charba, suuk climate.");
                    break;
                case YSYKKOL:
                    System.out.println("Duynogө belgiluү Isyk-Kol, tourismdin borboru.");
                    break;
                case TALAS:
                    System.out.println("Manas ordosu zhaygashkan, buudai zhana potato өstүrүlөt, fassol osot.");
                    break;
            }
        }
    }
}
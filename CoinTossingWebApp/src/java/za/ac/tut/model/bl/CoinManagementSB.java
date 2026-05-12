package za.ac.tut.model.bl;

import javax.ejb.Stateless;

@Stateless
public class CoinManagementSB implements CoinManagementSBLocal {

   @Override

    public String getToss(){
    //declare an array with coin sides
    String[] coinSides  = {"Heads", "Tails"};
    
    //randomly generate the value 0 or 1
    int index = (int)(Math.random()*2);
    
    //return a coin side at the randomly generated index
    return coinSides[index];

}
   
}

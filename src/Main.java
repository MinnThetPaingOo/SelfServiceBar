import coder.me.Food;

import javax.swing.*;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    String title = "Self Service Bar";
    String loginMessage = "Please enter your code";
    String[] memberCodes = {"1001","1002","1003","1004","1005"};
    String orderMore = "Order More?";
    Food[] foods = {
            new Food("1. Pork Curry",1,3200),
            new Food("2. Chicken Curry",2,2200),
            new Food("3. Fish Curry",3,3000),
            new Food("4. Beef Curry",4,4000),
            new Food("5. French Fried",5,3500),
            new Food("6. M-150",6,1500),
            new Food("7. Red Bull",7,1500),
            new Food("8. Coca-Cola",8,1000),
            new Food("9. Pepsi",9,1000),
            new Food("10. Max+",10,1000),


    };
    int orders [] = new int[10];
    int orderCOunt = 0;
    public static void main(String[] args) {
        Main m = new Main();
        if (m.memberLogin()) {
            String result = m.showInputDialog("1. Food \n 2. Drinks");
            if (result.contentEquals("1")) {
                m.orderFood(m.getFood());
            } else {
                m.orderFood(m.getDrinks());
            }
        }
    }

    public void orderFood(String orderList){
        boolean b = true;
        int i = 0;
        while(b){
            String order = showInputDialog(orderList);
            orders[i++] = Integer.parseInt(order);
            orderCOunt++;
            System.out.println(Arrays.toString(orders));
            int ret = showConfirmDialog(orderMore);
            switch (ret) {
                case 0:
                    b = true;
                    break;
                case 1:
                    b = false;
                    break;
                case 2:
                    b = false;
                    break;
            }
        }
        if(!b){
            showBill();
        }
    }

    public void showBill(){
        String bill = "";
        int total = 0 ;
        for(int i=0;i<orderCOunt;i++){
            bill += getCurrentFood(orders[i]).getName() + "\t " + getCurrentFood(orders[i]).getPrice() + "\n";
            total += getCurrentFood(orders[i]).getPrice();
        }
        showMessageDialog(bill,total);
    }

    public void showMessageDialog(String ords, int total){
        JOptionPane.showMessageDialog(null,ords+"\n Total is "+total);
    }

    public Food getCurrentFood(int id){
        Food food = null;
        for(int i=0;i<foods.length;i++){
          if(foods[i].getId()==id){
              food = foods[i];
              break;
          }
        }
        return food;
    }

    public int showConfirmDialog(String message){
      int ret =  JOptionPane.showConfirmDialog(null,message);
      return ret;
    }

    public boolean memberLogin(){
        boolean auth = true;
        while(auth){
            String code = showInputDialog(loginMessage);
            boolean bol = Arrays.asList(memberCodes).contains(code);
            auth = !bol;
        }
        return true;
    }
    public String getFood() {
        String data = "";

        for (int i = 0; i < foods.length / 2; i++) {
            data += foods[i].getName() + "\n";
        }

        return data;
    }
    public String getDrinks() {
        String data = "";

        for (int i = 5; i < foods.length; i++) {
            data += foods[i].getName() + "\n";
        }

        return data;
    }
    public String showInputDialog(String message){
        return JOptionPane.showInputDialog(message);
    }
}
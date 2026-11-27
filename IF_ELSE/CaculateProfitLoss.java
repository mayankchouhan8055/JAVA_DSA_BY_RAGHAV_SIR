package IF_ELSE;

public class CaculateProfitLoss {
    public static void main(String[] args) {
        double cp = 50;
        double sp = 30;

        // if(sp>cp) System.out.println("Profit :"+(sp-cp)+ "\nProfit Percentage : "+ ((sp-cp)/cp)*100);
        // if(sp<cp) System.out.println("Loss :"+(cp-sp) + "\n Loss Percentage : "+ ((cp-sp)/cp)*100);
        // if(sp==cp) System.out.println("No Profit , No Loss");
        
        if(sp==cp){
            System.out.println("No Profit , No Loss");
        }else if(sp>cp){
            System.out.println("Profit :"+(sp-cp)+ "\nProfit Percentage : "+ ((sp-cp)/cp)*100);
        }else{
            System.out.println("Loss :"+(cp-sp) + "\n Loss Percentage : "+ ((cp-sp)/cp)*100);
        }
    }
}

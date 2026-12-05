public class Lasagna {
    public int minutes = 40;
    
    public int expectedMinutesInOven(){
        return minutes;
    }
    
     public int remainingMinutesInOven(int subtract){
             
              return expectedMinutesInOven() - subtract;
     }
    
    public int preparationTimeInMinutes(int layer){
            return layer *2;
    }
    
    public int totalTimeInMinutes(int layer, int param2){
        return preparationTimeInMinutes(layer) + param2;
            
    }
}

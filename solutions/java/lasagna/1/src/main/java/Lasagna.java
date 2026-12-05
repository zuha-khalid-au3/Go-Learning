public class Lasagna {
    public int minutes = 40;
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return minutes;
    }
    // TODO: define the 'remainingMinutesInOven()' method
     public int remainingMinutesInOven(int subtract){
         
              return minutes - subtract;
     }
    // // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layer){
            return layer *2;
    }
    // // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layer, int param2){
        return layer *2 +param2;
            
    }
}

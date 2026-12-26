import java.util.*;
class ParkingService{


    public static List<Integer>freeSpots(int capacity,List <Integer>occupied){
        List<Integer> free = new ArrayList<>();

        if(capacity<=0){
            return free;
        }
        Set<Integer> filled = new HashSet<>(occupied);

        for(int i = 0;i<=capacity;i++){
            if(!filled.contains(i)){
                free.add(i);

            }

        }
        return free;
    }
    public static void main(String[] args) {
        
    }
}


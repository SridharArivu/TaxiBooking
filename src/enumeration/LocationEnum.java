package enumeration;

import java.util.Arrays;
import java.util.List;

public enum LocationEnum {
    A(1L), B(2L), C(3L), D(4L), E(5L), F(6L);

    private final Long point;

    LocationEnum(Long point){
        this.point = point;
    }

    public static String getInitialPoint(){return A.name();}
    public Long getPoint(){return point;}

    public static LocationEnum fromName(String point){
        for (LocationEnum le : LocationEnum.values()) {
            if(le.name().equalsIgnoreCase(point)){
                return le;
            }
        }
        return null;
    }

    public static List<String> getAllLocations(){
        return Arrays.stream(LocationEnum.values())
                .map(Enum::name)
                .toList();
    }
}

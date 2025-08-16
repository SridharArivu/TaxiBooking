package enumeration;

public enum CommandEnum {
    BOOK_TAXI("Book Taxi"),
    DISPLAY_DETAILS("Display Taxi Details"),
    EXITS("Exit");

    private final String command;

    CommandEnum(String command){
        this.command = command;
    }

    public String getCommand(){return this.command;}

    public static CommandEnum fromName(String name){
        for (CommandEnum cm : CommandEnum.values()){
            if(cm.getCommand().equalsIgnoreCase(name)){
                return cm;
            }
        }
        return null;
    }
}

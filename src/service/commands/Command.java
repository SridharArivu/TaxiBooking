package service.commands;

public interface Command {
    public String getType();
    public void execute();
}

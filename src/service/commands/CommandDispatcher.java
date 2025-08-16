package service.commands;

import config.LoggerConfig;
import config.MapConfig;
import enumeration.CommandEnum;
import enumeration.ErrorCodeEnum;
import utils.CommonUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class CommandDispatcher {

    private static final Logger log = LoggerConfig.getLogger(MapConfig.class.getName());

    private static final Map<String, Command> commandRegistry = new HashMap<>();

    static {
        commandRegistry.put(CommandEnum.BOOK_TAXI.getCommand(), new BookTaxi());
        commandRegistry.put(CommandEnum.DISPLAY_DETAILS.getCommand(), new DisplayDetails());
        commandRegistry.put(CommandEnum.EXITS.getCommand(), new ExitApp());
    }

    public CommandDispatcher() {
    }

    public void dispatch(String choice) {
        CommandEnum command = CommandEnum.fromName(choice);
        if(command != null){
            Command handler = commandRegistry.get(command.getCommand());
            handler.execute();
        }else{
            log.severe(CommonUtils.getErrorMessage(ErrorCodeEnum.INVALID_COMMAND, choice));
        }
    }
}

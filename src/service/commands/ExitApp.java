package service.commands;

import config.LoggerConfig;
import enumeration.CommandEnum;

import java.util.logging.Logger;

public class ExitApp implements Command{
    static final Logger log = LoggerConfig.getLogger(ExitApp.class.getName());
    @Override
    public String getType() {
        return CommandEnum.EXITS.getCommand();
    }

    @Override
    public void execute() {
        log.info("Exiting...");
        System.exit(0);
    }
}

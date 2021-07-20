package com.discord.botname.commands.discord;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandHandler.Arguments;
import com.discord.botname.core.Command.CommandHandler.Command;
import com.discord.botname.core.UsersManager;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboInfo;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;


public class DailyCommand extends Command {

    public DailyCommand(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        Habbo habbo = UsersManager.getHabboByDiscord(event.getMessageAuthor().getId());
        HabboInfo habboinfo;
        if(habbo == null){
        
            habboinfo = UsersManager.getOfflineHabboInfoByDiscord(event.getMessageAuthor().getId());
        }else{
            habboinfo = habbo.getHabboInfo();
        }

        if(habboinfo == null){
            event.getMessage().reply(Main.getTexts().getValue("user.not_verified"));
            return;
        }
        
        
        try {
          Connection connection = Emulator.getDatabase().getDataSource().getConnection();Throwable localThrowable9 = null; try { PreparedStatement statement = connection.prepareStatement("SELECT daily_last FROM users_settings WHERE user_id = ? LIMIT 1");
            try { statement.setInt(1, habboinfo.getId());
              ResultSet set = statement.executeQuery();
              try { if (set.next()) {
                long dailyLasts = set.getLong("daily_last");

                Date date = new Date(dailyLasts);
                Instant start = date.toInstant();
                Instant end = Instant.now();
                Duration timeElapsed = Duration.between(start, end);
                
                Main.LOGGER.info("days"+ timeElapsed.toString() + "START: "+start + "END: "+ end);
                if(timeElapsed.toDays() >= 1){

                       try { PreparedStatement givestatement = connection.prepareStatement("UPDATE users_settings SET daily_last = ? WHERE user_id = ? LIMIT 1");
                          try { givestatement.setLong(1, Instant.now().getEpochSecond() * 1000L);
                            givestatement.setInt(2, habboinfo.getId());
                            givestatement.execute();

                            habboinfo.addCredits(Main.getConfig().getInt("cmd.daily.credits"));
                            habboinfo.addPixels(Main.getConfig().getInt("cmd.daily.pixels"));
                            habboinfo.addCurrencyAmount(5 , Main.getConfig().getInt("cmd.daily.diamonds"));
                            habboinfo.addCurrencyAmount(Main.getConfig().getInt("cmd.daily.points_type"), Main.getConfig().getInt("cmd.daily.points"));

                              event.getMessage().reply(Main.getTexts().getValue("cmd.daily.success"));
                              return;
                          }
                          catch (Throwable localThrowable1)
                          {
                              event.getMessage().reply(Main.getTexts().getValue("cmd.daily.ops"));
                            return; } finally {} } catch (Throwable localThrowable4) {throw localThrowable4;
                  
                        } 
                        
                  }else{
                    Duration time = Duration.ofHours(24).minus(timeElapsed);
                    event.getMessage().reply(Main.getTexts().getValue("cmd.daily.countdown").replace("%HOURS%", String.valueOf(time.toHours()).replace("%MINUTS%", String.valueOf(time.minusHours(time.toHours()).toMinutes()))));
                    return;
                  }
                }
              }
              catch (Throwable localThrowable1)
              {
                  event.getMessage().reply(Main.getTexts().getValue("cmd.daily.ops"));
                Main.LOGGER.error("se fuder", localThrowable1);
            return;
              }
              finally {}
            }
            catch (Throwable localThrowable4)
            {
                event.getMessage().reply(Main.getTexts().getValue("cmd.daily.ops"));
            return; } finally {} } catch (Throwable localThrowable7) {
                event.getMessage().reply(Main.getTexts().getValue("cmd.daily.ops"));
            return;
          }
          finally
          {
            if (connection != null) if (localThrowable9 != null) try { connection.close(); } catch (Throwable localThrowable8) {  channel.sendMessage(Main.getTexts().getValue("cmd.daily.ops"));
            return; } else connection.close();
          } } catch (SQLException e) { Main.LOGGER.error("DailyCommand Error:"+ e);
        }

        
    }
}


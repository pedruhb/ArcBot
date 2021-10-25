package com.discord.arcbot.commands.hotel;

import java.util.Optional;
import com.discord.arcbot.Main;
import com.discord.arcbot.core.UsersManager;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.server.invite.RichInvite;
import org.javacord.api.entity.user.User;
import com.eu.habbo.messages.outgoing.generic.alerts.StaffAlertWithLinkComposer;


public class DiscordCommand extends Command {

    public DiscordCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }
    int Invites=0;

    @Override
    public boolean handle(GameClient gameClient, String[] params) {
        
        String message = "<b>ARCBOT " + Main.version + "</b>\r\n";
        Optional<Server> serverOpt = Main.getApi().getServerById(Main.getConfig().getValue("server_id"));
            if(!serverOpt.isPresent()){
                gameClient.getHabbo().alert("Discord server error!");
                return false;
            }
            Server server = serverOpt.get();
           
            message += "<b>"+ server.getName() +" Statistics</b>\r" +
                    "- Online Users: " + server.getMemberCount() + "\r" +
                    "- Boost Level: " + server.getBoostLevel().getId() + " (" + server.getBoostCount() + " Boosts)\r" +
                    "- Region:  " + server.getRegion().getName() + "\r" +
                    "- Created: " + server.getCreationTimestamp().getEpochSecond() + "\r";
                    
                    long usr = UsersManager.getDiscordByHabbo(gameClient.getHabbo().getHabboInfo().getId());
                    Main.LOGGER.info("USER ID: " + usr);
                    Optional<User> UserOpt = server.getMemberById(usr);
                    if(UserOpt.isPresent()){
                        User user = UserOpt.get();
                        
                        server.getInvites().thenAccept(invites -> {
                            if(invites != null){
                            
                                for(RichInvite i : invites){
                                    if(i.getInviter().isPresent() && i.getInviter().get().getId() == user.getId()){
                                        Invites++;
                                    }
                                }
                
                            }
                        });
                            message += "- Your Account: " +  user.getDiscriminatedName() + "\r";
                            message += "- Your Invites: " +  Invites + "\r";
                                  
                    }else{
                        message += "- You Are Not Verified.\r";
                    }
                     
                   message += "\n" +
                    "<b>ArcBot Statistics</b>\r" +
                    "- Bot Name: " + Main.getApi().getYourself().getDisplayName(server) + "\r" +
                    "- Status: " + Main.getApi().getStatus().getStatusString() + "\r" +
                    "- Cached Users: " + Main.getApi().getCachedUsers().size()  + "\r" +
                    "- Commands: " + Main.getCommandHandler().getCommands().size() + "\r\n";
        

        message += "\r" +

                "<b>Thanks for using ArcBot. \r\r" +
                "    - BrenoEpic#9671" +
                "    - PedroHB#9569";
                String url = Main.getConfig().getValue("server_invite", "https://discord.com/");
        gameClient.sendResponse(new StaffAlertWithLinkComposer(message.toString(), url).compose());
        return true;
    }
}

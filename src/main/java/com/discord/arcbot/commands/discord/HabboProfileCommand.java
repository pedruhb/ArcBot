package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.discord.arcbot.utils.Functions;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboBadge;
import com.eu.habbo.habbohotel.users.HabboInfo;
import com.eu.habbo.habbohotel.users.HabboManager;

import com.eu.habbo.habbohotel.users.inventory.BadgesComponent;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.MessageBuilder;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class HabboProfileCommand extends Command {

    public HabboProfileCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {

        if (args.size() <= 1){
            channel.sendMessage(Main.getTexts().getValue("cmd.userprofile.none"));
             return;
        }

        final Habbo habbo1 = Emulator.getGameEnvironment().getHabboManager().getHabbo(args.get(1));
        HabboInfo habbo;

        if(habbo1 == null){
             habbo = HabboManager.getOfflineHabboInfo(args.get(1));
        }else{
            habbo = habbo1.getHabboInfo();
        }

        
if(habbo == null){
    channel.sendMessage(Main.getTexts().getValue("cmd.userprofile.not_found"));
    return;
}
try {

    BufferedImage bi = ImageIO.read(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream("info/perfil.png")));
    Graphics2D g2d = bi.createGraphics();
    g2d.setBackground(Color.black);
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    Font Ubuntu = getFontFromResource("Ubuntu-Regular").deriveFont(Font.PLAIN, 12);
    Font UbuntuBold = getFontFromResource("Ubuntu-Medium").deriveFont(Font.BOLD, 12);
    Font UbuntuItalic = getFontFromResource("Ubuntu-Italic").deriveFont(Font.ITALIC, 9);
   
  
    g2d.setColor(Color.decode("#00000"));
    g2d.drawImage(ImageIO.read(Functions.getImageFromUrl(Main.getConfig().getValue("avatarimage_url") + "?figure=" + habbo.getLook() + "&gesture=sml&size=m&head_direction=2&size=m")), null, 5, 30);

    g2d.setFont(UbuntuBold);
    g2d.drawString(habbo.getUsername(), 70, 56);
    g2d.setFont(UbuntuItalic);
    g2d.drawString(habbo.getMotto(), 72, 71);
    g2d.setFont(Ubuntu);
    g2d.drawString(String.valueOf(habbo.getHabboStats().respectPointsReceived), 242, 103);
    g2d.drawString(String.valueOf(habbo.getHabboStats().achievementScore), 192, 137);
    g2d.drawString(new SimpleDateFormat("dd-MM-yyyy").format(new Date(habbo.getAccountCreated() * 1000L)), 114, 103);
    g2d.drawString(new SimpleDateFormat("dd-MM-yyyy hh:mm").format(new Date( habbo.getLastOnline() * 1000L)), 148, 120);
    if(habbo.isOnline())
        g2d.drawImage(ImageIO.read(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream("info/online.png"))), null, 70, 148);
    else
    g2d.drawImage(ImageIO.read(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream("info/offline.png"))), null, 70, 148);
 
    ArrayList<HabboBadge> badges;
    if (habbo1 == null || habbo1.getInventory() == null || habbo1.getInventory().getBadgesComponent() == null)
    badges = BadgesComponent.getBadgesOfflineHabbo(habbo.getId());
else
badges = habbo1.getInventory().getBadgesComponent().getWearingBadges();


    for (HabboBadge badge : badges) {
        InputStream badgeinput = Functions.getImageFromUrl(Main.getConfig().getValue("badges_url").replace("%BADGE%", badge.getCode()));
        
        if(badgeinput == null)
        continue;

        BufferedImage badgeimg = ImageIO.read(badgeinput);
        if(badgeimg == null)
        continue;

        if(badge.getSlot() == 1)
        g2d.drawImage(badgeimg, null, 70, 56);
        if(badge.getSlot() == 2)
        g2d.drawImage(badgeimg, null, 65, 200);
        if(badge.getSlot() == 3)
        g2d.drawImage(badgeimg, null, 115, 200);
        if(badge.getSlot() == 4)
        g2d.drawImage(badgeimg, null, 165, 200);
    }

    g2d.dispose();

    ByteArrayOutputStream baos = new ByteArrayOutputStream();
    ImageIO.write(clipRoundEdges(bi), "png", baos);

    EmbedBuilder eb = new EmbedBuilder();
    eb.setImage("attachment://perfil.png");

    MessageBuilder mb = new MessageBuilder()
    .append(Main.getTexts().getValue("cmd.userprofile.success"))
    .addAttachment(baos.toByteArray(), habbo.getUsername() + "'s profile.png");
    mb.send(channel).join();
    
} catch (IOException e) {
    Main.LOGGER.error("Error at profilecommand:", e);
} catch (FontFormatException e) {
    Main.LOGGER.error("Error at profilecommand:", e);
}
    }
    
	private static BufferedImage clipRoundEdges(BufferedImage image) {
		BufferedImage bi = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2d = bi.createGraphics();
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2d.setClip(new RoundRectangle2D.Float(0, 0, bi.getWidth(), bi.getHeight(), 20, 20));
		g2d.drawImage(image, null, 0, 0);
		g2d.dispose();
		return bi;
	}
    public Font getFontFromResource(String fontname) throws FontFormatException, IOException{
		InputStream stream = new BufferedInputStream(this.getClass().getClassLoader().getResourceAsStream("fonts/" + fontname + ".ttf"));
    Font Font = java.awt.Font.createFont(java.awt.Font.TRUETYPE_FONT, stream);
    return Font;
	}

    public void drawCenteredString(Graphics g, String text, Rectangle rect, Font font) {
        FontMetrics metrics = g.getFontMetrics(font);
        int x = rect.x + (rect.width - metrics.stringWidth(text)) / 2;
        int y = rect.y + ((rect.height - metrics.getHeight()) / 2) + metrics.getAscent();
        g.setFont(font);
        g.drawString(text, x, y);
    }
    
}
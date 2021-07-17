package com.discord.botname.command.discord;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Random;
import java.time.Instant;

import com.discord.botname.Main;
import com.discord.botname.utils.Functions;
import com.eu.habbo.habbohotel.users.HabboInfo;
import com.eu.habbo.habbohotel.users.HabboManager;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.MessageBuilder;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

public class ShipUserCommand extends Command {

    public ShipUserCommand() {
        super(Main.getTexts().getValue("cmd.shipuser.keys").split(";"), ":shipuser <user> <user>", "ship two users");
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {
        
        
        if (args.size() < 3) {
			channel.sendMessage("Você precisa mencionar dois usuários!").join();
			return;
		}

        HabboInfo UserOne = HabboManager.getOfflineHabboInfo(args.get(1));
if(UserOne == null){
    channel.sendMessage("Não encontrei o primeiro usuário!").join();
			return;
}
        HabboInfo UserTwo = HabboManager.getOfflineHabboInfo(args.get(2));
        if(UserTwo == null){
           channel.sendMessage("Não encontrei o segundo usuário!").join();
			return;
        }

		try {

			BufferedImage bi = ImageIO.read(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream("fun/ship.png")));
			Graphics2D g2d = bi.createGraphics();
			g2d.setBackground(Color.black);
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			
            
            InputStream stream = new BufferedInputStream( this.getClass().getClassLoader().getResourceAsStream("fonts/Volter-Bold.ttf") );
       
            Font volter = Font.createFont(Font.TRUETYPE_FONT, stream);
               Font volterf = volter.deriveFont(Font.PLAIN, 9);

   
			g2d.setFont(volterf);
            g2d.setColor(Color.decode("#48263F"));
			float love = 100 * new Random(UserOne.getId() + UserTwo.getId() * Instant.now().getEpochSecond()).nextFloat();

            String n1 = UserOne.getUsername();
			String n2 = UserTwo.getUsername();
            String message;
			g2d.drawImage(ImageIO.read(Functions.getImageFromUrl(Main.getConfig().getValue("avatarimage_url") + "?figure="+ UserOne.getLook() +"&gesture=sml")), null, Main.getConfig().getInt("cmd.shipuser.userone.x"), Main.getConfig().getInt("cmd.shipuser.userone.y"));
			g2d.drawImage(ImageIO.read(Functions.getImageFromUrl(Main.getConfig().getValue("avatarimage_url") + "?figure="+ UserTwo.getLook() +"&gesture=sml&direction=4&head_direction=4")), null, Main.getConfig().getInt("cmd.shipuser.usertwo.x"), Main.getConfig().getInt("cmd.shipuser.usertwo.y"));
            String percent = "%USERONE% e %USERTWO% são %LOVE% compativeis!".replace("%USERONE%", n1).replace("%USERTWO%", n2).replace("%LOVE%", Functions.round(love, 1) + "%");
            int stringWidthLength = (int)
            g2d.getFontMetrics().getStringBounds(percent, g2d).getWidth();

    int horizontalCenter = bi.getWidth() / 2 - stringWidthLength / 2;
    g2d.drawString(percent, horizontalCenter, 155);

             if (love <= 30)
				message = "Bem, esse casal jamais daria certo, hora de passar pra frente!";
			else if (love <= 50)
            message = "Pode ate dar certo esse casal, mas vai precisar insistir!";
           	else if (love <= 70)
				message = "Opa, ou eles já se conhecem, ou o destino sorriu pra eles!";
			else
            message = "Já são um casal perfeito!";
           
            int stringWidthLength2 = (int)
            g2d.getFontMetrics().getStringBounds(message, g2d).getWidth();

    int horizontalCenter2 = bi.getWidth() / 2 - stringWidthLength2 / 2;
    g2d.drawString(message, horizontalCenter2, 130);
                		g2d.dispose();

			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(clipRoundEdges(bi), "png", baos);

                
			EmbedBuilder eb = new EmbedBuilder();
			eb.setImage("attachment://ship.png");

			MessageBuilder mb = new MessageBuilder()
			.append("Aqui está: ")
            .addFile(baos.toByteArray(), "ship.png");
            mb.send(channel).join();
			
		} catch (IOException e) {
			Main.LOGGER.error("Error at shipusercommand:", e);
		} catch (FontFormatException e) {
            Main.LOGGER.error("Error at shipusercommand:", e);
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
    public void drawCenteredString(Graphics g, String text, Rectangle rect, Font font) {
        // Get the FontMetrics
        FontMetrics metrics = g.getFontMetrics(font);
        // Determine the X coordinate for the text
        int x = rect.x + (rect.width - metrics.stringWidth(text)) / 2;
        // Determine the Y coordinate for the text (note we add the ascent, as in java 2d 0 is top of the screen)
        int y = rect.y + ((rect.height - metrics.getHeight()) / 2) + metrics.getAscent();
        // Set the font
        g.setFont(font);
        // Draw the String
        g.drawString(text, x, y);
    }
    
}
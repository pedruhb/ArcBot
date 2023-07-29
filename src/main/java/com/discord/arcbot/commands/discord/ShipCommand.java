package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.discord.arcbot.utils.Functions;

import com.eu.habbo.habbohotel.users.HabboInfo;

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
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class ShipCommand extends Command {

	public ShipCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {
        if (event.getMessage().getMentionedUsers().size() < 2) {
			event.getMessage().reply(Main.getTexts().getValue("cmd.ship.error")).join();
			return;
		}

		try {
			StringBuilder sb = new StringBuilder();
			String[] meter = {"-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"};
			String doneMeter;
			BufferedImage bi = new BufferedImage(512, 256, BufferedImage.TYPE_INT_RGB);
			Graphics2D g2d = bi.createGraphics();
			float love = 100 * new Random(event.getMessage().getMentionedUsers().get(0).getId() + event.getMessage().getMentionedUsers().get(1).getId()).nextFloat();

			for (int i = 0; i < Math.round(love / 5); i++) {
				meter[i] = "▉";
			}

			doneMeter = Arrays.toString(meter).replace(",", "").replace(" ", "");

			g2d.drawImage(ImageIO.read(Functions.getImageFromUrl(event.getMessage().getMentionedUsers().get(0).getAvatar().getUrl())), 0, 0, 256, 256, null);
			g2d.drawImage(ImageIO.read(Functions.getImageFromUrl(event.getMessage().getMentionedUsers().get(1).getAvatar().getUrl())), 257, 0, 256, 256, null);

			g2d.dispose();

			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(clipRoundEdges(bi), "png", baos);

			String n1 = event.getMessage().getMentionedUsers().get(0).getName();
			String n2 = event.getMessage().getMentionedUsers().get(1).getName();

			sb.append(Main.getTexts().getValue("cmd.ship.lovelevel")).append(event.getMessage().getMentionedUsers().get(0).getName()).append(" "+Main.getTexts().getValue("cmd.shipuser.e")+" ").append(event.getMessage().getMentionedUsers().get(1).getName()).append(Main.getTexts().getValue("cmd.shipuser.lovelevel.fim"));
			sb.append("\n\n"+Main.getTexts().getValue("cmd.ship.nomecasal")+" `").append(n1, 0, n1.length() / 2 + (n1.length() % 2)).append(n2.substring(n2.length() / 2 - (n1.length() % 2))).append("`");

			Integer messageId;
			if (love <= 30)
				messageId = 1;
			else if (love <= 50)
				messageId = 2;
			else if (love <= 70)
				messageId = 3;
			else messageId = 4;

			String[] texto = Main.getTexts().getValue("cmd.ship.message."+messageId).split(";");
			sb.append("\n\n"+texto[(int) (Math.random() * texto.length)]+"\n**").append(Functions.round(love, 1)).append("%** `").append(doneMeter).append("`");

			EmbedBuilder eb = new EmbedBuilder();
			eb.setImage("attachment://ship.png");

			MessageBuilder mb = new MessageBuilder()
			.append(sb.toString())
			.setEmbeds(eb)
            .addAttachment(baos.toByteArray(), "ship.png");
            mb.send(channel).join();
			
		} catch (IOException e) {
			Main.LOGGER.error("Error at shipcommand:", e);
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
    
    
}
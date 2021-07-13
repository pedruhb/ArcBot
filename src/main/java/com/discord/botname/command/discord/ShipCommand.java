package com.discord.botname.command.discord;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

import com.discord.botname.Main;
import com.discord.botname.utils.Functions;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.MessageBuilder;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

public class ShipCommand extends Command {

    public ShipCommand() {
        super(Main.getTexts().getValue("cmd.ship.keys").split(";"), ":ship <user> <user>", "ship two users");
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {
        if (event.getMessage().getMentionedUsers().size() < 2) {
			channel.sendMessage("Você precisa mencionar dois usuários!").join();
			return;
		}

		try {
			StringBuilder sb = new StringBuilder();
			String[] meter = {"-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-", "-"};
			String doneMeter;
			BufferedImage bi = new BufferedImage(257, 128, BufferedImage.TYPE_INT_RGB);
			Graphics2D g2d = bi.createGraphics();
			float love = 100 * new Random(event.getMessage().getMentionedUsers().get(0).getId() + event.getMessage().getMentionedUsers().get(1).getId()).nextFloat();

			for (int i = 0; i < Math.round(love / 5); i++) {
				meter[i] = "▉";
			}

			doneMeter = Arrays.toString(meter).replace(",", "").replace(" ", "");

			g2d.drawImage(ImageIO.read(Functions.getImageFromUrl(event.getMessage().getMentionedUsers().get(0).getAvatar().getUrl())), null, 0, 0);
			g2d.drawImage(ImageIO.read(Functions.getImageFromUrl(event.getMessage().getMentionedUsers().get(1).getAvatar().getUrl())), null, 129, 0);

			g2d.dispose();

			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(clipRoundEdges(bi), "png", baos);

			String n1 = event.getMessage().getMentionedUsers().get(0).getName();
			String n2 = event.getMessage().getMentionedUsers().get(1).getName();

			sb.append(":heartpulse: ***Nível de love entre ").append(event.getMessage().getMentionedUsers().get(0).getName()).append(" e ").append(event.getMessage().getMentionedUsers().get(1).getName()).append(":***");
			sb.append("\n\nNome de casal: `").append(n1, 0, n1.length() / 2 + (n1.length() % 2)).append(n2.substring(n2.length() / 2 - (n1.length() % 2))).append("`");
			if (love <= 30)
				sb.append("\n\nBem, esse casal jamais daria certo, hora de passar pra frente!\n**").append(Functions.round(love, 1)).append("%** `").append(doneMeter).append("`");
			else if (love <= 50)
				sb.append("\n\nPode ate dar certo esse casal, mas vai precisar insistir!\n**").append(Functions.round(love, 1)).append("%** `").append(doneMeter).append("`");
			else if (love <= 70)
				sb.append("\n\nOpa, ou eles já se conhecem, ou o destino sorriu pra eles!\n**").append(Functions.round(love, 1)).append("%** `").append(doneMeter).append("`");
			else
				sb.append("\n\nImpossível casal mais perfeito que esse, tem que casar JÁ!!\n**").append(Functions.round(love, 1)).append("%** `").append(doneMeter).append("`");

			EmbedBuilder eb = new EmbedBuilder();
			eb.setImage("attachment://ship.png");

			MessageBuilder mb = new MessageBuilder()
			.append(sb.toString())
			.setEmbeds(eb)
            .addFile(baos.toByteArray(), "ship.png");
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
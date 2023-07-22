package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;

import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.MessageBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Objects;

public class SadButTrueCommand extends Command {

	public SadButTrueCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {
		if (args.size() <= 1) {
			event.getMessage().reply(Main.getTexts().getValue("cmd.sadbuttrue.message.error")).join();
			return;
		}

		try {
			BufferedImage bi = ImageIO.read(Objects.requireNonNull(this.getClass().getClassLoader().getResourceAsStream("memes/sadbuttrue.png")));
			Graphics2D g2d = bi.createGraphics();
			g2d.setBackground(Color.black);
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			g2d.setColor(Color.BLACK);
			g2d.setFont(new Font("Arial", Font.BOLD, 20));
			if (g2d.getFontMetrics().stringWidth(String.join(" ", args)) > 270) {
				g2d.setColor(Color.WHITE);
				SadButTrueCommand.drawStringMultiLineNO(g2d, String.join(" ", args), 263, 75, 554);
			} else {
				g2d.setColor(Color.WHITE);
				SadButTrueCommand.printCenteredString(String.join(" ", args), 270, 63, 554, g2d);
			}

			g2d.dispose();

			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(bi, "png", baos);
            MessageBuilder mb = new MessageBuilder()
			.append(Main.getTexts().getValue("cmd.sadbuttrue.success"))
            .addAttachment(baos.toByteArray(), "sbt.jpg");
            mb.send(channel).join();
		} catch (IOException e) {
			Main.LOGGER.error("error at SadButTrueCommand:", e);
		}
	}
    public static void printCenteredString(String s, int width, int XPos, int YPos, Graphics2D g2d) {
		int stringLen = g2d.getFontMetrics().stringWidth(s);
		int start = width / 2 - stringLen / 2;
		drawOutlinedText(s, start + XPos, YPos, g2d);
	}
    public static void drawOutlinedText(String s, int x, int y, Graphics2D g2d) {
		AffineTransform transform = g2d.getTransform();
		transform.translate(x, y);
		g2d.transform(transform);
		makeOutline(s, g2d);
		transform.translate(-x, -y);
		g2d.setTransform(transform);
	}
    private static void makeOutline(String s, Graphics2D g2d) {
		Color c = g2d.getColor();
		s = s.isEmpty() ? Main.getTexts().getValue("cmd.sadbuttrue.naodefinido") : s;
		g2d.setColor(g2d.getBackground());
		FontRenderContext frc = g2d.getFontRenderContext();
		TextLayout tl = new TextLayout(s, g2d.getFont(), frc);
		Shape shape = tl.getOutline(null);
		g2d.setStroke(new BasicStroke(4));
		g2d.draw(shape);
		g2d.setColor(c);
		g2d.fill(shape);
	}
    public static void drawStringMultiLineNO(Graphics2D g, String text, int lineWidth, int x, int y) {
		FontMetrics m = g.getFontMetrics();
		if (m.stringWidth(text) < lineWidth) {
			g.drawString(text, x, y);
		} else {
			String[] words = text.split(" ");
			StringBuilder currentLine = new StringBuilder(words[0]);
			for (int i = 1; i < words.length; i++) {
				if (m.stringWidth(currentLine + words[i]) < lineWidth) {
					currentLine.append(" ").append(words[i]);
				} else {
					String s = currentLine.toString();
					g.drawString(s, x, y);
					y += m.getHeight();
					currentLine = new StringBuilder(words[i]);
				}
			}
			if (currentLine.toString().trim().length() > 0) {
				g.drawString(currentLine.toString(), x, y);
			}
		}
	}

}
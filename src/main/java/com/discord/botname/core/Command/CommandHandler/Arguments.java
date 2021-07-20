package com.discord.botname.core.Command.CommandHandler;

import org.javacord.api.DiscordApi;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.channel.ServerVoiceChannel;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.user.User;

import java.util.ArrayList;
import java.util.Optional;

public class Arguments extends ArrayList<String>
{
    public Arguments(final String messageContent) {
        String out;
        if (messageContent.endsWith(" ")) {
            out = messageContent;
        }
        else {
            out = messageContent + ' ';
        }
        boolean grouped_mode = false;
        int string_index = 0;
        int string_end_index = 0;
        for (int i = 0; i < out.length(); ++i) {
            final char c = out.charAt(i);
            if (c == ' ' && !grouped_mode) {
                if (string_end_index == 0) {
                    this.add(out.substring(string_index, i));
                }
                else {
                    this.add(out.substring(string_index, string_end_index));
                    string_end_index = 0;
                }
                string_index = i + 1;
            }
            else if (c == '\"') {
                if (grouped_mode) {
                    string_end_index = i;
                    grouped_mode = false;
                }
                else {
                    grouped_mode = true;
                    string_index = i + 1;
                }
            }
        }
    }
    
    public Optional<User> getUser(final DiscordApi api, final int index) {
        final String arg = this.get(index);
        if (arg.startsWith("<@!") && arg.endsWith(">")) {
            try {
                return Optional.of(api.getUserById(arg.substring(3, arg.length() - 1)).join());
            }
            catch (Exception e) {
                return Optional.empty();
            }
        }
        try {
            return Optional.of(api.getUserById(arg).join());
        }
        catch (Exception e) {
            return Optional.empty();
        }
    }
    
    public Optional<Role> getRole(final DiscordApi api, final int index) {
        final String arg = this.get(index);
        if (arg.startsWith("<@&") && arg.endsWith(">")) {
            return (Optional<Role>)api.getRoleById(arg.substring(3, arg.length() - 1));
        }
        return (Optional<Role>)api.getRoleById(arg);
    }
    
    public Optional<ServerTextChannel> getServerTextChannel(final DiscordApi api, final int index) {
        final String arg = this.get(index);
        if (arg.startsWith("<#") && arg.endsWith(">")) {
            return (Optional<ServerTextChannel>)api.getServerTextChannelById(arg.substring(2, arg.length() - 1));
        }
        return (Optional<ServerTextChannel>)api.getServerTextChannelById(arg);
    }
    
    public Optional<ServerVoiceChannel> getServerVoiceChannel(final DiscordApi api, final int index) {
        final String arg = this.get(index);
        if (arg.startsWith("<#") && arg.endsWith(">")) {
            return (Optional<ServerVoiceChannel>)api.getServerVoiceChannelById(arg.substring(2, arg.length() - 1));
        }
        return (Optional<ServerVoiceChannel>)api.getServerVoiceChannelById(arg);
    }
    
    public Optional<Long> getInteger(final int index) {
        try {
            return Optional.of(Long.parseLong(this.get(index)));
        }
        catch (Exception e) {
            return Optional.empty();
        }
    }
    
    public Optional<Double> getDouble(final int index) {
        try {
            return Optional.of(Double.parseDouble(this.get(index)));
        }
        catch (Exception e) {
            return Optional.empty();
        }
    }
    
    public String getTrailing(final int index) {
        final StringBuilder sb = new StringBuilder();
        for (int i = index; i < this.size(); ++i) {
            if (i != index) {
                sb.append(' ');
            }
            sb.append(this.get(i));
        }
        return sb.toString();
    }
}

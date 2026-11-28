package com.example.unlimitedtp;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;

public class CommandUnlimitedTP extends CommandBase {

    @Override public String getName() { return "tp"; }
    @Override public int getRequiredPermissionLevel() { return 2; }
    @Override public String getUsage(ICommandSender s) {
        return "/tp [target] <x> <y> <z> [yaw] [pitch]  |  /tp [target] <destination>";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 1 || args.length > 6) throw new WrongUsageException(getUsage(sender));

        boolean hasTarget = args.length == 2 || args.length == 4 || args.length == 6;
        Entity target = hasTarget ? getEntity(server, sender, args[0]) : getCommandSenderAsPlayer(sender);
        int i = hasTarget ? 1 : 0;
        int remaining = args.length - i;

        double x, y, z;
        float yaw = target.rotationYaw, pitch = target.rotationPitch;

        if (remaining == 1) {
            Entity dest = getEntity(server, sender, args[i]);
            if (dest.world != target.world) throw new CommandException("Cross-dimension teleport is not supported by this command");
            x = dest.posX; y = dest.posY; z = dest.posZ;
            yaw = dest.rotationYaw; pitch = dest.rotationPitch;
        } else if (remaining == 3 || remaining == 5) {
            x = coord(args[i], target.posX, true);
            y = coord(args[i + 1], target.posY, false);
            z = coord(args[i + 2], target.posZ, true);
            if (remaining == 5) {
                yaw = (float) coord(args[i + 3], target.rotationYaw, false);
                pitch = (float) coord(args[i + 4], target.rotationPitch, false);
            }
        } else {
            throw new WrongUsageException(getUsage(sender));
        }

        target.dismountRidingEntity();
        if (target instanceof EntityPlayerMP) {
            ((EntityPlayerMP) target).connection.setPlayerLocation(x, y, z, yaw, pitch);
        } else {
            target.setLocationAndAngles(x, y, z, yaw, pitch);
        }
        target.setRotationYawHead(yaw);
        target.fallDistance = 0.0F;

        notifyCommandListener(sender, this, "Teleported %s to %s, %s, %s",
                target.getName(), String.format("%.2f", x), String.format("%.2f", y), String.format("%.2f", z));
    }

    /** No min/max clamping. Supports ~ relative values. */
    private static double coord(String s, double base, boolean center) throws NumberInvalidException {
        boolean relative = s.startsWith("~");
        double v = 0;
        String body = relative ? s.substring(1) : s;
        if (!body.isEmpty()) {
            try { v = Double.parseDouble(body); }
            catch (NumberFormatException e) { throw new NumberInvalidException("commands.generic.num.invalid", s); }
        }
        if (relative) return base + v;
        if (center && !body.contains(".")) v += 0.5;
        return v;
    }

    @Override
    public List<String> getTabCompletions(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos pos) {
        return args.length == 1 ? getListOfStringsMatchingLastWord(args, server.getOnlinePlayerNames())
                                : Collections.<String>emptyList();
    }

    @Override public boolean isUsernameIndex(String[] args, int index) { return index == 0; }
}

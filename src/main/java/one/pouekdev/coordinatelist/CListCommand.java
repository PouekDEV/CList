package one.pouekdev.coordinatelist;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.arguments.IntegerArgument;
import org.jspecify.annotations.NonNull;

public class CListCommand implements ClientCommandRegistrationCallback{
    @Override
    public void register(CommandDispatcher<FabricClientCommandSource> dispatcher, @NonNull CommandBuildContext buildContext){
        dispatcher.register(ClientCommands.literal("clist")
                .then(ClientCommands.argument("x", IntegerArgument.integer(Integer.MIN_VALUE, Integer.MAX_VALUE))
                        .then(ClientCommands.argument("y", IntegerArgument.integer(Integer.MIN_VALUE, Integer.MAX_VALUE))
                                .then(ClientCommands.argument("z", IntegerArgument.integer(Integer.MIN_VALUE, Integer.MAX_VALUE))
                                        .executes(ctx -> {
                                            int x = IntegerArgument.getInteger(ctx, "x");
                                            int y = IntegerArgument.getInteger(ctx, "y");
                                            int z = IntegerArgument.getInteger(ctx, "z");
                                            CListClient.addNewWaypoint(x, y, z, false, null, true);
                                            return 0;
                                        })
                                )
                        )
                )
        );
    }
}

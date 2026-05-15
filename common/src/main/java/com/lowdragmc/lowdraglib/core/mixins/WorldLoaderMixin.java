package com.lowdragmc.lowdraglib.core.mixins;

import com.lowdragmc.lowdraglib.Platform;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.RegistryAccess;
import net.minecraft.server.WorldStem;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.world.level.DataPackConfig;
import net.minecraft.world.level.storage.WorldData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Mixin(WorldStem.class)
public class WorldLoaderMixin {

    @Inject(method = "load", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/ReloadableServerResources;loadResources(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/core/RegistryAccess$Frozen;Lnet/minecraft/commands/Commands$CommandSelection;ILjava/util/concurrent/Executor;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;"), locals = LocalCapture.CAPTURE_FAILHARD)
    private static void ldlib$getRegistryAccess(WorldStem.InitConfig initConfig, WorldStem.DataPackConfigSupplier dataPackConfigSupplier, WorldStem.WorldDataSupplier worldDataSupplier, Executor prepareExecutor, Executor applyExecutor, CallbackInfoReturnable<CompletableFuture<WorldStem>> cir,
                                                       DataPackConfig dataPackConfig, DataPackConfig configuredDataPackConfig, List<PackResources> packResources, CloseableResourceManager closeableResourceManager,
                                                       Pair<WorldData, RegistryAccess.Frozen> pair, WorldData worldData, RegistryAccess.Frozen frozen) {
        Platform.FROZEN_REGISTRY_ACCESS = frozen;
    }
}

package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.platform.PlatformHelper;
import com.yungnickyoung.minecraft.ribbits.util.RegisterHelper;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.function.Supplier;

public class ParticleTypeModule {
    public static final Supplier<SimpleParticleType> SPELL = RegisterHelper.register(BuiltInRegistries.PARTICLE_TYPE, "spell", PlatformHelper::createSimpleParticleType);

    public static void init() {
    }
}

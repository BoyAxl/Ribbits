package com.yungnickyoung.minecraft.ribbits.client;

import com.yungnickyoung.minecraft.ribbits.client.render.MaracaUsingProperty;
import com.yungnickyoung.minecraft.ribbits.client.supporters.RibbitOptionsJSON;
import com.yungnickyoung.minecraft.ribbits.client.supporters.SupportersJSON;
import com.yungnickyoung.minecraft.ribbits.util.GeoIP;
import com.yungnickyoung.minecraft.ribbits.util.RegisterHelper;
import net.minecraft.client.core.registries.BuiltInClientRegistries;

public class RibbitsCommonClient {
    public static void init() {
        GeoIP.init();
        SupportersJSON.populateSupportersList();
        RibbitOptionsJSON.loadFromFile();
        RegisterHelper.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, "maraca_using", () -> MaracaUsingProperty.MAP_CODEC);
    }
}

package com.hhsu;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.resource.ResourcePackManager;

import java.nio.file.Path;
import java.util.*;

public class SettingSwapperClient implements ClientModInitializer {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    @Override
    public void onInitializeClient() {
        SettingSwapperConfig.load();

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
        {
            dispatcher.register(ClientCommandManager.literal("saveoptions").executes(ctx ->
            {
                SettingSwapperConfig.copyOptionsFile();
                SettingSwapperConfig.save();
                return 1;
            }));
        });

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
        {
            dispatcher.register(ClientCommandManager.literal("loadoptions").executes(ctx ->
            {
                Path copy = SettingSwapperConfig.getCopyPath();
                Map<String, String> options = OptionsParser.loadOptions(copy);

                mc.options.getFov().setValue((int) (Double.parseDouble(options.getOrDefault("fov", "1.0")) * 40 + 70));
                mc.options.getFovEffectScale().setValue(Double.parseDouble(options.getOrDefault("fovEffectScale", "1.0")));
                mc.options.getDarknessEffectScale().setValue(Double.parseDouble(options.getOrDefault("darknessEffectScale", "1.0")));
                mc.options.getGlintSpeed().setValue(Double.parseDouble(options.getOrDefault("glintSpeed", "1.0")));
                mc.options.getGlintStrength().setValue(Double.parseDouble(options.getOrDefault("glintStrength", "1.0")));
                mc.options.getGuiScale().setValue(Integer.parseInt(options.getOrDefault("guiScale", "1.0")));
                mc.options.getMaxFps().setValue(Integer.parseInt(options.getOrDefault("maxFps", "1.0")));
                mc.options.getSimulationDistance().setValue(Integer.parseInt(options.getOrDefault("simulationDistance", "1.0")));
                mc.options.getDistortionEffectScale().setValue(Double.parseDouble(options.getOrDefault("screenEffectScale", "1.0")));
                mc.options.getAutoJump().setValue(options.getOrDefault("autoJump", "1.0").equals("true"));
                mc.options.getRotateWithMinecart().setValue(options.getOrDefault("rotateWithMinecart", "1.0").equals("true"));
                mc.options.getShowSubtitles().setValue(options.getOrDefault("showSubtitles", "1.0").equals("true"));
                mc.options.getBobView().setValue(options.getOrDefault("bobView", "1.0").equals("true"));
                mc.options.getSneakToggled().setValue(options.getOrDefault("toggleCrouch", "1.0").equals("true"));
                mc.options.getSprintToggled().setValue(options.getOrDefault("toggleSprint", "1.0").equals("true"));
                mc.options.getMouseSensitivity().setValue(Double.parseDouble(options.getOrDefault("mouseSensitivity", "1.0")));
                mc.options.getTextBackgroundOpacity().setValue(Double.parseDouble(options.getOrDefault("textBackgroundOpacity", "1.0")));
                mc.options.getChatHeightFocused().setValue(Double.parseDouble(options.getOrDefault("chatHeightFocused", "1.0")));
                mc.options.getChatHeightUnfocused().setValue(Double.parseDouble(options.getOrDefault("chatHeightUnfocused", "1.0")));
                mc.options.getChatScale().setValue(Double.parseDouble(options.getOrDefault("chatScale", "1.0")));
                mc.options.getChatWidth().setValue(Double.parseDouble(options.getOrDefault("chatWidth", "1.0")));

                setResourcePacks(convertToList(options.getOrDefault("resourcePacks", "1.0")));

                mc.options.attackKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.attack", "1.0")));
                mc.options.useKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.use", "1.0")));
                mc.options.forwardKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.forward", "1.0")));
                mc.options.leftKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.left", "1.0")));
                mc.options.backKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.back", "1.0")));
                mc.options.rightKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.right", "1.0")));
                mc.options.jumpKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.jump", "1.0")));
                mc.options.sneakKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.sneak", "1.0")));
                mc.options.sprintKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.sprint", "1.0")));
                mc.options.dropKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.drop", "1.0")));
                mc.options.inventoryKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.inventory", "1.0")));
                mc.options.chatKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.chat", "1.0")));
                mc.options.playerListKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.playerlist", "1.0")));
                mc.options.pickItemKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.pickItem", "1.0")));
                mc.options.commandKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.command", "1.0")));
                mc.options.socialInteractionsKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.socialInteractions", "1.0")));
                mc.options.screenshotKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.screenshot", "1.0")));
                mc.options.togglePerspectiveKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.togglePerspective", "1.0")));
                mc.options.smoothCameraKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.smoothCamera", "1.0")));
                mc.options.fullscreenKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.fullscreen", "1.0")));
                mc.options.swapHandsKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.swapOffhand", "1.0")));
                mc.options.saveToolbarActivatorKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.saveToolbarActivator", "1.0")));
                mc.options.loadToolbarActivatorKey.setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.loadToolbarActivator", "1.0")));
                mc.options.hotbarKeys[0].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.1", "1.0")));
                mc.options.hotbarKeys[1].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.2", "1.0")));
                mc.options.hotbarKeys[2].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.3", "1.0")));
                mc.options.hotbarKeys[3].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.4", "1.0")));
                mc.options.hotbarKeys[4].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.5", "1.0")));
                mc.options.hotbarKeys[5].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.6", "1.0")));
                mc.options.hotbarKeys[6].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.7", "1.0")));
                mc.options.hotbarKeys[7].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.8", "1.0")));
                mc.options.hotbarKeys[8].setBoundKey(InputUtil.fromTranslationKey(options.getOrDefault("key_key.hotbar.9", "1.0")));

                mc.options.write();
                mc.options.load();

                return 1;
            }));
        });
    }

    public static ArrayList<String> convertToList(String input){
        input = input.replaceAll("[\\[\\]\"]", "");
        String[] parts = input.isEmpty() ? new String[0] : input.split(",");
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(parts));
        return arrayList;
    }

    public static void setResourcePacks(ArrayList<String> list){
        ResourcePackManager rpm = MinecraftClient.getInstance().getResourcePackManager();
        rpm.setEnabledProfiles(list);
        MinecraftClient.getInstance().reloadResources();

        mc.options.resourcePacks.clear();
        mc.options.resourcePacks.addAll(list);
    }
}
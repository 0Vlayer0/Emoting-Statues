package net.minecraft.client.gui.components;
public class Button implements net.minecraft.client.gui.components.events.GuiEventListener {
 public interface OnPress { void onPress(Button b); }
 public static class Builder { public Builder width(int w){return this;} public Button build(){return null;} }
 public static Builder builder(net.minecraft.network.chat.Component c, OnPress p){return null;}
 public void setPosition(int x,int y){} }

package io.github.kosmx.emotes.main.mixinFunctions;
public interface IPlayerEntity {
 default void emotecraft$playEmote(com.zigythebird.playeranimcore.animation.Animation a,float t,boolean f){}
 default void emotecraft$playEmote(com.zigythebird.playeranimcore.animation.Animation a,com.zigythebird.playeranimcore.animation.Animation.LoopType l,float t,boolean f){}
 default boolean isPlayingEmote(){return false;}
 default void stopEmote(){} }

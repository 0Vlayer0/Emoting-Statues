package org.spongepowered.asm.mixin.injection;
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME) public @interface Inject { String[] method(); org.spongepowered.asm.mixin.injection.At[] at(); boolean cancellable() default false; boolean remap() default true; }

package com.coui.animatekit.core;

import com.coui.animatekit.core.dsl.DefaultAnimationBuilder;
import com.coui.animatekit.core.manager.AnimationRegistry;
import com.coui.animatekit.core.property.FloatHolder;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AnimExtensionKt {
    public static final <T> void animateTo(T t, Function1 function1) {
        AnimationRegistry animationRegistry = AnimationRegistry.Companion.getDEFAULT();
        DefaultAnimationBuilder defaultAnimationBuilder = new DefaultAnimationBuilder(t);
        function1.invoke(defaultAnimationBuilder);
        defaultAnimationBuilder.start(animationRegistry);
    }

    public static final <T> int cancelAnimations(T t, AnimationRegistry animationRegistry, int i) {
        return animationRegistry.cancelByTarget(t, i);
    }

    public static final <T> DefaultAnimationBuilder createBuilder(T t) {
        return new DefaultAnimationBuilder(t);
    }

    public static final <T> void animateTo(T t, AnimationRegistry animationRegistry, Function1 function1) {
        DefaultAnimationBuilder defaultAnimationBuilder = new DefaultAnimationBuilder(t);
        function1.invoke(defaultAnimationBuilder);
        defaultAnimationBuilder.start(animationRegistry);
    }

    public static final void animateTo(FloatHolder floatHolder, AnimationRegistry animationRegistry, Function1 function1) {
        DefaultAnimationBuilder defaultAnimationBuilder = new DefaultAnimationBuilder(floatHolder);
        function1.invoke(defaultAnimationBuilder);
        defaultAnimationBuilder.start(animationRegistry);
    }

    public static final void animateTo(FloatHolder floatHolder, Function1 function1) {
        AnimationRegistry animationRegistry = AnimationRegistry.Companion.getDEFAULT();
        DefaultAnimationBuilder defaultAnimationBuilder = new DefaultAnimationBuilder(floatHolder);
        function1.invoke(defaultAnimationBuilder);
        defaultAnimationBuilder.start(animationRegistry);
    }
}

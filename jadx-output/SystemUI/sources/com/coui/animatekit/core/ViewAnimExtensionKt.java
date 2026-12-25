package com.coui.animatekit.core;

import android.view.View;
import com.coui.animatekit.core.manager.AnimationRegistry;
import com.coui.animatekit.view.dsl.ViewDSLBuilder;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ViewAnimExtensionKt {
    private static final Lazy DefaultViewAnimationRegistry$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.coui.animatekit.core.ViewAnimExtensionKt$DefaultViewAnimationRegistry$2
        @Override // kotlin.jvm.functions.Function0
        public final AnimationRegistry invoke() {
            AnimationRegistry animationRegistry = AnimationRegistry.Companion.getDEFAULT();
            ViewAnimationAliasRegistrar.INSTANCE.ensureRegistered(animationRegistry);
            return animationRegistry;
        }
    });

    @Deprecated
    public static final void animateTo(View view, Function1 function1) {
        AnimationRegistry defaultViewAnimationRegistry = getDefaultViewAnimationRegistry();
        ViewDSLBuilder viewDSLBuilder = new ViewDSLBuilder(view);
        function1.invoke(viewDSLBuilder);
        viewDSLBuilder.start(defaultViewAnimationRegistry);
    }

    @Deprecated
    public static final ViewDSLBuilder createBuilder(View view) {
        return new ViewDSLBuilder(view);
    }

    public static final AnimationRegistry getDefaultViewAnimationRegistry() {
        return (AnimationRegistry) DefaultViewAnimationRegistry$delegate.getValue();
    }

    public static final void registerViewAnimationAlias(AnimationRegistry animationRegistry) {
        ViewAnimationAliasRegistrar.INSTANCE.ensureRegistered(animationRegistry);
    }

    public static final <T extends View> void viewAnimateTo(T t, Function1 function1) {
        AnimationRegistry defaultViewAnimationRegistry = getDefaultViewAnimationRegistry();
        ViewDSLBuilder viewDSLBuilder = new ViewDSLBuilder(t);
        function1.invoke(viewDSLBuilder);
        viewDSLBuilder.start(defaultViewAnimationRegistry);
    }

    public static final <T extends View> ViewDSLBuilder viewCreateBuilder(T t) {
        return new ViewDSLBuilder(t);
    }

    @Deprecated
    public static final void animateTo(View view, AnimationRegistry animationRegistry, Function1 function1) {
        ViewDSLBuilder viewDSLBuilder = new ViewDSLBuilder(view);
        function1.invoke(viewDSLBuilder);
        viewDSLBuilder.start(animationRegistry);
    }

    public static final <T extends View> void viewAnimateTo(T t, AnimationRegistry animationRegistry, Function1 function1) {
        ViewDSLBuilder viewDSLBuilder = new ViewDSLBuilder(t);
        function1.invoke(viewDSLBuilder);
        viewDSLBuilder.start(animationRegistry);
    }
}

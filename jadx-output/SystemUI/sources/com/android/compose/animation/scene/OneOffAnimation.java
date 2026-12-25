package com.android.compose.animation.scene;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OneOffAnimation {
    public Animatable animatable;
    public Function0 animatableFactory;
    public Function1 onRun;

    public final Animatable getAnimatable() {
        Animatable animatable = this.animatable;
        if (animatable != null) {
            return animatable;
        }
        return null;
    }

    public final Function0 getAnimatableFactory() {
        Function0 function0 = this.animatableFactory;
        if (function0 != null) {
            return function0;
        }
        return null;
    }

    public final Function1 getOnRun() {
        Function1 function1 = this.onRun;
        if (function1 != null) {
            return function1;
        }
        return null;
    }

    public final float getProgress() {
        return ((Number) getAnimatable().getValue()).floatValue();
    }

    public final float getProgressVelocity() {
        return ((Number) getAnimatable().getVelocity()).floatValue();
    }

    public final Object run(Continuation continuation) {
        Object objInvoke = getOnRun().invoke(continuation);
        return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    public final void setAnimatableFactory(Function0 function0) {
        this.animatableFactory = function0;
    }

    public final void setOnRun(Function1 function1) {
        this.onRun = function1;
    }
}

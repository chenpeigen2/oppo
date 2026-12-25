package com.android.dream.lowlight;

import android.animation.Animator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LowLightTransitionCoordinator {
    private LowLightEnterListener mLowLightEnterListener;
    private LowLightExitListener mLowLightExitListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LowLightEnterListener {
        Animator onBeforeEnterLowLight();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LowLightExitListener {
        Animator onBeforeExitLowLight();
    }

    public final void setLowLightEnterListener(LowLightEnterListener lowLightEnterListener) {
        this.mLowLightEnterListener = lowLightEnterListener;
    }

    public final void setLowLightExitListener(LowLightExitListener lowLightExitListener) {
        this.mLowLightExitListener = lowLightExitListener;
    }

    /* renamed from: waitForLowLightTransitionAnimation-KLykuaI, reason: not valid java name */
    public final Object m5117waitForLowLightTransitionAnimationKLykuaI(long j, boolean z, Continuation continuation) {
        Object objM11127withTimeoutKLykuaI = TimeoutKt.m11127withTimeoutKLykuaI(j, new LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1(null, z, this), continuation);
        return objM11127withTimeoutKLykuaI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11127withTimeoutKLykuaI : Unit.INSTANCE;
    }
}

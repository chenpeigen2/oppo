package com.oplus.systemui.notification.lockscreen;

import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ILockScreenExtStateController$ExtStateEvent$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ILockScreenExtStateController.ExtStateEvent f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ILockScreenExtStateController.ExtStateEvent extStateEvent = this.f$0;
        int i = extStateEvent.newState;
        int i2 = extStateEvent.oldState;
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.UNKNOWN : i != 0 ? i != 1 ? ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.UNKNOWN : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.SINKING_TO_CAPSULE : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.SINKING_TO_STACK : i != 0 ? i != 1 ? i != 2 ? ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.UNKNOWN : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.IMMERSIVE_TO_IMMERSIVE : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.IMMERSIVE_TO_CAPSULE : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.IMMERSIVE_TO_STACK : i != 0 ? i != 2 ? i != 3 ? ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.UNKNOWN : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.CAPSULE_TO_SINKING : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.CAPSULE_TO_IMMERSIVE : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.CAPSULE_TO_STACK : i != 1 ? i != 2 ? i != 3 ? ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.UNKNOWN : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.STACK_TO_SINKING : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.STACK_TO_IMMERSIVE : ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.STACK_TO_CAPSULE;
    }
}

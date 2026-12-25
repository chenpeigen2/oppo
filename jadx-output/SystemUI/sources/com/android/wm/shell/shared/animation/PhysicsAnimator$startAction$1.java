package com.android.wm.shell.shared.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class PhysicsAnimator$startAction$1 extends FunctionReferenceImpl implements Function0 {
    public PhysicsAnimator$startAction$1(Object obj) {
        super(0, obj, PhysicsAnimator.class, "startInternal", "startInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared()V", 0);
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m8235invoke() {
        ((PhysicsAnimator) this.receiver).startInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m8235invoke();
        return Unit.INSTANCE;
    }
}

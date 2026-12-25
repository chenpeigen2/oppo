package com.android.wm.shell.shared.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class PhysicsAnimator$withEndOrCancelActions$1$1 extends FunctionReferenceImpl implements Function0 {
    public PhysicsAnimator$withEndOrCancelActions$1$1(Object obj) {
        super(0, obj, Runnable.class, "run", "run()V", 0);
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m8238invoke() {
        ((Runnable) this.receiver).run();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m8238invoke();
        return Unit.INSTANCE;
    }
}

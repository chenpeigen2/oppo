package com.android.wm.shell.shared.animation;

import androidx.dynamicanimation.animation.SpringAnimation;
import com.oplus.channel.client.data.Action;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class PhysicsAnimator$startInternal$2 extends FunctionReferenceImpl implements Function0 {
    public PhysicsAnimator$startInternal$2(Object obj) {
        super(0, obj, SpringAnimation.class, Action.LIFE_CIRCLE_VALUE_START, "start()V", 0);
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m8236invoke() {
        ((SpringAnimation) this.receiver).start();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m8236invoke();
        return Unit.INSTANCE;
    }
}

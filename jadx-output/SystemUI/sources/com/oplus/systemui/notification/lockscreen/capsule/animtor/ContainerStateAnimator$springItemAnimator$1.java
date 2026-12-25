package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerStateAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final /* synthetic */ class ContainerStateAnimator$springItemAnimator$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ContainerStateAnimator containerStateAnimator = (ContainerStateAnimator) this.receiver;
        ContainerStateAnimator.Companion companion = ContainerStateAnimator.Companion;
        containerStateAnimator.onAnimationFinished();
        return Unit.INSTANCE;
    }
}

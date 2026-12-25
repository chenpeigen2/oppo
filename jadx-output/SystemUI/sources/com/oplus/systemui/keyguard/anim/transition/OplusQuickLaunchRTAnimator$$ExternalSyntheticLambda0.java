package com.oplus.systemui.keyguard.anim.transition;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQuickLaunchRTAnimator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusQuickLaunchRTAnimator oplusQuickLaunchRTAnimator = this.f$0;
        switch (i) {
            case 0:
                oplusQuickLaunchRTAnimator.markRtLogicalCompleteAndMaybeMotify(1);
                break;
            default:
                oplusQuickLaunchRTAnimator.markRtLogicalCompleteAndMaybeMotify(2);
                break;
        }
        return Unit.INSTANCE;
    }
}

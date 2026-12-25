package com.oplus.systemui.notification.headsup.windowframe;

import com.android.systemui.util.JankUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusHeadsUpAnimator$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ OplusHeadsUpAnimator f$1;

    public /* synthetic */ OplusHeadsUpAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return OplusHeadsUpAnimator.$r8$lambda$tjRxtVfihYB2VUmhA6elwmskMKQ(this.f$0, this.f$1);
            default:
                OplusHeadsUpAnimator oplusHeadsUpAnimator = this.f$1;
                Function1 function1 = this.f$0;
                oplusHeadsUpAnimator.notifInflateDelayStrategy.stopWaitAction(1, false);
                oplusHeadsUpAnimator.cleanupAndInvokeOnEnd(function1);
                JankUtils.gfxSceneEnd(oplusHeadsUpAnimator.context, 42);
                return Unit.INSTANCE;
        }
    }
}

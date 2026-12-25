package com.android.wm.shell.desktopmode.multidesks;

import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeskSwitchTransitionHandler f$0;
    public /* synthetic */ Function0 f$1;

    public /* synthetic */ DeskSwitchTransitionHandler$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return DeskSwitchTransitionHandler.startAnimation$lambda$15(this.f$0, (DeskSwitchTransitionHandler$$ExternalSyntheticLambda0) this.f$1);
            case 1:
                return DeskSwitchTransitionHandler.AnonymousClass2.onAnimationUpdateForProperty$lambda$1(this.f$0, this.f$1);
            default:
                return DeskSwitchTransitionHandler.AnonymousClass2.onAnimationUpdateForProperty$lambda$6(this.f$0, this.f$1);
        }
    }
}

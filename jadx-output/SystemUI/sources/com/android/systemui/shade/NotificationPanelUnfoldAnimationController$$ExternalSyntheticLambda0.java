package com.android.systemui.shade;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        boolean z = true;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider = new ScopedUnfoldTransitionProgressProvider((NaturalRotationUnfoldProgressProvider) obj);
                scopedUnfoldTransitionProgressProvider.setReadyToHandleTransition(true);
                return scopedUnfoldTransitionProgressProvider;
            default:
                StatusBarStateController statusBarStateController = (StatusBarStateController) obj;
                if (statusBarStateController.getState() != 0 && statusBarStateController.getState() != 2) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}

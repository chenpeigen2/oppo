package com.oplus.systemui.notification.lockscreen.capsule;

import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CapsuleItemView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CapsuleItemView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                CapsuleItemView.Companion companion = CapsuleItemView.Companion;
                return (ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class);
            case 1:
                CapsuleItemView.Companion companion2 = CapsuleItemView.Companion;
                return ExtStateAnimParams.INSTANCE.toInterpolator(ExtStateAnimParams.CapsuleProgressRadio.INSTANCE.getCAPSULE_TO_STACK_ALPHA());
            case 2:
                CapsuleItemView.Companion companion3 = CapsuleItemView.Companion;
                return (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
            default:
                CapsuleItemView.Companion companion4 = CapsuleItemView.Companion;
                return (OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class);
        }
    }
}

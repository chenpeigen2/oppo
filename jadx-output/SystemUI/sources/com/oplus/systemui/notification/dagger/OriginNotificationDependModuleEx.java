package com.oplus.systemui.notification.dagger;

import android.os.Bundle;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import java.util.List;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OriginNotificationDependModuleEx {
    public static final OriginNotificationDependModuleEx INSTANCE = new OriginNotificationDependModuleEx();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.dagger.OriginNotificationDependModuleEx$provideLockScreenExtStateController$1, reason: invalid class name */
    public final class AnonymousClass1 implements ILockScreenExtStateController {
        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public final boolean canAcceptImmersiveToImmersive(String str) {
            return true;
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public final ExpandableView findSeedingCurrentView(String str) {
            return null;
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public int getDefaultExtState() {
            return 1;
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public StateFlow getExtStateEvent() {
            return StateFlowKt.MutableStateFlow(new ILockScreenExtStateController.ExtStateEvent(1, 1, -1, (Bundle) null, false, 56));
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public boolean getHasNotificationStacked() {
            return false;
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public int getLastExtState() {
            return 1;
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public final void goToExtState(boolean z, int i, String str, int i2, Bundle bundle) {
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public final void gotoKeyguardState(boolean z, String str, float f, Runnable runnable) {
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public final boolean isLockScreenNtfCenterState() {
            return false;
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public final void tryGotoShadeLockState(boolean z, String str, float f, Runnable runnable, ExpandableNotificationRow expandableNotificationRow) {
        }

        @Override // com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController
        public final void updateViewStateToCurrentExtState(int i, List list) {
        }
    }

    public final ILockScreenExtStateController provideLockScreenExtStateController() {
        return new AnonymousClass1();
    }
}

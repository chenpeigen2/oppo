package com.android.systemui.shared.rotation;

import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.shared.rotation.RotationButton;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FloatingRotationButton$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FloatingRotationButton f$0;

    public /* synthetic */ FloatingRotationButton$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RotationButton.RotationButtonUpdatesCallback rotationButtonUpdatesCallback;
        int i = this.$r8$classId;
        FloatingRotationButton floatingRotationButton = this.f$0;
        switch (i) {
            case 0:
                RotationButton.RotationButtonUpdatesCallback rotationButtonUpdatesCallback2 = floatingRotationButton.mUpdatesCallback;
                if (rotationButtonUpdatesCallback2 != null && floatingRotationButton.mIsShowing) {
                    ((NavigationBarView.AnonymousClass2) rotationButtonUpdatesCallback2).this$0.notifyActiveTouchRegions();
                    break;
                }
                break;
            default:
                if (floatingRotationButton.mIsShowing && (rotationButtonUpdatesCallback = floatingRotationButton.mUpdatesCallback) != null) {
                    NavigationBarView navigationBarView = ((NavigationBarView.AnonymousClass2) rotationButtonUpdatesCallback).this$0;
                    AutoHideController autoHideController = navigationBarView.mAutoHideController;
                    if (autoHideController != null) {
                        ((AutoHideControllerImpl) autoHideController).touchAutoHide();
                    }
                    navigationBarView.notifyActiveTouchRegions();
                    break;
                }
                break;
        }
    }
}

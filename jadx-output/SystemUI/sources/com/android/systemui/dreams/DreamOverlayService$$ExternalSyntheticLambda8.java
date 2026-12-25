package com.android.systemui.dreams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayService f$0;
    public /* synthetic */ Boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DreamOverlayService dreamOverlayService = this.f$0;
                Boolean bool = this.f$1;
                boolean z = DreamOverlayService.DEBUG;
                boolean zBooleanValue = bool.booleanValue();
                if (dreamOverlayService.mDreamSwitcherDialogShowing != zBooleanValue) {
                    dreamOverlayService.mDreamSwitcherDialogShowing = zBooleanValue;
                    dreamOverlayService.updateLifecycleStateLocked();
                    dreamOverlayService.updateGestureBlockingLocked();
                    break;
                }
                break;
            case 1:
                DreamOverlayService dreamOverlayService2 = this.f$0;
                Boolean bool2 = this.f$1;
                boolean z2 = DreamOverlayService.DEBUG;
                boolean zBooleanValue2 = bool2.booleanValue();
                if (dreamOverlayService2.mBiometricPromptShowing != zBooleanValue2) {
                    dreamOverlayService2.mBiometricPromptShowing = zBooleanValue2;
                    dreamOverlayService2.updateLifecycleStateLocked();
                    dreamOverlayService2.updateGestureBlockingLocked();
                    break;
                }
                break;
            default:
                DreamOverlayService dreamOverlayService3 = this.f$0;
                Boolean bool3 = this.f$1;
                boolean z3 = DreamOverlayService.DEBUG;
                boolean zBooleanValue3 = bool3.booleanValue();
                if (dreamOverlayService3.mBouncerShowing != zBooleanValue3) {
                    dreamOverlayService3.mBouncerShowing = zBooleanValue3;
                    dreamOverlayService3.updateLifecycleStateLocked();
                    dreamOverlayService3.updateGestureBlockingLocked();
                    break;
                }
                break;
        }
    }
}

package com.android.systemui.keyguard.data.repository;

import com.android.systemui.doze.DozeTransitionCallback;
import com.android.systemui.dreams.DreamOverlayCallbackController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((StatusBarStateController) this.f$0).removeCallback((KeyguardRepositoryImpl$statusBarState$1$callback$1) this.f$1);
                break;
            case 1:
                KeyguardRepositoryImpl keyguardRepositoryImpl = (KeyguardRepositoryImpl) this.f$0;
                keyguardRepositoryImpl.dozeTransitionListener.removeCallback((DozeTransitionCallback) this.f$1);
                break;
            case 2:
                KeyguardRepositoryImpl keyguardRepositoryImpl2 = (KeyguardRepositoryImpl) this.f$0;
                keyguardRepositoryImpl2.authController.removeCallback((KeyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1) this.f$1);
                break;
            case 3:
                KeyguardRepositoryImpl keyguardRepositoryImpl3 = (KeyguardRepositoryImpl) this.f$0;
                keyguardRepositoryImpl3.dreamOverlayCallbackController.removeCallback((DreamOverlayCallbackController.Callback) this.f$1);
                break;
            default:
                KeyguardRepositoryImpl keyguardRepositoryImpl4 = (KeyguardRepositoryImpl) this.f$0;
                keyguardRepositoryImpl4.keyguardUpdateMonitor.removeCallback((KeyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}

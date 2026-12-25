package com.android.systemui.keyguard;

import android.app.trust.TrustManager;
import android.os.SystemClock;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda17 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda17(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((TrustManager) obj).reportKeyguardShowingChanged();
                break;
            case 1:
                ((KeyguardViewMediator.AnonymousClass10.AnonymousClass1) obj).lambda$onAnimationFinished$0();
                break;
            case 2:
                ((KeyguardViewMediator.AnonymousClass9) obj).lambda$onAnimationCancelled$0();
                break;
            case 3:
                KeyguardViewMediator.AnonymousClass15 anonymousClass15 = (KeyguardViewMediator.AnonymousClass15) obj;
                CentralSurfacesImpl centralSurfacesImpl = ((StatusBarKeyguardViewManager) ((KeyguardViewController) anonymousClass15.this$0.mKeyguardViewControllerLazy.get())).mCentralSurfaces;
                ((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).notifyKeyguardGoingAway(true);
                centralSurfacesImpl.mCommandQueue.appTransitionPending(centralSurfacesImpl.mDisplayId, true);
                centralSurfacesImpl.updateScrimController();
                anonymousClass15.this$0.mUpdateMonitor.setKeyguardGoingAway(true);
                ((KeyguardViewController) anonymousClass15.this$0.mKeyguardViewControllerLazy.get()).setKeyguardGoingAwayState(true);
                break;
            default:
                ((KeyguardViewMediator.AnonymousClass4) obj).this$0.mPM.wakeUp(SystemClock.uptimeMillis(), 4, "com.android.systemui:COVER_DEVICE_STATE_CHANGED");
                break;
        }
    }
}

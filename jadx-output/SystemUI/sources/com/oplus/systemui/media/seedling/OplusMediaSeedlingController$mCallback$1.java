package com.oplus.systemui.media.seedling;

import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaSeedlingController$mCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ OplusMediaSeedlingController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing;
        boolean z2 = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOccluded;
        OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "Keyguard isShowing: " + z + "; isOccluded: " + z2);
        MediaSeedling mediaSeedling = (MediaSeedling) this.this$0.mediaSeedling.get();
        if (mediaSeedling.isShowKeyguard != z) {
            mediaSeedling.isShowKeyguard = z;
            MediaSeedling.postSeedlingsUpdate$default(mediaSeedling, "setKeyguardShowingChanged " + z, 7);
        }
        if (mediaSeedling.isOccluded != z2) {
            mediaSeedling.isOccluded = z2;
            MediaSeedling.postSeedlingsUpdate$default(mediaSeedling, "setKeyguardShowingChanged " + z2, 7);
        }
    }
}

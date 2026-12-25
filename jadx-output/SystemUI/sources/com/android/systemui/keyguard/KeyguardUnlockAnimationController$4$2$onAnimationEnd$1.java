package com.android.systemui.keyguard;

import android.util.Log;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.shared.compat.AnimatedSurface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardUnlockAnimationController$4$2$onAnimationEnd$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUnlockAnimationController this$0;

    public /* synthetic */ KeyguardUnlockAnimationController$4$2$onAnimationEnd$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
                break;
            case 1:
                this.this$0.getSurfaceBehindEntryAnimator().cancel();
                break;
            default:
                if (((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).isShowingAndNotOccluded() && !((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mKeyguardGoingAway) {
                    Log.e("KeyguardUnlock", "Finish keyguard exit animation delayed Runnable ran, but we are showing and not going away.");
                    break;
                } else {
                    AnimatedSurface[] animatedSurfaceArr = this.this$0.openingWallpapers;
                    if (animatedSurfaceArr != null) {
                        if (!(animatedSurfaceArr.length == 0)) {
                            this.this$0.fadeInWallpaper();
                            this.this$0.hideKeyguardViewAfterRemoteAnimation();
                            break;
                        }
                    }
                    ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
                    break;
                }
                break;
        }
    }
}

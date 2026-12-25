package com.android.systemui.animation;

import android.window.RemoteTransition;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityTransitionAnimator$Runner$startAnimation$1 implements Runnable {
    public /* synthetic */ Object $delegate;
    public /* synthetic */ Object $performAnimation;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ActivityTransitionAnimator$Runner$startAnimation$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Function1) this.$performAnimation).invoke((ActivityTransitionAnimator.LegacyAnimationDelegate) this.$delegate);
                break;
            case 1:
                ((Function1) this.$performAnimation).invoke((ActivityTransitionAnimator.TransitionAnimationDelegate) this.$delegate);
                break;
            default:
                ActivityTransitionAnimator.TransitionRegister transitionRegister = (ActivityTransitionAnimator.TransitionRegister) this.$performAnimation;
                if (transitionRegister != null) {
                    transitionRegister.unregister$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib((RemoteTransition) this.$delegate);
                    break;
                }
                break;
        }
    }
}

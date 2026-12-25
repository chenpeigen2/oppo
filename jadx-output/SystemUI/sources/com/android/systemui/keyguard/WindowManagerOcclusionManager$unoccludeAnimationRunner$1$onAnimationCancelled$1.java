package com.android.systemui.keyguard;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ValueAnimator unoccludeAnimator = ((WindowManagerOcclusionManager$unoccludeAnimationRunner$1) this.this$0).getUnoccludeAnimator();
                if (unoccludeAnimator != null) {
                    unoccludeAnimator.cancel();
                    break;
                }
                break;
            default:
                ValueAnimator valueAnimator = ((WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1) this.this$0).occludeByDreamAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    break;
                }
                break;
        }
    }
}

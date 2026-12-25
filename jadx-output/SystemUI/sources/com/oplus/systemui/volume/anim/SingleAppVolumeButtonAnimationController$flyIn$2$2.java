package com.oplus.systemui.volume.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleAppVolumeButtonAnimationController$flyIn$2$2 extends AnimatorListenerAdapter {
    public final /* synthetic */ Function0 $onComplete;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SingleAppVolumeButtonAnimationController this$0;

    public /* synthetic */ SingleAppVolumeButtonAnimationController$flyIn$2$2(SingleAppVolumeButtonAnimationController singleAppVolumeButtonAnimationController, Function0 function0, int i) {
        this.$r8$classId = i;
        this.this$0 = singleAppVolumeButtonAnimationController;
        this.$onComplete = function0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.$onComplete;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            case 1:
                Function0 function02 = this.$onComplete;
                if (function02 != null) {
                    function02.invoke();
                    break;
                }
                break;
            default:
                this.this$0.setFlyingOut(false);
                Function0 function03 = this.$onComplete;
                if (function03 != null) {
                    function03.invoke();
                    break;
                }
                break;
        }
    }
}

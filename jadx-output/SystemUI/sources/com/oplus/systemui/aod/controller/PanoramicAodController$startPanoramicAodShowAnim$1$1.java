package com.oplus.systemui.aod.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanoramicAodController$startPanoramicAodShowAnim$1$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PanoramicAodController this$0;

    public /* synthetic */ PanoramicAodController$startPanoramicAodShowAnim$1$1(PanoramicAodController panoramicAodController, int i) {
        this.$r8$classId = i;
        this.this$0 = panoramicAodController;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.runningAppearAnimation = null;
                break;
            default:
                this.this$0.updatePanoramicAodHideStatus();
                break;
        }
    }
}

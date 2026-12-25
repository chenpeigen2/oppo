package com.android.systemui.controls.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlViewHolder$animateStatusChange$2$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    public /* synthetic */ ControlViewHolder$animateStatusChange$2$1(Object obj, int i) {
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                ((ControlViewHolder) this.this$0).getStatus().setAlpha(1.0f);
                ((ControlViewHolder) this.this$0).statusAnimator = null;
                break;
            case 1:
                ((ControlViewHolder) this.this$0).stateAnimator = null;
                break;
            default:
                ((Function0) this.this$0).invoke();
                break;
        }
    }
}

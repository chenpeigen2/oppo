package com.oplus.systemui.volume;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.volume.OplusVolumeTipsControler;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeTipsControler$playHideAnim$1$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ OplusVolumeTipsControler this$0;

    public /* synthetic */ OplusVolumeTipsControler$playHideAnim$1$1(OplusVolumeTipsControler oplusVolumeTipsControler, int i) {
        this.$r8$classId = i;
        this.this$0 = oplusVolumeTipsControler;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Integer type;
        switch (this.$r8$classId) {
            case 0:
                super.onAnimationEnd(animator);
                this.this$0.showingTip.removeTip();
                if (this.this$0.shortTip != null || this.this$0.longTip != null) {
                    this.this$0.playShowAnim(200L, 0L);
                    break;
                } else {
                    this.this$0.volumePanelTipsView.setVisibility(4);
                    this.this$0.setTipState(OplusVolumeTipsControler.State.HIDEN);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (this.this$0.shortTip != null || ((type = this.this$0.showingTip.getType()) != null && type.intValue() == 1 && !Intrinsics.areEqual(this.this$0.showingTip.getText(), this.this$0.longTip))) {
                    this.this$0.playHideAnim(true);
                    break;
                } else {
                    this.this$0.setTipState(OplusVolumeTipsControler.State.SHOWED);
                    Integer type2 = this.this$0.showingTip.getType();
                    if (type2 != null && type2.intValue() == 0) {
                        this.this$0.getHandler().postDelayed(this.this$0.getHideRunnable(), 2000L);
                        break;
                    }
                }
                break;
        }
    }
}

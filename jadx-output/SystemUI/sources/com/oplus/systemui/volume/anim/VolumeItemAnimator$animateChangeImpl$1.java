package com.oplus.systemui.volume.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.volume.anim.VolumeItemAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeItemAnimator$animateChangeImpl$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ Object $changeInfo;
    public final /* synthetic */ ViewPropertyAnimator $oldViewAnim;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ View $view;
    public final /* synthetic */ VolumeItemAnimator this$0;

    public /* synthetic */ VolumeItemAnimator$animateChangeImpl$1(VolumeItemAnimator volumeItemAnimator, Object obj, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.$r8$classId = i;
        this.this$0 = volumeItemAnimator;
        this.$changeInfo = obj;
        this.$oldViewAnim = viewPropertyAnimator;
        this.$view = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.$oldViewAnim.setListener(null);
                this.$view.setAlpha(1.0f);
                this.$view.setTranslationX(0.0f);
                this.$view.setTranslationY(0.0f);
                this.this$0.dispatchAnimationFinished(((VolumeItemAnimator.ChangeInfo) this.$changeInfo).getOldHolder());
                this.this$0.getMChangeAnimations().remove(((VolumeItemAnimator.ChangeInfo) this.$changeInfo).getOldHolder());
                this.this$0.dispatchFinishedWhenDone();
                break;
            case 1:
                this.$oldViewAnim.setListener(null);
                this.$view.setAlpha(1.0f);
                this.$view.setTranslationX(0.0f);
                this.$view.setTranslationY(0.0f);
                this.this$0.dispatchAnimationFinished(((VolumeItemAnimator.ChangeInfo) this.$changeInfo).getNewHolder());
                this.this$0.getMChangeAnimations().remove(((VolumeItemAnimator.ChangeInfo) this.$changeInfo).getNewHolder());
                this.this$0.dispatchFinishedWhenDone();
                break;
            default:
                VolumeItemAnimator.access$setFrameRateElevateAndSetNavigationBar(this.this$0, (RecyclerView.ViewHolder) this.$changeInfo, false);
                this.$oldViewAnim.setListener(null);
                this.$view.setAlpha(1.0f);
                this.$view.setTranslationX(0.0f);
                this.$view.setTranslationY(0.0f);
                this.this$0.dispatchAnimationFinished((RecyclerView.ViewHolder) this.$changeInfo);
                this.this$0.getMRemoveAnimations().remove((RecyclerView.ViewHolder) this.$changeInfo);
                this.this$0.mPanelItemStateMap.remove((RecyclerView.ViewHolder) this.$changeInfo);
                this.this$0.dispatchFinishedWhenDone();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                ((VolumeItemAnimator.ChangeInfo) this.$changeInfo).getOldHolder();
                break;
            case 1:
                ((VolumeItemAnimator.ChangeInfo) this.$changeInfo).getNewHolder();
                break;
            default:
                VolumeItemAnimator.access$setFrameRateElevateAndSetNavigationBar(this.this$0, (RecyclerView.ViewHolder) this.$changeInfo, true);
                break;
        }
    }
}

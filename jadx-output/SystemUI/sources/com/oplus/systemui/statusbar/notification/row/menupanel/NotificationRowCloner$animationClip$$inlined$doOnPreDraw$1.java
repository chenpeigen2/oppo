package com.oplus.systemui.statusbar.notification.row.menupanel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationRowCloner$animationClip$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ ImageView $contentView$inlined;
    public /* synthetic */ Rect $endPosition$inlined;
    public /* synthetic */ float $maxCornerRadius$inlined;
    public /* synthetic */ float $originBottomRoundness$inlined;
    public /* synthetic */ int $originClipBottomAmount$inlined;
    public /* synthetic */ int $originClipTopAmount$inlined;
    public /* synthetic */ float $originTopRoundness$inlined;
    public /* synthetic */ ExpandableNotificationRow $originView$inlined;
    public /* synthetic */ RoundClipView $this_animationClip$inlined;
    public /* synthetic */ RoundClipView $this_doOnPreDraw;
    public /* synthetic */ NotificationRowCloner this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_animationClip$inlined.setClipTopAmount(this.$originClipTopAmount$inlined);
        this.$this_animationClip$inlined.setClipBottomAmount(this.$originClipBottomAmount$inlined);
        NotificationRowCloner notificationRowCloner = this.this$0;
        NotificationRowCloner.Companion companion = NotificationRowCloner.Companion;
        boolean zIsRtl = notificationRowCloner.isRtl();
        RoundClipView roundClipView = this.$this_animationClip$inlined;
        ExpandableNotificationRow expandableNotificationRow = this.$originView$inlined;
        if (zIsRtl) {
            roundClipView.setClipLeftAmount((int) expandableNotificationRow.getTranslation());
        } else {
            roundClipView.setClipRightAmount(expandableNotificationRow.getWidth() + ((int) this.$originView$inlined.getTranslation()));
        }
        this.$this_animationClip$inlined.setTopCornerRadius(this.$originTopRoundness$inlined * this.$maxCornerRadius$inlined);
        this.$this_animationClip$inlined.setBottomCornerRadius(this.$originBottomRoundness$inlined * this.$maxCornerRadius$inlined);
        this.$this_animationClip$inlined.invalidateOutline();
        float measuredWidth = this.this$0.isRtl() ? this.$this_animationClip$inlined.getMeasuredWidth() + (-this.this$0.windowWidth()) + this.$endPosition$inlined.left : this.$endPosition$inlined.left;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(NotificationRowCloner.INTERPOLATOR);
        RoundClipView roundClipView2 = this.$this_animationClip$inlined;
        Property property = View.TRANSLATION_Y;
        float[] fArr = {this.$endPosition$inlined.top};
        RoundClipView roundClipView3 = this.$this_animationClip$inlined;
        Property property2 = View.TRANSLATION_X;
        RoundClipView roundClipView4 = this.$this_animationClip$inlined;
        float f = this.$maxCornerRadius$inlined;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.$contentView$inlined, (Property<ImageView, Float>) property2, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        NotificationRowCloner notificationRowCloner2 = this.this$0;
        RoundClipView roundClipView5 = this.$this_animationClip$inlined;
        ExpandableNotificationRow expandableNotificationRow2 = this.$originView$inlined;
        NotificationRowCloner$animationClip$1$1$1$1 notificationRowCloner$animationClip$1$1$1$1 = new NotificationRowCloner$animationClip$1$1$1$1();
        notificationRowCloner$animationClip$1$1$1$1.this$0 = notificationRowCloner2;
        notificationRowCloner$animationClip$1$1$1$1.$this_animationClip = roundClipView5;
        notificationRowCloner$animationClip$1$1$1$1.$originView = expandableNotificationRow2;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat.addUpdateListener(notificationRowCloner$animationClip$1$1$1$1);
        animatorSet.playTogether(ObjectAnimator.ofFloat(roundClipView2, (Property<RoundClipView, Float>) property, fArr), ObjectAnimator.ofFloat(roundClipView3, (Property<RoundClipView, Float>) property2, measuredWidth), ObjectAnimator.ofFloat(this.$this_animationClip$inlined, (Property<RoundClipView, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.$this_animationClip$inlined, (Property<RoundClipView, Float>) View.SCALE_Y, 1.0f), NotificationRowCloner.clipRound(roundClipView4, 0, 0, f, f), objectAnimatorOfFloat);
        animatorSet.start();
    }
}

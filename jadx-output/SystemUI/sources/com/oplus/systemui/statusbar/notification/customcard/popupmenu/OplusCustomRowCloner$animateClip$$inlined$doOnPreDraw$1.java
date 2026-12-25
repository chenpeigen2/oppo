package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomRowCloner;
import com.oplus.view.OplusSmoothRoundedManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRowCloner$animateClip$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ OplusCustomViewRoundClipView $clonedView$inlined;
    public /* synthetic */ CloneContentView $contentView$inlined;
    public /* synthetic */ Rect $endPosition$inlined;
    public /* synthetic */ View $originView$inlined;
    public /* synthetic */ OplusCustomViewRoundClipView $this_doOnPreDraw;
    public /* synthetic */ OplusCustomRowCloner this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusCustomRowCloner oplusCustomRowCloner = this.this$0;
        OplusCustomRowCloner.Companion companion = OplusCustomRowCloner.Companion;
        int i = oplusCustomRowCloner.isRtl() ? (-this.this$0.windowWidth()) + this.$endPosition$inlined.right : this.$endPosition$inlined.left;
        View view = this.$originView$inlined;
        boolean z = view instanceof OplusCustomRow;
        OplusCustomViewRoundClipView oplusCustomViewRoundClipView = this.$clonedView$inlined;
        if (!z) {
            oplusCustomViewRoundClipView.animate().setDuration(400L).setInterpolator(OplusCustomRowCloner.INTERPOLATOR).translationX(i).translationY(this.$endPosition$inlined.top).scaleX(1.0f).scaleY(1.0f).start();
            return;
        }
        oplusCustomViewRoundClipView.setClipTopAmount(((OplusCustomRow) view).getClipTopAmount());
        this.$clonedView$inlined.setClipBottomAmount(((OplusCustomRow) this.$originView$inlined).getClipBottomAmount());
        boolean zIsRtl = this.this$0.isRtl();
        OplusCustomViewRoundClipView oplusCustomViewRoundClipView2 = this.$clonedView$inlined;
        if (zIsRtl) {
            oplusCustomViewRoundClipView2.setClipLeftAmount((int) ((OplusCustomRow) this.$originView$inlined).getTranslation());
            OplusCustomViewRoundClipView oplusCustomViewRoundClipView3 = this.$clonedView$inlined;
            oplusCustomViewRoundClipView3.setClipRightAmount(oplusCustomViewRoundClipView3.getWidth());
        } else {
            oplusCustomViewRoundClipView2.setClipLeftAmount(0);
            this.$clonedView$inlined.setClipRightAmount(((OplusCustomRow) this.$originView$inlined).getWidth() + ((int) ((OplusCustomRow) this.$originView$inlined).getTranslation()));
        }
        this.$clonedView$inlined.setTopCornerRadius(((OplusCustomRow) this.$originView$inlined).getTopCornerRadius());
        this.$clonedView$inlined.setBottomCornerRadius(((OplusCustomRow) this.$originView$inlined).getBottomCornerRadius());
        if (OplusSmoothRoundedManager.isSmoothRadiusOn()) {
            this.$clonedView$inlined.setOutlineProvider(this.this$0.getSmoothCornerV2OutlineProvider());
        }
        this.$clonedView$inlined.invalidateOutline();
        float fMax = Float.max(((OplusCustomRow) this.$originView$inlined).getTopCornerRadius(), ((OplusCustomRow) this.$originView$inlined).getBottomCornerRadius());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(OplusCustomRowCloner.INTERPOLATOR);
        OplusCustomViewRoundClipView oplusCustomViewRoundClipView4 = this.$clonedView$inlined;
        Property property = View.TRANSLATION_X;
        float[] fArr = {i};
        OplusCustomViewRoundClipView oplusCustomViewRoundClipView5 = this.$clonedView$inlined;
        Property property2 = View.TRANSLATION_Y;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.$contentView$inlined, (Property<CloneContentView, Float>) property, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        OplusCustomRowCloner oplusCustomRowCloner2 = this.this$0;
        OplusCustomViewRoundClipView oplusCustomViewRoundClipView6 = this.$clonedView$inlined;
        View view2 = this.$originView$inlined;
        OplusCustomRowCloner$animateClip$1$1$1$1 oplusCustomRowCloner$animateClip$1$1$1$1 = new OplusCustomRowCloner$animateClip$1$1$1$1();
        oplusCustomRowCloner$animateClip$1$1$1$1.this$0 = oplusCustomRowCloner2;
        oplusCustomRowCloner$animateClip$1$1$1$1.$clonedView = oplusCustomViewRoundClipView6;
        oplusCustomRowCloner$animateClip$1$1$1$1.$originView = view2;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat.addUpdateListener(oplusCustomRowCloner$animateClip$1$1$1$1);
        animatorSet.playTogether(ObjectAnimator.ofFloat(oplusCustomViewRoundClipView4, (Property<OplusCustomViewRoundClipView, Float>) property, fArr), ObjectAnimator.ofFloat(oplusCustomViewRoundClipView5, (Property<OplusCustomViewRoundClipView, Float>) property2, this.$endPosition$inlined.top), objectAnimatorOfFloat, OplusCustomRowCloner.clipRound(this.$clonedView$inlined, 0, 0, fMax, fMax));
        animatorSet.start();
    }
}

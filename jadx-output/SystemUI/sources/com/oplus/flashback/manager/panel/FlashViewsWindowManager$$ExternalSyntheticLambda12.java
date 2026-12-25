package com.oplus.flashback.manager.panel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.Choreographer;
import android.view.View;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.manager.panel.FlashBackViewAdapter;
import com.oplus.flashback.manager.panel.ViewHolderAnimator.AnonymousClass24;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda12 implements Choreographer.FrameCallback {
    public /* synthetic */ FlashViewsWindowManager f$0;
    public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda11 f$1;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        FlashViewsWindowManager$$ExternalSyntheticLambda11 flashViewsWindowManager$$ExternalSyntheticLambda11 = this.f$1;
        if (flashViewsWindowManager.isResourceReleased()) {
            flashViewsWindowManager$$ExternalSyntheticLambda11.onAnimationEnd();
            return;
        }
        ViewHolderAnimator viewHolderAnimator = flashViewsWindowManager.mViewHolderAnimator;
        FlashViewsWindowManager flashViewsWindowManager2 = viewHolderAnimator.mManager;
        int size = flashViewsWindowManager2.getRecyclerViewList().size();
        FlashBackViewAdapter flashBackViewAdapter = viewHolderAnimator.mAdapter;
        int size2 = flashBackViewAdapter.holderList.size();
        if (size <= 1 || size2 <= 1) {
            flashViewsWindowManager$$ExternalSyntheticLambda11.onAnimationEnd();
            return;
        }
        if (flashViewsWindowManager2.getFlashMoveTopPopup() != null) {
            flashViewsWindowManager2.getFlashMoveTopPopup().setVisibility(8);
        }
        View panelArrowLayout = flashViewsWindowManager2.getPanelArrowLayout();
        if (panelArrowLayout != null) {
            panelArrowLayout.setVisibility(4);
        }
        if (DisplayConfigurationManager.isPortrait()) {
            viewHolderAnimator.startViewRemovedAnimationForPortrait(flashViewsWindowManager$$ExternalSyntheticLambda11);
            return;
        }
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(viewHolderAnimator.mContext);
        if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
            viewHolderAnimator.startViewRemovedAnimationForPortrait(flashViewsWindowManager$$ExternalSyntheticLambda11);
            return;
        }
        boolean zIsLeftArrow = viewHolderAnimator.isLeftArrow();
        if (zIsLeftArrow) {
            View panelView = flashViewsWindowManager2.getPanelView();
            if (panelView == null) {
                return;
            }
            if (FlashViewUtil.getDisplayBounds(flashViewsWindowManager2.getWindowManager()) != null) {
                flashViewsWindowManager2.updatePanelViewPosition((r10.right - DisplayConfigurationManager.getAlignValue()) - flashViewsWindowManager2.calculatePanelSize(2).x, panelView.getTranslationY());
            }
        }
        View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
        View view2 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(1)).itemView;
        int iDipToPixel = FlashViewUtil.dipToPixel(view.getWidth() == view2.getWidth() ? 28 : 50);
        float flashViewsMargin = DisplayConfigurationManager.getFlashViewsMargin() + view.getWidth();
        if (!zIsLeftArrow) {
            iDipToPixel = -iDipToPixel;
            flashViewsMargin = -flashViewsMargin;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
        objectAnimatorOfFloat.setStartDelay(100L);
        objectAnimatorOfFloat.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
        objectAnimatorOfFloat3.setDuration(400L);
        float f = iDipToPixel;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0.0f, f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat4);
        objectAnimatorOfFloat4.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, f, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.52f, 0.46f, 1.0f, objectAnimatorOfFloat5);
        objectAnimatorOfFloat5.setStartDelay(200L);
        objectAnimatorOfFloat5.setDuration(350L);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat6);
        objectAnimatorOfFloat6.setDuration(350L);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat7);
        objectAnimatorOfFloat7.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat8);
        objectAnimatorOfFloat8.setDuration(550L);
        float f2 = f + flashViewsMargin;
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, flashViewsMargin, f2);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat9);
        objectAnimatorOfFloat9.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, f2, flashViewsMargin);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat10);
        objectAnimatorOfFloat10.setStartDelay(200L);
        objectAnimatorOfFloat10.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10);
        animatorSet.removeAllListeners();
        animatorSet.addListener(viewHolderAnimator.new AnonymousClass24(animatorSet, flashViewsWindowManager$$ExternalSyntheticLambda11, zIsLeftArrow, view2, view));
        animatorSet.start();
    }
}

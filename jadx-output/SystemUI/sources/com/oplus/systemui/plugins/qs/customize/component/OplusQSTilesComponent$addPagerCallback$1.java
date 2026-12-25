package com.oplus.systemui.plugins.qs.customize.component;

import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.util.JankUtils;
import com.oplus.systemui.plugins.qs.animator.IQSExpandOrCollapseAnimation;
import com.oplus.systemui.plugins.qs.animator.QSPanelAnimatorManager;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplus.systemui.qs.base.widget.recyclerview.callback.PagerCallback;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.PerformanceUtils;
import com.oplusos.systemui.common.view.ViewExtKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSTilesComponent$addPagerCallback$1 extends PagerCallback {
    public /* synthetic */ OplusQSTilesComponent this$0;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        OplusQSTilesComponent oplusQSTilesComponent = this.this$0;
        oplusQSTilesComponent.indicatorView.getClass();
        if (i == 0) {
            JankUtils.gfxSceneEnd(oplusQSTilesComponent.getContext(), 21);
            oplusQSTilesComponent.stub.requestQsScrollBoost(false);
            oplusQSTilesComponent.qsRootView.requestDisallowInterceptTouchEvent(false);
        } else {
            if (i != 1) {
                return;
            }
            JankUtils.gfxSceneBegin(oplusQSTilesComponent.getContext(), 21, JankUtils.SEPERATE_QS_SCROLL, 0L, 4L, false);
            JankUtils.callGcSupression(800);
            oplusQSTilesComponent.getOplusItemShowHideAnimator().enable(false);
            PerformanceUtils.notifySFAnimating(400);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "PerformanceUtils-->SeparateQSPageViewController notifySFAnimating done");
            }
            oplusQSTilesComponent.stub.requestQsScrollBoost(true);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        OplusQSTilesComponent oplusQSTilesComponent = this.this$0;
        oplusQSTilesComponent.curPositionOffset = f;
        oplusQSTilesComponent.indicatorView.setCurrentPosition(f, i);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        IQSExpandOrCollapseAnimation.QSNodePageSelectedListener qSNodePageSelectedListener;
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTilesComponent", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "top indicator onPageSelect:"), null, 8);
        OplusQSTilesComponent oplusQSTilesComponent = this.this$0;
        oplusQSTilesComponent.indicatorView.setCurrentPosition(i);
        if (OplusQSTilesComponent.access$isEditMode(oplusQSTilesComponent) || (qSNodePageSelectedListener = oplusQSTilesComponent.nodePageSelectedListener) == null) {
            return;
        }
        QSPanelAnimatorManager qSPanelAnimatorManager = ((QSPanelAnimatorManager.AnonymousClass1) qSNodePageSelectedListener).this$0;
        LogUtil.i$default(LogUtil.TAG_QS, "QSPanelAnimatorManager", KeyguardLogger$$ExternalSyntheticOutline0.m("[onPageSelected] fRunning=", qSPanelAnimatorManager.qsPanelExpandFraction.isFractionAnimationRunning()), null, 8);
        QSPanelAnimatorManager.access$updateTileStatus(qSPanelAnimatorManager);
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.callback.PagerCallback
    public final void onPageSizeChanged(int i) throws Resources.NotFoundException {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTilesComponent", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "top indicator onPageSizeChanged:"), null, 8);
        OplusQSTilesComponent oplusQSTilesComponent = this.this$0;
        Object parent = oplusQSTilesComponent.indicatorView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.setVisibility(i > 1 ? 0 : 8);
        }
        oplusQSTilesComponent.indicatorView.setDotsCount(i);
        SeparateQSStatisicUtil.getSeparateTileInfoData().setQsTilesDotsCount(i);
        oplusQSTilesComponent.indicatorView.requestLayout();
        if (oplusQSTilesComponent.qsRootView.isLayoutSuppressed()) {
            LogUtil.i$default(LogUtil.TAG_QS, "OplusQSTilesComponent", "qsRootView isLayoutSuppressed", null, 8);
            ViewExtKt.layoutViewToCenter(oplusQSTilesComponent.indicatorView);
        }
    }
}

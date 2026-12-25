package com.oplus.systemui.qs;

import android.os.Trace;
import android.view.View;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.TouchAnimator;
import com.android.systemui.qs.animator.IQSAnimator;
import com.android.systemui.qs.deprecated.PagedTileLayout;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.QuickQSPanel;
import com.android.systemui.qs.deprecated.QuickQSPanelController;
import com.android.systemui.qs.deprecated.SideLabelTileLayout;
import com.oplus.systemui.qs.base.tile.OplusQSTileBaseView;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSAnimator implements IQSAnimator, QSHost.Callback, PagedTileLayout.PageListener, TouchAnimator.Listener, View.OnLayoutChangeListener, View.OnAttachStateChangeListener {
    public TouchAnimator mAllPageFourthRowAlphaAnimator;
    public TouchAnimator mAllPageFourthRowTYAnimator;
    public TouchAnimator mAllPageSecondRowAlphaAnimator;
    public TouchAnimator mAllPageSecondRowTYAnimator;
    public TouchAnimator mAllPageThirdRowAlphaAnimator;
    public TouchAnimator mAllPageThirdRowTYAnimator;
    public final Executor mExecutor;
    public TouchAnimator mFirstPageFirstRowAlphaAnimator;
    public TouchAnimator mFirstPageFirstRowTXAnimator;
    public TouchAnimator mFirstPageFirstRowTYAnimator;
    public TouchAnimator mFirstPageQSTileLayoutAnimator;
    public final QSHost mHost;
    public TouchAnimator mLandPageFirstRowTYAnimator;
    public TouchAnimator mLandPageSecondRowAnimator;
    public float mLastPosition;
    public final AnonymousClass1 mNonFirstPageListener;
    public int mNumQuickTiles;
    public boolean mOnKeyguard;
    public TouchAnimator mOtherPageFirstRowAnimator;
    public TouchAnimator mOtherPageQQSPanelAlphaAnimator;
    public TouchAnimator mOtherPageQQSPanelTXAnimator;
    public final PagedTileLayout mPagedLayout;
    public TouchAnimator mQQSFifthTileAlphaAnimator;
    public TouchAnimator mQQSSixthTileAlphaAnimator;
    public TouchAnimator mQQSTileScaleAnimator;
    public final QSPanel mQsPanel;
    public final QSPanelController mQsPanelController;
    public final View mQsRootView;
    public final QuickQSPanelController mQuickQSPanelController;
    public final QuickQSPanel mQuickQsPanel;
    public final OplusQSAnimator$$ExternalSyntheticLambda0 mUpdateAnimators;
    public float mScaleXY = 0.884f;
    public final ArrayList mAllViews = new ArrayList();
    public final ArrayList mQuickQsViews = new ArrayList();
    public boolean mOnFirstPage = true;
    public int mFirstRowYDiff = 0;
    public boolean mNeedsAnimatorUpdate = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 extends TouchAnimator.ListenerAdapter {
        public /* synthetic */ OplusQSAnimator this$0;

        @Override // com.android.systemui.qs.TouchAnimator.ListenerAdapter, com.android.systemui.qs.TouchAnimator.Listener
        public final void onAnimationAtEnd() {
            this.this$0.mQuickQsPanel.setVisibility(4);
        }

        @Override // com.android.systemui.qs.TouchAnimator.Listener
        public final void onAnimationAtStart() {
            this.this$0.mQuickQsPanel.setVisibility(0);
        }

        @Override // com.android.systemui.qs.TouchAnimator.ListenerAdapter, com.android.systemui.qs.TouchAnimator.Listener
        public final void onAnimationStarted() {
            this.this$0.mQuickQsPanel.setVisibility(0);
        }
    }

    public OplusQSAnimator(View view, QuickQSPanel quickQSPanel, QSPanelController qSPanelController, QuickQSPanelController quickQSPanelController, QSHost qSHost, Executor executor, QSPanel qSPanel) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNonFirstPageListener = anonymousClass1;
        OplusQSAnimator$$ExternalSyntheticLambda0 oplusQSAnimator$$ExternalSyntheticLambda0 = new OplusQSAnimator$$ExternalSyntheticLambda0();
        oplusQSAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateAnimators = oplusQSAnimator$$ExternalSyntheticLambda0;
        this.mQsRootView = view;
        this.mQuickQsPanel = quickQSPanel;
        this.mQsPanel = qSPanel;
        this.mQsPanelController = qSPanelController;
        this.mQuickQSPanelController = quickQSPanelController;
        this.mHost = qSHost;
        this.mExecutor = executor;
        qSHost.addCallback(this);
        View view2 = qSPanelController.mView;
        if (view2 != null) {
            view2.addOnAttachStateChangeListener(this);
        }
        view.addOnLayoutChangeListener(this);
        if (qSPanelController.isAttachedToWindow()) {
            onViewAttachedToWindow(null);
        }
        QSPanel.QSTileLayout tileLayout = qSPanelController.getTileLayout();
        if (tileLayout instanceof PagedTileLayout) {
            this.mPagedLayout = (PagedTileLayout) tileLayout;
        } else {
            LogUtil.w(LogUtil.TAG_QS, "OplusQSAnimator", "QS Not using page layout");
        }
        qSPanelController.setPageListener(this);
    }

    public static void getRelativePositionInt(int[] iArr, View view, View view2) {
        if (view == view2 || view == null) {
            return;
        }
        if (!view.getClass().equals(SideLabelTileLayout.class)) {
            iArr[0] = view.getLeft() + iArr[0];
            iArr[1] = view.getTop() + iArr[1];
        }
        if (view.getClass().equals(PagedTileLayout.class)) {
            iArr[1] = view.getPaddingTop() + iArr[1];
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            getRelativePositionInt(iArr, (View) parent, view2);
        }
    }

    public final void clearAnimationState() {
        int size = this.mAllViews.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.mAllViews.get(i);
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        setQuickQsViewsVisible(0);
    }

    @Override // com.android.systemui.qs.animator.IQSAnimator
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("OplusQSAnimator: ", "    mOnFirstPage:", printWriter), this.mOnFirstPage, printWriter, "    mOnKeyguard:"), this.mOnKeyguard, printWriter, "    mNumQuickTiles:"), this.mNumQuickTiles, printWriter);
    }

    @Override // com.android.systemui.qs.TouchAnimator.Listener
    public final void onAnimationAtEnd() {
        this.mQuickQsPanel.setVisibility(4);
        setQuickQsViewsVisible(0);
    }

    @Override // com.android.systemui.qs.TouchAnimator.Listener
    public final void onAnimationAtStart() {
        this.mQuickQsPanel.setVisibility(0);
    }

    @Override // com.android.systemui.qs.TouchAnimator.Listener
    public final void onAnimationStarted() {
        updateQQSVisibility();
        if (this.mOnFirstPage) {
            setQuickQsViewsVisible(4);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.mExecutor.execute(this.mUpdateAnimators);
    }

    public final void onPageChanged(boolean z) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onPageChanged: isFirst=", ", mOnFirstPage=", z);
        sbM.append(this.mOnFirstPage);
        sbM.append(", mLastPosition=");
        sbM.append(this.mLastPosition);
        LogUtil.i(LogUtil.TAG_QS, "OplusQSAnimator", sbM.toString());
        if (this.mLastPosition == 0.0f && !this.mOnKeyguard) {
            z = true;
        }
        if (this.mOnFirstPage == z) {
            return;
        }
        if (z) {
            this.mQuickQsPanel.setTranslationY(0.0f);
        } else {
            clearAnimationState();
        }
        this.mOnFirstPage = z;
    }

    @Override // com.android.systemui.qs.QSHost.Callback
    public final void onTilesChanged() {
        this.mExecutor.execute(this.mUpdateAnimators);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        updateAnimators();
        setPosition(this.mLastPosition);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.mHost.removeCallback(this);
        QSPanel qSPanel = this.mQsPanel;
        if (qSPanel != null) {
            qSPanel.setPageListener(null);
            this.mQsPanel.removeOnAttachStateChangeListener(this);
        }
        View view2 = this.mQsRootView;
        if (view2 != null) {
            view2.removeOnLayoutChangeListener(this);
        }
    }

    @Override // com.android.systemui.qs.animator.IQSAnimator
    public void setOnKeyguard(boolean z) {
        this.mOnKeyguard = z;
        updateQQSVisibility();
        if (this.mOnKeyguard) {
            clearAnimationState();
        }
    }

    @Override // com.android.systemui.qs.animator.IQSAnimator
    public void setPosition(float f) {
        if (this.mNeedsAnimatorUpdate) {
            updateAnimators();
        }
        if (this.mFirstPageFirstRowAlphaAnimator == null || this.mOnKeyguard || QSFragmentHelper.getInstance().forbidQsExpansion()) {
            return;
        }
        Trace.traceBegin(4096L, "OplusQSAnimator#setPosition#" + this.mLastPosition + "-" + f);
        this.mLastPosition = f;
        if (f == 0.0f && !this.mOnFirstPage) {
            LogUtil.i(LogUtil.TAG_QS, "OplusQSAnimator", "setPosition: force update to first page");
            onPageChanged(true);
        }
        boolean z = this.mOnFirstPage;
        TouchAnimator touchAnimator = this.mOtherPageFirstRowAnimator;
        if (z) {
            touchAnimator.setPosition(f);
            this.mAllPageSecondRowAlphaAnimator.setPosition(f);
            this.mAllPageThirdRowAlphaAnimator.setPosition(f);
            this.mAllPageFourthRowAlphaAnimator.setPosition(f);
            this.mQQSFifthTileAlphaAnimator.setPosition(f);
            this.mQQSSixthTileAlphaAnimator.setPosition(f);
            if (!QSFragmentHelper.getInstance().isCoveringOrCoveredQs()) {
                this.mQuickQsPanel.setAlpha(1.0f);
            }
            this.mFirstPageFirstRowAlphaAnimator.setPosition(f);
            this.mFirstPageQSTileLayoutAnimator.setPosition(f);
            this.mFirstPageFirstRowTXAnimator.setPosition(f);
            this.mFirstPageFirstRowTYAnimator.setPosition(f);
            this.mLandPageFirstRowTYAnimator.setPosition(f);
            this.mAllPageSecondRowTYAnimator.setPosition(f);
            this.mAllPageThirdRowTYAnimator.setPosition(f);
            this.mAllPageFourthRowTYAnimator.setPosition(f);
            this.mLandPageSecondRowAnimator.setPosition(f);
            this.mQQSTileScaleAnimator.setPosition(f);
        } else {
            touchAnimator.setPosition(f);
            this.mAllPageSecondRowAlphaAnimator.setPosition(f);
            this.mAllPageThirdRowAlphaAnimator.setPosition(f);
            this.mAllPageFourthRowAlphaAnimator.setPosition(f);
            this.mLandPageFirstRowTYAnimator.setPosition(f);
            this.mAllPageSecondRowTYAnimator.setPosition(f);
            this.mAllPageThirdRowTYAnimator.setPosition(f);
            this.mAllPageFourthRowTYAnimator.setPosition(f);
            this.mLandPageSecondRowAnimator.setPosition(f);
            if (!QSFragmentHelper.getInstance().isCoveringOrCoveredQs()) {
                this.mOtherPageQQSPanelAlphaAnimator.setPosition(f);
            }
            this.mOtherPageQQSPanelTXAnimator.setPosition(f);
        }
        Trace.traceEnd(4096L);
    }

    public void setQuickQsViewsVisible(int i) {
        float f = i == 0 ? 1.0f : 0.0f;
        int size = this.mQuickQsViews.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = this.mQuickQsViews.get(i2);
            if (obj instanceof OplusQSTileBaseView) {
                OplusQSTileBaseView oplusQSTileBaseView = (OplusQSTileBaseView) obj;
                oplusQSTileBaseView.getBackgroundView().setTransitionAlpha(f);
                oplusQSTileBaseView.getIcon().setTransitionAlpha(f);
            }
        }
    }

    @Override // com.android.systemui.qs.animator.IQSAnimator
    public void setShowCollapsedOnKeyguard(boolean z) {
        updateQQSVisibility();
        setPosition(this.mLastPosition);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x032f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateAnimators() {
        /*
            Method dump skipped, instructions count: 1818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSAnimator.updateAnimators():void");
    }

    public final void updateQQSVisibility() {
        this.mQuickQsPanel.setVisibility((this.mOnKeyguard || this.mLastPosition == 1.0f) ? 4 : 0);
    }
}

package com.oplus.systemui.plugins.qs;

import android.content.res.Resources;
import android.os.Trace;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.android.systemui.util.JankUtils;
import com.oplus.systemui.plugins.qs.OplusQSRootViewComponent;
import com.oplus.systemui.plugins.qs.animator.QSPanelAnimatorManager;
import com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.NotificationShadeRegionHelper;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSRootViewComponent$qsPanelExpandFractionListener$1 implements QSPanelExpandFraction.ExpandedFractionChangeListener {
    public boolean hasExclusionDone;
    public /* synthetic */ OplusQSRootViewComponent this$0;

    public final boolean getHasExclusionDone() {
        return this.hasExclusionDone;
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onBlurFractionChange(float f) {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        oplusQSRootViewComponent.stub.updateSeparateBlurExpansion(f, oplusQSRootViewComponent.isExpanded, oplusQSRootViewComponent.isTracking, oplusQSRootViewComponent.expandedHeight);
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onBlurFractionEnd(boolean z) throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        float rawFraction = oplusQSRootViewComponent.getQsPanelAnimatorManager().getRawFraction();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            boolean zAccess$isNtfVisibleOnUnlock = OplusQSRootViewComponent.access$isNtfVisibleOnUnlock(oplusQSRootViewComponent);
            boolean ntIsFullCollapsed = oplusQSRootViewComponent.stub.getNtIsFullCollapsed();
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onBlurFractionEnd isExpanded=", " ", " rawFraction=", z, zAccess$isNtfVisibleOnUnlock);
            sbM.append(rawFraction);
            sbM.append(" NtIsFullCollapsed=");
            sbM.append(ntIsFullCollapsed);
            Log.d("SystemUi--QuickSettings", "OplusQSRootViewComponent-->".concat(sbM.toString()));
        }
        if (z && rawFraction == 1.0f) {
            oplusQSRootViewComponent.updateMoveExpandHeight(oplusQSRootViewComponent.getMaxPanelHeight(), 1.0f);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) throws Resources.NotFoundException {
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        oplusQSRootViewComponent.curRawFraction = f;
        if (!OplusQSRootViewComponent.access$isNtfVisibleOnUnlock(oplusQSRootViewComponent) || f != 1.0f || !oplusQSRootViewComponent.isBlurFractionAnimationRunning()) {
            oplusQSRootViewComponent.updateMoveExpandHeight(oplusQSRootViewComponent.getMaxPanelHeight() * f, f);
        }
        if (oplusQSRootViewComponent.stub.getUseMotionBlur() && f < 0.2f && f > 0.0f && !this.hasExclusionDone && oplusQSRootViewComponent.stub.getNtIsFullCollapsed()) {
            this.hasExclusionDone = NotificationShadeRegionHelper.setTouchExclusionRegion(oplusQSRootViewComponent.isClosing && (!oplusQSRootViewComponent.stub.isKeyguardShowing() || oplusQSRootViewComponent.stub.isKeyguardOccluded()), ((OplusQSRootView) oplusQSRootViewComponent.mView).getRootView(), "onFractionChanged");
        }
        if (oplusQSRootViewComponent.curRawFraction <= 0.86f || oplusQSRootViewComponent.getQsPanelAnimatorManager().getGetCurCalculateFinalPosition() <= 0.86f) {
            return;
        }
        oplusQSRootViewComponent.yVelocity = 0.0f;
    }

    @Override // com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.ExpandedFractionChangeListener
    public final void onFractionEnd(boolean z) {
        boolean zIsAnimating;
        OplusQSRootViewComponent oplusQSRootViewComponent = this.this$0;
        if (z) {
            if (oplusQSRootViewComponent.panelClosedOnDown && oplusQSRootViewComponent.getStatusBarContainer().getTranslationY() <= 0.0f) {
                if (oplusQSRootViewComponent.isLowGaussianLevel) {
                    QSPanelAnimatorManager qsPanelAnimatorManager = oplusQSRootViewComponent.getQsPanelAnimatorManager();
                    COUIRecyclerView cOUIRecyclerView = oplusQSRootViewComponent.otherTilesContainerView;
                    zIsAnimating = qsPanelAnimatorManager.isAnimating(cOUIRecyclerView != null ? cOUIRecyclerView : null);
                } else {
                    zIsAnimating = oplusQSRootViewComponent.getQsPanelAnimatorManager().isAnimating(oplusQSRootViewComponent.qsBottomComponent.getAnimatorView(0));
                }
                if (!zIsAnimating) {
                    oplusQSRootViewComponent.tryStopGfx();
                } else if (oplusQSRootViewComponent.isQsPullTraceStart) {
                    JankUtils.gfxSceneEnd(oplusQSRootViewComponent.getContext(), 7);
                    Trace.asyncTraceEnd(8L, JankUtils.QS_PULL_DESC, 7);
                    oplusQSRootViewComponent.isQsPullTraceStart = false;
                }
            }
            NotificationShadeRegionHelper.setTouchExclusionRegion(false, ((OplusQSRootView) oplusQSRootViewComponent.mView).getRootView(), "qs onFractionEnd");
        } else {
            if (!oplusQSRootViewComponent.hasSceneQSCloseEnd) {
                LogUtil.i$default(LogUtil.TAG_QS, "OplusQSRootViewComponent", "gfxSceneEnd(), onFractionEnd SCENE_QS_CLOSE", null, 8);
                JankUtils.gfxSceneEnd(oplusQSRootViewComponent.getContext(), 9);
                oplusQSRootViewComponent.hasSceneQSCloseEnd = true;
            }
            if (oplusQSRootViewComponent.collapsedEndBlock != null) {
                LogUtil.i$default(LogUtil.TAG_QS, "OplusQSRootViewComponent", "rawFraction 0f block invoke", null, 8);
                Function0 function0 = oplusQSRootViewComponent.collapsedEndBlock;
                if (function0 != null) {
                    function0.invoke();
                }
                oplusQSRootViewComponent.collapsedEndBlock = null;
            }
        }
        OplusQSRootViewComponent.Companion companion = OplusQSRootViewComponent.Companion;
        if (oplusQSRootViewComponent.mView.getVisibility() == 4) {
            oplusQSRootViewComponent.doTileZoneScale(true, false);
            oplusQSRootViewComponent.getQsPanelAnimatorManager().resetSpring();
            QSPanelAnimatorManager qsPanelAnimatorManager2 = oplusQSRootViewComponent.getQsPanelAnimatorManager();
            qsPanelAnimatorManager2.setFirstElementVisible(true, false);
            qsPanelAnimatorManager2.setSecondElementVisible(true, false);
        }
        this.hasExclusionDone = false;
    }
}

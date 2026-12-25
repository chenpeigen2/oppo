package com.oplus.systemui.separate;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.widget.OplusQSDateView;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSimpleQSFakeController$fractionChangeListener$1 implements PanelAnimationEx.ExpandedFractionChangeListener {
    public /* synthetic */ OplusSimpleQSFakeController this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) {
        float f2;
        float f3;
        OplusQSDateView dateView;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / 0.86f, 0.0f, 1.0f);
        OplusSimpleQSFakeController oplusSimpleQSFakeController = this.this$0;
        if (oplusSimpleQSFakeController.isUpdateFakeViewLocation) {
            oplusSimpleQSFakeController.resetExtraTakeOverCondition();
            if (((OplusSeparateNotificationAndQSEx) oplusSimpleQSFakeController.separateNotificationAndQSEx.get()).isFullyCollapsed()) {
                View notificationPanelView = ((OplusSeparateNotificationAndQSEx) oplusSimpleQSFakeController.separateNotificationAndQSEx.get()).getNotificationPanelView();
                if (Intrinsics.areEqual(notificationPanelView != null ? Float.valueOf(notificationPanelView.getTranslationX()) : null, 0.0f) && !oplusSimpleQSFakeController.isFakeClockGone) {
                    if (oplusSimpleQSFakeController.isNotSupportSeamlessTransfer()) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "OplusSimpleQSFakeController-->now is NotSupportSeamlessTransfer");
                        }
                        OplusSimpleQSFakeController.access$resetQsViewsExpandLocation(oplusSimpleQSFakeController);
                        OplusSimpleQSFakeController.access$resetfakeViewsStartLocation(oplusSimpleQSFakeController);
                    }
                    oplusSimpleQSFakeController.setFakeViewLocationUpdateFlag(false);
                    OplusSimpleQSFakeController.access$updateFakeToStatusBarTranslation(oplusSimpleQSFakeController);
                    ViewGroup viewGroup = oplusSimpleQSFakeController.oplusQSFakeContainer;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(0);
                    }
                    ViewGroup viewGroup2 = oplusSimpleQSFakeController.oplusQSFakeFixedContainer;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                }
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("return ExpandedFractionChangeListener, isFakeClockGone: ", "OplusSimpleQSFakeController-->", "SystemUi--Notification", oplusSimpleQSFakeController.isFakeClockGone);
            }
            ViewGroup viewGroup3 = oplusSimpleQSFakeController.oplusQSFakeContainer;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(4);
            }
            ViewGroup viewGroup4 = oplusSimpleQSFakeController.oplusQSFakeFixedContainer;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(4);
            }
            OplusSimpleQSFakeController.access$resetQsViewsExpandLocation(oplusSimpleQSFakeController);
            OplusSimpleQSFakeController.access$updateFakeFraction(oplusSimpleQSFakeController);
            if (f == 1.0f) {
                OplusQSSimpleHeader oplusQSSimpleHeader = oplusSimpleQSFakeController.oplusQSSimpleHeader;
                if (oplusQSSimpleHeader != null && (dateView = oplusQSSimpleHeader.getDateView()) != null) {
                    dateView.setSelected(true);
                }
                oplusSimpleQSFakeController.isFakeClockGone = false;
            }
            if (f == 0.0f) {
                oplusSimpleQSFakeController.resetAllViewsTransitionAlpha(f);
                oplusSimpleQSFakeController.updateFakeClockScale(fCoerceIn);
                OplusSimpleQSFakeController.access$updateFakeSimpleQSTranslation(oplusSimpleQSFakeController, fCoerceIn);
                return;
            }
            return;
        }
        OplusSimpleQSFakeController.access$updateFakeFraction(oplusSimpleQSFakeController);
        OplusSimpleQSFakeController.access$updateExtraSimpleQSFootTranslationY(oplusSimpleQSFakeController, fCoerceIn);
        if (!oplusSimpleQSFakeController.isNotSupportSeamlessTransfer()) {
            oplusSimpleQSFakeController.updateQSClockScale(fCoerceIn);
            oplusSimpleQSFakeController.updateFakeClockScale(fCoerceIn);
            OplusSimpleQSFakeController.access$updateFakeSimpleQSTranslation(oplusSimpleQSFakeController, fCoerceIn);
            OplusSimpleQSFakeController.access$updateSimpleQSTranslation(oplusSimpleQSFakeController, fCoerceIn);
        }
        if (LogUtil.panicEnabled) {
            LogBuffer logBuffer = oplusSimpleQSFakeController.getLogBuffer();
            LogLevel logLevel = LogLevel.DEBUG;
            float extraSimpleQSFootTranslationY = SeparatePanelAnimation.Companion.getExtraSimpleQSFootTranslationY();
            OplusQSSimpleHeader oplusQSSimpleHeader2 = oplusSimpleQSFakeController.oplusQSSimpleHeader;
            Float fValueOf = oplusQSSimpleHeader2 != null ? Float.valueOf(oplusQSSimpleHeader2.getTranslationY()) : null;
            f2 = 0.0f;
            f3 = 1.0f;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("fraction ", f, " ,fractionTemp:", fCoerceIn, ",extraSimpleQSFootTranslationY：");
            sbM.append(extraSimpleQSFootTranslationY);
            sbM.append(",oplusQSSimpleHeader.ty: ");
            sbM.append(fValueOf);
            logBuffer.log("OplusSimpleQSFakeController", logLevel, sbM.toString(), (Throwable) null);
        } else {
            f2 = 0.0f;
            f3 = 1.0f;
        }
        if (f == f2 || f == f3) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("fraction ", f, " ,fraction = 0 or 1,extraSimpleQSFootTranslationY: ", SeparatePanelAnimation.Companion.getExtraSimpleQSFootTranslationY(), "OplusSimpleQSFakeController-->"));
            }
            oplusSimpleQSFakeController.setFakeViewLocationUpdateFlag(true);
            oplusSimpleQSFakeController.resetExtraTakeOverCondition();
            oplusSimpleQSFakeController.resetAllViewsTransitionAlpha(f);
            oplusSimpleQSFakeController.hideQsFakeContainer("fraction = 0 or 1", oplusSimpleQSFakeController.statusBarStateController.getState() == 1);
        }
    }
}

package com.oplus.systemui.panelanimation.notification;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.animation.AlphaState;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.animation.ScaleState;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateExKt;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.util.HeadsUpToZoomUtils;
import com.android.systemui.util.SeparateModeHelper;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplus.systemui.notification.row.OplusShelfEx;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.separate.OplusPanelViewPagerController;
import com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager;
import com.oplus.systemui.shade.NotificationPanelSeparateAnimationManagerImpl;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplus.systemui.util.VsyncFrameMethodCaller;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KFunction;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationRowShowAnimationExImpl extends NotificationRowShowAnimationEx implements OplusNotificationEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationPullDownAnimationExImpl";
    private static final String TAG_FOR_SHOW_ANIMATION = "tag_for_show_animation";
    public int currentAnimatingNotificationIndex;
    private AmbientState frameSkipAmbientState;
    private final HeadsUpManager headsUpManager;
    public boolean isLastHeadsUpPined;
    public boolean isShadeExpanded;
    public boolean lastIsShadeExpanded;
    private final LogBuffer logBuffer;
    private final Lazy notificationPanelViewController;
    private final Lazy notificationStackScrollLayoutExtImpl;
    private final PanelAnimationEx panelAnimationEx;
    private final Lazy panelViewPagerController;
    private final SysuiStatusBarStateController statusBarStateController;
    private final NotificationPanelSeparateAnimationManager appearAnimationManager = NotificationPanelSeparateAnimationManager.Companion.create(true);
    private final kotlin.Lazy levelPositionAlgorithm$delegate = LazyKt__LazyJVMKt.lazy(new OplusNotificationRowShowAnimationExImpl$$ExternalSyntheticLambda1());
    private final KFunction shouldSkipApplyViewStateMethod = new OplusNotificationRowShowAnimationExImpl$shouldSkipApplyViewStateMethod$1(0, this, OplusNotificationRowShowAnimationExImpl.class, "shouldSkipApplyViewState", "shouldSkipApplyViewState()Z", 0);
    private final KFunction canSkipAlphaScaleFrameConditionsMethod = new OplusNotificationRowShowAnimationExImpl$canSkipAlphaScaleFrameConditionsMethod$1(0, this, OplusNotificationRowShowAnimationExImpl.class, "canSkipAlphaScaleFrameConditions", "canSkipAlphaScaleFrameConditions()Z", 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$y7FPPIW_sER3LVhYC1RbCZk0Tok(OplusNotificationRowShowAnimationExImpl oplusNotificationRowShowAnimationExImpl, ExpandableView expandableView, float f) {
        expandableView.setTag(R.id.tag_notification_view_spacing, Float.valueOf(f));
        Lazy lazy = oplusNotificationRowShowAnimationExImpl.notificationStackScrollLayoutExtImpl;
        if (f == 0.0f) {
            NotificationStackScrollLayout view = ((NotificationStackScrollLayoutExtImpl) lazy.get()).getView();
            if (view != null) {
                OplusNotificationRowShowAnimationExImpl$getUpdateNegSpacing$1$1 oplusNotificationRowShowAnimationExImpl$getUpdateNegSpacing$1$1 = new OplusNotificationRowShowAnimationExImpl$getUpdateNegSpacing$1$1();
                oplusNotificationRowShowAnimationExImpl$getUpdateNegSpacing$1$1.this$0 = oplusNotificationRowShowAnimationExImpl;
                VarHandle.storeStoreFence();
                view.postOnAnimation(oplusNotificationRowShowAnimationExImpl$getUpdateNegSpacing$1$1);
            }
        } else {
            NotificationStackScrollLayout view2 = ((NotificationStackScrollLayoutExtImpl) lazy.get()).getView();
            if (view2 != null) {
                view2.requestChildrenUpdate$1();
            }
        }
        return Unit.INSTANCE;
    }

    public OplusNotificationRowShowAnimationExImpl(PanelAnimationEx panelAnimationEx, HeadsUpManager headsUpManager, SysuiStatusBarStateController sysuiStatusBarStateController, Lazy lazy, Lazy lazy2, Lazy lazy3, LogBuffer logBuffer) {
        this.panelAnimationEx = panelAnimationEx;
        this.headsUpManager = headsUpManager;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.panelViewPagerController = lazy;
        this.notificationStackScrollLayoutExtImpl = lazy2;
        this.notificationPanelViewController = lazy3;
        this.logBuffer = logBuffer;
    }

    public static final boolean access$canSkipAlphaScaleFrameConditions(OplusNotificationRowShowAnimationExImpl oplusNotificationRowShowAnimationExImpl) {
        AmbientState ambientState = oplusNotificationRowShowAnimationExImpl.frameSkipAmbientState;
        return (ambientState == null || !oplusNotificationRowShowAnimationExImpl.isShadeExpanded || !oplusNotificationRowShowAnimationExImpl.lastIsShadeExpanded || ambientState.mExpansionChanging || ambientState.mIsSwipingUp || ((OplusPanelViewPagerController) oplusNotificationRowShowAnimationExImpl.panelViewPagerController.get()).isQsToNotificationScroll() || !oplusNotificationRowShowAnimationExImpl.panelAnimationEx.isElementShowing() || oplusNotificationRowShowAnimationExImpl.panelAnimationEx.isRunningAnimation()) ? false : true;
    }

    public static final boolean access$shouldSkipApplyViewState(OplusNotificationRowShowAnimationExImpl oplusNotificationRowShowAnimationExImpl) {
        oplusNotificationRowShowAnimationExImpl.getClass();
        return SeparateModeHelper.INSTANCE.getSeparateMode() && !((NotificationPanelViewController) oplusNotificationRowShowAnimationExImpl.notificationPanelViewController.get()).isShadeFullyExpanded();
    }

    public static Pair getCurrentAlphaAndScale(ExpandableView expandableView) {
        RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableView);
        if (rowAnimationStateEx == null) {
            return new Pair(Float.valueOf(AlphaState.Companion.getINVALID().getAlpha()), Float.valueOf(ScaleState.Companion.getINVALID().getScaleX()));
        }
        RowAnimationStateExImpl rowAnimationStateExImpl = (RowAnimationStateExImpl) rowAnimationStateEx;
        return new Pair(Float.valueOf(rowAnimationStateExImpl.getRowAlpha(TAG_FOR_SHOW_ANIMATION).getAlpha()), Float.valueOf(rowAnimationStateExImpl.getRowScale(TAG_FOR_SHOW_ANIMATION).getScaleX()));
    }

    private final boolean getDisableRowShowHideAnimation() {
        return ScrimUtil.isBAnimLevel(false) || ScrimUtil.isBPAnimLevel(false) || ScrimUtil.isClassicAnimLevel();
    }

    private final LevelPositionAlgorithm getLevelPositionAlgorithm() {
        return (LevelPositionAlgorithm) this.levelPositionAlgorithm$delegate.getValue();
    }

    public static float getNegSpacing(View view) {
        Object tag = view.getTag(R.id.tag_notification_view_spacing);
        Float f = tag instanceof Float ? (Float) tag : null;
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static boolean isFirstShow(ExpandableView expandableView) {
        Object tag = expandableView.getTag(R.id.tag_notification_first_show);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final void setShadeExpanded(boolean z) {
        if (z != this.isShadeExpanded && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("isShadeExpanded: ", ", lastIsShadeExpanded field=", "OplusNotificationPullDownAnimationExImpl-->", z, this.isShadeExpanded));
        }
        this.lastIsShadeExpanded = this.isShadeExpanded;
        this.isShadeExpanded = z;
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public Pair<Integer, Integer> calculateStackHeightAndTranslationY(float f) {
        return new Pair<>(Integer.valueOf((int) f), 0);
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public boolean canSkipAlphaScaleUpdateDuringScroll(AmbientState ambientState, View view) {
        this.frameSkipAmbientState = ambientState;
        return ((Boolean) VsyncFrameMethodCaller.call((Function0) this.canSkipAlphaScaleFrameConditionsMethod)).booleanValue() && view.getAlpha() == 1.0f && view.getTransitionAlpha() == 1.0f;
    }

    public final void cancelViewAnimation(ExpandableView expandableView, String str) {
        ((NotificationPanelSeparateAnimationManagerImpl) this.appearAnimationManager).cancelViewAnimation(expandableView, str);
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public void clearShowAnimationState(ExpandableView expandableView) {
        RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableView);
        if (rowAnimationStateEx != null) {
            RowAnimationStateExImpl rowAnimationStateExImpl = (RowAnimationStateExImpl) rowAnimationStateEx;
            rowAnimationStateExImpl.requestRowScale(TAG_FOR_SHOW_ANIMATION, ScaleState.Companion.getINVALID());
            rowAnimationStateExImpl.requestRowAlpha(TAG_FOR_SHOW_ANIMATION, AlphaState.Companion.getINVALID());
        }
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public final void expandedNoAnimation() {
        if (getUseLayeredAnimation()) {
            setShadeExpanded(true);
        }
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public final float getNotificationAlpha(float f, float f2) {
        return this.statusBarStateController.getState() == 0 ? f2 > 0.0f ? 1.0f : 0.0f : f;
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public boolean getUseLayeredAnimation() {
        return FeatureOption.getUseLayeredPanelAnimation();
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public float getViewNegativeExpandOffset(View view) {
        if (SeparateModeHelper.INSTANCE.getSeparateMode()) {
            return getNegSpacing(view);
        }
        return 0.0f;
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public boolean isSpacingAnimationRunning(View view) {
        return ((NotificationPanelSeparateAnimationManagerImpl) this.appearAnimationManager).isSpacingAnimationRunning(view);
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public void onResetViewStates(AmbientState ambientState, ViewGroup viewGroup) {
        if (getUseLayeredAnimation()) {
            boolean z = this.isShadeExpanded;
            boolean z2 = ambientState.mShadeExpanded;
            boolean z3 = true;
            boolean z4 = z != z2;
            setShadeExpanded(z2);
            NotificationStackScrollLayout notificationStackScrollLayout = viewGroup instanceof NotificationStackScrollLayout ? (NotificationStackScrollLayout) viewGroup : null;
            boolean z5 = notificationStackScrollLayout != null && notificationStackScrollLayout.mShouldUseSplitNotificationShade;
            int index = (z5 || QSFragmentHelper.getInstance().mConverFraction == 1.0f) ? 0 : getLevelPositionAlgorithm().getIndex(0, 1);
            if (!z4 && index == this.currentAnimatingNotificationIndex) {
                z3 = false;
            }
            this.currentAnimatingNotificationIndex = index;
            if (z3 && LogUtil.panicEnabled) {
                LogBuffer logBuffer = this.logBuffer;
                LogLevel logLevel = LogLevel.DEBUG;
                StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onResetViewStates, lastIsShadeExpanded=", ", isShadeExpanded=", ", isUsingSplitNotificationShade=", this.lastIsShadeExpanded, this.isShadeExpanded);
                sbM.append(z5);
                sbM.append(", currentAnimatingNotificationIndex=");
                sbM.append(index);
                logBuffer.log(TAG, logLevel, sbM.toString(), (Throwable) null);
            }
            if (getDisableRowShowHideAnimation() && !this.panelAnimationEx.isElementShowing() && this.statusBarStateController.getState() == 0) {
                ((NotificationStackScrollLayoutExtImpl) this.notificationStackScrollLayoutExtImpl.get()).ensureNsslHiddenWhenElementNotShowing();
            }
        }
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public void onStatusBarStateChanged(NotificationStackScrollLayout notificationStackScrollLayout, int i) {
        Sequence<View> children;
        super.onStatusBarStateChanged(notificationStackScrollLayout, i);
        if (getUseLayeredAnimation()) {
            if (i == 1 && notificationStackScrollLayout != null && (children = ConvenienceExtensionsKt.getChildren(notificationStackScrollLayout)) != null) {
                for (View view : children) {
                    NotificationPanelSeparateAnimationManager notificationPanelSeparateAnimationManager = this.appearAnimationManager;
                    view.getClass();
                    ((NotificationPanelSeparateAnimationManagerImpl) notificationPanelSeparateAnimationManager).cancelViewAnimation(view, "onStateChanged = KEYGUARD");
                }
            }
            if (notificationStackScrollLayout != null) {
                notificationStackScrollLayout.requestChildrenUpdate$1();
            }
        }
    }

    public final void resetViewState(ExpandableView expandableView, boolean z) {
        expandableView.setTag(R.id.tag_notification_last_should_show, null);
        RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableView);
        if (rowAnimationStateEx != null) {
            ScaleState.Companion companion = ScaleState.Companion;
            RowAnimationStateExImpl rowAnimationStateExImpl = (RowAnimationStateExImpl) rowAnimationStateEx;
            rowAnimationStateExImpl.requestRowScale(TAG_FOR_SHOW_ANIMATION, companion.getINVALID());
            rowAnimationStateExImpl.requestRowScale(HeadsUpToZoomUtils.TAG_HEADSUP_ZOOM, companion.getINVALID());
            AlphaState.Companion companion2 = AlphaState.Companion;
            rowAnimationStateExImpl.requestRowAlpha(TAG_FOR_SHOW_ANIMATION, z ? companion2.getALPHA_0() : companion2.getINVALID());
        }
    }

    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    public void updateShelfPosition(OplusShelfEx oplusShelfEx, NotificationStackScrollLayout notificationStackScrollLayout, AmbientState ambientState, ViewState viewState, ExpandableViewState expandableViewState, int i) {
        if (getUseLayeredAnimation()) {
            int i2 = 1;
            boolean z = notificationStackScrollLayout == null || oplusShelfEx == null;
            if (ambientState == null || viewState == null || expandableViewState == null || z) {
                this.logBuffer.log(TAG, LogLevel.ERROR, "updateShelfPosition, error! ambientState=" + ambientState + ", shelfViewState=" + viewState + ", lastViewState=" + expandableViewState + ", stackLayout=" + notificationStackScrollLayout + ", shelfEx=" + oplusShelfEx, (Throwable) null);
                return;
            }
            if (getLevelPositionAlgorithm().isInPanelAnimation()) {
                viewState.setYTranslation(ambientState.getLayoutMaxHeight() - i, "OplusNotificationPullDownAnimationExImpl.updateShelfPosition.2");
            } else {
                viewState.setYTranslation((ambientState.getStackEndHeight() + ambientState.getTopPadding()) - i, "OplusNotificationPullDownAnimationExImpl.updateShelfPosition.3");
                i2 = 2;
            }
            if (LogUtil.panicEnabled) {
                LogBuffer logBuffer = this.logBuffer;
                LogLevel logLevel = LogLevel.DEBUG;
                OplusNotificationRowShowAnimationExImpl$$ExternalSyntheticLambda0 oplusNotificationRowShowAnimationExImpl$$ExternalSyntheticLambda0 = new OplusNotificationRowShowAnimationExImpl$$ExternalSyntheticLambda0();
                LogBuffer.Companion.getClass();
                if (LogBuffer.isLogBufferDisabled) {
                    return;
                }
                LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, oplusNotificationRowShowAnimationExImpl$$ExternalSyntheticLambda0, null);
                logMessageObtain.setDouble1(viewState.getYTranslation());
                logMessageObtain.setInt1(i2);
                logBuffer.commit(logMessageObtain);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    @Override // com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateViewAlphaAndScale(com.android.systemui.statusbar.notification.row.ExpandableView r21, com.android.systemui.statusbar.notification.stack.ViewState r22, com.android.systemui.statusbar.notification.stack.AmbientState r23, com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm.StackScrollAlgorithmState r24, android.view.ViewGroup r25) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.panelanimation.notification.OplusNotificationRowShowAnimationExImpl.updateViewAlphaAndScale(com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.stack.ViewState, com.android.systemui.statusbar.notification.stack.AmbientState, com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm$StackScrollAlgorithmState, android.view.ViewGroup):void");
    }

    public final void updateViewStateAlpha(ExpandableView expandableView, float f, boolean z) {
        RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableView);
        if (rowAnimationStateEx != null) {
            ((RowAnimationStateExImpl) rowAnimationStateEx).requestRowAlpha(TAG_FOR_SHOW_ANIMATION, new AlphaState(f));
            if ((f != 1.0f && ((Boolean) VsyncFrameMethodCaller.call((Function0) this.shouldSkipApplyViewStateMethod)).booleanValue()) || !z) {
                return;
            }
            expandableView.applyViewState();
        }
    }

    public final void updateViewStateScale(ExpandableView expandableView, float f, boolean z) {
        RowAnimationStateEx rowAnimationStateEx = OplusExpandableViewStateExKt.getRowAnimationStateEx(expandableView);
        if (rowAnimationStateEx != null) {
            ((RowAnimationStateExImpl) rowAnimationStateEx).requestRowScale(TAG_FOR_SHOW_ANIMATION, ScaleState.Companion.invoke(f));
            if ((f != 1.0f && ((Boolean) VsyncFrameMethodCaller.call((Function0) this.shouldSkipApplyViewStateMethod)).booleanValue()) || !z) {
                return;
            }
            expandableView.applyViewState();
        }
    }
}

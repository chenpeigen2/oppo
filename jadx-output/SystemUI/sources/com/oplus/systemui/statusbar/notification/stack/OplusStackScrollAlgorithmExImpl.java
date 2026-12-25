package com.oplus.systemui.statusbar.notification.stack;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.separate.OplusSimpleQSManager;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;
import com.android.systemui.util.SeparateModeHelper;
import com.oplus.systemui.notification.aod.OplusPanoramicAodCoreStartable;
import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import com.oplus.systemui.notification.aod.notification.NotificationAodTransition;
import com.oplus.systemui.notification.blur.OplusNotificationTiltShiftBlurController;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.panelanimation.platformblur.MaterialBlurStateManager;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusStackScrollAlgorithmExImpl extends OplusStackScrollAlgorithmEx implements OplusNotificationEx {
    private final HeadsUpManager headsUpManager;
    private final List<LifecycleListener> listeners = new ArrayList();
    private final OplusLockscreenShadeTransitionControllerEx lockscreenNotificationTransitionController;
    public float mNotificationMarginWithScrim;
    public float mQuickQsOffsetHeight;
    private final Lazy materialBlurStateManager;
    public int notGoneIndexWithOutChildren;
    private final Lazy notificationMaterialColor;
    private final OplusNotificationTiltShiftBlurController oplusNotificationTiltShiftBlurController;
    private final Lazy oplusPanoramicAodRepository;
    private final Lazy oplusSimpleQSManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface LifecycleListener {
    }

    public OplusStackScrollAlgorithmExImpl(HeadsUpManager headsUpManager, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, OplusNotificationTiltShiftBlurController oplusNotificationTiltShiftBlurController, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.headsUpManager = headsUpManager;
        this.lockscreenNotificationTransitionController = oplusLockscreenShadeTransitionControllerEx;
        this.oplusNotificationTiltShiftBlurController = oplusNotificationTiltShiftBlurController;
        this.oplusPanoramicAodRepository = lazy;
        this.materialBlurStateManager = lazy2;
        this.notificationMaterialColor = lazy3;
        this.oplusSimpleQSManager = lazy4;
    }

    public final void addListener(LifecycleListener lifecycleListener) {
        if (this.listeners.contains(lifecycleListener)) {
            return;
        }
        this.listeners.add(lifecycleListener);
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public void afterResetViewStates(ViewGroup viewGroup, StackScrollAlgorithm.StackScrollAlgorithmState stackScrollAlgorithmState, AmbientState ambientState) {
        OplusExpandableViewEx oplusExpandableViewEx;
        ((NotificationMaterialColorEx) this.notificationMaterialColor.get()).updateNotificationColorMode(stackScrollAlgorithmState.visibleChildren, ambientState);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof ExpandableView) && (oplusExpandableViewEx = ((ExpandableView) childAt).mExpandableViewEx) != null) {
                ((OplusExpandableViewExImpl) oplusExpandableViewEx).invalidateResetPassCache(false);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public float calculateNotificationStackDrawStart(ViewGroup viewGroup, AmbientState ambientState) {
        int ntfTopPaddingInLockscreenNtfCenter;
        if (ambientState == null) {
            return 0.0f;
        }
        if (!ambientState.isOnKeyguard()) {
            if (!(viewGroup instanceof NotificationStackScrollLayout)) {
                return super.calculateNotificationStackDrawStart(viewGroup, ambientState);
            }
            float stackY = ambientState.getStackY() - ambientState.getScrollY();
            float notificationMarginWithScrim = getNotificationMarginWithScrim();
            float f = stackY + notificationMarginWithScrim;
            if (((NotificationStackScrollLayout) viewGroup).mShouldUseSplitNotificationShade) {
                if (f < notificationMarginWithScrim) {
                    return notificationMarginWithScrim;
                }
            } else if (this.lockscreenNotificationTransitionController.isOnLockscreenNtfCenter()) {
                ntfTopPaddingInLockscreenNtfCenter = this.lockscreenNotificationTransitionController.getNtfTopPaddingInLockscreenNtfCenter();
            } else {
                float quickQsOffsetHeight = getQuickQsOffsetHeight() + notificationMarginWithScrim;
                if (f < quickQsOffsetHeight) {
                    return quickQsOffsetHeight;
                }
            }
            return f;
        }
        if (!ambientState.mDozing || !((OplusPanoramicAodCoreStartable) ((OplusPanoramicAodRepository) this.oplusPanoramicAodRepository.get())).isPanoramicAod) {
            return 0.0f;
        }
        ntfTopPaddingInLockscreenNtfCenter = this.lockscreenNotificationTransitionController.getNtfTopPaddingInLockscreenNtfCenter();
        return ntfTopPaddingInLockscreenNtfCenter;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public int getClipBottomAmount(boolean z, ExpandableView expandableView) {
        if (z) {
            return 0;
        }
        return expandableView.getClipBottomAmount();
    }

    public float getMNotificationMarginWithScrim() {
        return this.mNotificationMarginWithScrim;
    }

    public float getMQuickQsOffsetHeight() {
        return this.mQuickQsOffsetHeight;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public float getNotificationMarginWithScrim() {
        return SeparateModeHelper.INSTANCE.getSeparateMode() ? ((OplusSimpleQSManager) this.oplusSimpleQSManager.get()).getTopMargin() : getMNotificationMarginWithScrim();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public float getNotificationScrimPadding(Context context) {
        return SeparateModeHelper.INSTANCE.getSeparateMode() ? ((OplusSimpleQSManager) this.oplusSimpleQSManager.get()).getTopMargin() : context.getResources().getDimensionPixelSize(R.dimen.notification_side_padding_top);
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public float getQuickQsOffsetHeight() {
        return SeparateModeHelper.INSTANCE.getSeparateMode() ? ((OplusSimpleQSManager) this.oplusSimpleQSManager.get()).getQSOffsetHeight() : getMQuickQsOffsetHeight();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public final float getShelfStart(float f, float f2, int i) {
        return f - i;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public boolean getTiltShiftBlurEnabled() {
        return ((MaterialBlurStateManager) this.materialBlurStateManager.get()).getTiltShiftBlurEnabled() && this.oplusNotificationTiltShiftBlurController.isShiftBlurViewVisible();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public final boolean hasPinnedHeadsUp() {
        return this.headsUpManager.hasPinnedHeadsUp();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public void hidingSeedlingContainerIfNeeded(View view, ViewGroup viewGroup) {
        if (isSeedlingContainer(view) && (viewGroup instanceof NotificationStackScrollLayout)) {
            NotificationPanelViewController notificationPanelController = ((NotificationStackScrollLayout) viewGroup).getNotificationPanelController();
            if (notificationPanelController.mHeadsUpAnimatingAway || notificationPanelController.mExpandingFromHeadsUp || (this.headsUpManager.hasPinnedHeadsUp() && notificationPanelController.isFullyCollapsed())) {
                ((ExpandableView) view).getViewState().hidden = true;
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public final void initAlgorithmStateStart() {
        this.notGoneIndexWithOutChildren = 0;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public void initView(Context context) {
        setMNotificationMarginWithScrim(context.getResources().getDimensionPixelSize(R.dimen.notification_side_padding_top));
        setMQuickQsOffsetHeight(context.getResources().getDimensionPixelSize(R.dimen.notification_quick_qs_offset_height));
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public boolean isSeedlingContainer(View view) {
        return view instanceof OplusCustomRow;
    }

    public final void removeListener(LifecycleListener lifecycleListener) {
        this.listeners.remove(lifecycleListener);
    }

    public void setMNotificationMarginWithScrim(float f) {
        this.mNotificationMarginWithScrim = f;
    }

    public void setMQuickQsOffsetHeight(float f) {
        this.mQuickQsOffsetHeight = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public void setYTranslation(ExpandableViewState expandableViewState, float f, ExpandableNotificationRow expandableNotificationRow, ViewGroup viewGroup) {
        if (expandableNotificationRow.mIsHeadsUp) {
            return;
        }
        float yTranslation = -expandableViewState.height;
        if (yTranslation > 0.0f) {
            yTranslation = 0.0f;
        }
        if (viewGroup instanceof NotificationStackScrollLayout) {
            if (((NotificationStackScrollLayout) viewGroup).mShouldUseSplitNotificationShade) {
                yTranslation = expandableViewState.getYTranslation() - r4.getNotificationPanelController().getExt().getSplitStatusBarHeight(true, r4.getContext().getResources());
            }
        }
        expandableViewState.setYTranslation(yTranslation, "OSSAEI.setYTranslation");
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public final void updateLifecycle() {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((NotificationAodTransition) ((LifecycleListener) it.next())).onStateChange();
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public final void updateNotGoneCount() {
        ((NotificationStackScrollLayoutExtImpl) ((NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class))).updateScrollGridCount();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmEx
    public void updateNotGoneIndex(StackScrollAlgorithm.StackScrollAlgorithmState stackScrollAlgorithmState, ExpandableView expandableView) {
        expandableView.getViewState().mExpandableViewStateEx.setNotGoneIndexWithOutChildren(this.notGoneIndexWithOutChildren);
        this.notGoneIndexWithOutChildren++;
    }
}

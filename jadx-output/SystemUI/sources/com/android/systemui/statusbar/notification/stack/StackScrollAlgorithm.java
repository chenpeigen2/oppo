package com.android.systemui.statusbar.notification.stack;

import android.content.Context;
import android.content.res.Resources;
import android.util.MathUtils;
import android.view.View;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.R;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.oplus.systemui.statusbar.notification.stack.OplusStackScrollAlgorithmExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StackScrollAlgorithm {
    public float mBundleExpandedGapHeight;
    public float mBundleGapHeight;
    public boolean mClipNotificationScrollToTop;
    public int mCollapsedSize;
    public boolean mEnableNotificationClipping;
    public OplusStackScrollAlgorithmEx mExt;
    public float mGapHeight;
    public float mGapHeightOnLockscreen;
    public float mGroupingDisabledSectionGapHeight;
    public HeadsUpAnimator mHeadsUpAnimator;

    @VisibleForTesting
    float mHeadsUpAppearStartAboveScreen;
    public int mHeadsUpCyclingPadding;

    @VisibleForTesting
    float mHeadsUpInset;
    public NotificationStackScrollLayout mHostView;
    public boolean mIsExpanded;
    public boolean mIsStackedNotification;
    public LevelPositionAlgorithm mLevelPositionAlgorithm;
    public int mMarginBottom;
    public NotificationRowShowAnimationEx mNotificationRowShowAnimationEx;
    public float mNotificationScrimPadding;
    public float mPaddingBetweenElements;
    public int mPinnedZTranslationExtra;
    public float mQuickQsOffsetHeight;
    public StackedNotificationEx mStackedNotificationEx;
    public StackScrollAlgorithmState mTempAlgorithmState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface BypassController {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SectionProvider {
        boolean beginsSection(View view, View view2);

        boolean isGroupingDisabled(View view);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class StackScrollAlgorithmState {
        public ExpandableView firstViewInShelf;
        public float mCurrentExpandedYPosition;
        public float mCurrentYPosition;
        public ArrayList visibleChildren;
    }

    static {
        SourceType.from("StackScrollAlgorithm");
    }

    public static boolean isBundle(View view) {
        return (view instanceof ExpandableNotificationRow) && ((ExpandableNotificationRow) view).mIsBundle;
    }

    public static int updateNotGoneIndex(int i, ExpandableView expandableView) {
        List<ExpandableNotificationRow> attachedChildren;
        expandableView.getViewState().notGoneIndex = i;
        int iUpdateNotGoneIndex = i + 1;
        if (expandableView instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            if (expandableNotificationRow.mIsSummaryWithChildren && (attachedChildren = expandableNotificationRow.getAttachedChildren()) != null) {
                for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren) {
                    if (expandableNotificationRow2.getVisibility() != 8) {
                        iUpdateNotGoneIndex = updateNotGoneIndex(iUpdateNotGoneIndex, expandableNotificationRow2);
                    }
                }
            }
        }
        return iUpdateNotGoneIndex;
    }

    @VisibleForTesting
    public void clampHunToTop(float f, float f2, ExpandableViewState expandableViewState) {
        float fMax = Math.max(f, expandableViewState.getYTranslation());
        float yTranslation = expandableViewState.height - (fMax - expandableViewState.getYTranslation());
        expandableViewState.setYTranslation(fMax, "StackScrollAlgorithm.clampHunToTop");
        expandableViewState.height = (int) Math.max(yTranslation, f2);
    }

    @VisibleForTesting
    public float computeCornerRoundnessForPinnedHun(float f, float f2, float f3, float f4) {
        return MathUtils.lerp(f4, 1.0f, Math.min(1.0f, Math.max(0.0f, f2 - (f - f3)) / f3));
    }

    @VisibleForTesting
    public float getGapForLocation(float f, boolean z, boolean z2) {
        float f2 = z2 ? this.mGroupingDisabledSectionGapHeight : this.mGapHeight;
        float f3 = z2 ? this.mGroupingDisabledSectionGapHeight : this.mGapHeightOnLockscreen;
        return f > 0.0f ? MathUtils.lerp(f3, f2, f) : z ? f3 : f2;
    }

    public final float getGapHeightForChild(SectionProvider sectionProvider, int i, ExpandableView expandableView, ExpandableView expandableView2, float f, boolean z) {
        if ((isBundle(expandableView) || isBundle(expandableView2)) && !(expandableView2 instanceof SectionHeaderView) && !(expandableView instanceof FooterView)) {
            return ((isBundle(expandableView) && ((ExpandableNotificationRow) expandableView).isGroupExpanded()) || (isBundle(expandableView2) && ((ExpandableNotificationRow) expandableView2).isGroupExpanded())) ? this.mBundleExpandedGapHeight : this.mBundleGapHeight;
        }
        OplusStackScrollAlgorithmEx oplusStackScrollAlgorithmEx = this.mExt;
        if (oplusStackScrollAlgorithmEx != null && (oplusStackScrollAlgorithmEx instanceof OplusStackScrollAlgorithmExImpl)) {
            return 0.0f;
        }
        if ((sectionProvider.beginsSection(expandableView, expandableView2) || sectionProvider.isGroupingDisabled(expandableView)) && i > 0 && !(expandableView2 instanceof SectionHeaderView) && !(expandableView instanceof FooterView)) {
            return getGapForLocation(f, z, sectionProvider.isGroupingDisabled(expandableView));
        }
        return 0.0f;
    }

    public final float getScrimTopPaddingOrZero(AmbientState ambientState) {
        if ((ambientState.isOnKeyguard() || ambientState.mExt.isOnLockscreenNtfCenter()) && !(((KeyguardBypassController) ambientState.mBypassController).getBypassEnabled() && ambientState.isPulseExpanding())) {
            return 0.0f;
        }
        return this.mNotificationScrimPadding;
    }

    public List<ExpandableView> getVisibleChildren() {
        return this.mTempAlgorithmState.visibleChildren;
    }

    public int getVisibleChildrenCount() {
        return this.mTempAlgorithmState.visibleChildren.size();
    }

    public final void initView(Context context) {
        Resources resources = context.getResources();
        this.mPaddingBetweenElements = resources.getDimensionPixelSize(R.dimen.notification_divider_height);
        this.mCollapsedSize = resources.getDimensionPixelSize(R.dimen.notification_min_height);
        this.mEnableNotificationClipping = resources.getBoolean(R.bool.notification_enable_clipping);
        this.mClipNotificationScrollToTop = resources.getBoolean(R.bool.config_clipNotificationScrollToTop);
        this.mHeadsUpInset = resources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding) + SystemBarUtils.getStatusBarHeight(context);
        this.mHeadsUpAppearStartAboveScreen = resources.getDimensionPixelSize(R.dimen.heads_up_appear_y_above_screen);
        this.mHeadsUpCyclingPadding = context.getResources().getDimensionPixelSize(R.dimen.heads_up_cycling_padding);
        this.mPinnedZTranslationExtra = resources.getDimensionPixelSize(R.dimen.heads_up_pinned_elevation);
        this.mGapHeight = resources.getDimensionPixelSize(R.dimen.notification_section_divider_height);
        this.mGapHeightOnLockscreen = resources.getDimensionPixelSize(R.dimen.notification_section_divider_height_lockscreen);
        this.mBundleGapHeight = resources.getDimensionPixelSize(R.dimen.bundle_divider_height);
        this.mBundleExpandedGapHeight = resources.getDimensionPixelSize(R.dimen.bundle_expanded_divider_height);
        this.mGroupingDisabledSectionGapHeight = resources.getDimensionPixelSize(R.dimen.grouping_disabled_section_gap_height);
        OplusStackScrollAlgorithmEx oplusStackScrollAlgorithmEx = this.mExt;
        this.mNotificationScrimPadding = oplusStackScrollAlgorithmEx.getNotificationScrimPadding(context);
        this.mMarginBottom = resources.getDimensionPixelSize(R.dimen.notification_panel_margin_bottom);
        this.mQuickQsOffsetHeight = SystemBarUtils.getQuickQsOffsetHeight(context);
        resources.getDimension(R.dimen.notification_corner_radius_small);
        resources.getDimension(R.dimen.notification_corner_radius);
        this.mHeadsUpAnimator.updateResources(context);
        oplusStackScrollAlgorithmEx.initView(context);
    }

    @VisibleForTesting
    public void maybeUpdateHeadsUpIsVisible(ExpandableViewState expandableViewState, boolean z, boolean z2, boolean z3, float f, float f2) {
        if (z && z2 && z3) {
            expandableViewState.headsUpIsVisible = f < f2;
        }
    }

    public void setIsExpanded(boolean z) {
        this.mIsExpanded = z;
    }

    @VisibleForTesting
    public boolean shouldHunBeVisibleWhenScrolled(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (!z || z2 || z3) {
            return false;
        }
        return !z4 || z5;
    }

    @VisibleForTesting
    public void updatePulsingStates(StackScrollAlgorithmState stackScrollAlgorithmState, AmbientState ambientState) {
        int size = stackScrollAlgorithmState.visibleChildren.size();
        ExpandableNotificationRow expandableNotificationRow = null;
        for (int i = 0; i < size; i++) {
            View view = (View) stackScrollAlgorithmState.visibleChildren.get(i);
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) view;
                if (expandableNotificationRow2.showingPulsing() && (i != 0 || !ambientState.isPulseExpanding())) {
                    expandableNotificationRow2.getViewState().hidden = false;
                    expandableNotificationRow = expandableNotificationRow2;
                }
            }
        }
        if (ambientState.getDozeAmount() == 0.0f || ambientState.getDozeAmount() == 1.0f) {
            ambientState.setPulsingRow(expandableNotificationRow);
        }
    }

    @VisibleForTesting
    public void updateViewWithShelf(ExpandableView expandableView, ExpandableViewState expandableViewState, float f) {
        OplusNotificationEntryEx ex;
        if (this.mIsStackedNotification) {
            return;
        }
        expandableViewState.setYTranslation(Math.min(expandableViewState.getYTranslation(), f), "StackScrollAlgorithm.updateViewWithShelf");
        if (expandableViewState.getYTranslation() >= f) {
            expandableViewState.hidden = (expandableView.isExpandAnimationRunning() || expandableView.hasExpandingChild()) ? false : true;
            expandableViewState.inShelf = true;
            expandableViewState.headsUpIsVisible = false;
        } else {
            if (!this.mExt.hasPinnedHeadsUp() || NotificationStackScrollLayout.isPinnedHeadsUp(expandableView)) {
                return;
            }
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("updateViewWithShelf: error state, show unexpected row when heads up!   key=", (!(expandableView instanceof ExpandableNotificationRow) || (ex = ((ExpandableNotificationRow) expandableView).getEntry().getEx()) == null) ? "" : ex.getEncryptionKey(), ", getYTranslation=");
            sbM.append(expandableViewState.getYTranslation());
            sbM.append(", shelfStart=");
            sbM.append(f);
            LogUtil.w(LogUtil.TAG_NOTIFICATION, "StackScrollAlgorithm", sbM.toString());
        }
    }

    @VisibleForTesting
    public void updateZTranslationForHunInStack(float f, float f2, float f3, ExpandableViewState expandableViewState) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @VisibleForTesting
    public void clampHunToTop(float f, float f2, float f3, ExpandableViewState expandableViewState) {
        clampHunToTop(f + f2, f3, expandableViewState);
    }
}

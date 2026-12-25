package com.android.systemui.statusbar.notification.stack;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.util.MathUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.notifications.ui.YSpace;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.notification.data.repository.HeadsUpRepository;
import com.android.systemui.statusbar.notification.headsup.AvalancheController;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class AmbientState implements Dumpable {
    public long lastExpandingVelocitySetTime;
    public float mAppearFraction;
    public final AvalancheController mAvalancheController;
    public final StackScrollAlgorithm.BypassController mBypassController;
    public boolean mClearAllInProgress;
    public int mContentHeight;
    public float mCurrentScrollVelocity;
    public boolean mDozing;
    public float mExpandingVelocity;
    public boolean mExpansionChanging;
    public float mExpansionFraction;
    public final OplusAmbientStateEx mExt;
    public float mFractionToShade;
    public final HeadsUpRepository mHeadsUpRepository;
    public float mHideAmount;
    public boolean mHideSensitive;
    public boolean mIsClosing;
    public boolean mIsFlinging;
    public boolean mIsSmallScreen;
    public boolean mIsSwipingUp;
    public final LargeScreenShadeInterpolator mLargeScreenShadeInterpolator;
    public ExpandableView mLastVisibleBackgroundChild;
    public int mLayoutHeight;
    public int mLayoutMaxHeight;
    public int mLayoutMinHeight;
    public float mMaxHeadsUpTranslation;
    public Runnable mOnPulseHeightChangedListener;
    public float mOverExpansion;
    public float mOverScrollBottomAmount;
    public float mOverScrollTopAmount;
    public boolean mPanelTracking;
    public boolean mPulsing;
    public ExpandableNotificationRow mPulsingRow;
    public int mScrollY;
    public final StackScrollAlgorithm.SectionProvider mSectionProvider;
    public boolean mShadeExpanded;
    public NotificationShelf mShelf;
    public float mStackEndHeight;
    public int mStackTopMargin;
    public float mStackTranslation;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public int mStatusBarState;
    public int mTopPadding;
    public ExpandableNotificationRow mTrackedHeadsUpRow;
    public boolean mUseSplitShade;
    public int mZDistanceBetweenElements;
    public float mPulseHeight = 100000.0f;
    public float mLStoShadeProgress = 0.0f;
    public float mDozeAmount = 0.0f;
    public float mStackY = 0.0f;
    public float mStackHeight = 0.0f;
    public boolean mIsFlingRequiredAfterLockScreenSwipeUp = false;

    public AmbientState(@NonNull Context context, @NonNull DumpManager dumpManager, @NonNull StackScrollAlgorithm.SectionProvider sectionProvider, @NonNull StackScrollAlgorithm.BypassController bypassController, @Nullable StatusBarKeyguardViewManager statusBarKeyguardViewManager, @NonNull LargeScreenShadeInterpolator largeScreenShadeInterpolator, @NonNull HeadsUpRepository headsUpRepository, AvalancheController avalancheController) {
        this.mSectionProvider = sectionProvider;
        this.mBypassController = bypassController;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mLargeScreenShadeInterpolator = largeScreenShadeInterpolator;
        this.mAvalancheController = avalancheController;
        OplusAmbientStateEx oplusAmbientStateEx = (OplusAmbientStateEx) DependencyEx.sDependency.getDependency(OplusAmbientStateEx.class);
        this.mExt = oplusAmbientStateEx;
        this.mHeadsUpRepository = headsUpRepository;
        this.mZDistanceBetweenElements = Math.max(1, context.getResources().getDimensionPixelSize(R.dimen.z_distance_between_notifications));
        oplusAmbientStateEx.reload();
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mTopPadding="), this.mTopPadding, printWriter, "mStackTopMargin="), this.mStackTopMargin, printWriter, "mStackTranslation="), this.mStackTranslation, printWriter, "mLayoutMinHeight="), this.mLayoutMinHeight, printWriter, "mLayoutMaxHeight="), this.mLayoutMaxHeight, printWriter, "mContentHeight="), this.mContentHeight, printWriter, "mAppearFraction="), this.mAppearFraction, printWriter, "mExpandingVelocity="), this.mExpandingVelocity, printWriter, "mOverScrollTopAmount="), this.mOverScrollTopAmount, printWriter, "mOverScrollBottomAmount="), this.mOverScrollBottomAmount, printWriter, "mOverExpansion="), this.mOverExpansion, printWriter, "mStackY="), this.mStackY, printWriter, "mScrollY="), this.mScrollY, printWriter, "mCurrentScrollVelocity="), this.mCurrentScrollVelocity, printWriter, "mIsSwipingUp="), this.mIsSwipingUp, printWriter, "mPanelTracking="), this.mPanelTracking, printWriter, "mIsFlinging="), this.mIsFlinging, printWriter, "mIsFlingRequiredAfterLockScreenSwipeUp="), this.mIsFlingRequiredAfterLockScreenSwipeUp, printWriter, "mLayoutHeight="), this.mLayoutHeight, printWriter, "mHideSensitive="), this.mHideSensitive, printWriter, "mShadeExpanded="), this.mShadeExpanded, printWriter, "mClearAllInProgress="), this.mClearAllInProgress, printWriter);
        printWriter.println("mStatusBarState=".concat(StatusBarState.toString(this.mStatusBarState)));
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mExpansionChanging="), this.mExpansionChanging, printWriter, "mPanelFullWidth="), this.mIsSmallScreen, printWriter, "mPulsing="), this.mPulsing, printWriter, "mPulseHeight="), this.mPulseHeight, printWriter, "mTrackedHeadsUpRow.key=");
        ExpandableNotificationRow expandableNotificationRow = this.mTrackedHeadsUpRow;
        sbM.append(expandableNotificationRow == null ? "null" : expandableNotificationRow.getLoggingKey());
        printWriter.println(sbM.toString());
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mMaxHeadsUpTranslation="), this.mMaxHeadsUpTranslation, printWriter, "mDozeAmount="), this.mDozeAmount, printWriter, "mDozing="), this.mDozing, printWriter, "mFractionToShade="), this.mFractionToShade, printWriter, "mHideAmount="), this.mHideAmount, printWriter, "mExpansionFraction=");
        sbM2.append(this.mExpansionFraction);
        printWriter.println(sbM2.toString());
        printWriter.println("mQsExpansionFraction=0.0");
        StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mStackHeight="), this.mStackHeight, printWriter, "mStackEndHeight="), this.mStackEndHeight, printWriter, "mZDistanceBetweenElements=");
        sbM3.append(this.mZDistanceBetweenElements);
        printWriter.println(sbM3.toString());
        printWriter.println("mBaseZHeight=0");
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mIsClosing="), this.mIsClosing, printWriter);
    }

    public float getAppearFraction() {
        return this.mAppearFraction;
    }

    public String getAvalanchePreviousHunKey() {
        return this.mAvalancheController.getPreviousHunKey();
    }

    public String getAvalancheShowingHunKey() {
        String avalanchePreviousHunKey = getAvalanchePreviousHunKey();
        return (avalanchePreviousHunKey == null || avalanchePreviousHunKey.isEmpty() || avalanchePreviousHunKey.equals("HeadsUpEntry null") || avalanchePreviousHunKey.equals("HeadsUpEntry.mEntry null")) ? "" : this.mAvalancheController.getShowingHunKey();
    }

    public int getBaseZHeight() {
        return 0;
    }

    public float getContentHeight() {
        return this.mContentHeight;
    }

    public float getCurrentScrollVelocity() {
        return this.mCurrentScrollVelocity;
    }

    public float getDozeAmount() {
        return this.mDozeAmount;
    }

    public float getExpandingVelocity() {
        if (System.currentTimeMillis() - this.lastExpandingVelocitySetTime > 500) {
            return 0.0f;
        }
        return this.mExpandingVelocity;
    }

    public float getExpansionFraction() {
        return this.mExpansionFraction;
    }

    public OplusAmbientStateEx getExt() {
        return this.mExt;
    }

    public float getFractionToShade() {
        return this.mFractionToShade;
    }

    public float getHeadsUpTop() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    public float getHideAmount() {
        return this.mHideAmount;
    }

    public final int getInnerHeight(boolean z) {
        if (this.mDozeAmount == 1.0f && !isPulseExpanding()) {
            return this.mShelf.getHeight();
        }
        int iMax = Math.max(this.mLayoutMinHeight, Math.min(this.mLayoutHeight, this.mContentHeight) - this.mTopPadding);
        if (z) {
            return iMax;
        }
        float f = iMax;
        return (int) MathUtils.lerp(f, Math.min(this.mPulseHeight, f), this.mDozeAmount);
    }

    public float getInterpolatedStackHeight() {
        return this.mStackHeight;
    }

    public float getLStoShadeProgress() {
        return this.mLStoShadeProgress;
    }

    public LargeScreenShadeInterpolator getLargeScreenShadeInterpolator() {
        return this.mLargeScreenShadeInterpolator;
    }

    public long getLastExpandingVelocitySetTime() {
        return this.lastExpandingVelocitySetTime;
    }

    public ExpandableView getLastVisibleBackgroundChild() {
        return this.mLastVisibleBackgroundChild;
    }

    public int getLayoutMaxHeight() {
        return this.mLayoutMaxHeight;
    }

    public float getLockscreenStackFadeInProgress() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    public float getMaxHeadsUpTranslation() {
        return this.mMaxHeadsUpTranslation;
    }

    public float getOverExpansion() {
        return this.mOverExpansion;
    }

    public float getPlaceholderAlpha() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    public float getPulseHeight() {
        float f = this.mPulseHeight;
        if (f == 100000.0f) {
            return 0.0f;
        }
        return f;
    }

    public float getQsExpansionFraction() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    public int getScrollY() {
        return this.mScrollY;
    }

    public StackScrollAlgorithm.SectionProvider getSectionProvider() {
        return this.mSectionProvider;
    }

    @Nullable
    public NotificationShelf getShelf() {
        return this.mShelf;
    }

    @NonNull
    public YSpace getStackBounds() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return new YSpace(0.0f, 0.0f);
    }

    public float getStackCutoff() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    public float getStackEndHeight() {
        return this.mStackEndHeight;
    }

    public float getStackScrollTop() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    public int getStackTopMargin() {
        return this.mStackTopMargin;
    }

    public float getStackTranslation() {
        return this.mStackTranslation;
    }

    public float getStackY() {
        return this.mStackY;
    }

    public int getTopPadding() {
        return this.mTopPadding;
    }

    public ExpandableNotificationRow getTrackedHeadsUpRow() {
        ExpandableNotificationRow expandableNotificationRow = this.mTrackedHeadsUpRow;
        if (expandableNotificationRow == null) {
            return null;
        }
        expandableNotificationRow.getClass();
        return null;
    }

    public boolean getUseSplitShade() {
        return this.mUseSplitShade;
    }

    public int getZDistanceBetweenElements() {
        return this.mZDistanceBetweenElements;
    }

    public boolean isFlingRequiredAfterLockScreenSwipeUp() {
        return this.mIsFlingRequiredAfterLockScreenSwipeUp;
    }

    public final boolean isFullyHidden() {
        return this.mHideAmount == 1.0f && getExt().isNotAodUiState();
    }

    public final boolean isHiddenAtAll() {
        return this.mHideAmount != 0.0f;
    }

    public final boolean isOnKeyguard() {
        return this.mStatusBarState == 1;
    }

    public final boolean isPulseExpanding() {
        return (this.mPulseHeight == 100000.0f || this.mDozeAmount == 0.0f || this.mHideAmount == 1.0f) ? false : true;
    }

    public void setAppearFraction(float f) {
        this.mAppearFraction = f;
    }

    public void setApplyHunTranslation(boolean z) {
    }

    public void setClearAllInProgress(boolean z) {
        this.mClearAllInProgress = z;
    }

    public void setContentHeight(int i) {
        this.mContentHeight = i;
    }

    public void setCurrentSceneLockscreen(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setCurrentScrollVelocity(float f) {
        this.mCurrentScrollVelocity = f;
    }

    public void setDozeAmount(float f) {
        if (f != this.mDozeAmount) {
            this.mDozeAmount = f;
            if (f == 0.0f || f == 1.0f) {
                setPulseHeight(100000.0f);
            }
        }
    }

    public void setDozing(boolean z) {
        this.mDozing = z;
    }

    public void setExpandingVelocity(float f) {
        this.mExpandingVelocity = f;
        this.lastExpandingVelocitySetTime = System.currentTimeMillis();
    }

    public void setExpansionChanging(boolean z) {
        this.mExpansionChanging = z;
    }

    public void setExpansionFraction(float f) {
        this.mExpansionFraction = f;
    }

    public void setFlingRequiredAfterLockScreenSwipeUp(boolean z) {
        this.mIsFlingRequiredAfterLockScreenSwipeUp = z;
    }

    public void setFlinging(boolean z) {
        if (isOnKeyguard() && !z && this.mIsFlinging) {
            this.mIsFlingRequiredAfterLockScreenSwipeUp = false;
        }
        this.mIsFlinging = z;
    }

    public void setFractionToShade(float f) {
        this.mFractionToShade = f;
    }

    public void setHeadsUpTop(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setHideAmount(float f) {
        if (f == 1.0f && this.mHideAmount != f) {
            setPulseHeight(100000.0f);
        }
        this.mHideAmount = f;
    }

    public void setHideSensitive(boolean z) {
        this.mHideSensitive = z;
    }

    public void setInterpolatedStackHeight(float f) {
        this.mStackHeight = f;
    }

    public void setIsClosing(boolean z) {
        this.mIsClosing = z;
    }

    public void setLStoShadeProgress(float f) {
        this.mLStoShadeProgress = f;
    }

    public void setLastVisibleBackgroundChild(ExpandableView expandableView) {
        this.mLastVisibleBackgroundChild = expandableView;
    }

    public void setLayoutHeight(int i) {
        this.mLayoutHeight = i;
    }

    public void setLayoutMaxHeight(int i) {
        this.mLayoutMaxHeight = i;
    }

    public void setLayoutMinHeight(int i) {
        this.mLayoutMinHeight = i;
    }

    public void setLockscreenStackFadeInProgress(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setMaxHeadsUpTranslation(float f) {
        this.mMaxHeadsUpTranslation = f;
    }

    public void setOnPulseHeightChangedListener(Runnable runnable) {
        this.mOnPulseHeightChangedListener = runnable;
    }

    public void setOverExpansion(float f) {
        this.mOverExpansion = f;
    }

    public void setPanelTracking(boolean z) {
        this.mPanelTracking = z;
    }

    public void setPlaceholderAlpha(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setPulseHeight(float f) {
        if (f != this.mPulseHeight) {
            this.mPulseHeight = f;
            Runnable runnable = this.mOnPulseHeightChangedListener;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void setPulsing(boolean z) {
        this.mPulsing = z;
    }

    public void setPulsingRow(ExpandableNotificationRow expandableNotificationRow) {
        this.mPulsingRow = expandableNotificationRow;
    }

    public void setQsExpansionFraction(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setScrollY(int i) {
        this.mScrollY = Math.max(i, 0);
    }

    public void setShadeExpanded(boolean z) {
        this.mShadeExpanded = z;
    }

    public void setShelf(NotificationShelf notificationShelf) {
        this.mShelf = notificationShelf;
    }

    public void setShowingStackOnLockscreen(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setSmallScreen(boolean z) {
        this.mIsSmallScreen = z;
    }

    public void setStackBounds(@NonNull YSpace ySpace) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setStackEndHeight(float f) {
        this.mStackEndHeight = f;
    }

    public void setStackScrollTop(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setStackTopMargin(int i) {
        this.mStackTopMargin = i;
    }

    public void setStackTranslation(float f) {
        this.mStackTranslation = f;
    }

    public void setStackY(float f) {
        this.mStackY = f;
    }

    public void setStatusBarState(int i) {
        if (this.mStatusBarState != 1) {
            this.mIsFlingRequiredAfterLockScreenSwipeUp = false;
        }
        this.mStatusBarState = i;
    }

    public void setSwipingUp(boolean z) {
        if (!z && this.mIsSwipingUp) {
            this.mIsFlingRequiredAfterLockScreenSwipeUp = true;
        }
        this.mIsSwipingUp = z;
    }

    public void setTopPadding(int i) {
        this.mTopPadding = i;
    }

    public void setTrackedHeadsUpRow(ExpandableNotificationRow expandableNotificationRow) {
        this.mTrackedHeadsUpRow = expandableNotificationRow;
    }

    public void setUseSplitShade(boolean z) {
        this.mUseSplitShade = z;
    }

    public int getInnerHeight() {
        return getInnerHeight(false);
    }
}

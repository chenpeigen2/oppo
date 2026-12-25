package com.android.wm.shell.common.split;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Display;
import android.view.InsetsController;
import android.view.InsetsSource;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.RoundedCorner;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.common.split.SplitWindowManager;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitStatusBarHider;
import com.android.wm.shell.splitscreen.StageTaskListener;
import com.google.android.msdl.domain.MSDLPlayer;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SplitLayout implements DisplayInsetsController.OnInsetsChangedListener {
    public static final int ANIMATING_BACK_APP_LAYER = -20;
    public static final int ANIMATING_BACK_APP_VEIL_LAYER = -10;
    public static final int ANIMATING_DIVIDER_LAYER = 0;
    public static final int ANIMATING_FRONT_APP_LAYER = 10;
    public static final int ANIMATING_FRONT_APP_VEIL_LAYER = 20;
    private static final int FLING_ENTER_DURATION = 450;
    private static final int FLING_EXIT_DURATION = 450;
    private static final int FLING_OFFSCREEN_DURATION = 500;
    public static final int FLING_RESIZE_DURATION = 250;
    public static final int PARALLAX_ALIGN_CENTER = 2;
    public static final int PARALLAX_DISMISSING = 1;
    public static final int PARALLAX_FLEX = 3;
    public static final int PARALLAX_FLEX_HYBRID = 4;
    public static final int PARALLAX_NONE = 0;
    public static final int RESTING_DIM_LAYER = 2147483646;
    public static final int RESTING_DIVIDER_LAYER = Integer.MAX_VALUE;
    public static final int RESTING_TOUCH_LAYER = Integer.MAX_VALUE;
    private static final float SWAP_ANIMATION_SHRINK_DURATION = 83.0f;
    private static final float SWAP_ANIMATION_SHRINK_MARGIN_DP = 14.0f;
    private static final int SWAP_ANIMATION_TOTAL_DURATION = 500;
    private static final String TAG = "SplitLayout";
    private final boolean mAllowLeftRightSplitInPortrait;
    private final List<Rect> mContentBounds;
    private Context mContext;
    private int mDensity;
    private final DesktopState mDesktopState;
    private final boolean mDimNonImeSide;
    private final DisplayController mDisplayController;
    private final DisplayImeController mDisplayImeController;
    private final Rect mDividerBounds;
    private ValueAnimator mDividerFlingAnimator;
    private int mDividerInsets;
    private int mDividerPosition;
    private int mDividerSize;

    @VisibleForTesting
    DividerSnapAlgorithm mDividerSnapAlgorithm;
    private int mDividerWindowWidth;
    private boolean mFreezeDividerWindow;

    @ShellMainThread
    private final Handler mHandler;

    @VisibleForTesting
    ImePositionProcessor mImePositionProcessor;

    @VisibleForTesting
    boolean mInitialized;
    private final InsetsState mInsetsState;
    private final InteractionJankMonitor mInteractionJankMonitor;
    private final Rect mInvisibleBounds;
    private boolean mIsLargeScreen;
    private boolean mIsLeftRightSplit;
    private final MSDLPlayer mMSDLPlayer;
    private final List<OffscreenTouchZone> mOffscreenTouchZones;
    private int mOrientation;
    private final SplitWindowManager.ParentContainerCallbacks mParentContainerCallbacks;
    private Insets mPinnedTaskbarInsets;
    private boolean mRecentsAnimating;
    private final Rect mRootBounds;
    private int mRotation;
    private final SplitLayoutHandler mSplitLayoutHandler;
    private final SplitState mSplitState;
    private final SplitWindowManager mSplitWindowManager;
    private final List<Rect> mStageBounds;
    private final SplitStatusBarHider mStatusBarHider;

    @VisibleForTesting
    ResizingEffectPolicy mSurfaceEffectPolicy;
    private AnimatorSet mSwapAnimator;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final Rect mTempRect = new Rect();
    private final Rect mTempRect2 = new Rect();
    private int mUiMode;
    private WindowContainerToken mWinToken1;
    private WindowContainerToken mWinToken2;
    private static final Interpolator SHRINK_INTERPOLATOR = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
    private static final Interpolator GROW_INTERPOLATOR = new PathInterpolator(0.45f, 0.0f, 0.5f, 1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface SplitLayoutHandler {
        @SplitScreenConstants.SplitPosition
        int getSplitItemPosition(WindowContainerToken windowContainerToken);

        default void onDoubleTappedDivider() {
        }

        void onLayoutPositionChanging(SplitLayout splitLayout);

        void onLayoutSizeChanged(SplitLayout splitLayout);

        void onLayoutSizeChanging(SplitLayout splitLayout, int i, int i2, boolean z);

        void onSnappedToDismiss(boolean z, int i, WindowContainerTransaction windowContainerTransaction);

        void setExcludeImeInsets(boolean z);

        void setLayoutOffsetTarget(int i, int i2, SplitLayout splitLayout);
    }

    public SplitLayout(String str, Context context, Configuration configuration, SplitLayoutHandler splitLayoutHandler, SplitWindowManager.ParentContainerCallbacks parentContainerCallbacks, DisplayController displayController, DisplayImeController displayImeController, ShellTaskOrganizer shellTaskOrganizer, int i, SplitState splitState, @ShellMainThread Handler handler, SplitStatusBarHider splitStatusBarHider, DesktopState desktopState, MSDLPlayer mSDLPlayer) throws Resources.NotFoundException {
        Rect rect = new Rect();
        this.mRootBounds = rect;
        this.mDividerBounds = new Rect();
        this.mStageBounds = List.of(new Rect(), new Rect());
        this.mContentBounds = List.of(new Rect(), new Rect());
        this.mInvisibleBounds = new Rect();
        this.mOffscreenTouchZones = new ArrayList();
        this.mInsetsState = new InsetsState();
        this.mPinnedTaskbarInsets = Insets.NONE;
        int i2 = 0;
        this.mInitialized = false;
        this.mFreezeDividerWindow = false;
        this.mIsLargeScreen = false;
        this.mHandler = handler;
        this.mStatusBarHider = splitStatusBarHider;
        this.mContext = context.createConfigurationContext(configuration);
        this.mOrientation = configuration.orientation;
        this.mRotation = configuration.windowConfiguration.getRotation();
        this.mDensity = configuration.densityDpi;
        this.mIsLargeScreen = configuration.smallestScreenWidthDp >= 600;
        this.mSplitLayoutHandler = splitLayoutHandler;
        this.mDisplayController = displayController;
        this.mDisplayImeController = displayImeController;
        this.mParentContainerCallbacks = parentContainerCallbacks;
        this.mSplitWindowManager = new SplitWindowManager(str, this.mContext, configuration, parentContainerCallbacks);
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mImePositionProcessor = new ImePositionProcessor(this.mContext.getDisplayId(), i2, this);
        this.mSurfaceEffectPolicy = new ResizingEffectPolicy(i, this);
        this.mSplitState = splitState;
        this.mDesktopState = desktopState;
        this.mMSDLPlayer = mSDLPlayer;
        Resources resources = this.mContext.getResources();
        this.mDimNonImeSide = resources.getBoolean(R.bool.config_dimNonImeAttachedSide);
        boolean zAllowLeftRightSplitInPortrait = SplitScreenUtils.allowLeftRightSplitInPortrait(resources);
        this.mAllowLeftRightSplitInPortrait = zAllowLeftRightSplitInPortrait;
        boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(zAllowLeftRightSplitInPortrait, configuration, 0);
        this.mIsLeftRightSplit = zIsLeftRightSplit;
        splitStatusBarHider.onLeftRightSplitUpdated(zIsLeftRightSplit);
        updateDividerConfig(this.mContext);
        rect.set(configuration.windowConfiguration.getBounds());
        updateLayouts();
        this.mInteractionJankMonitor = InteractionJankMonitor.getInstance();
        resetDividerPosition();
        updateInvisibleRect();
    }

    private Insets calculatePinnedTaskbarInsets(InsetsState insetsState) {
        for (int iSourceSize = insetsState.sourceSize() - 1; iSourceSize >= 0; iSourceSize--) {
            InsetsSource insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
            if (insetsSourceSourceAt.getType() == WindowInsets.Type.navigationBars() && insetsSourceSourceAt.hasFlags(2)) {
                Rect rect = this.mRootBounds;
                return insetsSourceSourceAt.calculateVisibleInsets(rect, rect);
            }
        }
        return Insets.NONE;
    }

    private Rect getDisplayStableInsets(Context context) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(context.getDisplayId());
        return displayLayout != null ? displayLayout.stableInsets() : ((WindowManager) context.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()).toRect();
    }

    private int getSmallestWidthDp(Rect rect) {
        this.mTempRect.set(rect);
        this.mTempRect.inset(getDisplayStableInsets(this.mContext));
        return (int) (Math.min(this.mTempRect.width(), this.mTempRect.height()) / this.mContext.getResources().getDisplayMetrics().density);
    }

    private void initDividerPosition(Rect rect, boolean z) {
        float fWidth = this.mDividerPosition / (z ? rect.width() : rect.height());
        boolean z2 = this.mIsLeftRightSplit;
        Rect rect2 = this.mRootBounds;
        int iWidth = (int) ((z2 ? rect2.width() : rect2.height()) * fWidth);
        Integer positionBySnapPosition = this.mDividerSnapAlgorithm.getPositionBySnapPosition(this.mSplitState.get());
        if (positionBySnapPosition != null) {
            iWidth = positionBySnapPosition.intValue();
        }
        DividerSnapAlgorithm.SnapTarget snapTargetCalculateNonDismissingSnapTarget = this.mDividerSnapAlgorithm.calculateNonDismissingSnapTarget(iWidth);
        int i = snapTargetCalculateNonDismissingSnapTarget.position;
        this.mDividerPosition = i;
        updateBounds(i);
        this.mSplitState.set(snapTargetCalculateNonDismissingSnapTarget.snapPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingDividerPosition$8(boolean z, ValueAnimator valueAnimator) {
        updateDividerBounds(((Integer) valueAnimator.getAnimatedValue()).intValue(), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingDividerToCenter$7(int i, DividerSnapAlgorithm.SnapTarget snapTarget, Runnable runnable) {
        setDividerPosition(i, true);
        this.mSplitState.set(snapTarget.snapPosition);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingDividerToDismiss$6(boolean z, int i, WindowContainerTransaction windowContainerTransaction) {
        this.mSplitLayoutHandler.onSnappedToDismiss(z, i, windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$moveSurface$9(SurfaceControl surfaceControl, boolean z, SurfaceControl.Transaction transaction, float f, Rect rect, float f2, float f3, float f4, float f5, boolean z2, float f6, float f7, float f8, ActivityManager.RunningTaskInfo runningTaskInfo, float f9, float f10, boolean z3, SplitDecorManager splitDecorManager, SurfaceControl surfaceControl2, boolean z4, boolean z5, ValueAnimator valueAnimator) {
        if (surfaceControl == null) {
            return;
        }
        if (z) {
            transaction.setCornerRadius(surfaceControl, f);
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float interpolation = Interpolators.EMPHASIZED.getInterpolation(fFloatValue);
        float f11 = (interpolation * f2) + rect.left;
        float f12 = (interpolation * f3) + rect.top;
        int iWidth = (int) ((interpolation * f4) + rect.width());
        int iHeight = (int) ((interpolation * f5) + rect.height());
        if (z2) {
            float f13 = iHeight;
            float f14 = f6 / f13;
            float f15 = iWidth;
            float f16 = f6 / f15;
            float interpolation2 = fFloatValue <= f7 ? SHRINK_INTERPOLATOR.getInterpolation(fFloatValue / f7) : 1.0f - GROW_INTERPOLATOR.getInterpolation((fFloatValue - f7) / f8);
            float f17 = f14 * interpolation2;
            float f18 = 1.0f - f17;
            float f19 = f16 * interpolation2;
            float f20 = 1.0f - f19;
            f11 += (f17 * f15) / 2.0f;
            f12 += (f19 * f13) / 2.0f;
            iWidth = (int) (f15 * f18);
            iHeight = (int) (f13 * f20);
            transaction.setScale(surfaceControl, f18, f20);
        }
        if (runningTaskInfo != null) {
            transaction.setLayer(surfaceControl, z2 ? -20 : 10);
        } else {
            transaction.setLayer(surfaceControl, 0);
        }
        if (f9 == 0.0f && f10 == 0.0f) {
            transaction.setPosition(surfaceControl, f11, f12);
            this.mTempRect.set((int) f11, (int) f12, (int) (f11 + iWidth), (int) (f12 + iHeight));
            transaction.setWindowCrop(surfaceControl, iWidth, iHeight);
            if (z3) {
                splitDecorManager.drawNextVeilFrameForSwapAnimation(runningTaskInfo, this.mTempRect, transaction, z2, surfaceControl, 0.0f, 0.0f);
            }
        } else {
            int i = (int) (interpolation * f9);
            int i2 = (int) (interpolation * f10);
            float f21 = f12;
            float f22 = i;
            float f23 = i2;
            transaction.setPosition(surfaceControl, f11 + f22, f21 + f23);
            this.mTempRect.set(0, 0, iWidth, iHeight);
            this.mTempRect.offsetTo(-i, -i2);
            transaction.setCrop(surfaceControl, this.mTempRect);
            if (z3) {
                splitDecorManager.drawNextVeilFrameForSwapAnimation(runningTaskInfo, this.mTempRect, transaction, z2, surfaceControl, f22, f23);
            }
        }
        if (this.mSplitState.currentStateHasOffscreenApps() && surfaceControl2 != null) {
            float f24 = z4 ? interpolation * com.android.wm.shell.shared.split.SplitScreenConstants.DEFAULT_OFFSCREEN_DIM : 0.0f;
            if (z5) {
                f24 = (1.0f - interpolation) * com.android.wm.shell.shared.split.SplitScreenConstants.DEFAULT_OFFSCREEN_DIM;
            }
            transaction.setAlpha(surfaceControl2, f24);
            transaction.setVisibility(surfaceControl2, f24 > 0.001f);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$snapToTarget$3() {
        this.mSplitLayoutHandler.onSnappedToDismiss(false, 4, new WindowContainerTransaction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$snapToTarget$4() {
        this.mSplitLayoutHandler.onSnappedToDismiss(true, 4, new WindowContainerTransaction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$snapToTarget$5(DividerSnapAlgorithm.SnapTarget snapTarget) {
        setDividerPosition(snapTarget.position, true);
        this.mSplitState.set(snapTarget.snapPosition);
    }

    private ValueAnimator moveSurface(SurfaceControl.Transaction transaction, StageTaskListener stageTaskListener, Rect rect, Rect rect2, float f, float f2, boolean z, boolean z2, boolean z3) {
        boolean z4 = stageTaskListener != null;
        SurfaceControl rootLeash = z4 ? stageTaskListener.getRootLeash() : getDividerLeash();
        ActivityManager.RunningTaskInfo runningTaskInfo = z4 ? stageTaskListener.getRunningTaskInfo() : null;
        SplitDecorManager decorManager = z4 ? stageTaskListener.getDecorManager() : null;
        SurfaceControl dimLayer = z4 ? stageTaskListener.getDimLayer() : null;
        boolean z5 = !this.mSplitState.isOffscreen(rect) && this.mSplitState.isOffscreen(rect2);
        boolean z6 = this.mSplitState.isOffscreen(rect) && !this.mSplitState.isOffscreen(rect2);
        Rect rect3 = new Rect(rect);
        Rect rect4 = new Rect(rect2);
        float f3 = rect4.left - rect3.left;
        float f4 = rect4.top - rect3.top;
        float fWidth = rect4.width() - rect3.width();
        float fHeight = rect4.height() - rect3.height();
        float radius = this.mSplitWindowManager.getDividerView().getDisplay().getRoundedCorner(0) == null ? 0.0f : r4.getRadius();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        SplitLayout$$ExternalSyntheticLambda0 splitLayout$$ExternalSyntheticLambda0 = new SplitLayout$$ExternalSyntheticLambda0();
        splitLayout$$ExternalSyntheticLambda0.f$0 = this;
        splitLayout$$ExternalSyntheticLambda0.f$1 = rootLeash;
        splitLayout$$ExternalSyntheticLambda0.f$2 = z;
        splitLayout$$ExternalSyntheticLambda0.f$3 = transaction;
        splitLayout$$ExternalSyntheticLambda0.f$4 = radius;
        splitLayout$$ExternalSyntheticLambda0.f$5 = rect3;
        splitLayout$$ExternalSyntheticLambda0.f$6 = f3;
        splitLayout$$ExternalSyntheticLambda0.f$7 = f4;
        splitLayout$$ExternalSyntheticLambda0.f$8 = fWidth;
        splitLayout$$ExternalSyntheticLambda0.f$9 = fHeight;
        splitLayout$$ExternalSyntheticLambda0.f$10 = z2;
        splitLayout$$ExternalSyntheticLambda0.f$11 = PipUtils.dpToPx(SWAP_ANIMATION_SHRINK_MARGIN_DP, this.mContext.getResources().getDisplayMetrics()) * 2.0f;
        splitLayout$$ExternalSyntheticLambda0.f$14 = runningTaskInfo;
        splitLayout$$ExternalSyntheticLambda0.f$15 = f;
        splitLayout$$ExternalSyntheticLambda0.f$16 = f2;
        splitLayout$$ExternalSyntheticLambda0.f$17 = z3;
        splitLayout$$ExternalSyntheticLambda0.f$18 = decorManager;
        splitLayout$$ExternalSyntheticLambda0.f$19 = dimLayer;
        splitLayout$$ExternalSyntheticLambda0.f$20 = z5;
        splitLayout$$ExternalSyntheticLambda0.f$21 = z6;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splitLayout$$ExternalSyntheticLambda0);
        return valueAnimatorOfFloat;
    }

    private void updateBounds(int i, Rect rect, Rect rect2, Rect rect3, boolean z) {
        int i2;
        rect3.set(this.mRootBounds);
        rect.set(this.mRootBounds);
        rect2.set(this.mRootBounds);
        DividerView dividerView = this.mSplitWindowManager.getDividerView();
        boolean z2 = (dividerView != null && dividerView.isMoving()) || this.mSplitState.currentOrAnimatingToStateWithOffscreenApps();
        boolean z3 = this.mIsLeftRightSplit;
        Rect rect4 = this.mRootBounds;
        if (z3) {
            i2 = i + rect4.left;
            int i3 = i2 - this.mDividerInsets;
            rect3.left = i3;
            rect3.right = i3 + this.mDividerWindowWidth;
            rect.right = i2;
            rect2.left = this.mDividerSize + i2;
            if (this.mDividerSnapAlgorithm.areOffscreenRatiosSupported() && this.mDividerSnapAlgorithm.getSnapMode() == 5 && z2) {
                int i4 = this.mDividerSnapAlgorithm.getFirstSplitTarget().position;
                int i5 = this.mDividerSnapAlgorithm.getLastSplitTarget().position;
                int i6 = i5 - this.mRootBounds.left;
                if (i2 <= i4) {
                    rect.left = i2 - i6;
                } else if (i2 >= i5) {
                    rect2.right = this.mDividerSize + i2 + i6;
                }
            }
        } else {
            i2 = i + rect4.top;
            int i7 = i2 - this.mDividerInsets;
            rect3.top = i7;
            rect3.bottom = i7 + this.mDividerWindowWidth;
            rect.bottom = i2;
            rect2.top = this.mDividerSize + i2;
            if (this.mDividerSnapAlgorithm.areOffscreenRatiosSupported() && this.mDividerSnapAlgorithm.getSnapMode() == 5 && z2) {
                int i8 = this.mDividerSnapAlgorithm.getFirstSplitTarget().position;
                int i9 = this.mDividerSnapAlgorithm.getLastSplitTarget().position;
                int i10 = i9 - this.mRootBounds.top;
                if (i2 <= i8) {
                    rect.top = i2 - i10;
                } else if (i2 >= i9) {
                    rect2.bottom = this.mDividerSize + i2 + i10;
                }
            }
        }
        DockedDividerUtils.sanitizeStackBounds(rect, true);
        DockedDividerUtils.sanitizeStackBounds(rect2, false);
        if (z) {
            this.mSurfaceEffectPolicy.applyDividerPosition(i2, this.mIsLeftRightSplit, this.mDividerSnapAlgorithm, this.mSplitState);
        }
    }

    private void updateDividerConfig(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        Display display = context.getDisplay();
        int dimensionPixelSize = resources.getDimensionPixelSize(android.R.dimen.indeterminate_progress_alpha_14);
        RoundedCorner roundedCorner = display.getRoundedCorner(0);
        int iMax = roundedCorner != null ? Math.max(0, roundedCorner.getRadius()) : 0;
        RoundedCorner roundedCorner2 = display.getRoundedCorner(1);
        if (roundedCorner2 != null) {
            iMax = Math.max(iMax, roundedCorner2.getRadius());
        }
        RoundedCorner roundedCorner3 = display.getRoundedCorner(2);
        if (roundedCorner3 != null) {
            iMax = Math.max(iMax, roundedCorner3.getRadius());
        }
        RoundedCorner roundedCorner4 = display.getRoundedCorner(3);
        if (roundedCorner4 != null) {
            iMax = Math.max(iMax, roundedCorner4.getRadius());
        }
        this.mDividerInsets = Math.max(dimensionPixelSize, iMax);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
        this.mDividerSize = dimensionPixelSize2;
        this.mDividerWindowWidth = (this.mDividerInsets * 2) + dimensionPixelSize2;
    }

    private void updateInvisibleRect() {
        Rect rect = this.mInvisibleBounds;
        Rect rect2 = this.mRootBounds;
        int i = rect2.left;
        int i2 = rect2.top;
        boolean z = this.mIsLeftRightSplit;
        int i3 = rect2.right;
        if (z) {
            i3 /= 2;
        }
        int i4 = rect2.bottom;
        if (!z) {
            i4 /= 2;
        }
        rect.set(i, i2, i3, i4);
        Rect rect3 = this.mInvisibleBounds;
        boolean z2 = this.mIsLeftRightSplit;
        rect3.offset(z2 ? this.mRootBounds.right : 0, z2 ? 0 : this.mRootBounds.bottom);
    }

    private void updateLayouts() {
        this.mSplitState.populateLayouts(this.mRootBounds, this.mDividerSize, this.mIsLeftRightSplit, this.mPinnedTaskbarInsets.toRect());
        Rect displayStableInsets = getDisplayStableInsets(this.mContext);
        if (!this.mIsLeftRightSplit) {
            int iMax = Math.max(displayStableInsets.top, displayStableInsets.bottom);
            displayStableInsets.set(displayStableInsets.left, iMax, displayStableInsets.right, iMax);
        }
        this.mDividerSnapAlgorithm = new DividerSnapAlgorithm(this.mContext.getResources(), this.mRootBounds.width(), this.mRootBounds.height(), this.mDividerSize, this.mIsLeftRightSplit, displayStableInsets, this.mPinnedTaskbarInsets.toRect(), this.mIsLeftRightSplit ? 1 : 2, this.mContext.getDisplay().getDisplayId());
    }

    public void applyLayoutOffsetTarget(WindowContainerTransaction windowContainerTransaction, int i, int i2, ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        if (i == 0 && i2 == 0) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, getTopLeftBounds());
            windowContainerTransaction.setScreenSizeDp(runningTaskInfo.token, 0, 0);
            windowContainerTransaction.setBounds(runningTaskInfo2.token, getBottomRightBounds());
            windowContainerTransaction.setScreenSizeDp(runningTaskInfo2.token, 0, 0);
            return;
        }
        copyTopLeftBounds(this.mTempRect);
        this.mTempRect.offset(i, i2);
        windowContainerTransaction.setBounds(runningTaskInfo.token, this.mTempRect);
        WindowContainerToken windowContainerToken = runningTaskInfo.token;
        Configuration configuration = runningTaskInfo.configuration;
        windowContainerTransaction.setScreenSizeDp(windowContainerToken, configuration.screenWidthDp, configuration.screenHeightDp);
        copyBottomRightBounds(this.mTempRect);
        this.mTempRect.offset(i, i2);
        windowContainerTransaction.setBounds(runningTaskInfo2.token, this.mTempRect);
        WindowContainerToken windowContainerToken2 = runningTaskInfo2.token;
        Configuration configuration2 = runningTaskInfo2.configuration;
        windowContainerTransaction.setScreenSizeDp(windowContainerToken2, configuration2.screenWidthDp, configuration2.screenHeightDp);
    }

    public void applySurfaceChanges(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, SurfaceControl surfaceControl4, boolean z) {
        SurfaceControl dividerLeash = getDividerLeash();
        if (dividerLeash != null) {
            getRefDividerBounds(this.mTempRect);
            int windowExpansion = this.mSplitWindowManager.getWindowExpansion() / 2;
            boolean z2 = this.mIsLeftRightSplit;
            int i = z2 ? windowExpansion : 0;
            if (z2) {
                windowExpansion = 0;
            }
            Rect rect = this.mTempRect;
            transaction.setPosition(dividerLeash, rect.left - i, rect.top - windowExpansion);
            transaction.setLayer(dividerLeash, Integer.MAX_VALUE);
        }
        if (surfaceControl3 != null) {
            transaction.setLayer(surfaceControl3, RESTING_DIM_LAYER);
        }
        if (surfaceControl4 != null) {
            transaction.setLayer(surfaceControl4, RESTING_DIM_LAYER);
        }
        copyTopLeftRefBounds(this.mTempRect);
        Rect rect2 = this.mTempRect;
        transaction.setPosition(surfaceControl, rect2.left, rect2.top).setWindowCrop(surfaceControl, this.mTempRect.width(), this.mTempRect.height());
        copyBottomRightRefBounds(this.mTempRect);
        Rect rect3 = this.mTempRect;
        transaction.setPosition(surfaceControl2, rect3.left, rect3.top).setWindowCrop(surfaceControl2, this.mTempRect.width(), this.mTempRect.height());
        if (this.mImePositionProcessor.adjustSurfaceLayoutForIme(transaction, dividerLeash, surfaceControl, surfaceControl2, surfaceControl3, surfaceControl4)) {
            return;
        }
        this.mSurfaceEffectPolicy.adjustDimSurface(transaction, surfaceControl3, surfaceControl4);
        if (z) {
            this.mSurfaceEffectPolicy.adjustRootSurface(transaction, surfaceControl, surfaceControl2);
        }
    }

    public boolean applyTaskChanges(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        boolean z;
        if (getTopLeftBounds().equals(getTopLeftContentBounds()) && runningTaskInfo.token.equals(this.mWinToken1)) {
            z = false;
        } else {
            setTaskBounds(windowContainerTransaction, runningTaskInfo, getTopLeftBounds());
            getTopLeftContentBounds().set(getTopLeftBounds());
            this.mWinToken1 = runningTaskInfo.token;
            z = true;
        }
        if (getBottomRightBounds().equals(getBottomRightContentBounds()) && runningTaskInfo2.token.equals(this.mWinToken2)) {
            return z;
        }
        setTaskBounds(windowContainerTransaction, runningTaskInfo2, getBottomRightBounds());
        getBottomRightContentBounds().set(getBottomRightBounds());
        this.mWinToken2 = runningTaskInfo2.token;
        return true;
    }

    public int calculateCurrentSnapPosition() {
        return this.mDividerSnapAlgorithm.calculateNearestSnapPosition(this.mDividerPosition);
    }

    public void copyBottomRightBounds(Rect rect) {
        rect.set(getBottomRightBounds());
    }

    public void copyBottomRightRefBounds(Rect rect) {
        copyBottomRightBounds(rect);
        Rect rect2 = this.mRootBounds;
        rect.offset(-rect2.left, -rect2.top);
    }

    public void copyTopLeftBounds(Rect rect) {
        rect.set(getTopLeftBounds());
    }

    public void copyTopLeftRefBounds(Rect rect) {
        copyTopLeftBounds(rect);
        Rect rect2 = this.mRootBounds;
        rect.offset(-rect2.left, -rect2.top);
    }

    public void dump(@NonNull PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "\t");
        printWriter.println(str + "SplitLayout:");
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mAllowLeftRightSplitInPortrait=");
        StringBuilder sbM = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mAllowLeftRightSplitInPortrait, printWriter, strM, "mIsLeftRightSplit="), this.mIsLeftRightSplit, printWriter, strM, "mFreezeDividerWindow="), this.mFreezeDividerWindow, printWriter, strM, "mDimNonImeSide="), this.mDimNonImeSide, printWriter, strM, "mDividerPosition="), this.mDividerPosition, printWriter, strM, "bounds1=");
        sbM.append(getTopLeftBounds().toShortString());
        printWriter.println(sbM.toString());
        printWriter.println(strM + "dividerBounds=" + this.mDividerBounds.toShortString());
        printWriter.println(strM + "bounds2=" + getBottomRightBounds().toShortString());
    }

    public DividerSnapAlgorithm.SnapTarget findSnapTarget(int i, float f, boolean z) {
        return this.mDividerSnapAlgorithm.calculateSnapTarget(i, f, z);
    }

    @VisibleForTesting
    public void flingDividerPosition(int i, int i2, int i3, Interpolator interpolator, final Runnable runnable) {
        if (i == i2) {
            if (runnable != null) {
                runnable.run();
            }
            this.mInteractionJankMonitor.end(52);
            return;
        }
        ValueAnimator valueAnimator = this.mDividerFlingAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofInt(i, i2).setDuration(i3);
        this.mDividerFlingAnimator = duration;
        duration.setInterpolator(interpolator);
        boolean z = (this.mSplitWindowManager.getDividerView() != null && this.mSplitWindowManager.getDividerView().isMoving()) || (this.mSplitState.get() == 100);
        ValueAnimator valueAnimator2 = this.mDividerFlingAnimator;
        SplitLayout$$ExternalSyntheticLambda9 splitLayout$$ExternalSyntheticLambda9 = new SplitLayout$$ExternalSyntheticLambda9();
        splitLayout$$ExternalSyntheticLambda9.f$0 = this;
        splitLayout$$ExternalSyntheticLambda9.f$1 = z;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(splitLayout$$ExternalSyntheticLambda9);
        this.mDividerFlingAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                SplitLayout.this.mDividerFlingAnimator = null;
                SplitLayout.this.mParentContainerCallbacks.onSplitLayoutAnimating(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                SplitLayout.this.mInteractionJankMonitor.end(52);
                SplitLayout.this.mDividerFlingAnimator = null;
                SplitLayout.this.mParentContainerCallbacks.onSplitLayoutAnimating(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                SplitLayout.this.mParentContainerCallbacks.onSplitLayoutAnimating(true);
            }
        });
        this.mDividerFlingAnimator.start();
    }

    public void flingDividerToCenter(Runnable runnable) {
        DividerSnapAlgorithm.SnapTarget middleTarget = this.mDividerSnapAlgorithm.getMiddleTarget();
        int i = middleTarget.position;
        int dividerPosition = getDividerPosition();
        Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
        SplitLayout$$ExternalSyntheticLambda1 splitLayout$$ExternalSyntheticLambda1 = new SplitLayout$$ExternalSyntheticLambda1();
        splitLayout$$ExternalSyntheticLambda1.f$0 = this;
        splitLayout$$ExternalSyntheticLambda1.f$1 = i;
        splitLayout$$ExternalSyntheticLambda1.f$2 = middleTarget;
        splitLayout$$ExternalSyntheticLambda1.f$3 = runnable;
        VarHandle.storeStoreFence();
        flingDividerPosition(dividerPosition, i, 450, interpolator, splitLayout$$ExternalSyntheticLambda1);
    }

    public void flingDividerToDismiss(boolean z, int i, WindowContainerTransaction windowContainerTransaction) {
        DividerSnapAlgorithm dividerSnapAlgorithm = this.mDividerSnapAlgorithm;
        int i2 = z ? dividerSnapAlgorithm.getDismissEndTarget().position : dividerSnapAlgorithm.getDismissStartTarget().position;
        int dividerPosition = getDividerPosition();
        Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
        SplitLayout$$ExternalSyntheticLambda8 splitLayout$$ExternalSyntheticLambda8 = new SplitLayout$$ExternalSyntheticLambda8();
        splitLayout$$ExternalSyntheticLambda8.f$0 = this;
        splitLayout$$ExternalSyntheticLambda8.f$1 = z;
        splitLayout$$ExternalSyntheticLambda8.f$2 = i;
        splitLayout$$ExternalSyntheticLambda8.f$3 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        flingDividerPosition(dividerPosition, i2, 450, interpolator, splitLayout$$ExternalSyntheticLambda8);
    }

    /* renamed from: flingDividerToOtherSide, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$populateTouchZones$1(@SplitScreenConstants.PersistentSnapPosition int i) {
        if (this.mDividerFlingAnimator != null) {
            return;
        }
        this.mSplitState.set(100);
        if (i == 3) {
            snapToTarget(this.mDividerPosition, this.mDividerSnapAlgorithm.getFirstSplitTarget(), 500, Interpolators.EMPHASIZED);
        } else {
            if (i != 4) {
                return;
            }
            snapToTarget(this.mDividerPosition, this.mDividerSnapAlgorithm.getLastSplitTarget(), 500, Interpolators.EMPHASIZED);
        }
    }

    public Rect getBottomRightBounds() {
        return (Rect) this.mStageBounds.getLast();
    }

    public Rect getBottomRightContentBounds() {
        return (Rect) this.mContentBounds.getLast();
    }

    public Rect getBottomRightRefBounds() {
        Rect bottomRightBounds = getBottomRightBounds();
        Rect rect = this.mRootBounds;
        bottomRightBounds.offset(-rect.left, -rect.top);
        return bottomRightBounds;
    }

    public int getDisplayHeight() {
        return this.mRootBounds.height();
    }

    public int getDisplayWidth() {
        return this.mRootBounds.width();
    }

    public Rect getDividerBounds() {
        return new Rect(this.mDividerBounds);
    }

    public SurfaceControl getDividerLeash() {
        SplitWindowManager splitWindowManager = this.mSplitWindowManager;
        if (splitWindowManager == null) {
            return null;
        }
        return splitWindowManager.getSurfaceControl();
    }

    public void getDividerLeashBounds(Rect rect) {
        getRefDividerBounds(rect);
        SplitWindowManager splitWindowManager = this.mSplitWindowManager;
        if (splitWindowManager != null) {
            int windowExpansion = splitWindowManager.getWindowExpansion() / 2;
            boolean z = this.mIsLeftRightSplit;
            int i = z ? windowExpansion : 0;
            if (z) {
                windowExpansion = 0;
            }
            rect.left -= i;
            rect.top -= windowExpansion;
            rect.right += i;
            rect.bottom += windowExpansion;
        }
    }

    public int getDividerPosition() {
        return this.mDividerPosition;
    }

    public float getDividerPositionAsFraction() {
        float f;
        int displayHeight;
        if (this.mIsLeftRightSplit) {
            f = (getTopLeftBounds().right + getBottomRightBounds().left) / 2.0f;
            displayHeight = getDisplayWidth();
        } else {
            f = (getTopLeftBounds().bottom + getBottomRightBounds().top) / 2.0f;
            displayHeight = getDisplayHeight();
        }
        return Math.min(1.0f, Math.max(0.0f, f / displayHeight));
    }

    public MSDLPlayer getHapticPlayer() {
        return this.mMSDLPlayer;
    }

    @VisibleForTesting
    public DisplayImeController.ImePositionProcessor getImePositionProcessor() {
        return this.mImePositionProcessor;
    }

    public void getInvisibleBounds(Rect rect) {
        rect.set(this.mInvisibleBounds);
    }

    public Rect getRefDividerBounds() {
        Rect dividerBounds = getDividerBounds();
        Rect rect = this.mRootBounds;
        dividerBounds.offset(-rect.left, -rect.top);
        return dividerBounds;
    }

    public Rect getRootBounds() {
        return new Rect(this.mRootBounds);
    }

    public void getStageBounds(Rect rect, Rect rect2) {
        copyTopLeftBounds(rect);
        copyBottomRightBounds(rect2);
    }

    public Rect getTopLeftBounds() {
        return (Rect) this.mStageBounds.getFirst();
    }

    public Rect getTopLeftContentBounds() {
        return (Rect) this.mContentBounds.getFirst();
    }

    public Rect getTopLeftRefBounds() {
        Rect topLeftBounds = getTopLeftBounds();
        Rect rect = this.mRootBounds;
        topLeftBounds.offset(-rect.left, -rect.top);
        return topLeftBounds;
    }

    public void init() {
        if (this.mInitialized) {
            return;
        }
        this.mInitialized = true;
        this.mSplitWindowManager.init(this, this.mInsetsState, false, this.mDesktopState);
        populateTouchZones();
        this.mDisplayImeController.addPositionProcessor(this.mImePositionProcessor);
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public void insetsChanged(InsetsState insetsState) {
        this.mInsetsState.set(insetsState);
        if (this.mInitialized) {
            this.mStatusBarHider.onInsetsChanged(insetsState, this.mRootBounds);
            if (this.mFreezeDividerWindow) {
                return;
            }
            Insets insetsCalculatePinnedTaskbarInsets = calculatePinnedTaskbarInsets(insetsState);
            if (!this.mPinnedTaskbarInsets.equals(insetsCalculatePinnedTaskbarInsets)) {
                this.mPinnedTaskbarInsets = insetsCalculatePinnedTaskbarInsets;
                updateLayouts();
                DividerSnapAlgorithm.SnapTarget snapTargetFindSnapTarget = findSnapTarget(this.mDividerPosition, 0.0f, false);
                int i = snapTargetFindSnapTarget.position;
                int i2 = this.mDividerPosition;
                if (i != i2) {
                    snapToTarget(i2, snapTargetFindSnapTarget, 300, InsetsController.RESIZE_INTERPOLATOR);
                }
            }
            this.mSplitWindowManager.onInsetsChanged(insetsState);
        }
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
        if (this.mInsetsState.equals(insetsState)) {
            return;
        }
        insetsChanged(insetsState);
    }

    public boolean isCurrentlyDividerFlinging() {
        ValueAnimator valueAnimator = this.mDividerFlingAnimator;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public boolean isCurrentlySwapping() {
        AnimatorSet animatorSet = this.mSwapAnimator;
        return animatorSet != null && animatorSet.isRunning();
    }

    public boolean isLeftRightSplit() {
        return this.mIsLeftRightSplit;
    }

    public void onDoubleTappedDivider() {
        if (isCurrentlySwapping()) {
            return;
        }
        this.mSplitLayoutHandler.onDoubleTappedDivider();
    }

    public void onDraggingCancelled() {
        this.mInteractionJankMonitor.cancel(52);
    }

    public void onStartDragging() {
        this.mInteractionJankMonitor.begin(getDividerLeash(), this.mContext, this.mHandler, 52);
    }

    public void playSwapAnimation(SurfaceControl.Transaction transaction, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, final Consumer<Rect> consumer) {
        final Rect displayStableInsets = getDisplayStableInsets(this.mContext);
        boolean z = this.mIsLeftRightSplit;
        displayStableInsets.set(z ? displayStableInsets.left : 0, z ? 0 : displayStableInsets.top, z ? displayStableInsets.right : 0, z ? 0 : displayStableInsets.bottom);
        boolean z2 = (displayStableInsets.left == 0 && displayStableInsets.top == 0 && displayStableInsets.right == 0 && displayStableInsets.bottom == 0) ? false : true;
        final int i = this.mDividerSnapAlgorithm.calculateNonDismissingSnapTarget((this.mIsLeftRightSplit ? getTopLeftBounds().left : getTopLeftBounds().top) + (this.mIsLeftRightSplit ? getBottomRightBounds().width() : getBottomRightBounds().height())).position;
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        updateBounds(i, rect2, rect, rect3, false);
        Rect rect4 = this.mRootBounds;
        rect.offset(-rect4.left, -rect4.top);
        Rect rect5 = this.mRootBounds;
        rect2.offset(-rect5.left, -rect5.top);
        Rect rect6 = this.mRootBounds;
        rect3.offset(-rect6.left, -rect6.top);
        Rect rect7 = new Rect();
        getDividerLeashBounds(rect7);
        Rect rect8 = new Rect(rect3);
        SplitWindowManager splitWindowManager = this.mSplitWindowManager;
        if (splitWindowManager != null) {
            int windowExpansion = splitWindowManager.getWindowExpansion() / 2;
            boolean z3 = this.mIsLeftRightSplit;
            int i2 = z3 ? windowExpansion : 0;
            if (z3) {
                windowExpansion = 0;
            }
            rect8.left -= i2;
            rect8.top -= windowExpansion;
            rect8.right += i2;
            rect8.bottom += windowExpansion;
        }
        ValueAnimator valueAnimatorMoveSurface = moveSurface(transaction, stageTaskListener, getTopLeftRefBounds(), rect, -displayStableInsets.left, -displayStableInsets.top, true, true, z2);
        ValueAnimator valueAnimatorMoveSurface2 = moveSurface(transaction, stageTaskListener2, getBottomRightRefBounds(), rect2, displayStableInsets.left, displayStableInsets.top, true, false, z2);
        ValueAnimator valueAnimatorMoveSurface3 = moveSurface(transaction, null, rect7, rect8, 0.0f, 0.0f, false, false, false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.mSwapAnimator = animatorSet;
        animatorSet.playTogether(valueAnimatorMoveSurface, valueAnimatorMoveSurface2, valueAnimatorMoveSurface3);
        this.mSwapAnimator.setDuration(500L);
        this.mSwapAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.SplitLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                SplitLayout.this.mInteractionJankMonitor.cancel(82);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SplitLayout.this.mDividerPosition = i;
                SplitLayout splitLayout = SplitLayout.this;
                splitLayout.updateBounds(splitLayout.mDividerPosition);
                consumer.accept(displayStableInsets);
                SplitLayout.this.mInteractionJankMonitor.end(82);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SplitLayout.this.mInteractionJankMonitor.begin(SplitLayout.this.getDividerLeash(), SplitLayout.this.mContext, SplitLayout.this.mHandler, 82);
            }
        });
        this.mSwapAnimator.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void populateTouchZones() {
        /*
            r6 = this;
            java.util.List<com.android.wm.shell.common.split.OffscreenTouchZone> r0 = r6.mOffscreenTouchZones
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb
            r6.removeTouchZones()
        Lb:
            com.android.wm.shell.common.split.SplitState r0 = r6.mSplitState
            int r0 = r0.get()
            int r1 = r6.calculateCurrentSnapPosition()
            if (r0 == r1) goto L3c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SplitState is "
            r1.<init>(r2)
            com.android.wm.shell.common.split.SplitState r2 = r6.mSplitState
            int r2 = r2.get()
            r1.append(r2)
            java.lang.String r2 = ", expected "
            r1.append(r2)
            int r2 = r6.calculateCurrentSnapPosition()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "SplitLayout"
            android.util.Log.wtf(r2, r1)
        L3c:
            r1 = 3
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L62
            r1 = 4
            if (r0 == r1) goto L4b
            r1 = 6
            if (r0 == r1) goto L62
            r1 = 7
            if (r0 == r1) goto L4b
            goto L78
        L4b:
            java.util.List<com.android.wm.shell.common.split.OffscreenTouchZone> r1 = r6.mOffscreenTouchZones
            com.android.wm.shell.common.split.OffscreenTouchZone r4 = new com.android.wm.shell.common.split.OffscreenTouchZone
            com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda5 r5 = new com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda5
            r5.<init>(r3)
            r5.f$0 = r6
            r5.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.<init>(r2, r5)
            r1.add(r4)
            goto L78
        L62:
            java.util.List<com.android.wm.shell.common.split.OffscreenTouchZone> r1 = r6.mOffscreenTouchZones
            com.android.wm.shell.common.split.OffscreenTouchZone r4 = new com.android.wm.shell.common.split.OffscreenTouchZone
            com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda5 r5 = new com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda5
            r5.<init>(r2)
            r5.f$0 = r6
            r5.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.<init>(r3, r5)
            r1.add(r4)
        L78:
            java.util.List<com.android.wm.shell.common.split.OffscreenTouchZone> r0 = r6.mOffscreenTouchZones
            com.android.wm.shell.common.split.SplitWindowManager$ParentContainerCallbacks r6 = r6.mParentContainerCallbacks
            java.util.Objects.requireNonNull(r6)
            com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda7 r1 = new com.android.wm.shell.common.split.SplitLayout$$ExternalSyntheticLambda7
            r1.<init>(r3)
            r1.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.forEach(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.SplitLayout.populateTouchZones():void");
    }

    public void release(SurfaceControl.Transaction transaction) {
        if (this.mInitialized) {
            this.mInitialized = false;
            this.mSplitWindowManager.release(transaction);
            removeTouchZones();
            this.mDisplayImeController.removePositionProcessor(this.mImePositionProcessor);
            this.mImePositionProcessor.reset();
            ValueAnimator valueAnimator = this.mDividerFlingAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            resetDividerPosition();
        }
    }

    public void removeTouchZones() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        List<OffscreenTouchZone> list = this.mOffscreenTouchZones;
        SplitLayout$$ExternalSyntheticLambda7 splitLayout$$ExternalSyntheticLambda7 = new SplitLayout$$ExternalSyntheticLambda7(1);
        splitLayout$$ExternalSyntheticLambda7.f$0 = transaction;
        VarHandle.storeStoreFence();
        list.forEach(splitLayout$$ExternalSyntheticLambda7);
        transaction.apply();
        this.mOffscreenTouchZones.clear();
    }

    public void resetDividerPosition() {
        int i = this.mDividerSnapAlgorithm.getMiddleTarget().position;
        this.mDividerPosition = i;
        updateBounds(i);
        this.mWinToken1 = null;
        this.mWinToken2 = null;
        getTopLeftContentBounds().setEmpty();
        getBottomRightContentBounds().setEmpty();
    }

    public void rotateTo(int i) {
        boolean z = (((i - this.mRotation) + 4) % 4) % 2 != 0;
        this.mRotation = i;
        Rect rect = new Rect(this.mRootBounds);
        if (z) {
            Rect rect2 = this.mRootBounds;
            rect.set(rect2.top, rect2.left, rect2.bottom, rect2.right);
        }
        boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(this.mAllowLeftRightSplitInPortrait, this.mIsLargeScreen, this.mRootBounds.width() >= this.mRootBounds.height(), 0);
        this.mTempRect.set(this.mRootBounds);
        this.mRootBounds.set(rect);
        boolean zIsLeftRightSplit2 = SplitScreenUtils.isLeftRightSplit(this.mAllowLeftRightSplitInPortrait, this.mIsLargeScreen, this.mRootBounds.width() >= this.mRootBounds.height(), 0);
        this.mIsLeftRightSplit = zIsLeftRightSplit2;
        this.mStatusBarHider.onLeftRightSplitUpdated(zIsLeftRightSplit2);
        updateLayouts();
        initDividerPosition(this.mTempRect, zIsLeftRightSplit);
    }

    public void setDivideRatio(@SplitScreenConstants.PersistentSnapPosition int i) {
        DividerSnapAlgorithm.SnapTarget snapTargetFindSnapTarget = this.mDividerSnapAlgorithm.findSnapTarget(i);
        setDividerPosition(snapTargetFindSnapTarget != null ? snapTargetFindSnapTarget.position : this.mDividerSnapAlgorithm.getMiddleTarget().position, false);
    }

    public void setDividerAtBorder(boolean z) {
        DividerSnapAlgorithm dividerSnapAlgorithm = this.mDividerSnapAlgorithm;
        setDividerPosition(z ? dividerSnapAlgorithm.getDismissStartTarget().position : dividerSnapAlgorithm.getDismissEndTarget().position, false);
    }

    public void setDividerInteractive(boolean z, boolean z2, String str) {
        this.mSplitWindowManager.setInteractive(z, z2, str);
    }

    public void setDividerPosition(int i, boolean z) {
        this.mDividerPosition = i;
        updateBounds(i);
        if (z) {
            this.mSplitLayoutHandler.onLayoutSizeChanged(this);
        }
    }

    public void setFreezeDividerWindow(boolean z) {
        this.mFreezeDividerWindow = z;
    }

    @VisibleForTesting
    public void setRecentsAnimating(boolean z) {
        this.mRecentsAnimating = z;
    }

    public void setTaskBounds(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect) {
        windowContainerTransaction.setBounds(runningTaskInfo.token, rect);
        windowContainerTransaction.setSmallestScreenWidthDp(runningTaskInfo.token, getSmallestWidthDp(rect));
        WindowContainerToken windowContainerToken = runningTaskInfo.token;
        Configuration configuration = runningTaskInfo.configuration;
        windowContainerTransaction.setScreenSizeDp(windowContainerToken, configuration.screenWidthDp, configuration.screenHeightDp);
    }

    public void snapToTarget(int i, DividerSnapAlgorithm.SnapTarget snapTarget, int i2, Interpolator interpolator) {
        this.mSplitState.setAnimatingToState(snapTarget.snapPosition);
        int i3 = snapTarget.snapPosition;
        if (i3 == 11) {
            int i4 = snapTarget.position;
            SplitLayout$$ExternalSyntheticLambda2 splitLayout$$ExternalSyntheticLambda2 = new SplitLayout$$ExternalSyntheticLambda2(0);
            splitLayout$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            flingDividerPosition(i, i4, i2, interpolator, splitLayout$$ExternalSyntheticLambda2);
            return;
        }
        int i5 = snapTarget.position;
        if (i3 == 12) {
            SplitLayout$$ExternalSyntheticLambda2 splitLayout$$ExternalSyntheticLambda22 = new SplitLayout$$ExternalSyntheticLambda2(1);
            splitLayout$$ExternalSyntheticLambda22.f$0 = this;
            VarHandle.storeStoreFence();
            flingDividerPosition(i, i5, i2, interpolator, splitLayout$$ExternalSyntheticLambda22);
            return;
        }
        SplitLayout$$ExternalSyntheticLambda4 splitLayout$$ExternalSyntheticLambda4 = new SplitLayout$$ExternalSyntheticLambda4();
        splitLayout$$ExternalSyntheticLambda4.f$0 = this;
        splitLayout$$ExternalSyntheticLambda4.f$1 = snapTarget;
        VarHandle.storeStoreFence();
        flingDividerPosition(i, i5, i2, interpolator, splitLayout$$ExternalSyntheticLambda4);
    }

    public void update(SurfaceControl.Transaction transaction, boolean z) {
        if (!this.mInitialized) {
            init();
            return;
        }
        this.mSplitWindowManager.release(transaction);
        if (z) {
            this.mImePositionProcessor.reset();
        }
        this.mSplitWindowManager.init(this, this.mInsetsState, true, this.mDesktopState);
        populateTouchZones();
        this.mSplitLayoutHandler.onLayoutPositionChanging(this);
    }

    public boolean updateConfiguration(Configuration configuration, int i) throws Resources.NotFoundException {
        int rotation = configuration.windowConfiguration.getRotation();
        Rect bounds = configuration.windowConfiguration.getBounds();
        int i2 = configuration.orientation;
        int i3 = configuration.densityDpi;
        int i4 = configuration.uiMode;
        boolean z = this.mIsLeftRightSplit;
        int displayId = this.mContext.getDisplayId();
        boolean z2 = false;
        if (this.mOrientation == i2 && this.mRotation == rotation && this.mDensity == i3 && this.mUiMode == i4 && this.mRootBounds.equals(bounds) && displayId == i) {
            return false;
        }
        Context contextCreateConfigurationContext = (this.mDisplayController.getDisplayContext(i) != null ? this.mDisplayController.getDisplayContext(i) : this.mContext).createConfigurationContext(configuration);
        this.mContext = contextCreateConfigurationContext;
        this.mSplitWindowManager.updateDisplayContext(contextCreateConfigurationContext);
        this.mSplitWindowManager.setConfiguration(configuration);
        if (i != displayId) {
            this.mSurfaceEffectPolicy = new ResizingEffectPolicy(i == 0 ? 4 : 2, this);
        }
        this.mOrientation = i2;
        this.mTempRect.set(this.mRootBounds);
        this.mRootBounds.set(bounds);
        this.mRotation = rotation;
        this.mDensity = i3;
        this.mUiMode = i4;
        this.mIsLargeScreen = SplitScreenUtils.isLargeScreen(configuration);
        boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(this.mAllowLeftRightSplitInPortrait, configuration, i);
        this.mIsLeftRightSplit = zIsLeftRightSplit;
        this.mStatusBarHider.onLeftRightSplitUpdated(zIsLeftRightSplit);
        SplitStatusBarHider splitStatusBarHider = this.mStatusBarHider;
        if (SplitScreenUtils.isFoldable(this.mContext.getResources()) && !this.mIsLargeScreen) {
            z2 = true;
        }
        splitStatusBarHider.onFoldStateChanged(z2);
        updateLayouts();
        updateDividerConfig(this.mContext);
        initDividerPosition(this.mTempRect, z);
        updateInvisibleRect();
        return true;
    }

    public void updateDividerBounds(int i, boolean z) {
        updateBounds(i);
        SplitLayoutHandler splitLayoutHandler = this.mSplitLayoutHandler;
        Point point = this.mSurfaceEffectPolicy.mRetreatingSideParallax;
        splitLayoutHandler.onLayoutSizeChanging(this, point.x, point.y, z);
    }

    public void updateStateWithCurrentPosition() {
        this.mSplitState.set(calculateCurrentSnapPosition());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes4.dex */
    class ImePositionProcessor implements DisplayImeController.ImePositionProcessor {
        private static final float ADJUSTED_NONFOCUS_DIM = 0.3f;
        private static final float ADJUSTED_SPLIT_FRACTION_MAX = 0.7f;
        private float mDimValue1;
        private float mDimValue2;
        private final int mDisplayId;
        private int mEndImeTop;
        private boolean mHasImeFocus;
        private boolean mImeShown;
        private float mLastDim1;
        private float mLastDim2;
        private int mLastYOffset;
        private int mStartImeTop;
        private float mTargetDim1;
        private float mTargetDim2;
        private int mTargetYOffset;
        private int mYOffsetForIme;

        private ImePositionProcessor(int i) {
            this.mDisplayId = i;
        }

        @SplitScreenConstants.SplitPosition
        private int getImeLayeringTargetPosition() {
            return SplitLayout.this.mSplitLayoutHandler.getSplitItemPosition(SplitLayout.this.mTaskOrganizer.getImeLayeringTarget(this.mDisplayId));
        }

        private float getProgress(int i) {
            return (i - this.mStartImeTop) / (this.mEndImeTop - r0);
        }

        private float getProgressValue(float f, float f2, float f3) {
            return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
        }

        private int getTargetYOffset() {
            return -Math.min(Math.abs(this.mEndImeTop - this.mStartImeTop), (int) Math.max(SplitLayout.this.getTopLeftBounds().bottom - (SplitLayout.this.getTopLeftBounds().height() * 0.3f), 0.0f));
        }

        private void onProgress(float f) {
            if (!SplitLayout.this.mSplitState.currentStateHasOffscreenApps()) {
                this.mDimValue1 = getProgressValue(this.mLastDim1, this.mTargetDim1, f);
                this.mDimValue2 = getProgressValue(this.mLastDim2, this.mTargetDim2, f);
            }
            this.mYOffsetForIme = (int) getProgressValue(this.mLastYOffset, this.mTargetYOffset, f);
        }

        public boolean adjustSurfaceLayoutForIme(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, SurfaceControl surfaceControl4, SurfaceControl surfaceControl5) {
            boolean z;
            boolean z2 = (this.mDimValue1 > 0.001f || this.mDimValue2 > 0.001f) && !SplitLayout.this.mRecentsAnimating;
            if (this.mYOffsetForIme != 0) {
                if (surfaceControl != null) {
                    SplitLayout splitLayout = SplitLayout.this;
                    splitLayout.getDividerLeashBounds(splitLayout.mTempRect);
                    SplitLayout.this.mTempRect.offset(0, this.mYOffsetForIme);
                    transaction.setPosition(surfaceControl, SplitLayout.this.mTempRect.left, SplitLayout.this.mTempRect.top);
                }
                SplitLayout splitLayout2 = SplitLayout.this;
                splitLayout2.copyTopLeftRefBounds(splitLayout2.mTempRect);
                SplitLayout.this.mTempRect.offset(0, this.mYOffsetForIme);
                transaction.setPosition(surfaceControl2, SplitLayout.this.mTempRect.left, SplitLayout.this.mTempRect.top);
                SplitLayout splitLayout3 = SplitLayout.this;
                splitLayout3.copyBottomRightRefBounds(splitLayout3.mTempRect);
                SplitLayout.this.mTempRect.offset(0, this.mYOffsetForIme);
                transaction.setPosition(surfaceControl3, SplitLayout.this.mTempRect.left, SplitLayout.this.mTempRect.top);
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                return z;
            }
            transaction.setAlpha(surfaceControl4, this.mDimValue1).setVisibility(surfaceControl4, this.mDimValue1 > 0.001f);
            transaction.setAlpha(surfaceControl5, this.mDimValue2).setVisibility(surfaceControl5, this.mDimValue2 > 0.001f);
            return true;
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public void onImeControlTargetChanged(int i, boolean z) {
            if (i == this.mDisplayId && !z && this.mImeShown) {
                reset();
                SplitLayout.this.setDividerInteractive(true, true, "onImeControlTargetChanged");
                SplitLayout.this.mSplitLayoutHandler.setLayoutOffsetTarget(0, 0, SplitLayout.this);
                SplitLayout.this.mSplitLayoutHandler.onLayoutPositionChanging(SplitLayout.this);
            }
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public void onImeEndPositioning(int i, boolean z, SurfaceControl.Transaction transaction) {
            if (i != this.mDisplayId || z) {
                return;
            }
            if (this.mHasImeFocus || !this.mImeShown) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, -9149866949618287148L, 3L, Boolean.valueOf(z));
                }
                onProgress(1.0f);
                SplitLayout.this.mSplitLayoutHandler.onLayoutPositionChanging(SplitLayout.this);
                if (this.mImeShown) {
                    return;
                }
                SplitLayout.this.mSplitLayoutHandler.setExcludeImeInsets(false);
            }
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public void onImePositionChanged(int i, int i2, SurfaceControl.Transaction transaction) {
            if (!(i == this.mDisplayId && this.mHasImeFocus) && this.mImeShown) {
                return;
            }
            onProgress(getProgress(i2));
            SplitLayout.this.mSplitLayoutHandler.onLayoutPositionChanging(SplitLayout.this);
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public void onImeRequested(int i, boolean z) {
            if (i != this.mDisplayId) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 5053966275353325823L, 3L, Boolean.valueOf(z));
            }
            SplitLayout.this.mSplitLayoutHandler.setExcludeImeInsets(true);
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2, SurfaceControl.Transaction transaction) {
            if (i == this.mDisplayId && SplitLayout.this.mInitialized) {
                int imeLayeringTargetPosition = getImeLayeringTargetPosition();
                boolean z3 = imeLayeringTargetPosition != -1;
                this.mHasImeFocus = z3;
                if (z3 || !z) {
                    this.mStartImeTop = z ? i2 : i3;
                    this.mEndImeTop = z ? i3 : i2;
                    this.mImeShown = z;
                    this.mLastDim1 = this.mDimValue1;
                    float f = 0.0f;
                    this.mTargetDim1 = (imeLayeringTargetPosition == 1 && z && SplitLayout.this.mDimNonImeSide) ? 0.3f : 0.0f;
                    this.mLastDim2 = this.mDimValue2;
                    if (imeLayeringTargetPosition == 0 && this.mImeShown && SplitLayout.this.mDimNonImeSide) {
                        f = 0.3f;
                    }
                    this.mTargetDim2 = f;
                    this.mLastYOffset = this.mYOffsetForIme;
                    int targetYOffset = (imeLayeringTargetPosition != 1 || z2 || SplitLayout.this.mIsLeftRightSplit || !this.mImeShown) ? 0 : getTargetYOffset();
                    this.mTargetYOffset = targetYOffset;
                    int i4 = this.mLastYOffset;
                    if (targetYOffset != i4) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[0]) {
                            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 506703508172978242L, 5L, Long.valueOf(i4), Long.valueOf(targetYOffset));
                        }
                        SplitLayout.this.mSplitLayoutHandler.setLayoutOffsetTarget(0, this.mTargetYOffset, SplitLayout.this);
                    }
                    SplitLayout.this.setDividerInteractive((this.mImeShown && this.mHasImeFocus && !z2) ? false : true, true, "onImeStartPositioning");
                    if (this.mImeShown) {
                        SplitLayout.this.mSplitLayoutHandler.setExcludeImeInsets(false);
                    }
                    if (this.mTargetYOffset != this.mLastYOffset) {
                        return 1;
                    }
                }
            }
            return 0;
        }

        public void reset() {
            this.mHasImeFocus = false;
            this.mImeShown = false;
            this.mTargetYOffset = 0;
            this.mLastYOffset = 0;
            this.mYOffsetForIme = 0;
            this.mTargetDim1 = 0.0f;
            this.mLastDim1 = 0.0f;
            this.mDimValue1 = 0.0f;
            this.mTargetDim2 = 0.0f;
            this.mLastDim2 = 0.0f;
            this.mDimValue2 = 0.0f;
        }

        public /* synthetic */ ImePositionProcessor(int i, int i2, SplitLayout splitLayout) {
            this(i);
        }
    }

    public void getDividerBounds(Rect rect) {
        rect.set(this.mDividerBounds);
    }

    public void getRefDividerBounds(Rect rect) {
        getDividerBounds(rect);
        Rect rect2 = this.mRootBounds;
        rect.offset(-rect2.left, -rect2.top);
    }

    public void release() {
        release(null);
    }

    public void snapToTarget(int i, DividerSnapAlgorithm.SnapTarget snapTarget) {
        snapToTarget(i, snapTarget, 250, Interpolators.FAST_OUT_SLOW_IN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBounds(int i) {
        updateBounds(i, getTopLeftBounds(), getBottomRightBounds(), this.mDividerBounds, true);
    }
}

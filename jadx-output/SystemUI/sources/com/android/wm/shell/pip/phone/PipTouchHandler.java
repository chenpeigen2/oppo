package com.android.wm.shell.pip.phone;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.provider.DeviceConfig;
import android.util.Size;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.SchedUtil;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDoubleTapHelper;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.SizeSpecSource;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipTouchHandler {
    private static final float DEFAULT_STASH_VELOCITY_THRESHOLD = 18000.0f;
    private static final String TAG = "PipTouchHandler";
    private final AccessibilityManager mAccessibilityManager;
    private int mBottomOffsetBufferPx;
    private final PipAccessibilityInteractionConnection mConnection;
    private final Context mContext;
    private int mDisplayRotation;
    private boolean mEnableResize;
    private final FloatingContentCoordinator mFloatingContentCoordinator;
    private PipTouchGesture mGesture;
    private int mImeHeight;
    private int mImeOffset;
    private boolean mIsImeShowing;
    private boolean mIsShelfShowing;
    private final ShellExecutor mMainExecutor;
    private final PhonePipMenuController mMenuController;
    private PipMotionHelper mMotionHelper;
    private int mMovementBoundsExtraOffsets;
    private boolean mMovementWithinDismiss;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;

    @NonNull
    private final PipBoundsState mPipBoundsState;
    private final PipDismissTargetHandler mPipDismissTargetHandler;

    @Nullable
    private final PipPerfHintController mPipPerfHintController;
    private PipResizeGestureHandler mPipResizeGestureHandler;
    private final PipTaskOrganizer mPipTaskOrganizer;
    private final PipUiEventLogger mPipUiEventLogger;
    private boolean mSendingHoverAccessibilityEvents;
    private int mShelfHeight;

    @NonNull
    private final SizeSpecSource mSizeSpecSource;
    private float mStashVelocityThreshold;
    private final PipTouchState mTouchState;
    private boolean mEnableStash = true;
    private final Rect mInsetBounds = new Rect();
    private int mDeferResizeToNormalBoundsUntilRotation = -1;
    private int mMenuState = 0;
    private float mSavedSnapFraction = -1.0f;
    private final Rect mTmpBounds = new Rect();

    @SuppressLint({"InflateParams"})
    public PipTouchHandler(Context context, ShellInit shellInit, PhonePipMenuController phonePipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, @NonNull PipBoundsState pipBoundsState, @NonNull SizeSpecSource sizeSpecSource, PipTaskOrganizer pipTaskOrganizer, PipMotionHelper pipMotionHelper, FloatingContentCoordinator floatingContentCoordinator, PipUiEventLogger pipUiEventLogger, ShellExecutor shellExecutor, Optional<PipPerfHintController> optional) {
        int i = 1;
        int i2 = 0;
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        PipPerfHintController pipPerfHintControllerOrElse = optional.orElse(null);
        this.mPipPerfHintController = pipPerfHintControllerOrElse;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipBoundsState = pipBoundsState;
        this.mSizeSpecSource = sizeSpecSource;
        this.mPipTaskOrganizer = pipTaskOrganizer;
        this.mMenuController = phonePipMenuController;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        phonePipMenuController.addListener(new PipMenuListener(this, i2));
        this.mGesture = new DefaultPipTouchGesture(this, i2);
        this.mMotionHelper = pipMotionHelper;
        PipDismissTargetHandler pipDismissTargetHandler = new PipDismissTargetHandler(context, pipUiEventLogger, pipMotionHelper, shellExecutor);
        this.mPipDismissTargetHandler = pipDismissTargetHandler;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        PipTouchHandler$$ExternalSyntheticLambda0 pipTouchHandler$$ExternalSyntheticLambda0 = new PipTouchHandler$$ExternalSyntheticLambda0(i2);
        pipTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        PipTouchHandler$$ExternalSyntheticLambda1 pipTouchHandler$$ExternalSyntheticLambda1 = new PipTouchHandler$$ExternalSyntheticLambda1(i2);
        pipTouchHandler$$ExternalSyntheticLambda1.f$0 = phonePipMenuController;
        VarHandle.storeStoreFence();
        PipTouchState pipTouchState = new PipTouchState(viewConfiguration, pipTouchHandler$$ExternalSyntheticLambda0, pipTouchHandler$$ExternalSyntheticLambda1, shellExecutor);
        this.mTouchState = pipTouchState;
        PipMotionHelper pipMotionHelper2 = this.mMotionHelper;
        PipTouchHandler$$ExternalSyntheticLambda2 pipTouchHandler$$ExternalSyntheticLambda2 = new PipTouchHandler$$ExternalSyntheticLambda2();
        pipTouchHandler$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        PipTouchHandler$$ExternalSyntheticLambda0 pipTouchHandler$$ExternalSyntheticLambda02 = new PipTouchHandler$$ExternalSyntheticLambda0(i);
        pipTouchHandler$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPipResizeGestureHandler = new PipResizeGestureHandler(context, pipBoundsAlgorithm, pipBoundsState, pipMotionHelper2, pipTouchState, pipTaskOrganizer, pipDismissTargetHandler, pipTouchHandler$$ExternalSyntheticLambda2, pipTouchHandler$$ExternalSyntheticLambda02, pipUiEventLogger, phonePipMenuController, shellExecutor, pipPerfHintControllerOrElse);
        PipMotionHelper pipMotionHelper3 = this.mMotionHelper;
        PipSnapAlgorithm snapAlgorithm = pipBoundsAlgorithm.getSnapAlgorithm();
        PipTouchHandler$$ExternalSyntheticLambda4 pipTouchHandler$$ExternalSyntheticLambda4 = new PipTouchHandler$$ExternalSyntheticLambda4();
        pipTouchHandler$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        PipTouchHandler$$ExternalSyntheticLambda0 pipTouchHandler$$ExternalSyntheticLambda03 = new PipTouchHandler$$ExternalSyntheticLambda0(i);
        pipTouchHandler$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        PipTouchHandler$$ExternalSyntheticLambda0 pipTouchHandler$$ExternalSyntheticLambda04 = new PipTouchHandler$$ExternalSyntheticLambda0(2);
        pipTouchHandler$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mConnection = new PipAccessibilityInteractionConnection(context, pipBoundsState, pipMotionHelper3, pipTaskOrganizer, snapAlgorithm, pipTouchHandler$$ExternalSyntheticLambda4, pipTouchHandler$$ExternalSyntheticLambda03, pipTouchHandler$$ExternalSyntheticLambda04, shellExecutor);
        PipTouchHandler$$ExternalSyntheticLambda6 pipTouchHandler$$ExternalSyntheticLambda6 = new PipTouchHandler$$ExternalSyntheticLambda6(0);
        pipTouchHandler$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.addOnAspectRatioChangedCallback(pipTouchHandler$$ExternalSyntheticLambda6);
        if (PipFlags.isPip2ExperimentEnabled()) {
            return;
        }
        PipTouchHandler$$ExternalSyntheticLambda0 pipTouchHandler$$ExternalSyntheticLambda05 = new PipTouchHandler$$ExternalSyntheticLambda0(3);
        pipTouchHandler$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipTouchHandler$$ExternalSyntheticLambda05, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToMaximizedState(Runnable runnable) {
        Rect rect = new Rect();
        Rect rect2 = new Rect(0, 0, this.mPipBoundsState.getMaxSize().x, this.mPipBoundsState.getMaxSize().y);
        this.mPipBoundsAlgorithm.getMovementBounds(rect2, this.mInsetBounds, rect, this.mIsImeShowing ? this.mImeHeight : 0);
        this.mSavedSnapFraction = this.mMotionHelper.animateToExpandedState(rect2, this.mPipBoundsState.getMovementBounds(), rect, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToNormalSize(Runnable runnable) {
        this.mPipResizeGestureHandler.setUserResizeBounds(this.mPipBoundsState.getBounds());
        Size estimatedMinMenuSize = this.mMenuController.getEstimatedMinMenuSize();
        Rect normalBounds = this.mPipBoundsState.getNormalBounds();
        float aspectRatio = this.mPipBoundsState.getAspectRatio();
        if (!this.mPipBoundsAlgorithm.checkBoundsAspectRatio(normalBounds, aspectRatio)) {
            LogUtil.d(TAG, "normalBounds dismatch ratio, normalBounds = " + normalBounds + "pipRatio = " + aspectRatio);
            normalBounds = this.mPipBoundsAlgorithm.getNormalBounds();
        }
        Rect rectAdjustNormalBoundsToFitMenu = this.mPipBoundsAlgorithm.adjustNormalBoundsToFitMenu(normalBounds, estimatedMinMenuSize);
        Rect rect = new Rect();
        this.mPipBoundsAlgorithm.getMovementBounds(rectAdjustNormalBoundsToFitMenu, this.mInsetBounds, rect, this.mIsImeShowing ? this.mImeHeight : 0);
        this.mSavedSnapFraction = this.mMotionHelper.animateToExpandedState(rectAdjustNormalBoundsToFitMenu, this.mPipBoundsState.getMovementBounds(), rect, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToUnStashedState() {
        Rect bounds = this.mPipBoundsState.getBounds();
        boolean z = bounds.left < this.mPipBoundsState.getDisplayBounds().left;
        Rect rect = new Rect(0, bounds.top, 0, bounds.bottom);
        Rect rect2 = this.mInsetBounds;
        rect.left = z ? rect2.left : rect2.right - bounds.width();
        Rect rect3 = this.mInsetBounds;
        rect.right = z ? bounds.width() + rect3.left : rect3.right;
        this.mMotionHelper.animateToUnStashedBounds(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToUnexpandedState(Rect rect) {
        LogUtil.d(TAG, "animateToUnexpandedState: restoreBounds" + rect);
        if (rect.width() == 0 || rect.height() == 0) {
            rect = this.mPipBoundsState.getNormalBounds();
        }
        Rect rect2 = rect;
        Rect rect3 = new Rect();
        this.mPipBoundsAlgorithm.getMovementBounds(rect2, this.mInsetBounds, rect3, this.mIsImeShowing ? this.mImeHeight : 0);
        this.mMotionHelper.animateToUnexpandedState(rect2, this.mSavedSnapFraction, rect3, this.mPipBoundsState.getMovementBounds(), false);
        this.mSavedSnapFraction = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getMovementBounds(Rect rect) {
        Rect rect2 = new Rect();
        this.mPipBoundsAlgorithm.getMovementBounds(rect, this.mInsetBounds, rect2, this.mIsImeShowing ? this.mImeHeight : 0);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (this.mPipBoundsState.isStashed()) {
            animateToUnStashedState();
            this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_UNSTASHED);
            this.mPipBoundsState.setStashed(0);
            return;
        }
        Rect bounds = this.mPipBoundsState.getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            LogUtil.d(TAG, "PipTouchState, bounds= " + bounds + ", normalBounds= " + this.mPipBoundsState.getNormalBounds());
            PipBoundsState pipBoundsState = this.mPipBoundsState;
            pipBoundsState.setBounds(pipBoundsState.getNormalBounds());
        }
        if (this.mPipTaskOrganizer.isWaittingForFixedRotation()) {
            LogUtil.d(TAG, "PipTouchState, PIP waitting for fixed rotation.");
        } else {
            this.mMenuController.showMenuWithPossibleDelay(1, this.mPipBoundsState.getBounds(), true, willResizeMenu());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$1(DeviceConfig.Properties properties) {
        if (properties.getKeyset().contains("pip_stashing")) {
            this.mEnableStash = properties.getBoolean("pip_stashing", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$2(DeviceConfig.Properties properties) {
        if (properties.getKeyset().contains("pip_velocity_threshold")) {
            this.mStashVelocityThreshold = properties.getFloat("pip_velocity_threshold", DEFAULT_STASH_VELOCITY_THRESHOLD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAccessibilityShowMenu() {
        this.mMenuController.showMenu(1, this.mPipBoundsState.getBounds(), true, willResizeMenu());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPipMenuStateChangeStart(int i, boolean z, Runnable runnable) {
        int rotation;
        int i2 = this.mMenuState;
        if (i2 != i || z) {
            if (i == 1 && i2 != 1) {
                if (z) {
                    animateToNormalSize(runnable);
                }
            } else if (i == 0 && i2 == 1) {
                if (!z || this.mPipResizeGestureHandler.isResizing()) {
                    this.mSavedSnapFraction = -1.0f;
                    return;
                }
                if (this.mDeferResizeToNormalBoundsUntilRotation == -1 && this.mDisplayRotation != (rotation = this.mContext.getDisplay().getRotation())) {
                    this.mDeferResizeToNormalBoundsUntilRotation = rotation;
                }
                if (this.mDeferResizeToNormalBoundsUntilRotation == -1) {
                    animateToUnexpandedState(getUserResizeBounds());
                }
            }
        }
    }

    private void reloadResources() {
        Resources resources = this.mContext.getResources();
        this.mBottomOffsetBufferPx = resources.getDimensionPixelSize(R.dimen.pip_bottom_offset_buffer);
        this.mImeOffset = resources.getDimensionPixelSize(R.dimen.pip_ime_offset);
        this.mPipDismissTargetHandler.updateMagneticTargetSize();
    }

    private void sendAccessibilityHoverEvent(int i) {
        if (this.mAccessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
            accessibilityEventObtain.setImportantForAccessibility(true);
            accessibilityEventObtain.setSourceNodeId(AccessibilityNodeInfo.ROOT_NODE_ID);
            accessibilityEventObtain.setWindowId(-3);
            this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMenuState(int i) {
        this.mMenuState = i;
        updateMovementBounds();
        onRegistrationChanged(i == 0);
        if (i == 0) {
            this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_HIDE_MENU);
        } else if (i == 1) {
            this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_SHOW_MENU);
        }
    }

    private void setSystemUIThreadUx(boolean z) {
        SchedUtil.optimizeRenderThread(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMovementBounds() {
        this.mPipBoundsAlgorithm.getMovementBounds(this.mPipBoundsState.getBounds(), this.mInsetBounds, this.mPipBoundsState.getMovementBounds(), this.mIsImeShowing ? this.mImeHeight : 0);
        this.mMotionHelper.onMovementBoundsChanged();
    }

    private void updatePinchResizeSizeConstraints(float f) {
        this.mPipBoundsState.updateMinMaxSize(f);
        this.mPipResizeGestureHandler.updateMinSize(this.mPipBoundsState.getMinSize().x, this.mPipBoundsState.getMinSize().y);
        this.mPipResizeGestureHandler.updateMaxSize(this.mPipBoundsState.getMaxSize().x, this.mPipBoundsState.getMaxSize().y);
    }

    private void updatePipSizeConstraints(Rect rect, float f) {
        if (this.mPipResizeGestureHandler.isUsingPinchToZoom()) {
            updatePinchResizeSizeConstraints(f);
        } else {
            this.mPipResizeGestureHandler.updateMinSize(rect.width(), rect.height());
            this.mPipResizeGestureHandler.updateMaxSize(this.mPipBoundsState.getExpandedBounds().width(), this.mPipBoundsState.getExpandedBounds().height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean willResizeMenu() {
        if (PipBoundsAlgorithm.isMobileScreenSharePip()) {
            this.mEnableResize = false;
        } else {
            this.mEnableResize = this.mContext.getResources().getBoolean(R.bool.config_pipEnableResizeForMenu);
        }
        if (!this.mEnableResize) {
            return false;
        }
        Size estimatedMinMenuSize = this.mMenuController.getEstimatedMinMenuSize();
        if (estimatedMinMenuSize == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
                ProtoLogImpl_938057023.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4319316146978633493L, 0L, TAG);
            }
            return false;
        }
        Rect bounds = this.mPipBoundsState.getBounds();
        LogUtil.d(TAG, "willResizeMenu, currentBounds = " + bounds + ", estimatedMinMenuSize = " + estimatedMinMenuSize);
        return bounds.width() < estimatedMinMenuSize.getWidth() || bounds.height() < estimatedMinMenuSize.getHeight();
    }

    public void adjustBoundsForRotation(Rect rect, Rect rect2, Rect rect3) {
        Rect rect4 = new Rect();
        this.mPipBoundsAlgorithm.getMovementBounds(rect, rect3, rect4, 0);
        if ((this.mPipBoundsState.getMovementBounds().bottom - this.mMovementBoundsExtraOffsets) - this.mBottomOffsetBufferPx <= rect2.top) {
            rect.offsetTo(rect.left, rect4.bottom);
        }
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mMenuState=");
        StringBuilder sbM = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mMenuState, printWriter, strM, "mIsImeShowing="), this.mIsImeShowing, printWriter, strM, "mImeHeight="), this.mImeHeight, printWriter, strM, "mIsShelfShowing="), this.mIsShelfShowing, printWriter, strM, "mShelfHeight="), this.mShelfHeight, printWriter, strM, "mSavedSnapFraction=");
        sbM.append(this.mSavedSnapFraction);
        printWriter.println(sbM.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM);
        sb2.append("mMovementBoundsExtraOffsets=");
        OplusLockIconView$$ExternalSyntheticOutline0.m(sb2, this.mMovementBoundsExtraOffsets, printWriter);
        this.mPipBoundsAlgorithm.dump(printWriter, strM);
        this.mTouchState.dump(printWriter, strM);
        PipResizeGestureHandler pipResizeGestureHandler = this.mPipResizeGestureHandler;
        if (pipResizeGestureHandler != null) {
            pipResizeGestureHandler.dump(printWriter, strM);
        }
    }

    public PipMotionHelper getMotionHelper() {
        return this.mMotionHelper;
    }

    @VisibleForTesting
    public PipResizeGestureHandler getPipResizeGestureHandler() {
        return this.mPipResizeGestureHandler;
    }

    public Rect getPossiblyMotionBounds() {
        boolean zIsInMotion = this.mPipBoundsState.getMotionBoundsState().isInMotion();
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        return zIsInMotion ? pipBoundsState.getMotionBoundsState().getBoundsInMotion() : pipBoundsState.getBounds();
    }

    public PipTransitionController getTransitionHandler() {
        return this.mPipTaskOrganizer.getTransitionController();
    }

    public Rect getUserResizeBounds() {
        return this.mPipResizeGestureHandler.getUserResizeBounds();
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleTouchEvent(android.view.InputEvent r10) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip.phone.PipTouchHandler.handleTouchEvent(android.view.InputEvent):boolean");
    }

    public void onActivityPinned() {
        this.mPipDismissTargetHandler.createOrUpdateDismissTarget();
        this.mPipResizeGestureHandler.onActivityPinned();
        this.mFloatingContentCoordinator.onContentAdded(this.mMotionHelper);
        this.mTouchState.setAllowInputEvents(true);
    }

    public void onActivityUnpinned(ComponentName componentName) {
        if (componentName == null) {
            this.mPipDismissTargetHandler.cleanUpDismissTarget();
            this.mFloatingContentCoordinator.onContentRemoved(this.mMotionHelper);
        }
        this.mPipResizeGestureHandler.onActivityUnpinned();
    }

    public void onAspectRatioChanged() {
        this.mPipResizeGestureHandler.invalidateUserResizeBounds();
    }

    public void onConfigurationChanged() {
        this.mPipResizeGestureHandler.onConfigurationChanged();
        this.mMotionHelper.synchronizePinnedStackBounds();
        reloadResources();
        if (this.mPipTaskOrganizer.isInPip()) {
            this.mPipDismissTargetHandler.createOrUpdateDismissTarget();
        }
    }

    public void onImeVisibilityChanged(boolean z, int i) {
        this.mIsImeShowing = z;
        this.mImeHeight = i;
    }

    public void onInit() {
        this.mEnableResize = this.mContext.getResources().getBoolean(R.bool.config_pipEnableResizeForMenu);
        reloadResources();
        this.mMotionHelper.init();
        this.mPipResizeGestureHandler.init();
        this.mPipDismissTargetHandler.init();
        this.mEnableStash = DeviceConfig.getBoolean("systemui", "pip_stashing", true);
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipTouchHandler$$ExternalSyntheticLambda8 pipTouchHandler$$ExternalSyntheticLambda8 = new PipTouchHandler$$ExternalSyntheticLambda8(0);
        pipTouchHandler$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("systemui", shellExecutor, pipTouchHandler$$ExternalSyntheticLambda8);
        this.mStashVelocityThreshold = DeviceConfig.getFloat("systemui", "pip_velocity_threshold", DEFAULT_STASH_VELOCITY_THRESHOLD);
        ShellExecutor shellExecutor2 = this.mMainExecutor;
        PipTouchHandler$$ExternalSyntheticLambda8 pipTouchHandler$$ExternalSyntheticLambda82 = new PipTouchHandler$$ExternalSyntheticLambda8(1);
        pipTouchHandler$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("systemui", shellExecutor2, pipTouchHandler$$ExternalSyntheticLambda82);
    }

    public void onMovementBoundsChanged(Rect rect, Rect rect2, Rect rect3, boolean z, boolean z2, int i) {
        if (this.mPipResizeGestureHandler.getUserResizeBounds().isEmpty()) {
            this.mPipResizeGestureHandler.setUserResizeBounds(rect2);
        }
        int i2 = 0;
        int i3 = this.mIsImeShowing ? this.mImeHeight : 0;
        if (this.mDisplayRotation != i) {
            this.mTouchState.reset();
        }
        Rect rect4 = new Rect();
        this.mPipBoundsAlgorithm.getMovementBounds(rect2, rect, rect4, i3);
        if (this.mPipBoundsState.getMovementBounds().isEmpty()) {
            this.mPipBoundsAlgorithm.getMovementBounds(rect3, rect, this.mPipBoundsState.getMovementBounds(), 0);
        }
        float fWidth = rect2.width() / rect2.height();
        Size defaultSize = this.mSizeSpecSource.getDefaultSize(fWidth);
        this.mPipBoundsState.setExpandedBounds(new Rect(0, 0, defaultSize.getWidth(), defaultSize.getHeight()));
        Rect rect5 = new Rect();
        this.mPipBoundsAlgorithm.getMovementBounds(this.mPipBoundsState.getExpandedBounds(), rect, rect5, i3);
        updatePipSizeConstraints(rect2, fWidth);
        boolean z3 = this.mIsImeShowing;
        int i4 = z3 ? this.mImeOffset : 0;
        if (!z3 && this.mIsShelfShowing) {
            i2 = this.mShelfHeight;
        }
        int iMax = Math.max(i4, i2);
        this.mPipBoundsState.setNormalMovementBounds(rect4);
        this.mPipBoundsState.setExpandedMovementBounds(rect5);
        this.mDisplayRotation = i;
        this.mInsetBounds.set(rect);
        updateMovementBounds();
        this.mMovementBoundsExtraOffsets = iMax;
        this.mConnection.onMovementBoundsChanged(rect2, this.mPipBoundsState.getExpandedBounds(), this.mPipBoundsState.getNormalMovementBounds(), this.mPipBoundsState.getExpandedMovementBounds());
        if (this.mDeferResizeToNormalBoundsUntilRotation == i) {
            this.mMotionHelper.animateToUnexpandedState(rect2, this.mSavedSnapFraction, this.mPipBoundsState.getNormalMovementBounds(), this.mPipBoundsState.getMovementBounds(), true);
            this.mSavedSnapFraction = -1.0f;
            this.mDeferResizeToNormalBoundsUntilRotation = -1;
        }
    }

    public void onOverlayChanged() {
        this.mPipDismissTargetHandler.init();
    }

    public void onPinnedStackAnimationEnded(int i) {
        this.mMotionHelper.synchronizePinnedStackBounds();
        updateMovementBounds();
        if (i == 2) {
            this.mPipResizeGestureHandler.setUserResizeBounds(this.mPipBoundsState.getBounds());
        }
    }

    public void onRegistrationChanged(boolean z) {
        if (z) {
            this.mConnection.register(this.mAccessibilityManager);
        } else {
            this.mAccessibilityManager.setPictureInPictureActionReplacingConnection(null);
        }
        if (z || !this.mTouchState.isUserInteracting()) {
            return;
        }
        this.mPipDismissTargetHandler.cleanUpDismissTarget();
    }

    public void onShelfVisibilityChanged(boolean z, int i) {
        this.mIsShelfShowing = z;
        this.mShelfHeight = i;
    }

    public void onSystemUiStateChanged(boolean z) {
        this.mPipResizeGestureHandler.onSystemUiStateChanged(z);
    }

    public void setOhmOffset(int i) {
        this.mPipResizeGestureHandler.setOhmOffset(i);
    }

    @VisibleForTesting
    public void setPipMotionHelper(PipMotionHelper pipMotionHelper) {
        this.mMotionHelper = pipMotionHelper;
    }

    @VisibleForTesting
    public void setPipResizeGestureHandler(PipResizeGestureHandler pipResizeGestureHandler) {
        this.mPipResizeGestureHandler = pipResizeGestureHandler;
    }

    public void setTouchEnabled(boolean z) {
        this.mTouchState.setAllowTouches(z);
    }

    public void setTouchGesture(PipTouchGesture pipTouchGesture) {
        this.mGesture = pipTouchGesture;
    }

    public void setUserResizeBounds(Rect rect) {
        this.mPipResizeGestureHandler.setUserResizeBounds(rect);
    }

    public void showPictureInPictureMenu() {
        if (this.mTouchState.isUserInteracting()) {
            return;
        }
        this.mMenuController.showMenu(1, this.mPipBoundsState.getBounds(), false, willResizeMenu());
    }

    public void updateMinMaxSize(float f) {
        updatePipSizeConstraints(this.mPipBoundsState.getNormalBounds(), f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PipMenuListener implements PhonePipMenuController.Listener {
        private PipMenuListener() {
        }

        @Override // com.android.wm.shell.pip.phone.PhonePipMenuController.Listener
        public void onPipDismiss() {
            PipTouchHandler.this.mTouchState.removeDoubleTapTimeoutCallback();
            PipTouchHandler.this.mMotionHelper.dismissPip();
        }

        @Override // com.android.wm.shell.pip.phone.PhonePipMenuController.Listener
        public void onPipExpand() {
            PipTouchHandler.this.mMotionHelper.expandLeavePip(false);
        }

        @Override // com.android.wm.shell.pip.phone.PhonePipMenuController.Listener
        public void onPipMenuStateChangeFinish(int i) {
            PipTouchHandler.this.setMenuState(i);
        }

        @Override // com.android.wm.shell.pip.phone.PhonePipMenuController.Listener
        public void onPipMenuStateChangeStart(int i, boolean z, Runnable runnable) {
            PipTouchHandler.this.onPipMenuStateChangeStart(i, z, runnable);
        }

        @Override // com.android.wm.shell.pip.phone.PhonePipMenuController.Listener
        public void onPipShowMenu() {
            PipTouchHandler.this.mMenuController.showMenu(1, PipTouchHandler.this.mPipBoundsState.getBounds(), true, PipTouchHandler.this.willResizeMenu());
        }

        public /* synthetic */ PipMenuListener(PipTouchHandler pipTouchHandler, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DefaultPipTouchGesture extends PipTouchGesture {
        private final PointF mDelta;

        @Nullable
        private PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
        private boolean mShouldHideMenuAfterFling;
        private final Point mStartPosition;

        private DefaultPipTouchGesture() {
            this.mStartPosition = new Point();
            this.mDelta = new PointF();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void flingEndAction() {
            if (this.mShouldHideMenuAfterFling) {
                PipTouchHandler.this.mMenuController.hideMenu();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onHighPerfSessionTimeout(PipPerfHintController.PipHighPerfSession pipHighPerfSession) {
        }

        private boolean shouldStash(PointF pointF, Rect rect) {
            boolean z = pointF.x < (-PipTouchHandler.this.mStashVelocityThreshold);
            boolean z2 = pointF.x > PipTouchHandler.this.mStashVelocityThreshold;
            int iWidth = rect.width() / 2;
            boolean z3 = rect.left < PipTouchHandler.this.mPipBoundsState.getDisplayBounds().left - iWidth;
            boolean z4 = rect.right > PipTouchHandler.this.mPipBoundsState.getDisplayBounds().right + iWidth;
            DisplayCutout displayCutout = PipTouchHandler.this.mPipBoundsState.getDisplayLayout().getDisplayCutout();
            if (displayCutout != null) {
                if ((z || z3) && !displayCutout.getBoundingRectLeft().isEmpty()) {
                    return false;
                }
                if ((z2 || z4) && !displayCutout.getBoundingRectRight().isEmpty()) {
                    return false;
                }
            }
            return ((z && PipTouchHandler.this.mPipBoundsState.getStashedState() != 2) || (z2 && PipTouchHandler.this.mPipBoundsState.getStashedState() != 1)) || (z3 || z4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stashEndAction() {
            if (PipTouchHandler.this.mPipBoundsState.getBounds().left < 0 && PipTouchHandler.this.mPipBoundsState.getStashedState() != 1) {
                PipTouchHandler.this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_LEFT);
                PipTouchHandler.this.mPipBoundsState.setStashed(1);
            } else if (PipTouchHandler.this.mPipBoundsState.getBounds().left >= 0 && PipTouchHandler.this.mPipBoundsState.getStashedState() != 2) {
                PipTouchHandler.this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_RIGHT);
                PipTouchHandler.this.mPipBoundsState.setStashed(2);
            }
            PipTouchHandler.this.mMenuController.hideMenu();
        }

        @Override // com.android.wm.shell.pip.phone.PipTouchGesture
        public void cleanUpHighPerfSessionMaybe() {
            PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.mPipHighPerfSession;
            if (pipHighPerfSession != null) {
                pipHighPerfSession.close();
                this.mPipHighPerfSession = null;
            }
        }

        @Override // com.android.wm.shell.pip.phone.PipTouchGesture
        public void onDown(PipTouchState pipTouchState) {
            if (pipTouchState.isUserInteracting()) {
                char c = 1;
                if (PipTouchHandler.this.mPipPerfHintController != null) {
                    PipPerfHintController pipPerfHintController = PipTouchHandler.this.mPipPerfHintController;
                    PipTouchHandler$$ExternalSyntheticLambda6 pipTouchHandler$$ExternalSyntheticLambda6 = new PipTouchHandler$$ExternalSyntheticLambda6(c == true ? 1 : 0);
                    pipTouchHandler$$ExternalSyntheticLambda6.f$0 = this;
                    VarHandle.storeStoreFence();
                    this.mPipHighPerfSession = pipPerfHintController.startSession(pipTouchHandler$$ExternalSyntheticLambda6, "DefaultPipTouchGesture#onDown");
                }
                Rect possiblyMotionBounds = PipTouchHandler.this.getPossiblyMotionBounds();
                this.mDelta.set(0.0f, 0.0f);
                this.mStartPosition.set(possiblyMotionBounds.left, possiblyMotionBounds.top);
                PipTouchHandler.this.mMovementWithinDismiss = pipTouchState.getDownTouchPosition().y >= ((float) PipTouchHandler.this.mPipBoundsState.getMovementBounds().bottom);
                PipTouchHandler.this.mMotionHelper.setSpringingToTouch(false);
                PipTouchHandler.this.mPipDismissTargetHandler.setTaskLeash(PipTouchHandler.this.mPipTaskOrganizer.getSurfaceControl());
                if (PipTouchHandler.this.mMenuState == 0 || PipTouchHandler.this.mPipBoundsState.isStashed()) {
                    return;
                }
                PipTouchHandler.this.mMenuController.pokeMenu();
            }
        }

        @Override // com.android.wm.shell.pip.phone.PipTouchGesture
        public boolean onMove(PipTouchState pipTouchState) {
            if (pipTouchState.isUserInteracting()) {
                if (pipTouchState.startedDragging()) {
                    PipTouchHandler.this.mSavedSnapFraction = -1.0f;
                    PipTouchHandler.this.mPipDismissTargetHandler.showDismissTargetMaybe();
                }
                if (pipTouchState.isDragging()) {
                    PipTouchHandler.this.mPipBoundsState.setHasUserMovedPip(true);
                    LogUtil.d(PipTouchHandler.TAG, "dragging, move the PiP window");
                    PointF lastTouchDelta = pipTouchState.getLastTouchDelta();
                    Point point = this.mStartPosition;
                    float f = point.x;
                    PointF pointF = this.mDelta;
                    float f2 = pointF.x;
                    float f3 = f + f2;
                    float f4 = point.y;
                    float f5 = pointF.y;
                    float f6 = f4 + f5;
                    float f7 = lastTouchDelta.x + f3;
                    float f8 = lastTouchDelta.y + f6;
                    pointF.x = (f7 - f3) + f2;
                    pointF.y = (f8 - f6) + f5;
                    PipTouchHandler.this.mTmpBounds.set(PipTouchHandler.this.getPossiblyMotionBounds());
                    PipTouchHandler.this.mTmpBounds.offsetTo((int) f7, (int) f8);
                    PipTouchHandler.this.mMotionHelper.movePip(PipTouchHandler.this.mTmpBounds, true);
                    PointF lastTouchPosition = pipTouchState.getLastTouchPosition();
                    if (PipTouchHandler.this.mMovementWithinDismiss) {
                        PipTouchHandler pipTouchHandler = PipTouchHandler.this;
                        pipTouchHandler.mMovementWithinDismiss = lastTouchPosition.y >= ((float) pipTouchHandler.mPipBoundsState.getMovementBounds().bottom);
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // com.android.wm.shell.pip.phone.PipTouchGesture
        public boolean onUp(PipTouchState pipTouchState) {
            PipTouchHandler.this.mPipDismissTargetHandler.hideDismissTargetMaybe();
            PipTouchHandler.this.mPipDismissTargetHandler.setTaskLeash(null);
            if (!pipTouchState.isUserInteracting()) {
                return false;
            }
            PointF velocity = pipTouchState.getVelocity();
            boolean zIsDragging = pipTouchState.isDragging();
            PipTouchHandler pipTouchHandler = PipTouchHandler.this;
            int i = 1;
            if (zIsDragging) {
                if (pipTouchHandler.mMenuState != 0) {
                    PipTouchHandler.this.mMenuController.showMenu(PipTouchHandler.this.mMenuState, PipTouchHandler.this.mPipBoundsState.getBounds(), true, PipTouchHandler.this.willResizeMenu());
                }
                this.mShouldHideMenuAfterFling = PipTouchHandler.this.mMenuState == 0;
                PipTouchHandler.this.mTouchState.reset();
                PipTouchHandler.this.mPipTaskOrganizer.setFrameRateIfNeed(false);
                if (PipTouchHandler.this.mEnableStash && shouldStash(velocity, PipTouchHandler.this.getPossiblyMotionBounds())) {
                    PipMotionHelper pipMotionHelper = PipTouchHandler.this.mMotionHelper;
                    float f = velocity.x;
                    float f2 = velocity.y;
                    PipTouchHandler$$ExternalSyntheticLambda1 pipTouchHandler$$ExternalSyntheticLambda1 = new PipTouchHandler$$ExternalSyntheticLambda1(i);
                    pipTouchHandler$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    pipMotionHelper.stashToEdge(f, f2, pipTouchHandler$$ExternalSyntheticLambda1);
                } else {
                    if (PipTouchHandler.this.mPipBoundsState.isStashed()) {
                        PipTouchHandler.this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_UNSTASHED);
                        PipTouchHandler.this.mPipBoundsState.setStashed(0);
                    }
                    PipMotionHelper pipMotionHelper2 = PipTouchHandler.this.mMotionHelper;
                    float f3 = velocity.x;
                    float f4 = velocity.y;
                    PipTouchHandler$$ExternalSyntheticLambda1 pipTouchHandler$$ExternalSyntheticLambda12 = new PipTouchHandler$$ExternalSyntheticLambda1(2);
                    pipTouchHandler$$ExternalSyntheticLambda12.f$0 = this;
                    VarHandle.storeStoreFence();
                    pipMotionHelper2.flingToSnapTarget(f3, f4, pipTouchHandler$$ExternalSyntheticLambda12);
                }
            } else if (pipTouchHandler.mTouchState.isDoubleTap() && !PipTouchHandler.this.mPipBoundsState.isStashed() && PipTouchHandler.this.mMenuState != 1) {
                boolean zIsUsingPinchToZoom = PipTouchHandler.this.mPipResizeGestureHandler.isUsingPinchToZoom();
                PipTouchHandler pipTouchHandler2 = PipTouchHandler.this;
                if (zIsUsingPinchToZoom) {
                    if (pipTouchHandler2.mMenuController.isMenuVisible()) {
                        PipTouchHandler.this.mMenuController.hideMenu(0, false);
                    }
                    int iNextSizeSpec = PipDoubleTapHelper.nextSizeSpec(PipTouchHandler.this.mPipBoundsState, PipTouchHandler.this.getUserResizeBounds());
                    PipTouchHandler pipTouchHandler3 = PipTouchHandler.this;
                    if (iNextSizeSpec == 1) {
                        pipTouchHandler3.mPipResizeGestureHandler.setUserResizeBounds(PipTouchHandler.this.mPipBoundsState.getBounds());
                        PipTouchHandler.this.animateToMaximizedState(null);
                    } else if (iNextSizeSpec == 0) {
                        pipTouchHandler3.mPipResizeGestureHandler.setUserResizeBounds(PipTouchHandler.this.mPipBoundsState.getBounds());
                        PipTouchHandler.this.animateToNormalSize(null);
                    } else {
                        pipTouchHandler3.animateToUnexpandedState(pipTouchHandler3.getUserResizeBounds());
                    }
                    PipTouchHandler.this.mPipBoundsState.setHasUserResizedPip(true);
                } else {
                    pipTouchHandler2.setTouchEnabled(false);
                    PipTouchHandler.this.mMotionHelper.expandLeavePip(false);
                }
            } else if (PipTouchHandler.this.mMenuState != 1) {
                boolean zIsStashed = PipTouchHandler.this.mPipBoundsState.isStashed();
                PipTouchHandler pipTouchHandler4 = PipTouchHandler.this;
                if (zIsStashed) {
                    pipTouchHandler4.animateToUnStashedState();
                    PipTouchHandler.this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_UNSTASHED);
                    PipTouchHandler.this.mPipBoundsState.setStashed(0);
                    PipTouchHandler.this.mTouchState.removeDoubleTapTimeoutCallback();
                } else {
                    boolean zIsWaitingForDoubleTap = pipTouchHandler4.mTouchState.isWaitingForDoubleTap();
                    PipTouchHandler pipTouchHandler5 = PipTouchHandler.this;
                    if (zIsWaitingForDoubleTap) {
                        pipTouchHandler5.mTouchState.scheduleDoubleTapTimeoutCallback();
                        PipTouchHandler.this.mPipTaskOrganizer.syncTaskBoundInCore();
                    } else {
                        pipTouchHandler5.mMenuController.showMenu(1, PipTouchHandler.this.mPipBoundsState.getBounds(), true, PipTouchHandler.this.willResizeMenu());
                        PipTouchHandler.this.mPipTaskOrganizer.syncTaskBoundInCore();
                    }
                }
            }
            cleanUpHighPerfSessionMaybe();
            return true;
        }

        public /* synthetic */ DefaultPipTouchGesture(PipTouchHandler pipTouchHandler, int i) {
            this();
        }
    }
}

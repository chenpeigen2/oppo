package com.android.wm.shell.pip2.phone;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.Size;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManagerGlobal;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.MultiDisplayDragMoveBoundsCalculator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipDoubleTapHelper;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.SizeSpecSource;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PhonePipMenuController;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.Random;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipTouchHandler implements PipTransitionState.PipTransitionStateChangedListener, PipDisplayLayoutState.DisplayIdListener {
    private static final float DEFAULT_STASH_VELOCITY_THRESHOLD = 18000.0f;
    private static final long PIP_KEEP_CLEAR_AREAS_DELAY = SystemProperties.getLong("persist.wm.debug.pip_keep_clear_areas_delay", 200);
    private static final String TAG = "PipTouchHandler";

    @VisibleForTesting
    AccessibilityManager mAccessibilityManager;
    private int mBottomOffsetBufferPx;
    private final PipAccessibilityInteractionConnection mConnection;
    private Context mContext;
    private final DisplayController mDisplayController;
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
    private final Runnable mMoveOnShelVisibilityChanged;
    private int mMovementBoundsExtraOffsets;
    private boolean mMovementWithinDismiss;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;

    @NonNull
    private final PipBoundsState mPipBoundsState;
    private final PipDesktopState mPipDesktopState;
    private PipDismissTargetHandler mPipDismissTargetHandler;

    @NonNull
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipDisplayTransferHandler mPipDisplayTransferHandler;
    private PipInputConsumer mPipInputConsumer;
    private final PipInteractionHandler mPipInteractionHandler;

    @Nullable
    private final PipPerfHintController mPipPerfHintController;
    private PipResizeGestureHandler mPipResizeGestureHandler;

    @NonNull
    private final PipScheduler mPipScheduler;

    @NonNull
    private final PipTransitionState mPipTransitionState;
    private final PipUiEventLogger mPipUiEventLogger;
    private boolean mSendingHoverAccessibilityEvents;
    private int mShelfHeight;
    private final ShellCommandHandler mShellCommandHandler;

    @NonNull
    private final SizeSpecSource mSizeSpecSource;

    @NonNull
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    private PipTouchState mTouchState;
    private int mUniqueCookie;

    @VisibleForTesting
    boolean mEnableStash = true;
    private int mDeferResizeToNormalBoundsUntilRotation = -1;
    private int mMenuState = 0;
    private float mSavedSnapFraction = -1.0f;
    private final Rect mTmpBounds = new Rect();

    @SuppressLint({"InflateParams"})
    public PipTouchHandler(Context context, @NonNull PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellCommandHandler shellCommandHandler, PhonePipMenuController phonePipMenuController, PipBoundsAlgorithm pipBoundsAlgorithm, @NonNull PipBoundsState pipBoundsState, @NonNull PipTransitionState pipTransitionState, @NonNull PipScheduler pipScheduler, @NonNull SizeSpecSource sizeSpecSource, @NonNull PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, DisplayController displayController, PipMotionHelper pipMotionHelper, FloatingContentCoordinator floatingContentCoordinator, PipUiEventLogger pipUiEventLogger, ShellExecutor shellExecutor, Optional<PipPerfHintController> optional, PipDisplayTransferHandler pipDisplayTransferHandler, PipInteractionHandler pipInteractionHandler) {
        int i = 0;
        this.mContext = context;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mShellCommandHandler = shellCommandHandler;
        this.mMainExecutor = shellExecutor;
        PipPerfHintController pipPerfHintControllerOrElse = optional.orElse(null);
        this.mPipPerfHintController = pipPerfHintControllerOrElse;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipBoundsState = pipBoundsState;
        this.mPipDesktopState = pipDesktopState;
        this.mDisplayController = displayController;
        this.mPipTransitionState = pipTransitionState;
        PipTouchHandler$$ExternalSyntheticLambda1 pipTouchHandler$$ExternalSyntheticLambda1 = new PipTouchHandler$$ExternalSyntheticLambda1();
        pipTouchHandler$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipTransitionState.addPipTransitionStateChangedListener(pipTouchHandler$$ExternalSyntheticLambda1);
        this.mPipScheduler = pipScheduler;
        this.mSizeSpecSource = sizeSpecSource;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        this.mMenuController = phonePipMenuController;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        phonePipMenuController.addListener(new PipMenuListener(this, i));
        this.mGesture = new DefaultPipTouchGesture(this, i);
        this.mMotionHelper = pipMotionHelper;
        this.mPipDisplayTransferHandler = pipDisplayTransferHandler;
        this.mPipInteractionHandler = pipInteractionHandler;
        PipTouchHandler$$ExternalSyntheticLambda2 pipTouchHandler$$ExternalSyntheticLambda2 = new PipTouchHandler$$ExternalSyntheticLambda2(i);
        pipTouchHandler$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        pipScheduler.setUpdateMovementBoundsRunnable(pipTouchHandler$$ExternalSyntheticLambda2);
        this.mPipDismissTargetHandler = new PipDismissTargetHandler(context, pipUiEventLogger, this.mMotionHelper, pipDisplayLayoutState, shellExecutor);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        PipTouchHandler$$ExternalSyntheticLambda2 pipTouchHandler$$ExternalSyntheticLambda22 = new PipTouchHandler$$ExternalSyntheticLambda2(2);
        pipTouchHandler$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        PipTouchHandler$$ExternalSyntheticLambda4 pipTouchHandler$$ExternalSyntheticLambda4 = new PipTouchHandler$$ExternalSyntheticLambda4(i);
        pipTouchHandler$$ExternalSyntheticLambda4.f$0 = phonePipMenuController;
        VarHandle.storeStoreFence();
        PipTouchState pipTouchState = new PipTouchState(viewConfiguration, pipTouchHandler$$ExternalSyntheticLambda22, pipTouchHandler$$ExternalSyntheticLambda4, shellExecutor, pipTransitionState);
        this.mTouchState = pipTouchState;
        PipTouchHandler$$ExternalSyntheticLambda5 pipTouchHandler$$ExternalSyntheticLambda5 = new PipTouchHandler$$ExternalSyntheticLambda5();
        pipTouchHandler$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPipResizeGestureHandler = new PipResizeGestureHandler(context, pipSurfaceTransactionHelper, pipBoundsAlgorithm, pipBoundsState, pipTouchState, pipScheduler, pipTransitionState, pipUiEventLogger, phonePipMenuController, pipTouchHandler$$ExternalSyntheticLambda5, pipDisplayLayoutState, pipDesktopState, shellExecutor, pipPerfHintControllerOrElse, pipInteractionHandler);
        Context context2 = this.mContext;
        PipMotionHelper pipMotionHelper2 = this.mMotionHelper;
        PipSnapAlgorithm snapAlgorithm = pipBoundsAlgorithm.getSnapAlgorithm();
        PipTouchHandler$$ExternalSyntheticLambda6 pipTouchHandler$$ExternalSyntheticLambda6 = new PipTouchHandler$$ExternalSyntheticLambda6();
        pipTouchHandler$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        PipTouchHandler$$ExternalSyntheticLambda2 pipTouchHandler$$ExternalSyntheticLambda23 = new PipTouchHandler$$ExternalSyntheticLambda2(3);
        pipTouchHandler$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.mConnection = new PipAccessibilityInteractionConnection(context2, pipBoundsState, pipMotionHelper2, snapAlgorithm, pipTransitionState, pipScheduler, pipSurfaceTransactionHelper, pipTouchHandler$$ExternalSyntheticLambda6, pipTouchHandler$$ExternalSyntheticLambda23, shellExecutor);
        PipTouchHandler$$ExternalSyntheticLambda8 pipTouchHandler$$ExternalSyntheticLambda8 = new PipTouchHandler$$ExternalSyntheticLambda8(0);
        pipTouchHandler$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.addOnAspectRatioChangedCallback(pipTouchHandler$$ExternalSyntheticLambda8);
        PipTouchHandler$$ExternalSyntheticLambda2 pipTouchHandler$$ExternalSyntheticLambda24 = new PipTouchHandler$$ExternalSyntheticLambda2(4);
        pipTouchHandler$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMoveOnShelVisibilityChanged = pipTouchHandler$$ExternalSyntheticLambda24;
        if (PipFlags.isPip2ExperimentEnabled()) {
            PipTouchHandler$$ExternalSyntheticLambda2 pipTouchHandler$$ExternalSyntheticLambda25 = new PipTouchHandler$$ExternalSyntheticLambda2(1);
            pipTouchHandler$$ExternalSyntheticLambda25.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(pipTouchHandler$$ExternalSyntheticLambda25, this);
        }
        this.mUniqueCookie = new Random().nextInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToMaximizedState() {
        Rect rect = new Rect(0, 0, this.mPipBoundsState.getMaxSize().x, this.mPipBoundsState.getMaxSize().y);
        this.mSavedSnapFraction = this.mMotionHelper.animateToExpandedState(rect, getMovementBounds(this.mPipBoundsState.getBounds()), getMovementBounds(rect), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToNormalSize(Runnable runnable) {
        this.mPipResizeGestureHandler.setUserResizeBounds(this.mPipBoundsState.getBounds());
        Rect adjustedNormalBounds = getAdjustedNormalBounds();
        this.mSavedSnapFraction = this.mMotionHelper.animateToExpandedState(adjustedNormalBounds, getMovementBounds(this.mPipBoundsState.getBounds()), getMovementBounds(adjustedNormalBounds), runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToUnStashedState() {
        Rect bounds = this.mPipBoundsState.getBounds();
        boolean z = bounds.left < this.mPipBoundsState.getDisplayBounds().left;
        Rect rect = new Rect(0, bounds.top, 0, bounds.bottom);
        Rect rect2 = new Rect();
        this.mPipBoundsAlgorithm.getInsetBounds(rect2);
        rect.left = z ? rect2.left : rect2.right - bounds.width();
        rect.right = z ? bounds.width() + rect2.left : rect2.right;
        this.mMotionHelper.animateToUnStashedBounds(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateToUnexpandedState(Rect rect) {
        this.mMotionHelper.animateToUnexpandedState(rect, this.mSavedSnapFraction, getMovementBounds(rect), getMovementBounds(this.mPipBoundsState.getBounds()), false);
        this.mSavedSnapFraction = -1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getAdjustedNormalBounds() {
        Size estimatedMinMenuSize = this.mMenuController.getEstimatedMinMenuSize();
        Size defaultSize = this.mSizeSpecSource.getDefaultSize(this.mPipBoundsState.getAspectRatio());
        return this.mPipBoundsAlgorithm.adjustNormalBoundsToFitMenu(new Rect(0, 0, defaultSize.getWidth(), defaultSize.getHeight()), estimatedMinMenuSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getMovementBounds(Rect rect) {
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        this.mPipBoundsAlgorithm.getInsetBounds(rect3);
        this.mPipBoundsAlgorithm.getMovementBounds(rect, rect3, rect2, this.mIsImeShowing ? this.mImeHeight : 0);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDismissTargetEnabled(MotionEvent motionEvent) {
        return !this.mPipDesktopState.isDraggingPipAcrossDisplaysEnabled() || motionEvent.getSource() == 4098 || motionEvent.getSource() == 16386;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.mMenuController.showMenuWithPossibleDelay(1, this.mPipBoundsState.getBounds(), true, willResizeMenu());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Float f) {
        onAspectRatioChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2() {
        if (!this.mIsImeShowing || this.mImeHeight <= this.mShelfHeight) {
            boolean z = this.mPipBoundsState.hasUserMovedPip() || this.mPipBoundsState.hasUserResizedPip();
            int i = this.mPipBoundsAlgorithm.getEntryDestinationBounds().top - this.mPipBoundsState.getBounds().top;
            if (this.mIsImeShowing || z || i == 0) {
                return;
            }
            this.mMotionHelper.animateToOffset(this.mPipBoundsState.getBounds(), i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onImeVisibilityChanged$3(boolean z) {
        if (z && this.mPipBoundsState.getMotionBoundsState().isInMotion()) {
            return;
        }
        int i = this.mPipBoundsState.getMovementBounds().bottom - this.mPipBoundsState.getBounds().top;
        boolean z2 = true;
        boolean z3 = this.mPipBoundsState.hasUserMovedPip() || this.mPipBoundsState.hasUserResizedPip();
        Rect bounds = this.mPipBoundsState.getBounds();
        Rect movementBounds = this.mPipBoundsState.getMovementBounds();
        int i2 = bounds.top;
        if (i2 >= movementBounds.top && i2 <= movementBounds.bottom) {
            z2 = false;
        }
        if (!z && (!z3 || z2)) {
            i = this.mPipBoundsAlgorithm.getEntryDestinationBounds().top - this.mPipBoundsState.getBounds().top;
        }
        if (!z || i >= 0) {
            if (z) {
                return;
            }
            if (z3 && !z2) {
                return;
            }
        }
        this.mMotionHelper.animateToOffset(this.mPipBoundsState.getBounds(), i);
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
        if (estimatedMinMenuSize != null) {
            Rect bounds = this.mPipBoundsState.getBounds();
            return bounds.width() < estimatedMinMenuSize.getWidth() || bounds.height() < estimatedMinMenuSize.getHeight();
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[5]) {
            ProtoLogImpl_938057023.wtf(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3285037411188224571L, 0L, TAG);
        }
        return false;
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
        PipInputConsumer pipInputConsumer = this.mPipInputConsumer;
        if (pipInputConsumer != null) {
            pipInputConsumer.dump(printWriter, strM);
        }
    }

    public PipMotionHelper getMotionHelper() {
        return this.mMotionHelper;
    }

    @VisibleForTesting
    public PipDismissTargetHandler getPipDismissTargetHandler() {
        return this.mPipDismissTargetHandler;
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

    @VisibleForTesting
    public PipTouchGesture getTouchGesture() {
        return this.mGesture;
    }

    public Rect getUserResizeBounds() {
        return this.mPipResizeGestureHandler.getUserResizeBounds();
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleTouchEvent(android.view.InputEvent r7) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip2.phone.PipTouchHandler.handleTouchEvent(android.view.InputEvent):boolean");
    }

    public void onActivityPinned() {
        this.mPipDismissTargetHandler.createOrUpdateDismissTarget();
        this.mPipResizeGestureHandler.onActivityPinned();
        this.mFloatingContentCoordinator.onContentAdded(this.mMotionHelper);
        this.mPipInputConsumer.registerInputConsumer();
    }

    public void onActivityUnpinned() {
        this.mPipDismissTargetHandler.cleanUpDismissTarget();
        this.mFloatingContentCoordinator.onContentRemoved(this.mMotionHelper);
        this.mPipResizeGestureHandler.onActivityUnpinned();
        this.mPipInputConsumer.unregisterInputConsumer();
        this.mPipBoundsState.setHasUserMovedPip(false);
        this.mPipBoundsState.setHasUserResizedPip(false);
    }

    public void onAspectRatioChanged() {
        this.mPipResizeGestureHandler.invalidateUserResizeBounds();
    }

    public void onConfigurationChanged() {
        this.mPipResizeGestureHandler.onConfigurationChanged();
        this.mMotionHelper.synchronizePinnedStackBounds();
        reloadResources();
        if (this.mPipTransitionState.isInPip()) {
            this.mPipDismissTargetHandler.createOrUpdateDismissTarget();
        }
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(@NonNull Context context) {
        this.mContext = context;
        reloadResources();
    }

    public void onImeVisibilityChanged(boolean z, int i) {
        this.mIsImeShowing = z;
        this.mImeHeight = i;
        updateMovementBounds();
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipTouchHandler$$ExternalSyntheticLambda0 pipTouchHandler$$ExternalSyntheticLambda0 = new PipTouchHandler$$ExternalSyntheticLambda0();
        pipTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
        pipTouchHandler$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        pipTransitionState.setOnIdlePipTransitionStateRunnable(pipTouchHandler$$ExternalSyntheticLambda0);
    }

    public void onInit() {
        this.mEnableResize = this.mContext.getResources().getBoolean(R.bool.config_pipEnableResizeForMenu);
        reloadResources();
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        PipTouchHandler$$ExternalSyntheticLambda11 pipTouchHandler$$ExternalSyntheticLambda11 = new PipTouchHandler$$ExternalSyntheticLambda11();
        pipTouchHandler$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(pipTouchHandler$$ExternalSyntheticLambda11, this);
        this.mMotionHelper.init();
        this.mPipResizeGestureHandler.init();
        this.mPipDismissTargetHandler.init();
        PipInputConsumer pipInputConsumer = new PipInputConsumer(WindowManagerGlobal.getWindowManagerService(), "pip_input_consumer", this.mPipDisplayLayoutState, this.mMainExecutor);
        this.mPipInputConsumer = pipInputConsumer;
        PipTouchHandler$$ExternalSyntheticLambda6 pipTouchHandler$$ExternalSyntheticLambda6 = new PipTouchHandler$$ExternalSyntheticLambda6();
        pipTouchHandler$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        pipInputConsumer.setInputListener(pipTouchHandler$$ExternalSyntheticLambda6);
        PipInputConsumer pipInputConsumer2 = this.mPipInputConsumer;
        PipTouchHandler$$ExternalSyntheticLambda6 pipTouchHandler$$ExternalSyntheticLambda62 = new PipTouchHandler$$ExternalSyntheticLambda6();
        pipTouchHandler$$ExternalSyntheticLambda62.f$0 = this;
        VarHandle.storeStoreFence();
        pipInputConsumer2.setRegistrationListener(pipTouchHandler$$ExternalSyntheticLambda62);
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
        Size defaultSize = this.mSizeSpecSource.getDefaultSize(rect2.width() / rect2.height());
        this.mPipBoundsState.setExpandedBounds(new Rect(0, 0, defaultSize.getWidth(), defaultSize.getHeight()));
        Rect rect5 = new Rect();
        this.mPipBoundsAlgorithm.getMovementBounds(this.mPipBoundsState.getExpandedBounds(), rect, rect5, i3);
        boolean z3 = this.mIsImeShowing;
        int i4 = z3 ? this.mImeOffset : 0;
        if (!z3 && this.mIsShelfShowing) {
            i2 = this.mShelfHeight;
        }
        int iMax = Math.max(i4, i2);
        this.mPipBoundsState.setNormalMovementBounds(rect4);
        this.mPipBoundsState.setExpandedMovementBounds(rect5);
        this.mDisplayRotation = i;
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

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, @Nullable Bundle bundle) {
        if (i2 == 4) {
            onActivityPinned();
            updateMovementBounds();
            this.mTouchState.setAllowInputEvents(true);
            this.mTouchState.reset();
            return;
        }
        if (i2 == 5) {
            this.mTouchState.setAllowInputEvents(false);
            return;
        }
        if (i2 == 7) {
            this.mTouchState.setAllowInputEvents(true);
            this.mTouchState.reset();
        } else {
            if (i2 != 9) {
                return;
            }
            this.mTouchState.setAllowInputEvents(false);
            onActivityUnpinned();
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
        this.mMainExecutor.removeCallbacks(this.mMoveOnShelVisibilityChanged);
        this.mMainExecutor.executeDelayed(this.mMoveOnShelVisibilityChanged, PIP_KEEP_CLEAR_AREAS_DELAY);
    }

    public void setOhmOffset(int i) {
        this.mPipResizeGestureHandler.setOhmOffset(i);
    }

    @VisibleForTesting
    public void setPipDismissTargetHandler(PipDismissTargetHandler pipDismissTargetHandler) {
        this.mPipDismissTargetHandler = pipDismissTargetHandler;
    }

    @VisibleForTesting
    public void setPipInputConsumer(PipInputConsumer pipInputConsumer) {
        this.mPipInputConsumer = pipInputConsumer;
    }

    @VisibleForTesting
    public void setPipMotionHelper(PipMotionHelper pipMotionHelper) {
        this.mMotionHelper = pipMotionHelper;
    }

    @VisibleForTesting
    public void setPipResizeGestureHandler(PipResizeGestureHandler pipResizeGestureHandler) {
        this.mPipResizeGestureHandler = pipResizeGestureHandler;
    }

    @VisibleForTesting
    public void setPipTouchState(PipTouchState pipTouchState) {
        this.mTouchState = pipTouchState;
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

    public void updateMovementBounds() {
        this.mPipDisplayLayoutState.setEnableNavigationBarsInsets(this.mPipDesktopState.isPipInDesktopMode() || this.mPipDesktopState.isPipOnConnectedExternalDisplay());
        Rect rect = new Rect();
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        boolean z = this.mIsImeShowing;
        pipBoundsState.setImeVisibility(z, z ? this.mImeHeight : 0);
        this.mPipBoundsAlgorithm.getInsetBounds(rect);
        this.mPipBoundsAlgorithm.getMovementBounds(this.mPipBoundsState.getBounds(), rect, this.mPipBoundsState.getMovementBounds(), this.mIsImeShowing ? this.mImeHeight : 0);
        this.mMotionHelper.onMovementBoundsChanged();
        if (this.mPipResizeGestureHandler.getUserResizeBounds().isEmpty()) {
            this.mPipResizeGestureHandler.setUserResizeBounds(getAdjustedNormalBounds());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class PipMenuListener implements PhonePipMenuController.Listener {
        private PipMenuListener() {
        }

        @Override // com.android.wm.shell.pip2.phone.PhonePipMenuController.Listener
        public void onPipDismiss() {
            PipTouchHandler.this.mTouchState.removeDoubleTapTimeoutCallback();
            PipTouchHandler.this.mMotionHelper.dismissPip();
        }

        @Override // com.android.wm.shell.pip2.phone.PhonePipMenuController.Listener
        public void onPipExpand() {
            PipTouchHandler.this.mMotionHelper.expandLeavePip(false);
        }

        @Override // com.android.wm.shell.pip2.phone.PhonePipMenuController.Listener
        public void onPipMenuStateChangeFinish(int i) {
            PipTouchHandler.this.setMenuState(i);
        }

        @Override // com.android.wm.shell.pip2.phone.PhonePipMenuController.Listener
        public void onPipMenuStateChangeStart(int i, boolean z, Runnable runnable) {
            PipTouchHandler.this.onPipMenuStateChangeStart(i, z, runnable);
        }

        @Override // com.android.wm.shell.pip2.phone.PhonePipMenuController.Listener
        public void onPipShowMenu() {
            PipTouchHandler.this.mMenuController.showMenu(1, PipTouchHandler.this.mPipBoundsState.getBounds(), true, PipTouchHandler.this.willResizeMenu());
        }

        public /* synthetic */ PipMenuListener(PipTouchHandler pipTouchHandler, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class DefaultPipTouchGesture extends PipTouchGesture {
        private final PointF mDelta;
        private int mDisplayIdOnDown;

        @Nullable
        private PipPerfHintController.PipHighPerfSession mPipHighPerfSession;
        private final PointF mPointerPositionOnDown;
        private boolean mShouldHideMenuAfterFling;
        private final Rect mStartBounds;

        private DefaultPipTouchGesture() {
            this.mDelta = new PointF();
            this.mPointerPositionOnDown = new PointF();
            this.mStartBounds = new Rect();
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

        private boolean shouldStash(PointF pointF, Rect rect, int i) {
            float f = pointF.x;
            boolean z = f < -18000.0f;
            boolean z2 = f > PipTouchHandler.DEFAULT_STASH_VELOCITY_THRESHOLD;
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
            return (((z && PipTouchHandler.this.mPipBoundsState.getStashedState() != 2) || (z2 && PipTouchHandler.this.mPipBoundsState.getStashedState() != 1)) || (z3 || z4)) && !PipTouchHandler.this.mPipDisplayTransferHandler.isMirrorShown() && this.mDisplayIdOnDown == i;
        }

        @Override // com.android.wm.shell.pip2.phone.PipTouchGesture
        public void cleanUpHighPerfSessionMaybe() {
            PipPerfHintController.PipHighPerfSession pipHighPerfSession = this.mPipHighPerfSession;
            if (pipHighPerfSession != null) {
                pipHighPerfSession.close();
                this.mPipHighPerfSession = null;
            }
        }

        @Override // com.android.wm.shell.pip2.phone.PipTouchGesture
        public void onDown(PipTouchState pipTouchState) {
            if (!pipTouchState.isUserInteracting()) {
                LogUtil.logE(PipTouchHandler.TAG, "onDown return not interacting.");
                return;
            }
            char c = 1;
            if (PipTouchHandler.this.mPipPerfHintController != null) {
                PipPerfHintController pipPerfHintController = PipTouchHandler.this.mPipPerfHintController;
                PipTouchHandler$$ExternalSyntheticLambda8 pipTouchHandler$$ExternalSyntheticLambda8 = new PipTouchHandler$$ExternalSyntheticLambda8(c == true ? 1 : 0);
                pipTouchHandler$$ExternalSyntheticLambda8.f$0 = this;
                VarHandle.storeStoreFence();
                this.mPipHighPerfSession = pipPerfHintController.startSession(pipTouchHandler$$ExternalSyntheticLambda8, "DefaultPipTouchGesture#onDown");
            }
            Rect possiblyMotionBounds = PipTouchHandler.this.getPossiblyMotionBounds();
            this.mDelta.set(0.0f, 0.0f);
            this.mStartBounds.set(possiblyMotionBounds);
            PointF downTouchPosition = pipTouchState.getDownTouchPosition();
            this.mPointerPositionOnDown.set(downTouchPosition.x, downTouchPosition.y);
            PipTouchHandler pipTouchHandler = PipTouchHandler.this;
            pipTouchHandler.mMovementWithinDismiss = downTouchPosition.y >= ((float) pipTouchHandler.mPipBoundsState.getMovementBounds().bottom);
            PipTouchHandler.this.mMotionHelper.setSpringingToTouch(false);
            PipTouchHandler.this.mPipDismissTargetHandler.setTaskLeash(PipTouchHandler.this.mPipTransitionState.getPinnedTaskLeash());
            this.mDisplayIdOnDown = pipTouchState.getLastTouchDisplayId();
            if (PipTouchHandler.this.mMenuState == 0 || PipTouchHandler.this.mPipBoundsState.isStashed()) {
                return;
            }
            PipTouchHandler.this.mMenuController.pokeMenu();
        }

        @Override // com.android.wm.shell.pip2.phone.PipTouchGesture
        public boolean onMove(PipTouchState pipTouchState) {
            if (pipTouchState.isUserInteracting()) {
                if (pipTouchState.startedDragging()) {
                    PipTouchHandler.this.mSavedSnapFraction = -1.0f;
                    if (PipTouchHandler.this.isDismissTargetEnabled(pipTouchState.getLatestMotionEvent())) {
                        PipTouchHandler.this.mPipDismissTargetHandler.showDismissTargetMaybe();
                    }
                }
                if (pipTouchState.isDragging()) {
                    PipTouchHandler.this.mPipBoundsState.setHasUserMovedPip(true);
                    PointF lastTouchPosition = pipTouchState.getLastTouchPosition();
                    if (PipTouchHandler.this.mPipDesktopState.isDraggingPipAcrossDisplaysEnabled()) {
                        DisplayLayout displayLayout = PipTouchHandler.this.mDisplayController.getDisplayLayout(pipTouchState.getLastTouchDisplayId());
                        DisplayLayout displayLayout2 = PipTouchHandler.this.mDisplayController.getDisplayLayout(this.mDisplayIdOnDown);
                        if (displayLayout2 != null && displayLayout != null) {
                            RectF rectFCalculateGlobalDpBoundsForDrag = MultiDisplayDragMoveBoundsCalculator.calculateGlobalDpBoundsForDrag(displayLayout2, this.mPointerPositionOnDown, this.mStartBounds, displayLayout, lastTouchPosition.x, lastTouchPosition.y);
                            PipTouchHandler.this.mPipDisplayTransferHandler.showDragMirrorOnConnectedDisplays(rectFCalculateGlobalDpBoundsForDrag, pipTouchState.getLastTouchDisplayId());
                            PipTouchHandler.this.mTmpBounds.set(MultiDisplayDragMoveBoundsCalculator.convertGlobalDpToLocalPxForRect(rectFCalculateGlobalDpBoundsForDrag, displayLayout));
                        } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6558099545378209116L, 0L, PipTouchHandler.TAG);
                            return false;
                        }
                    } else {
                        PointF lastTouchDelta = pipTouchState.getLastTouchDelta();
                        Rect rect = this.mStartBounds;
                        float f = rect.left;
                        PointF pointF = this.mDelta;
                        float f2 = pointF.x;
                        float f3 = f + f2;
                        float f4 = rect.top;
                        float f5 = pointF.y;
                        float f6 = f4 + f5;
                        float f7 = lastTouchDelta.x + f3;
                        float f8 = lastTouchDelta.y + f6;
                        pointF.x = (f7 - f3) + f2;
                        pointF.y = (f8 - f6) + f5;
                        PipTouchHandler.this.mTmpBounds.set(PipTouchHandler.this.getPossiblyMotionBounds());
                        PipTouchHandler.this.mTmpBounds.offsetTo((int) f7, (int) f8);
                    }
                    PipTouchHandler.this.mMotionHelper.movePip(PipTouchHandler.this.mTmpBounds, true, pipTouchState.getLastTouchDisplayId());
                    if (PipTouchHandler.this.mMovementWithinDismiss) {
                        PipTouchHandler pipTouchHandler = PipTouchHandler.this;
                        pipTouchHandler.mMovementWithinDismiss = lastTouchPosition.y >= ((float) pipTouchHandler.mPipBoundsState.getMovementBounds().bottom);
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // com.android.wm.shell.pip2.phone.PipTouchGesture
        public boolean onUp(PipTouchState pipTouchState) {
            PipTouchHandler.this.mPipDismissTargetHandler.hideDismissTargetMaybe();
            PipTouchHandler.this.mPipDismissTargetHandler.setTaskLeash(null);
            if (PipTouchHandler.this.mPipDesktopState.isDraggingPipAcrossDisplaysEnabled()) {
                PipTouchHandler.this.mPipDisplayTransferHandler.removeMirrors();
            }
            if (!pipTouchState.isUserInteracting()) {
                return false;
            }
            PointF velocity = pipTouchState.getVelocity();
            int lastTouchDisplayId = pipTouchState.getLastTouchDisplayId();
            boolean zIsDragging = pipTouchState.isDragging();
            PipTouchHandler pipTouchHandler = PipTouchHandler.this;
            int i = 1;
            if (zIsDragging) {
                if (pipTouchHandler.mMenuState != 0) {
                    PipTouchHandler.this.mMenuController.showMenu(PipTouchHandler.this.mMenuState, PipTouchHandler.this.mPipBoundsState.getBounds(), true, PipTouchHandler.this.willResizeMenu());
                }
                this.mShouldHideMenuAfterFling = PipTouchHandler.this.mMenuState == 0;
                PipTouchHandler.this.mEnableStash = !r9.mPipDesktopState.isFreeFloatingPipEnabled();
                PipTouchHandler.this.mTouchState.reset();
                PipTouchHandler pipTouchHandler2 = PipTouchHandler.this;
                if (pipTouchHandler2.mEnableStash && shouldStash(velocity, pipTouchHandler2.getPossiblyMotionBounds(), lastTouchDisplayId)) {
                    PipTouchHandler.this.mMotionHelper.stashToEdge(velocity.x, velocity.y, null);
                } else {
                    if (PipTouchHandler.this.mPipBoundsState.isStashed()) {
                        PipTouchHandler.this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_UNSTASHED);
                        PipTouchHandler.this.mPipBoundsState.setStashed(0);
                    }
                    if (!PipTouchHandler.this.mPipDesktopState.isDraggingPipAcrossDisplaysEnabled() || this.mDisplayIdOnDown == lastTouchDisplayId) {
                        PipMotionHelper pipMotionHelper = PipTouchHandler.this.mMotionHelper;
                        float f = velocity.x;
                        float f2 = velocity.y;
                        PipTouchHandler$$ExternalSyntheticLambda4 pipTouchHandler$$ExternalSyntheticLambda4 = new PipTouchHandler$$ExternalSyntheticLambda4(i);
                        pipTouchHandler$$ExternalSyntheticLambda4.f$0 = this;
                        VarHandle.storeStoreFence();
                        pipMotionHelper.flingToSnapTarget(f, f2, pipTouchHandler$$ExternalSyntheticLambda4);
                    } else {
                        PipTouchHandler.this.mPipDisplayTransferHandler.scheduleMovePipToDisplay(this.mDisplayIdOnDown, lastTouchDisplayId, PipTouchHandler.this.getPossiblyMotionBounds());
                    }
                }
            } else if (pipTouchHandler.mTouchState.isDoubleTap() && !PipTouchHandler.this.mPipBoundsState.isStashed() && PipTouchHandler.this.mMenuState != 1) {
                boolean zIsUsingPinchToZoom = PipTouchHandler.this.mPipResizeGestureHandler.isUsingPinchToZoom();
                PipTouchHandler pipTouchHandler3 = PipTouchHandler.this;
                if (zIsUsingPinchToZoom) {
                    if (pipTouchHandler3.mMenuController.isMenuVisible()) {
                        PipTouchHandler.this.mMenuController.hideMenu(0, false);
                    }
                    PipTouchHandler.this.mPipBoundsState.setNormalBounds(PipTouchHandler.this.getAdjustedNormalBounds());
                    int iNextSizeSpec = PipDoubleTapHelper.nextSizeSpec(PipTouchHandler.this.mPipBoundsState, PipTouchHandler.this.getUserResizeBounds());
                    PipTouchHandler pipTouchHandler4 = PipTouchHandler.this;
                    if (iNextSizeSpec == 1) {
                        pipTouchHandler4.mPipResizeGestureHandler.setUserResizeBounds(PipTouchHandler.this.mPipBoundsState.getBounds());
                        PipTouchHandler.this.animateToMaximizedState();
                    } else if (iNextSizeSpec == 0) {
                        pipTouchHandler4.mPipResizeGestureHandler.setUserResizeBounds(PipTouchHandler.this.mPipBoundsState.getBounds());
                        PipTouchHandler.this.animateToNormalSize(null);
                    } else {
                        pipTouchHandler4.animateToUnexpandedState(pipTouchHandler4.getUserResizeBounds());
                    }
                    PipTouchHandler.this.mPipBoundsState.setHasUserResizedPip(true);
                } else {
                    pipTouchHandler3.setTouchEnabled(false);
                    PipTouchHandler.this.mMotionHelper.expandLeavePip(false);
                }
            } else if (PipTouchHandler.this.mMenuState != 1) {
                boolean zIsStashed = PipTouchHandler.this.mPipBoundsState.isStashed();
                PipTouchHandler pipTouchHandler5 = PipTouchHandler.this;
                if (zIsStashed) {
                    pipTouchHandler5.animateToUnStashedState();
                    PipTouchHandler.this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_STASH_UNSTASHED);
                    PipTouchHandler.this.mPipBoundsState.setStashed(0);
                    PipTouchHandler.this.mTouchState.removeDoubleTapTimeoutCallback();
                } else {
                    boolean zIsWaitingForDoubleTap = pipTouchHandler5.mTouchState.isWaitingForDoubleTap();
                    PipTouchHandler pipTouchHandler6 = PipTouchHandler.this;
                    if (zIsWaitingForDoubleTap) {
                        pipTouchHandler6.mTouchState.scheduleDoubleTapTimeoutCallback();
                    } else {
                        pipTouchHandler6.mMenuController.showMenu(1, PipTouchHandler.this.mPipBoundsState.getBounds(), true, PipTouchHandler.this.willResizeMenu());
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

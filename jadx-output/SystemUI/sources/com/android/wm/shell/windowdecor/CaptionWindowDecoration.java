package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.Size;
import android.view.Choreographer;
import android.view.Display;
import android.view.IWindowSession;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.view.WindowManagerGlobal;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class CaptionWindowDecoration extends WindowDecoration<WindowDecorLinearLayout> {
    private final Choreographer mChoreographer;
    private final DesktopConfig mDesktopConfig;
    private DragPositioningCallback mDragPositioningCallback;
    private DragResizeInputListener mDragResizeListener;
    private final Handler mHandler;
    private boolean mInjectingGestureOfInterest;

    @ShellMainThread
    private final ShellExecutor mMainExecutor;
    private View.OnClickListener mOnCaptionButtonClickListener;
    private View.OnTouchListener mOnCaptionTouchListener;
    private WindowDecoration.RelayoutParams mRelayoutParams;
    private final WindowDecoration.RelayoutResult<WindowDecorLinearLayout> mResult;
    private final SyncTransactionQueue mSyncQueue;

    public CaptionWindowDecoration(Context context, @NonNull Context context2, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Handler handler, @NonNull Transitions transitions, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, DesktopConfig desktopConfig) {
        super(context, handler, transitions, context2, displayController, shellTaskOrganizer, runningTaskInfo, surfaceControl, windowDecorViewHostSupplier, shellExecutor2);
        this.mInjectingGestureOfInterest = false;
        this.mRelayoutParams = new WindowDecoration.RelayoutParams();
        this.mResult = new WindowDecoration.RelayoutResult<>();
        this.mHandler = handler;
        this.mMainExecutor = shellExecutor;
        this.mChoreographer = choreographer;
        this.mSyncQueue = syncTransactionQueue;
        this.mDesktopConfig = desktopConfig;
    }

    private void bindData(View view, ActivityManager.RunningTaskInfo runningTaskInfo) throws Resources.NotFoundException {
        setupCaptionColor(runningTaskInfo);
        view.findViewById(R.id.maximize_window).setBackgroundResource(runningTaskInfo.getWindowingMode() == 1 ? R.drawable.decor_restore_button_dark : R.drawable.decor_maximize_button_dark);
    }

    private void closeDragResizeListener() {
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        if (dragResizeInputListener == null) {
            return;
        }
        dragResizeInputListener.close();
        this.mDragResizeListener = null;
    }

    private int determineMaxX(int i, int i2, int i3, int i4, int i5) {
        return (i2 + i) + i3 > i4 ? i5 - i4 : (i5 - i3) - i;
    }

    private int determineMaxY(int i, Rect rect) {
        return rect.bottom - i;
    }

    private int determineMinX(int i, int i2, int i3, int i4) {
        if (i + i2 + i3 > i4) {
            return 0;
        }
        return (-i4) + i3 + i2;
    }

    private static BiFunction<Context, Display, Integer> getCaptionHeightCalculator() {
        return new CaptionWindowDecoration$$ExternalSyntheticLambda0();
    }

    private static int getTopPadding(WindowDecoration.RelayoutParams relayoutParams, Rect rect, InsetsState insetsState) {
        if (relayoutParams.mRunningTaskInfo.isFreeform()) {
            return 0;
        }
        return insetsState.calculateInsets(rect, rect, WindowInsets.Type.systemBars() & (~WindowInsets.Type.captionBar()), false).top;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getCaptionHeightCalculator$4(Context context, Display display) {
        return Integer.valueOf(WindowDecoration.loadDimensionPixelSize(context.getResources(), R.dimen.freeform_decor_caption_height));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relayout$1(WindowContainerTransaction windowContainerTransaction) {
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relayout$2(MotionEvent motionEvent) {
        boolean z = motionEvent.getAction() == 0;
        boolean z2 = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        T t = this.mResult.mRootView;
        float left = t.getLeft();
        float top = t.getTop();
        motionEvent.offsetLocation(left, top);
        if (z) {
            this.mInjectingGestureOfInterest = x >= 0.0f && y >= 0.0f && x < ((float) t.getWidth()) && y < ((float) t.getHeight());
        }
        if (this.mInjectingGestureOfInterest) {
            t.dispatchTouchEvent(motionEvent);
        }
        if (z2) {
            this.mInjectingGestureOfInterest = false;
        }
        motionEvent.offsetLocation(-left, -top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relayout$3(DragResizeWindowGeometry dragResizeWindowGeometry, int i) {
        this.mDragResizeListener.setGeometry(dragResizeWindowGeometry, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$updateRelayoutParams$0(Context context) {
        return List.of(new OccludingElement(context.getResources().getDimensionPixelSize(R.dimen.caption_left_buttons_width), OccludingElement.Alignment.START), new OccludingElement(context.getResources().getDimensionPixelSize(R.dimen.caption_right_buttons_width), OccludingElement.Alignment.END));
    }

    private void setCaptionColor(int i) throws Resources.NotFoundException {
        T t = this.mResult.mRootView;
        if (t == 0) {
            return;
        }
        View viewFindViewById = ((WindowDecorLinearLayout) t).findViewById(R.id.caption);
        ((GradientDrawable) viewFindViewById.getBackground()).setColor(i);
        ColorStateList colorStateList = viewFindViewById.getResources().getColorStateList(((double) Color.valueOf(i).luminance()) < 0.5d ? R.color.decor_button_light_color : R.color.decor_button_dark_color, null);
        viewFindViewById.findViewById(R.id.back_button).setBackgroundTintList(colorStateList);
        viewFindViewById.findViewById(R.id.minimize_window).setBackgroundTintList(colorStateList);
        viewFindViewById.findViewById(R.id.maximize_window).setBackgroundTintList(colorStateList);
        viewFindViewById.findViewById(R.id.close_window).setBackgroundTintList(colorStateList);
    }

    private void setupCaptionColor(ActivityManager.RunningTaskInfo runningTaskInfo) throws Resources.NotFoundException {
        if (TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            setCaptionColor(0);
        } else {
            setCaptionColor(runningTaskInfo.taskDescription.getStatusBarColor());
        }
    }

    private void setupRootView() {
        View viewFindViewById = ((WindowDecorLinearLayout) this.mResult.mRootView).findViewById(R.id.caption);
        viewFindViewById.setOnTouchListener(this.mOnCaptionTouchListener);
        viewFindViewById.findViewById(R.id.close_window).setOnClickListener(this.mOnCaptionButtonClickListener);
        viewFindViewById.findViewById(R.id.back_button).setOnClickListener(this.mOnCaptionButtonClickListener);
        viewFindViewById.findViewById(R.id.minimize_window).setOnClickListener(this.mOnCaptionButtonClickListener);
        viewFindViewById.findViewById(R.id.maximize_window).setOnClickListener(this.mOnCaptionButtonClickListener);
    }

    @VisibleForTesting
    public static void updateRelayoutParams(WindowDecoration.RelayoutParams relayoutParams, @NonNull Context context, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, InsetsState insetsState, boolean z5, @NonNull Region region, boolean z6, boolean z7) {
        relayoutParams.reset();
        relayoutParams.mRunningTaskInfo = runningTaskInfo;
        relayoutParams.mLayoutResId = R.layout.caption_window_decor;
        relayoutParams.mCaptionHeightCalculator = getCaptionHeightCalculator();
        relayoutParams.mShadowRadiusId = z5 ? R.dimen.freeform_decor_shadow_focused_thickness : R.dimen.freeform_decor_shadow_unfocused_thickness;
        relayoutParams.mApplyStartTransactionOnDraw = z;
        relayoutParams.mSetTaskVisibilityPositionAndCrop = z2;
        relayoutParams.mIsCaptionVisible = runningTaskInfo.isFreeform() || (z3 && !z4);
        relayoutParams.mDisplayExclusionRegion.set(region);
        relayoutParams.mInSyncWithTransition = z7;
        if (TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            relayoutParams.mInputFeatures |= 4;
        }
        CaptionWindowDecoration$$ExternalSyntheticLambda1 captionWindowDecoration$$ExternalSyntheticLambda1 = new CaptionWindowDecoration$$ExternalSyntheticLambda1();
        captionWindowDecoration$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        relayoutParams.mOccludingElementsCalculator = captionWindowDecoration$$ExternalSyntheticLambda1;
        relayoutParams.mCaptionTopPadding = getTopPadding(relayoutParams, runningTaskInfo.getConfiguration().windowConfiguration.getBounds(), insetsState);
        relayoutParams.mShouldSetBackground = z6;
    }

    @NonNull
    public Rect calculateValidDragArea() {
        Context displayContext = this.mDisplayController.getDisplayContext(this.mTaskInfo.displayId);
        if (displayContext == null) {
            return new Rect();
        }
        int iLoadDimensionPixelSize = WindowDecoration.loadDimensionPixelSize(this.mContext.getResources(), R.dimen.caption_left_buttons_width);
        int iLoadDimensionPixelSize2 = WindowDecoration.loadDimensionPixelSize(this.mContext.getResources(), displayContext.getResources().getConfiguration().smallestScreenWidthDp >= 600 ? R.dimen.freeform_required_visible_empty_space_in_header : R.dimen.small_screen_required_visible_empty_space_in_header);
        int iLoadDimensionPixelSize3 = WindowDecoration.loadDimensionPixelSize(this.mContext.getResources(), R.dimen.caption_right_buttons_width);
        int iWidth = this.mTaskInfo.configuration.windowConfiguration.getBounds().width();
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(this.mTaskInfo.displayId);
        int iWidth2 = displayLayout.width();
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        return new Rect(determineMinX(iLoadDimensionPixelSize, iLoadDimensionPixelSize3, iLoadDimensionPixelSize2, iWidth), rect.top, determineMaxX(iLoadDimensionPixelSize, iLoadDimensionPixelSize3, iLoadDimensionPixelSize2, iWidth, iWidth2), determineMaxY(iLoadDimensionPixelSize2, rect));
    }

    public boolean checkTouchEventInCustomizableRegion(MotionEvent motionEvent) {
        return this.mResult.mCustomizableCaptionRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration, java.lang.AutoCloseable
    public void close() {
        closeDragResizeListener();
        super.close();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public int getCaptionHeight(int i) {
        return getCaptionHeightCalculator().apply(this.mContext, this.mDisplay).intValue();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public int getCaptionViewId() {
        return R.id.caption;
    }

    public boolean isHandlingDragResize() {
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        return dragResizeInputListener != null && dragResizeInputListener.isHandlingDragResize();
    }

    @SuppressLint({"MissingPermission"})
    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, boolean z2, boolean z3, @NonNull Region region, boolean z4) throws Resources.NotFoundException {
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) this.mResult.mRootView;
        SurfaceControl surfaceControl = this.mDecorationContainerSurface;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        updateRelayoutParams(this.mRelayoutParams, this.mContext, runningTaskInfo, z, z2, this.mIsStatusBarVisible, this.mIsKeyguardVisibleAndOccluded, this.mDisplayController.getInsetsState(runningTaskInfo.displayId), z3, region, this.mDesktopConfig.shouldSetBackground(runningTaskInfo), z4);
        relayout(this.mRelayoutParams, transaction, transaction2, windowContainerTransaction, windowDecorLinearLayout, getLeash(), this.mResult);
        ShellExecutor shellExecutor = this.mBgExecutor;
        CaptionWindowDecoration$$ExternalSyntheticLambda2 captionWindowDecoration$$ExternalSyntheticLambda2 = new CaptionWindowDecoration$$ExternalSyntheticLambda2();
        captionWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
        captionWindowDecoration$$ExternalSyntheticLambda2.f$1 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        shellExecutor.execute(captionWindowDecoration$$ExternalSyntheticLambda2);
        T t = this.mResult.mRootView;
        if (t == 0) {
            return;
        }
        if (windowDecorLinearLayout != t) {
            setupRootView();
        }
        bindData(this.mResult.mRootView, runningTaskInfo);
        if (!runningTaskInfo.isFreeform()) {
            closeDragResizeListener();
            return;
        }
        if (surfaceControl != this.mDecorationContainerSurface || this.mDragResizeListener == null) {
            closeDragResizeListener();
            Context context = this.mContext;
            IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
            ShellExecutor shellExecutor2 = this.mMainExecutor;
            ShellExecutor shellExecutor3 = this.mBgExecutor;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
            Handler handler = this.mHandler;
            Choreographer choreographer = this.mChoreographer;
            int displayId = this.mDisplay.getDisplayId();
            SurfaceControl surfaceControl2 = this.mDecorationContainerSurface;
            DragPositioningCallback dragPositioningCallback = this.mDragPositioningCallback;
            Supplier<SurfaceControl.Builder> supplier = this.mSurfaceControlBuilderSupplier;
            Supplier<SurfaceControl.Transaction> supplier2 = this.mSurfaceControlTransactionSupplier;
            DisplayController displayController = this.mDisplayController;
            CaptionWindowDecoration$$ExternalSyntheticLambda3 captionWindowDecoration$$ExternalSyntheticLambda3 = new CaptionWindowDecoration$$ExternalSyntheticLambda3();
            captionWindowDecoration$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            this.mDragResizeListener = new DragResizeInputListener(context, windowSession, shellExecutor2, shellExecutor3, runningTaskInfo2, handler, choreographer, displayId, surfaceControl2, dragPositioningCallback, supplier, supplier2, displayController, captionWindowDecoration$$ExternalSyntheticLambda3);
        }
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        int scaledTouchSlop = ViewConfiguration.get(((WindowDecorLinearLayout) this.mResult.mRootView).getContext()).getScaledTouchSlop();
        Resources resources = ((WindowDecorLinearLayout) this.mResult.mRootView).getResources();
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
        DragResizeWindowGeometry dragResizeWindowGeometry = new DragResizeWindowGeometry(0, new Size(relayoutResult.mWidth, relayoutResult.mHeight), DragResizeWindowGeometry.getResizeEdgeHandleSize(resources), DragResizeWindowGeometry.getResizeHandleEdgeInset(resources), DragResizeWindowGeometry.getFineResizeCornerSize(resources), DragResizeWindowGeometry.getLargeResizeCornerSize(resources), DragResizeWindowGeometry.DisabledEdge.NONE);
        CaptionWindowDecoration$$ExternalSyntheticLambda4 captionWindowDecoration$$ExternalSyntheticLambda4 = new CaptionWindowDecoration$$ExternalSyntheticLambda4();
        captionWindowDecoration$$ExternalSyntheticLambda4.f$0 = this;
        captionWindowDecoration$$ExternalSyntheticLambda4.f$1 = dragResizeWindowGeometry;
        captionWindowDecoration$$ExternalSyntheticLambda4.f$2 = scaledTouchSlop;
        VarHandle.storeStoreFence();
        dragResizeInputListener.addInitializedCallback(captionWindowDecoration$$ExternalSyntheticLambda4);
    }

    public void setCaptionListeners(View.OnClickListener onClickListener, View.OnTouchListener onTouchListener) {
        this.mOnCaptionButtonClickListener = onClickListener;
        this.mOnCaptionTouchListener = onTouchListener;
    }

    public void setDragPositioningCallback(DragPositioningCallback dragPositioningCallback) {
        this.mDragPositioningCallback = dragPositioningCallback;
    }

    public boolean shouldResizeListenerHandleEvent(@NonNull MotionEvent motionEvent, @NonNull Point point) {
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        return dragResizeInputListener != null && dragResizeInputListener.shouldHandleEvent(motionEvent, point);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, @NonNull Region region) throws Resources.NotFoundException {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        relayout(runningTaskInfo, transaction, transaction, true, this.mTaskDragResizer.isResizingOrAnimating(), z, region, false);
    }
}

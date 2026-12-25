package com.android.wm.shell.bubbles.bar;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewRootImpl;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleExpandedViewManager;
import com.android.wm.shell.bubbles.BubbleOverflowContainerView;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleTaskView;
import com.android.wm.shell.bubbles.BubbleTaskViewListener;
import com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.bubbles.util.BubblePolicyHelper;
import com.android.wm.shell.bubbles.util.DefaultBubblePolicyHelper;
import com.android.wm.shell.dagger.HasWMComponent;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskView;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.EnumSet;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarExpandedView extends FrameLayout implements BubbleTaskViewListener.Callback {
    private static final int INVALID_TASK_ID = -1;
    public BubbleLogger bubbleLogger;

    @Nullable
    private Runnable mAnimateExpansion;

    @Nullable
    private Runnable mAnimateExpansionEndRunnable;
    private int mBottomClip;
    private Bubble mBubble;
    BubblePolicyHelper mBubblePolicyHelper;

    @Nullable
    private BubbleTaskView mBubbleTaskView;
    private BubbleTaskViewListener mBubbleTaskViewListener;
    private int mCaptionHeight;
    private BubbleBarCaptionView mCaptionView;
    private float mCurrentCornerRadius;
    private float mDraggedCornerRadius;
    private int mImeTop;
    private boolean mIsAnimating;
    private boolean mIsClipping;
    private boolean mIsContentVisible;
    private boolean mIsDragging;
    private boolean mIsOverflow;

    @Nullable
    private Supplier<Rect> mLayerBoundsSupplier;

    @Nullable
    private Listener mListener;
    private BubbleExpandedViewManager mManager;
    private BubbleBarMenuViewController mMenuViewController;
    private final EnumSet<ObscuredFlag> mObscuredFlags;

    @Nullable
    private BubbleOverflowContainerView mOverflowView;
    private BubblePositioner mPositioner;
    private float mRestingCornerRadius;

    @Nullable
    private TaskView mTaskView;
    private final Rect mTempBounds;
    public static final FloatProperty<BubbleBarExpandedView> CORNER_RADIUS = new FloatProperty<BubbleBarExpandedView>(SurfaceAnimValueHolder.PROPERTY_CORNER_RADIUS) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView.1
        @Override // android.util.Property
        public Float get(BubbleBarExpandedView bubbleBarExpandedView) {
            return Float.valueOf(bubbleBarExpandedView.getCornerRadius());
        }

        @Override // android.util.FloatProperty
        public void setValue(BubbleBarExpandedView bubbleBarExpandedView, float f) {
            bubbleBarExpandedView.setCornerRadius(f);
        }
    };
    public static final FloatProperty<BubbleBarExpandedView> TASK_VIEW_ALPHA = new FloatProperty<BubbleBarExpandedView>("taskViewAlpha") { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView.2
        @Override // android.util.Property
        public Float get(BubbleBarExpandedView bubbleBarExpandedView) {
            return Float.valueOf(bubbleBarExpandedView.mTaskView != null ? bubbleBarExpandedView.mTaskView.getAlpha() : bubbleBarExpandedView.getAlpha());
        }

        @Override // android.util.FloatProperty
        public void setValue(BubbleBarExpandedView bubbleBarExpandedView, float f) {
            bubbleBarExpandedView.setTaskViewAlpha(f);
        }
    };
    private static final String TAG = "BubbleBarExpandedView";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onBackPressed();

        void onHandleMenuOpened();

        void onTaskCreated();

        void onUnBubbleConversation(String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum ObscuredFlag {
        USER_EDUCATION_VISIBLE,
        HANDLE_MENU_VISIBLE
    }

    public BubbleBarExpandedView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mObscuredFlags = EnumSet.noneOf(ObscuredFlag.class);
        this.mTempBounds = new Rect();
        this.mRestingCornerRadius = 0.0f;
        this.mDraggedCornerRadius = 0.0f;
        this.mCurrentCornerRadius = 0.0f;
        this.mAnimateExpansion = null;
        this.mAnimateExpansionEndRunnable = null;
        this.mIsContentVisible = false;
        this.mIsClipping = false;
        this.mBottomClip = 0;
        this.mImeTop = 0;
        this.mBubblePolicyHelper = DefaultBubblePolicyHelper.INSTANCE;
    }

    private String getBubbleKey() {
        Bubble bubble = this.mBubble;
        return bubble != null ? bubble.getKey() : "null";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initialize$1(View view) {
        this.mMenuViewController.showMenu(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeShowOverflow$2() {
        this.mOverflowView.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onFinishInflate$0(View view, MotionEvent motionEvent) {
        return true;
    }

    private void onClipUpdate() {
        int i = this.mBottomClip;
        boolean z = this.mIsClipping;
        if (i == 0) {
            if (z) {
                this.mIsClipping = false;
                TaskView taskView = this.mTaskView;
                if (taskView != null) {
                    taskView.setClipBounds(null);
                    this.mTaskView.setEnableSurfaceClipping(false);
                }
                invalidateOutline();
                return;
            }
            return;
        }
        if (!z) {
            this.mIsClipping = true;
            TaskView taskView2 = this.mTaskView;
            if (taskView2 != null) {
                taskView2.setEnableSurfaceClipping(true);
            }
        }
        invalidateOutline();
        if (this.mTaskView != null) {
            this.mTaskView.setClipBounds(new Rect(0, 0, this.mTaskView.getWidth(), this.mTaskView.getHeight() - this.mBottomClip));
        }
    }

    private void onTaskViewVisible() {
        if (this.mAnimateExpansion != null) {
            BubbleLog.d("BubbleBarExpandedView.onTaskViewVisible() key=%s animate expansion", getBubbleKey());
            this.mAnimateExpansion.run();
            this.mAnimateExpansion = null;
            this.mAnimateExpansionEndRunnable = null;
        }
    }

    private void setupTaskView() {
        if (this.mBubble.isConvertingToBar()) {
            this.mTaskView.setIsMovingWindows(false);
        }
        addView(this.mTaskView, new FrameLayout.LayoutParams(-1, -1));
        this.mTaskView.setEnableSurfaceClipping(true);
        this.mTaskView.setClipBounds(null);
        this.mTaskView.setCornerRadius(this.mCurrentCornerRadius);
        this.mTaskView.setVisibility(0);
        this.mTaskView.setCaptionInsets(Insets.of(0, this.mCaptionHeight, 0, 0));
    }

    public boolean animateExpansionWhenTaskViewVisible(Runnable runnable, @Nullable Runnable runnable2) {
        BubbleTaskView bubbleTaskView = this.mBubbleTaskView;
        if ((bubbleTaskView != null && bubbleTaskView.isVisible()) || this.mIsOverflow) {
            BubbleLog.d("BubbleBarExpandedView.animateExpansionWhenTaskViewVisible() key=%s animate", getBubbleKey());
            runnable.run();
            return false;
        }
        BubbleLog.d("BubbleBarExpandedView.animateExpansionWhenTaskViewVisible() key=%s wait", getBubbleKey());
        this.mAnimateExpansion = runnable;
        this.mAnimateExpansionEndRunnable = runnable2;
        return true;
    }

    public void applyThemeAttrs() {
        this.mCaptionHeight = getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_caption_height);
        this.mRestingCornerRadius = getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_corner_radius);
        this.mDraggedCornerRadius = getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_corner_radius_dragged);
        float f = this.mRestingCornerRadius;
        this.mCurrentCornerRadius = f;
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setCornerRadius(f);
            this.mTaskView.setCaptionInsets(Insets.of(0, this.mCaptionHeight, 0, 0));
        }
    }

    public void cancelPendingAnimation() {
        if (this.mAnimateExpansion != null) {
            BubbleLog.d("BubbleBarExpandedView.cancelPendingAnimation() key=%s", getBubbleKey());
            this.mAnimateExpansion = null;
            Runnable runnable = this.mAnimateExpansionEndRunnable;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void cleanUpExpandedState() {
        this.mMenuViewController.hideMenu(false);
    }

    public void dump(@NonNull PrintWriter printWriter, @NonNull String str) {
        printWriter.print(str);
        printWriter.println("BubbleBarExpandedView:");
        printWriter.print(str);
        printWriter.print("  taskId: ");
        printWriter.println(getTaskId());
        printWriter.print(str);
        printWriter.print("  contentVisibility: ");
        printWriter.println(this.mIsContentVisible);
        printWriter.print(str);
        printWriter.print("  isAnimating: ");
        printWriter.println(this.mIsAnimating);
        printWriter.print(str);
        printWriter.print("  isDragging: ");
        printWriter.println(this.mIsDragging);
        printWriter.print(str);
        printWriter.print("  isClipping: ");
        printWriter.println(this.mIsClipping);
        printWriter.print(str);
        printWriter.print("  bottomClip: ");
        printWriter.println(this.mBottomClip);
        printWriter.print(str);
        printWriter.print("  imeTop: ");
        printWriter.println(this.mImeTop);
        if (this.mTaskView != null) {
            printWriter.print(str);
            printWriter.print("  tv-alpha: ");
            printWriter.println(this.mTaskView.getAlpha());
            printWriter.print(str);
            printWriter.print("  tv-viewVis: ");
            printWriter.println(this.mTaskView.getVisibility());
            printWriter.print(str);
            printWriter.print("  is task view moving windows: ");
            printWriter.println(this.mTaskView.isMovingWindows());
        }
    }

    public void executeOnTaskViewDraw(Executor executor, SurfaceControl.TransactionCommittedListener transactionCommittedListener) {
        BubbleTaskView bubbleTaskView = this.mBubbleTaskView;
        if (bubbleTaskView == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("BubbleTaskView is null");
            return;
        }
        ViewRootImpl viewRootImpl = bubbleTaskView.getTaskView().getViewRootImpl();
        if (viewRootImpl == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("ViewRootImpl of Bubble TaskView is null");
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.addTransactionCommittedListener(executor, transactionCommittedListener);
        viewRootImpl.applyTransactionOnDraw(transaction);
    }

    @Nullable
    public BubbleTaskView getBubbleTaskView() {
        return this.mBubbleTaskView;
    }

    public BubbleBarCaptionView getCaptionView() {
        return this.mCaptionView;
    }

    public int getContentBottomOnScreen() {
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.getBoundsOnScreen(this.mTempBounds);
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.getBoundsOnScreen(this.mTempBounds);
        }
        return this.mTempBounds.bottom;
    }

    public int getContentHeight() {
        int height;
        int i;
        if (this.mIsOverflow) {
            height = this.mOverflowView.getHeight();
            i = this.mBottomClip;
        } else {
            TaskView taskView = this.mTaskView;
            if (taskView == null) {
                return 0;
            }
            height = taskView.getHeight();
            i = this.mBottomClip;
        }
        return height - i;
    }

    public float getCornerRadius() {
        return this.mCurrentCornerRadius;
    }

    public float getDraggedCornerRadius() {
        return this.mDraggedCornerRadius;
    }

    public BubbleBarHandleView getHandleView() {
        return this.mCaptionView.getHandleView();
    }

    public float getRestingCornerRadius() {
        return this.mRestingCornerRadius;
    }

    public int getTaskId() {
        BubbleTaskViewListener bubbleTaskViewListener = this.mBubbleTaskViewListener;
        if (bubbleTaskViewListener != null) {
            return bubbleTaskViewListener.getTaskId();
        }
        return -1;
    }

    public boolean hideImeIfVisible() {
        if (!this.mPositioner.isImeVisible()) {
            return false;
        }
        this.mManager.hideCurrentInputMethod();
        return true;
    }

    public boolean hideMenuIfVisible() {
        if (!this.mMenuViewController.isMenuVisible()) {
            return false;
        }
        this.mMenuViewController.hideMenu(true);
        return true;
    }

    public void initialize(BubbleExpandedViewManager bubbleExpandedViewManager, BubblePositioner bubblePositioner, boolean z, @Nullable Bubble bubble, @Nullable BubbleTaskView bubbleTaskView) {
        BubbleBarExpandedView bubbleBarExpandedView;
        this.mBubble = bubble;
        this.mManager = bubbleExpandedViewManager;
        this.mPositioner = bubblePositioner;
        this.mIsOverflow = z;
        if (z) {
            BubbleOverflowContainerView bubbleOverflowContainerView = (BubbleOverflowContainerView) LayoutInflater.from(getContext()).inflate(R.layout.bubble_overflow_container, (ViewGroup) null);
            this.mOverflowView = bubbleOverflowContainerView;
            bubbleOverflowContainerView.initialize(bubbleExpandedViewManager, bubblePositioner);
            addView(this.mOverflowView);
            this.mCaptionView.setVisibility(8);
            getHandleView().setVisibility(8);
            bubbleBarExpandedView = this;
        } else {
            this.mBubbleTaskView = bubbleTaskView;
            this.mTaskView = bubbleTaskView.getTaskView();
            bubbleBarExpandedView = this;
            bubbleBarExpandedView.mBubbleTaskViewListener = new BubbleTaskViewListener(((FrameLayout) this).mContext, bubbleTaskView, bubbleBarExpandedView, bubbleExpandedViewManager, this);
            if (bubbleBarExpandedView.mTaskView.getParent() != null) {
                ((ViewGroup) bubbleBarExpandedView.mTaskView.getParent()).removeView(bubbleBarExpandedView.mTaskView);
            }
            bubbleBarExpandedView.setupTaskView();
            bubbleBarExpandedView.getHandleView().setAccessibilityDelegate(new HandleViewAccessibilityDelegate(bubbleBarExpandedView, 0));
        }
        BubbleBarMenuViewController bubbleBarMenuViewController = new BubbleBarMenuViewController(((FrameLayout) bubbleBarExpandedView).mContext, bubbleBarExpandedView.getHandleView(), bubbleBarExpandedView);
        bubbleBarExpandedView.mMenuViewController = bubbleBarMenuViewController;
        bubbleBarMenuViewController.setListener(new BubbleBarMenuViewController.Listener() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView.4
            @Override // com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController.Listener
            public void onDismissBubble(Bubble bubble2) {
                BubbleBarExpandedView.this.mManager.dismissBubble(bubble2, 1);
                BubbleBarExpandedView.this.bubbleLogger.log(bubble2, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_DISMISSED_APP_MENU);
            }

            @Override // com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController.Listener
            public void onMenuVisibilityChanged(boolean z2) {
                BubbleBarExpandedView.this.setObscured(z2, ObscuredFlag.HANDLE_MENU_VISIBLE);
                BubbleBarExpandedView bubbleBarExpandedView2 = BubbleBarExpandedView.this;
                if (!z2) {
                    bubbleBarExpandedView2.getHandleView().setFocusable(true);
                    BubbleBarExpandedView.this.getHandleView().setImportantForAccessibility(0);
                } else {
                    if (bubbleBarExpandedView2.mListener != null) {
                        BubbleBarExpandedView.this.mListener.onHandleMenuOpened();
                    }
                    BubbleBarExpandedView.this.getHandleView().setFocusable(false);
                    BubbleBarExpandedView.this.getHandleView().setImportantForAccessibility(2);
                }
            }

            @Override // com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController.Listener
            public void onMoveToFullscreen(Bubble bubble2) {
                if (BubbleBarExpandedView.this.mTaskView != null) {
                    BubbleBarExpandedView.this.mTaskView.moveToFullscreen();
                }
            }

            @Override // com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController.Listener
            public void onOpenAppSettings(Bubble bubble2) {
                BubbleBarExpandedView.this.mManager.collapseStack();
                ((FrameLayout) BubbleBarExpandedView.this).mContext.startActivityAsUser(bubble2.getSettingsIntent(((FrameLayout) BubbleBarExpandedView.this).mContext), bubble2.getUser());
                BubbleBarExpandedView.this.bubbleLogger.log(bubble2, BubbleLogger.Event.BUBBLE_BAR_APP_MENU_GO_TO_SETTINGS);
            }

            @Override // com.android.wm.shell.bubbles.bar.BubbleBarMenuViewController.Listener
            public void onUnBubbleConversation(Bubble bubble2) {
                if (BubbleBarExpandedView.this.mListener != null) {
                    BubbleBarExpandedView.this.mListener.onUnBubbleConversation(bubble2.getKey());
                }
                BubbleBarExpandedView.this.bubbleLogger.log(bubble2, BubbleLogger.Event.BUBBLE_BAR_APP_MENU_OPT_OUT);
            }
        });
        BubbleBarHandleView handleView = bubbleBarExpandedView.getHandleView();
        BubbleBarExpandedView$$ExternalSyntheticLambda1 bubbleBarExpandedView$$ExternalSyntheticLambda1 = new BubbleBarExpandedView$$ExternalSyntheticLambda1();
        bubbleBarExpandedView$$ExternalSyntheticLambda1.f$0 = bubbleBarExpandedView;
        VarHandle.storeStoreFence();
        handleView.setOnClickListener(bubbleBarExpandedView$$ExternalSyntheticLambda1);
    }

    public boolean isAnimating() {
        return this.mIsAnimating;
    }

    public boolean isSurfaceZOrderedOnTop() {
        TaskView taskView = this.mTaskView;
        return taskView != null && taskView.isZOrderedOnTop();
    }

    public void maybeShowOverflow() {
        if (this.mOverflowView != null) {
            BubbleBarExpandedView$$ExternalSyntheticLambda2 bubbleBarExpandedView$$ExternalSyntheticLambda2 = new BubbleBarExpandedView$$ExternalSyntheticLambda2();
            bubbleBarExpandedView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            post(bubbleBarExpandedView$$ExternalSyntheticLambda2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
    public void onBackPressed() {
        Listener listener = this.mListener;
        if (listener == null) {
            return;
        }
        listener.onBackPressed();
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
    public void onContentVisibilityChanged(boolean z) {
        if (z) {
            onTaskViewVisible();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mMenuViewController.hideMenu(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Context context = getContext();
        if (context instanceof HasWMComponent) {
            ((HasWMComponent) context).getWMComponent().inject(this);
        }
        setElevation(getResources().getDimensionPixelSize(R.dimen.bubble_elevation));
        this.mCaptionHeight = context.getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_caption_height);
        this.mCaptionView = (BubbleBarCaptionView) findViewById(R.id.bubble_bar_caption_view);
        applyThemeAttrs();
        setClipToOutline(true);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView.3
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight() - BubbleBarExpandedView.this.mBottomClip, BubbleBarExpandedView.this.mCurrentCornerRadius);
            }
        });
        setOnTouchListener(new BubbleBarExpandedView$$ExternalSyntheticLambda0());
    }

    public void onImeTopChanged(int i) {
        this.mImeTop = i;
        this.mBottomClip = Math.max(getContentBottomOnScreen() - this.mImeTop, 0);
        onClipUpdate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.layout(i, i2, i3, taskView.getMeasuredHeight() + i2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mTaskView != null) {
            measureChild(this.mTaskView, i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), View.MeasureSpec.getMode(i2)));
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
    public void onTaskCreated() {
        if (this.mTaskView != null && !this.mBubble.isConvertingToBar()) {
            this.mTaskView.setAlpha(0.0f);
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onTaskCreated();
        }
        onTaskViewVisible();
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.TaskDescription taskDescription;
        if (this.mManager != null && runningTaskInfo != null && !this.mBubblePolicyHelper.isValidToBubble(runningTaskInfo)) {
            this.mManager.collapseStack();
        } else if (this.mCaptionView != null && runningTaskInfo != null && (taskDescription = runningTaskInfo.taskDescription) != null) {
            int statusBarColor = taskDescription.getStatusBarColor();
            int backgroundColor = runningTaskInfo.taskDescription.getBackgroundColor();
            if (Color.alpha(statusBarColor) == 255) {
                this.mCaptionView.setBackgroundColor(statusBarColor);
            } else if (Color.alpha(backgroundColor) == 255) {
                this.mCaptionView.setBackgroundColor(backgroundColor);
            }
        }
        if (this.mBubble == null || runningTaskInfo == null) {
            return;
        }
        boolean z = runningTaskInfo.isResizeable;
        this.mBubble.setIsTaskValidToBubbleOnSmallScreen(z || (!z && ContextUtils.getSupportsNonResizableMultiWindowOnSmallScreen(((FrameLayout) this).mContext)));
    }

    public void resetBottomClip() {
        this.mBottomClip = 0;
        onClipUpdate();
    }

    public void setAnimating(boolean z) {
        this.mIsAnimating = z;
        if (z) {
            return;
        }
        setContentVisibility(this.mIsContentVisible);
    }

    public void setContentVisibility(boolean z) {
        this.mIsContentVisible = z;
        TaskView taskView = this.mTaskView;
        if (taskView == null || this.mIsAnimating) {
            return;
        }
        taskView.setAlpha(z ? 1.0f : 0.0f);
    }

    public void setCornerRadius(float f) {
        if (this.mCurrentCornerRadius != f) {
            this.mCurrentCornerRadius = f;
            TaskView taskView = this.mTaskView;
            if (taskView != null) {
                taskView.setCornerRadius(f);
            }
            invalidateOutline();
        }
    }

    public void setDragging(boolean z) {
        if (z != this.mIsDragging) {
            this.mIsDragging = z;
            if (z && this.mPositioner.isImeVisible()) {
                this.mManager.hideCurrentInputMethod();
            }
        }
    }

    public void setLayerBoundsSupplier(@Nullable Supplier<Rect> supplier) {
        this.mLayerBoundsSupplier = supplier;
    }

    public void setListener(@Nullable Listener listener) {
        this.mListener = listener;
    }

    public void setObscured(boolean z, ObscuredFlag obscuredFlag) {
        if (this.mTaskView == null || this.mLayerBoundsSupplier == null) {
            return;
        }
        if (z && this.mObscuredFlags.add(obscuredFlag)) {
            this.mTaskView.setObscuredTouchRect(this.mLayerBoundsSupplier.get());
        } else {
            if (z) {
                return;
            }
            this.mObscuredFlags.remove(obscuredFlag);
            if (this.mObscuredFlags.isEmpty()) {
                this.mTaskView.setObscuredTouchRect(null);
            }
        }
    }

    public void setSurfaceZOrderedOnTop(boolean z) {
        TaskView taskView = this.mTaskView;
        if (taskView == null) {
            return;
        }
        taskView.setZOrderedOnTop(z, true);
    }

    public void setTaskViewAlpha(float f) {
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setAlpha(f);
        }
        setAlpha(f);
    }

    public void update(Bubble bubble) {
        this.mBubble = bubble;
        this.mBubbleTaskViewListener.setBubble(bubble);
        this.mMenuViewController.updateMenu(bubble);
    }

    public void updateBottomClip() {
        if (this.mIsClipping) {
            onImeTopChanged(this.mImeTop);
        }
    }

    public void updateFontSize() {
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateFontSize();
        }
    }

    public void updateLocale() {
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateLocale();
        }
    }

    public void updateTheme() {
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateTheme();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class HandleViewAccessibilityDelegate extends View.AccessibilityDelegate {
        private HandleViewAccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, BubbleBarExpandedView.this.getResources().getString(R.string.bubble_accessibility_action_expand_menu)));
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_DISMISS);
            if (BubbleBarExpandedView.this.mPositioner.isBubbleBarOnLeft()) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bubble_bar_right, BubbleBarExpandedView.this.getResources().getString(R.string.bubble_accessibility_action_move_bar_right)));
            } else {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bubble_bar_left, BubbleBarExpandedView.this.getResources().getString(R.string.bubble_accessibility_action_move_bar_left)));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, @Nullable Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 524288) {
                BubbleBarExpandedView.this.mManager.collapseStack();
                return true;
            }
            if (i == 1048576) {
                BubbleBarExpandedView.this.mManager.dismissBubble(BubbleBarExpandedView.this.mBubble, 1);
                return true;
            }
            if (i == R.id.action_move_bubble_bar_left) {
                BubbleBarExpandedView.this.mManager.updateBubbleBarLocation(BubbleBarLocation.LEFT, 6);
                return true;
            }
            if (i != R.id.action_move_bubble_bar_right) {
                return false;
            }
            BubbleBarExpandedView.this.mManager.updateBubbleBarLocation(BubbleBarLocation.RIGHT, 6);
            return true;
        }

        public /* synthetic */ HandleViewAccessibilityDelegate(BubbleBarExpandedView bubbleBarExpandedView, int i) {
            this();
        }
    }

    public BubbleBarExpandedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarExpandedView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarExpandedView(Context context) {
        this(context, null);
    }
}

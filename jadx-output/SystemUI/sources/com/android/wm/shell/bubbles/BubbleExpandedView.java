package com.android.wm.shell.bubbles;

import android.annotation.NonNull;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.CornerPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.IntProperty;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.window.ScreenCaptureInternal;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubbleTaskViewListener;
import com.android.wm.shell.bubbles.util.BubblePolicyHelper;
import com.android.wm.shell.bubbles.util.DefaultBubblePolicyHelper;
import com.android.wm.shell.common.AlphaOptimizedButton;
import com.android.wm.shell.shared.TriangleShape;
import com.android.wm.shell.shared.TypefaceUtils;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskView;
import com.oplus.graphics.OplusOutline;
import com.oplus.view.OplusSmoothRoundedManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleExpandedView extends LinearLayout {
    private static final String TAG = "Bubbles";
    private int mBackgroundColorFloating;
    private int mBottomClip;
    private Bubble mBubble;
    private BubblePolicyHelper mBubblePolicyHelper;
    private float mCornerRadius;
    private ShapeDrawable mCurrentPointer;
    private final FrameLayout mExpandedViewContainer;
    private int[] mExpandedViewContainerLocation;
    private boolean mImeVisible;
    private boolean mIsAnimating;
    private boolean mIsClipping;
    private boolean mIsContentVisible;
    private boolean mIsOverflow;
    private int mLeftClip;
    private ShapeDrawable mLeftPointer;
    private AlphaOptimizedButton mManageButton;
    private BubbleExpandedViewManager mManager;
    private boolean mNeedsNewHeight;
    private BubbleOverflowContainerView mOverflowView;
    private PendingIntent mPendingIntent;
    private CornerPathEffect mPointerEffect;
    private int mPointerHeight;
    private float mPointerOverlap;
    private final PointF mPointerPos;
    private float mPointerRadius;
    private View mPointerView;
    private int mPointerWidth;
    private BubblePositioner mPositioner;
    private int mRightClip;
    private ShapeDrawable mRightPointer;
    private BubbleStackView mStackView;
    private TaskView mTaskView;
    private BubbleTaskViewListener mTaskViewListener;
    private int mTopClip;
    private ShapeDrawable mTopPointer;
    private boolean mUsingMaxHeight;
    public static final IntProperty<BubbleExpandedView> BOTTOM_CLIP_PROPERTY = new IntProperty<BubbleExpandedView>("bottomClip") { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.1
        @Override // android.util.Property
        public Integer get(BubbleExpandedView bubbleExpandedView) {
            return Integer.valueOf(bubbleExpandedView.mBottomClip);
        }

        @Override // android.util.IntProperty
        public void setValue(BubbleExpandedView bubbleExpandedView, int i) {
            bubbleExpandedView.setBottomClip(i);
        }
    };
    public static final FloatProperty<BubbleExpandedView> CONTENT_ALPHA = new FloatProperty<BubbleExpandedView>("contentAlpha") { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.2
        @Override // android.util.Property
        public Float get(BubbleExpandedView bubbleExpandedView) {
            return Float.valueOf(bubbleExpandedView.getContentAlpha());
        }

        @Override // android.util.FloatProperty
        public void setValue(BubbleExpandedView bubbleExpandedView, float f) {
            bubbleExpandedView.setContentAlpha(f);
        }
    };
    public static final FloatProperty<BubbleExpandedView> BACKGROUND_ALPHA = new FloatProperty<BubbleExpandedView>("backgroundAlpha") { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.3
        @Override // android.util.Property
        public Float get(BubbleExpandedView bubbleExpandedView) {
            return Float.valueOf(bubbleExpandedView.getAlpha());
        }

        @Override // android.util.FloatProperty
        public void setValue(BubbleExpandedView bubbleExpandedView, float f) {
            bubbleExpandedView.setBackgroundAlpha(f);
        }
    };
    public static final FloatProperty<BubbleExpandedView> MANAGE_BUTTON_ALPHA = new FloatProperty<BubbleExpandedView>("manageButtonAlpha") { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.4
        @Override // android.util.Property
        public Float get(BubbleExpandedView bubbleExpandedView) {
            return Float.valueOf(bubbleExpandedView.mManageButton.getAlpha());
        }

        @Override // android.util.FloatProperty
        public void setValue(BubbleExpandedView bubbleExpandedView, float f) {
            bubbleExpandedView.mManageButton.setAlpha(f);
        }
    };

    public BubbleExpandedView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mIsContentVisible = false;
        this.mIsAnimating = false;
        this.mPointerPos = new PointF();
        this.mCornerRadius = 0.0f;
        this.mLeftClip = 0;
        this.mTopClip = 0;
        this.mRightClip = 0;
        this.mBottomClip = 0;
        this.mExpandedViewContainer = new FrameLayout(getContext());
        this.mBubblePolicyHelper = DefaultBubblePolicyHelper.INSTANCE;
    }

    private int getContentWidth() {
        return this.mPositioner.getTaskViewContentWidth(this.mPositioner.isStackOnLeft(this.mStackView.getStackPosition()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onFinishInflate$0(View view, MotionEvent motionEvent) {
        if (this.mTaskView == null) {
            return false;
        }
        Rect rect = new Rect();
        this.mTaskView.getBoundsOnScreen(rect);
        return motionEvent.getRawY() >= ((float) rect.top) && motionEvent.getRawY() <= ((float) rect.bottom) && (motionEvent.getRawX() < ((float) rect.left) || motionEvent.getRawX() > ((float) rect.right));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setManageClickListener$2(View view) {
        this.mStackView.onManageBubbleClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPointerPosition$5(boolean z, boolean z2, float f, boolean z3, boolean z4) {
        this.mCurrentPointer = z ? z2 ? this.mLeftPointer : this.mRightPointer : this.mTopPointer;
        updatePointerViewIfExists();
        PointF pointF = this.mPointerPos;
        if (z) {
            pointF.y = f - (this.mPointerWidth / 2.0f);
            if (z3) {
                pointF.x = z2 ? -((getWidth() - ((LinearLayout) this).mPaddingLeft) - this.mPointerOverlap) : this.mPointerHeight - this.mPointerOverlap;
            } else {
                pointF.x = z2 ? (-this.mPointerHeight) + this.mPointerOverlap : (getWidth() - ((LinearLayout) this).mPaddingRight) - this.mPointerOverlap;
            }
        } else {
            pointF.y = this.mPointerOverlap;
            if (z3) {
                pointF.x = (this.mPointerWidth / 2.0f) + (-((getWidth() - ((LinearLayout) this).mPaddingLeft) - f));
            } else {
                pointF.x = f - (this.mPointerWidth / 2.0f);
            }
        }
        View view = this.mPointerView;
        if (z4) {
            view.animate().translationX(this.mPointerPos.x).translationY(this.mPointerPos.y).start();
            return;
        }
        view.setTranslationY(this.mPointerPos.y);
        this.mPointerView.setTranslationX(this.mPointerPos.x);
        this.mPointerView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateManageButtonIfExists$1() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bubble_manage_button_touch_area_height);
        Rect rect = new Rect();
        this.mManageButton.getHitRect(rect);
        int iHeight = (dimensionPixelSize - rect.height()) / 2;
        rect.top -= iHeight;
        rect.bottom += iHeight;
        setTouchDelegate(new TouchDelegate(rect, this.mManageButton));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateView$3() {
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.onLocationChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateView$4() {
        this.mOverflowView.show();
    }

    private void setManageClickListener() {
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        BubbleExpandedView$$ExternalSyntheticLambda1 bubbleExpandedView$$ExternalSyntheticLambda1 = new BubbleExpandedView$$ExternalSyntheticLambda1();
        bubbleExpandedView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        alphaOptimizedButton.setOnClickListener(bubbleExpandedView$$ExternalSyntheticLambda1);
    }

    private void updateExpandedViewContainerBackground() {
        if (!this.mIsContentVisible || this.mIsOverflow) {
            this.mExpandedViewContainer.setBackgroundColor(this.mBackgroundColorFloating);
        } else {
            this.mExpandedViewContainer.setBackgroundColor(0);
        }
    }

    private void updateManageButtonIfExists() {
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton == null) {
            return;
        }
        int visibility = alphaOptimizedButton.getVisibility();
        removeView(this.mManageButton);
        AlphaOptimizedButton alphaOptimizedButton2 = (AlphaOptimizedButton) LayoutInflater.from(new ContextThemeWrapper(getContext(), android.R.style.Theme.DeviceDefault.DayNight)).inflate(R.layout.bubble_manage_button, (ViewGroup) this, false);
        this.mManageButton = alphaOptimizedButton2;
        addView(alphaOptimizedButton2);
        TypefaceUtils.setTypeface(this.mManageButton, TypefaceUtils.FontFamily.GSF_LABEL_LARGE);
        this.mManageButton.setVisibility(visibility);
        setManageClickListener();
        BubbleExpandedView$$ExternalSyntheticLambda2 bubbleExpandedView$$ExternalSyntheticLambda2 = new BubbleExpandedView$$ExternalSyntheticLambda2(2);
        bubbleExpandedView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        post(bubbleExpandedView$$ExternalSyntheticLambda2);
    }

    private void updatePointerViewIfExists() {
        View view = this.mPointerView;
        if (view == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        ShapeDrawable shapeDrawable = this.mCurrentPointer;
        if (shapeDrawable == this.mLeftPointer || shapeDrawable == this.mRightPointer) {
            layoutParams.width = this.mPointerHeight;
            layoutParams.height = this.mPointerWidth;
        } else {
            layoutParams.width = this.mPointerWidth;
            layoutParams.height = this.mPointerHeight;
        }
        shapeDrawable.setTint(this.mBackgroundColorFloating);
        Paint paint = this.mCurrentPointer.getPaint();
        paint.setColor(this.mBackgroundColorFloating);
        paint.setPathEffect(this.mPointerEffect);
        this.mPointerView.setLayoutParams(layoutParams);
        this.mPointerView.setBackground(this.mCurrentPointer);
    }

    public void applyThemeAttrs() {
        TypedArray typedArrayObtainStyledAttributes = ((LinearLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.attr.dialogCornerRadius});
        ScreenDecorationsUtils.supportsRoundedCornersOnWindows(((LinearLayout) this).mContext.getResources());
        this.mCornerRadius = getResources().getDimensionPixelOffset(R.dimen.bubble_task_view_corner_radius);
        this.mBackgroundColorFloating = ((LinearLayout) this).mContext.getColor(android.R.color.ripple_material_dark);
        updateExpandedViewContainerBackground();
        int color = ((LinearLayout) this).mContext.getColor(android.R.color.safe_mode_text);
        typedArrayObtainStyledAttributes.recycle();
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton != null) {
            alphaOptimizedButton.getBackground().setColorFilter(color, PorterDuff.Mode.SRC_IN);
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setCornerRadius(this.mCornerRadius);
        }
        updatePointerViewIfExists();
        updateManageButtonIfExists();
    }

    public void cleanUpExpandedState() {
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setVisibility(8);
            this.mTaskView = null;
        }
    }

    public void dump(@NonNull PrintWriter printWriter, @NonNull String str) {
        printWriter.print(str);
        printWriter.println("BubbleExpandedView:");
        printWriter.print(str);
        printWriter.print("  taskId: ");
        printWriter.println(getTaskId());
        printWriter.print(str);
        printWriter.print("  stackView: ");
        printWriter.println(this.mStackView);
        printWriter.print(str);
        printWriter.print("  contentVisibility: ");
        printWriter.println(this.mIsContentVisible);
        printWriter.print(str);
        printWriter.print("  isAnimating: ");
        printWriter.println(this.mIsAnimating);
        if (this.mTaskView != null) {
            printWriter.print(str);
            printWriter.print("  tv-alpha: ");
            printWriter.println(this.mTaskView.getAlpha());
            printWriter.print(str);
            printWriter.print("  tv-viewVis: ");
            printWriter.println(this.mTaskView.getVisibility());
            printWriter.print(str);
            printWriter.print("  tv-clipBounds: ");
            printWriter.println(this.mTaskView.getClipBounds());
            printWriter.print(str);
            printWriter.print("  tv-cornerRadius: ");
            printWriter.println(this.mTaskView.getCornerRadius());
            printWriter.print(str);
            printWriter.print("  tv-zOrderedOnTop: ");
            printWriter.println(this.mTaskView.isZOrderedOnTop());
        }
        printWriter.print(str);
        printWriter.print("  v-alpha: ");
        printWriter.println(getAlpha());
        printWriter.print(str);
        printWriter.print("  v-viewVis: ");
        printWriter.println(getVisibility());
        printWriter.print(str);
        printWriter.print("  v-cornerRadius: ");
        printWriter.println(this.mCornerRadius);
        printWriter.print(str);
        printWriter.print("  isClipping: ");
        printWriter.println(this.mIsClipping);
        printWriter.print(str);
        printWriter.println(String.format("  clip: left=%d, top=%d, right=%d, bottom=%d", Integer.valueOf(this.mLeftClip), Integer.valueOf(this.mTopClip), Integer.valueOf(this.mRightClip), Integer.valueOf(this.mBottomClip)));
    }

    @VisibleForTesting
    public String getBubbleKey() {
        Bubble bubble = this.mBubble;
        if (bubble != null) {
            return bubble.getKey();
        }
        if (this.mIsOverflow) {
            return BubbleOverflow.KEY;
        }
        return null;
    }

    public float getContentAlpha() {
        if (this.mIsOverflow) {
            return this.mOverflowView.getAlpha();
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            return taskView.getAlpha();
        }
        return 1.0f;
    }

    public int getContentBottomOnScreen() {
        Rect rect = new Rect();
        if (this.mIsOverflow) {
            this.mOverflowView.getBoundsOnScreen(rect);
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.getBoundsOnScreen(rect);
        }
        return rect.bottom;
    }

    public int getContentHeight() {
        int height;
        int i;
        if (this.mIsOverflow) {
            height = this.mOverflowView.getHeight() - this.mTopClip;
            i = this.mBottomClip;
        } else {
            TaskView taskView = this.mTaskView;
            if (taskView == null) {
                return 0;
            }
            height = taskView.getHeight() - this.mTopClip;
            i = this.mBottomClip;
        }
        return height - i;
    }

    public boolean getContentVisibility() {
        return this.mIsContentVisible;
    }

    public float getCornerRadius() {
        return this.mCornerRadius;
    }

    public void getManageButtonBoundsOnScreen(Rect rect) {
        this.mManageButton.getBoundsOnScreen(rect);
    }

    public int getManageButtonMargin() {
        return ((LinearLayout.LayoutParams) this.mManageButton.getLayoutParams()).getMarginStart();
    }

    @VisibleForTesting
    public BubbleOverflowContainerView getOverflow() {
        return this.mOverflowView;
    }

    public int getTaskId() {
        BubbleTaskViewListener bubbleTaskViewListener = this.mTaskViewListener;
        if (bubbleTaskViewListener != null) {
            return bubbleTaskViewListener.getTaskId();
        }
        return -1;
    }

    public TaskView getTaskView() {
        return this.mTaskView;
    }

    public int[] getTaskViewLocationOnScreen() {
        if (this.mIsOverflow) {
            return this.mOverflowView.getLocationOnScreen();
        }
        TaskView taskView = this.mTaskView;
        return taskView != null ? taskView.getLocationOnScreen() : new int[]{0, 0};
    }

    @VisibleForTesting
    public void initialize(BubbleExpandedViewManager bubbleExpandedViewManager, BubbleStackView bubbleStackView, BubblePositioner bubblePositioner, boolean z, BubbleTaskView bubbleTaskView) {
        this.mManager = bubbleExpandedViewManager;
        this.mStackView = bubbleStackView;
        this.mIsOverflow = z;
        this.mPositioner = bubblePositioner;
        if (z) {
            BubbleOverflowContainerView bubbleOverflowContainerView = (BubbleOverflowContainerView) LayoutInflater.from(getContext()).inflate(R.layout.bubble_overflow_container, (ViewGroup) null);
            this.mOverflowView = bubbleOverflowContainerView;
            bubbleOverflowContainerView.initialize(bubbleExpandedViewManager, bubblePositioner);
            this.mExpandedViewContainer.addView(this.mOverflowView, new FrameLayout.LayoutParams(-1, -1));
            this.mExpandedViewContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            bringChildToFront(this.mOverflowView);
            this.mManageButton.setVisibility(8);
            return;
        }
        TaskView taskView = bubbleTaskView.getTaskView();
        this.mTaskView = taskView;
        taskView.setCaptionInsets(null);
        this.mTaskView.setVisibility(0);
        this.mTaskViewListener = new BubbleTaskViewListener(((LinearLayout) this).mContext, bubbleTaskView, this, bubbleExpandedViewManager, new BubbleTaskViewListener.Callback() { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.6
            @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
            public void onBackPressed() {
                BubbleExpandedView.this.mStackView.onBackPressed();
            }

            @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
            public void onContentVisibilityChanged(boolean z2) {
                BubbleExpandedView.this.setContentVisibility(z2);
            }

            @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
            public void onTaskCreated() {
                BubbleExpandedView.this.setContentVisibility(true);
            }

            @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
            public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
                if (BubbleExpandedView.this.mBubble == null || runningTaskInfo == null) {
                    return;
                }
                boolean z2 = runningTaskInfo.isResizeable;
                BubbleExpandedView.this.mBubble.setIsTaskValidToBubbleOnSmallScreen(z2 || (!z2 && ContextUtils.getSupportsNonResizableMultiWindowOnSmallScreen(((LinearLayout) BubbleExpandedView.this).mContext)));
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getContentWidth(), -1);
        if (this.mTaskView.getParent() != null) {
            ((ViewGroup) this.mTaskView.getParent()).removeView(this.mTaskView);
        }
        this.mTaskView.setClipBounds(null);
        this.mExpandedViewContainer.addView(this.mTaskView, layoutParams);
        bringChildToFront(this.mTaskView);
    }

    public boolean isCleanupDeferred() {
        Bubble bubble = this.mBubble;
        return bubble != null && bubble.isCleanupDeferred();
    }

    public boolean isShowingLeftPointer() {
        return this.mCurrentPointer == this.mLeftPointer;
    }

    public boolean isShowingRightPointer() {
        return this.mCurrentPointer == this.mRightPointer;
    }

    public boolean isUsingMaxHeight() {
        return this.mUsingMaxHeight;
    }

    public void movePointerBy(float f, float f2) {
        this.mPointerView.setTranslationX(this.mPointerPos.x + f);
        this.mPointerView.setTranslationY(this.mPointerPos.y + f2);
    }

    public void onContainerClipUpdate() {
        if (this.mTopClip == 0 && this.mBottomClip == 0 && this.mRightClip == 0 && this.mLeftClip == 0) {
            if (this.mIsClipping) {
                this.mIsClipping = false;
                TaskView taskView = this.mTaskView;
                if (taskView != null) {
                    taskView.setClipBounds(null);
                    this.mTaskView.setEnableSurfaceClipping(false);
                }
                this.mExpandedViewContainer.invalidateOutline();
                return;
            }
            return;
        }
        if (!this.mIsClipping) {
            this.mIsClipping = true;
            TaskView taskView2 = this.mTaskView;
            if (taskView2 != null) {
                taskView2.setEnableSurfaceClipping(true);
            }
        }
        this.mExpandedViewContainer.invalidateOutline();
        if (this.mTaskView != null) {
            this.mTaskView.setClipBounds(new Rect(this.mLeftClip, this.mTopClip, this.mTaskView.getWidth() - this.mRightClip, this.mTaskView.getHeight() - this.mBottomClip));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mImeVisible = false;
        this.mNeedsNewHeight = false;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mManageButton = (AlphaOptimizedButton) LayoutInflater.from(getContext()).inflate(R.layout.bubble_manage_button, (ViewGroup) this, false);
        updateDimensions();
        View viewFindViewById = findViewById(R.id.pointer_view);
        this.mPointerView = viewFindViewById;
        this.mCurrentPointer = this.mTopPointer;
        viewFindViewById.setVisibility(4);
        setContentVisibility(false);
        this.mExpandedViewContainer.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.5
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                new OplusOutline(outline).setSmoothRoundRect(BubbleExpandedView.this.mLeftClip, BubbleExpandedView.this.mTopClip, view.getWidth() - BubbleExpandedView.this.mRightClip, view.getHeight() - BubbleExpandedView.this.mBottomClip, BubbleExpandedView.this.mCornerRadius, OplusSmoothRoundedManager.getDefaultWeight());
            }
        });
        this.mExpandedViewContainer.setClipToOutline(true);
        this.mExpandedViewContainer.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        addView(this.mExpandedViewContainer);
        bringChildToFront(this.mManageButton);
        setManageClickListener();
        applyThemeAttrs();
        setClipToPadding(false);
        BubbleExpandedView$$ExternalSyntheticLambda4 bubbleExpandedView$$ExternalSyntheticLambda4 = new BubbleExpandedView$$ExternalSyntheticLambda4();
        bubbleExpandedView$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        setOnTouchListener(bubbleExpandedView$$ExternalSyntheticLambda4);
        setLayoutDirection(3);
    }

    public void setAnimating(boolean z) {
        this.mIsAnimating = z;
        if (z) {
            return;
        }
        setContentVisibility(this.mIsContentVisible);
    }

    public void setBackgroundAlpha(float f) {
        this.mPointerView.setAlpha(f);
        setAlpha(f);
    }

    public void setBottomClip(int i) {
        this.mBottomClip = i;
        onContainerClipUpdate();
    }

    public void setContentAlpha(float f) {
        if (this.mIsOverflow) {
            this.mOverflowView.setAlpha(f);
            return;
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setAlpha(f);
        }
    }

    public void setContentTranslationY(float f) {
        this.mExpandedViewContainer.setTranslationY(f);
        if (f <= 0.0f) {
            if (isShowingLeftPointer() || isShowingRightPointer()) {
                float bottom = ((this.mExpandedViewContainer.getBottom() - this.mBottomClip) - this.mCornerRadius) + f;
                float f2 = this.mPointerPos.y + this.mPointerHeight;
                float f3 = f2 > bottom ? f2 - bottom : 0.0f;
                if (isShowingLeftPointer()) {
                    movePointerBy(f3, 0.0f);
                } else {
                    movePointerBy(-f3, 0.0f);
                }
                this.mPointerView.setVisibility(f3 > ((float) this.mPointerWidth) ? 4 : 0);
            }
        }
    }

    public void setContentVisibility(boolean z) {
        BubbleLog.d("BubbleExpandedView.setContentVisibility: visible = %b, task view exists = %b, animating = %b", Boolean.valueOf(z), Boolean.valueOf(this.mTaskView != null), Boolean.valueOf(this.mIsAnimating));
        this.mIsContentVisible = z;
        updateExpandedViewContainerBackground();
        TaskView taskView = this.mTaskView;
        if (taskView == null || this.mIsAnimating) {
            return;
        }
        taskView.setAlpha(z ? 1.0f : 0.0f);
        this.mPointerView.setAlpha(z ? 1.0f : 0.0f);
    }

    public void setImeVisible(boolean z) {
        this.mImeVisible = z;
        if (z || !this.mNeedsNewHeight) {
            return;
        }
        updateHeight(false);
    }

    public void setManageButtonAlpha(float f) {
        this.mManageButton.setAlpha(f);
    }

    public void setManageButtonTranslationY(float f) {
        this.mManageButton.setTranslationY(f);
    }

    public void setPointerPosition(float f, boolean z, boolean z2) {
        boolean z3 = ListPopupWindow$$ExternalSyntheticOutline0.m(((LinearLayout) this).mContext) == 1;
        boolean zShowBubblesVertically = this.mPositioner.showBubblesVertically();
        setPadding((int) ((zShowBubblesVertically && z) ? this.mPointerHeight - this.mPointerOverlap : 0.0f), (int) (zShowBubblesVertically ? 0.0f : this.mPointerHeight - this.mPointerOverlap), (int) ((!zShowBubblesVertically || z) ? 0.0f : this.mPointerHeight - this.mPointerOverlap), 0);
        float pointerPosition = this.mPositioner.getPointerPosition(f);
        if (this.mPositioner.showBubblesVertically()) {
            pointerPosition -= this.mPositioner.getExpandedViewY(this.mBubble, f);
        }
        BubbleExpandedView$$ExternalSyntheticLambda0 bubbleExpandedView$$ExternalSyntheticLambda0 = new BubbleExpandedView$$ExternalSyntheticLambda0();
        bubbleExpandedView$$ExternalSyntheticLambda0.f$0 = this;
        bubbleExpandedView$$ExternalSyntheticLambda0.f$1 = zShowBubblesVertically;
        bubbleExpandedView$$ExternalSyntheticLambda0.f$2 = z;
        bubbleExpandedView$$ExternalSyntheticLambda0.f$3 = pointerPosition;
        bubbleExpandedView$$ExternalSyntheticLambda0.f$4 = z3;
        bubbleExpandedView$$ExternalSyntheticLambda0.f$5 = z2;
        VarHandle.storeStoreFence();
        post(bubbleExpandedView$$ExternalSyntheticLambda0);
    }

    public void setSurfaceZOrderedOnTop(boolean z) {
        TaskView taskView = this.mTaskView;
        if (taskView == null) {
            return;
        }
        taskView.setZOrderedOnTop(z, true);
    }

    public void setTopClip(int i) {
        this.mTopClip = i;
        onContainerClipUpdate();
    }

    public ScreenCaptureInternal.ScreenshotHardwareBuffer snapshotActivitySurface() {
        if (!this.mIsOverflow) {
            TaskView taskView = this.mTaskView;
            if (taskView == null || taskView.getSurfaceControl() == null) {
                return null;
            }
            return ScreenCaptureInternal.captureLayers(this.mTaskView.getSurfaceControl(), new Rect(0, 0, this.mTaskView.getWidth(), this.mTaskView.getHeight()), 1.0f);
        }
        Picture picture = new Picture();
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        bubbleOverflowContainerView.draw(picture.beginRecording(bubbleOverflowContainerView.getWidth(), this.mOverflowView.getHeight()));
        picture.endRecording();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        return new ScreenCaptureInternal.ScreenshotHardwareBuffer(bitmapCreateBitmap.getHardwareBuffer(), bitmapCreateBitmap.getColorSpace(), false, false);
    }

    public void update(Bubble bubble) {
        if (this.mStackView == null) {
            Log.w("Bubbles", "Stack is null for bubble: " + bubble);
            return;
        }
        boolean bubble2 = this.mTaskViewListener.setBubble(bubble);
        boolean z = (bubble == null || this.mBubble == null || !bubble.getKey().equals(this.mBubble.getKey())) ? false : true;
        BubbleLog.d("BubbleExpandedView.update() update bubble=%s; isNew=%b; isUpdate=%b", bubble.getKey(), Boolean.valueOf(bubble2), Boolean.valueOf(z));
        if (!bubble2 && !z) {
            Log.w("Bubbles", "Trying to update entry with different key, new bubble: " + bubble.getKey() + " old bubble: " + bubble.getKey());
            return;
        }
        this.mBubble = bubble;
        this.mManageButton.setContentDescription(getResources().getString(R.string.bubbles_settings_button_description, bubble.getAppName()));
        this.mManageButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.7
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                BubbleExpandedView.this.mStackView.setupLocalMenu(accessibilityNodeInfo);
            }
        });
        if (bubble2) {
            PendingIntent pendingIntent = this.mBubble.getPendingIntent();
            this.mPendingIntent = pendingIntent;
            if ((pendingIntent != null || this.mBubble.hasMetadataShortcutId()) && this.mTaskView != null) {
                setContentVisibility(false);
            }
        }
        applyThemeAttrs();
    }

    public void updateDimensions() {
        Resources resources = getResources();
        updateFontSize();
        this.mPointerWidth = resources.getDimensionPixelSize(R.dimen.bubble_pointer_width);
        this.mPointerHeight = resources.getDimensionPixelSize(R.dimen.bubble_pointer_height);
        this.mPointerRadius = getResources().getDimensionPixelSize(R.dimen.bubble_pointer_radius);
        this.mPointerEffect = new CornerPathEffect(this.mPointerRadius);
        this.mPointerOverlap = getResources().getDimensionPixelSize(R.dimen.bubble_pointer_overlap);
        this.mTopPointer = new ShapeDrawable(TriangleShape.create(this.mPointerWidth, this.mPointerHeight, true));
        this.mLeftPointer = new ShapeDrawable(TriangleShape.createHorizontal(this.mPointerWidth, this.mPointerHeight, true));
        this.mRightPointer = new ShapeDrawable(TriangleShape.createHorizontal(this.mPointerWidth, this.mPointerHeight, false));
        updatePointerViewIfExists();
        updateManageButtonIfExists();
    }

    public void updateFontSize() {
        float dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(17105820);
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton != null) {
            alphaOptimizedButton.setTextSize(0, dimensionPixelSize);
        }
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateFontSize();
        }
    }

    public boolean updateHeight(boolean z) {
        if (this.mExpandedViewContainerLocation == null) {
            return false;
        }
        Bubble bubble = this.mBubble;
        if ((bubble == null || this.mTaskView == null) && !this.mIsOverflow) {
            return false;
        }
        float expandedViewHeight = this.mPositioner.getExpandedViewHeight(bubble);
        int maxExpandedViewHeight = this.mPositioner.getMaxExpandedViewHeight(this.mIsOverflow);
        float fMin = expandedViewHeight == -1.0f ? maxExpandedViewHeight : Math.min(expandedViewHeight, maxExpandedViewHeight);
        this.mUsingMaxHeight = fMin == ((float) maxExpandedViewHeight);
        FrameLayout.LayoutParams layoutParams = this.mIsOverflow ? (FrameLayout.LayoutParams) this.mOverflowView.getLayoutParams() : (FrameLayout.LayoutParams) this.mTaskView.getLayoutParams();
        boolean z2 = ((float) layoutParams.height) != fMin;
        this.mNeedsNewHeight = z2;
        if (this.mImeVisible && !z) {
            return z2;
        }
        layoutParams.height = (int) fMin;
        if (this.mIsOverflow) {
            this.mOverflowView.setLayoutParams(layoutParams);
        } else {
            this.mTaskView.setLayoutParams(layoutParams);
        }
        this.mNeedsNewHeight = false;
        return z2;
    }

    public void updateLocale() {
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton != null) {
            alphaOptimizedButton.setText(((LinearLayout) this).mContext.getString(R.string.manage_bubbles_text));
        }
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateLocale();
        }
    }

    public void updateObscuredTouchableRegion() {
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.onLocationChanged();
        }
    }

    public boolean updateTaskViewContentWidth() {
        int contentWidth;
        if (this.mTaskView == null || this.mTaskView.getWidth() == (contentWidth = getContentWidth())) {
            return false;
        }
        this.mTaskView.setLayoutParams(new FrameLayout.LayoutParams(contentWidth, -1));
        return true;
    }

    public void updateTheme() {
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateTheme();
        }
    }

    public boolean updateView(int[] iArr, boolean z) {
        this.mExpandedViewContainerLocation = iArr;
        boolean zUpdateHeight = updateHeight(z);
        TaskView taskView = this.mTaskView;
        int i = 1;
        if (taskView != null && taskView.getVisibility() == 0 && this.mTaskView.isAttachedToWindow()) {
            float expandedViewHeight = this.mPositioner.getExpandedViewHeight(this.mBubble);
            int maxExpandedViewHeight = this.mPositioner.getMaxExpandedViewHeight(this.mIsOverflow);
            int iMin = (int) (expandedViewHeight == -1.0f ? maxExpandedViewHeight : Math.min(expandedViewHeight, maxExpandedViewHeight));
            int contentWidth = getContentWidth();
            int i2 = 0;
            if (contentWidth > 0 && iMin > 0) {
                int[] iArr2 = new int[2];
                this.mExpandedViewContainer.getLocationInWindow(iArr2);
                int i3 = iArr2[0];
                int i4 = iArr2[1];
                this.mTaskView.onLocationChanged(new Rect(i3, i4, contentWidth + i3, iMin + i4));
            }
            BubbleExpandedView$$ExternalSyntheticLambda2 bubbleExpandedView$$ExternalSyntheticLambda2 = new BubbleExpandedView$$ExternalSyntheticLambda2(i2);
            bubbleExpandedView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            post(bubbleExpandedView$$ExternalSyntheticLambda2);
        }
        if (this.mIsOverflow) {
            BubbleExpandedView$$ExternalSyntheticLambda2 bubbleExpandedView$$ExternalSyntheticLambda22 = new BubbleExpandedView$$ExternalSyntheticLambda2(i);
            bubbleExpandedView$$ExternalSyntheticLambda22.f$0 = this;
            VarHandle.storeStoreFence();
            post(bubbleExpandedView$$ExternalSyntheticLambda22);
        }
        return zUpdateHeight;
    }

    public BubbleExpandedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleExpandedView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleExpandedView(Context context) {
        this(context, null);
    }
}

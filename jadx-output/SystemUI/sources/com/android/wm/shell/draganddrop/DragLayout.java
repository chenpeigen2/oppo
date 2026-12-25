package com.android.wm.shell.draganddrop;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.app.StatusBarManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.window.WindowContainerToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.draganddrop.DragAndDropConstants;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DragLayout extends LinearLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, DragLayoutProvider, DragZoneAnimator {
    static final boolean DEBUG_LAYOUT = false;
    private static final int HIDE_STATUS_BAR_FLAGS = 9830400;
    private boolean mAllowBubbleTarget;
    private final boolean mAllowLeftRightSplitInPortrait;
    private FrameLayout mAnimatingRootLayout;
    private SplitDragPolicy.Target mCurrentTarget;
    private int mDisplayMargin;
    private int mDividerSize;
    private final DragToBubbleController mDragToBubbleController;
    private DropZoneView mDropZoneView1;
    private DropZoneView mDropZoneView2;
    private DragLayoutExt mExtImpl;
    private boolean mHasDropped;
    private final IconProvider mIconProvider;
    private Insets mInsets;
    private boolean mIsLeftRightSplit;
    private boolean mIsOverBubblesDropZone;
    private boolean mIsShowing;
    private final Configuration mLastConfiguration;
    private final Point mLastPosition;
    private int mLaunchIntentEdgeMargin;
    private final DropTarget mPolicy;
    private DragSession mSession;
    private final SplitScreenController mSplitScreenController;
    private final StatusBarManager mStatusBarManager;
    private Map<SplitDragPolicy.Target, DropZoneView> mTargetDropMap;
    private List<SplitDragPolicy.Target> mTargets;
    private Region mTouchableRegion;

    @SuppressLint({"WrongConstant"})
    public DragLayout(Context context, SplitScreenController splitScreenController, DragToBubbleController dragToBubbleController, IconProvider iconProvider) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        super(context);
        Configuration configuration = new Configuration();
        this.mLastConfiguration = configuration;
        this.mCurrentTarget = null;
        int i = 0;
        this.mIsOverBubblesDropZone = false;
        this.mInsets = Insets.NONE;
        this.mExtImpl = new DragLayoutExt();
        this.mLastPosition = new Point();
        this.mTargetDropMap = new HashMap();
        this.mSplitScreenController = splitScreenController;
        this.mIconProvider = iconProvider;
        this.mDragToBubbleController = dragToBubbleController;
        SplitDragPolicy splitDragPolicy = new SplitDragPolicy(context, splitScreenController, this);
        this.mPolicy = splitDragPolicy;
        this.mStatusBarManager = (StatusBarManager) context.getSystemService(StatusBarManager.class);
        configuration.setTo(context.getResources().getConfiguration());
        Resources resources = context.getResources();
        this.mDisplayMargin = resources.getDimensionPixelSize(R.dimen.drop_layout_display_margin);
        this.mDividerSize = resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
        this.mLaunchIntentEdgeMargin = resources.getDimensionPixelSize(R.dimen.drag_launchable_intent_edge_margin);
        setLayoutDirection(0);
        this.mDropZoneView1 = new DropZoneView(context);
        this.mDropZoneView2 = new DropZoneView(context);
        addView(this.mDropZoneView1, new LinearLayout.LayoutParams(-1, -1));
        addView(this.mDropZoneView2, new LinearLayout.LayoutParams(-1, -1));
        ((LinearLayout.LayoutParams) this.mDropZoneView1.getLayoutParams()).weight = 1.0f;
        ((LinearLayout.LayoutParams) this.mDropZoneView2.getLayoutParams()).weight = 1.0f;
        boolean zAllowLeftRightSplitInPortrait = SplitScreenUtils.allowLeftRightSplitInPortrait(context.getResources());
        this.mAllowLeftRightSplitInPortrait = zAllowLeftRightSplitInPortrait;
        DragSession dragSession = this.mSession;
        if (dragSession != null && (runningTaskInfo = dragSession.runningTaskInfo) != null) {
            i = runningTaskInfo.displayId;
        }
        boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(zAllowLeftRightSplitInPortrait, getResources().getConfiguration(), i);
        this.mIsLeftRightSplit = zIsLeftRightSplit;
        setOrientation(!zIsLeftRightSplit ? 1 : 0);
        updateContainerMargins(this.mIsLeftRightSplit);
        this.mExtImpl.init(splitDragPolicy, splitScreenController, context, this, this.mDropZoneView1, this.mDropZoneView2);
    }

    private void animateFullscreenContainer(boolean z) {
        this.mStatusBarManager.disable(z ? HIDE_STATUS_BAR_FLAGS : 0);
        this.mDropZoneView1.setShowingMargin(z);
        this.mDropZoneView1.setShowingHighlight(z);
    }

    private void animateHighlight(SplitDragPolicy.Target target) {
        int i = target.type;
        if (i == 1 || i == 2) {
            this.mDropZoneView1.setShowingHighlight(true);
            this.mDropZoneView2.setShowingHighlight(false);
        } else if (i == 3 || i == 4) {
            this.mDropZoneView1.setShowingHighlight(false);
            this.mDropZoneView2.setShowingHighlight(true);
        }
    }

    private void animateSplitContainers(boolean z, final Runnable runnable) {
        this.mStatusBarManager.disable(z ? HIDE_STATUS_BAR_FLAGS : 0);
        this.mDropZoneView1.setShowingMargin(z);
        this.mDropZoneView2.setShowingMargin(z);
        Animator animator = this.mDropZoneView1.getAnimator();
        if (runnable != null) {
            if (animator != null) {
                animator.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.draganddrop.DragLayout.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        runnable.run();
                    }
                });
            } else {
                runnable.run();
            }
        }
    }

    private void animateToNoTarget() {
        animateSplitContainers(false, null);
    }

    private static int getResizingBackgroundColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int backgroundColor = runningTaskInfo.taskDescription.getBackgroundColor();
        if (backgroundColor == -1) {
            backgroundColor = -1;
        }
        return Color.valueOf(backgroundColor).toArgb();
    }

    private void handleDropOnBubbleBar(Intent intent, DragToBubbleController dragToBubbleController) {
        ShortcutInfo shortcutInfo = (ShortcutInfo) intent.getParcelableExtra(DragAndDropConstants.EXTRA_SHORTCUT_INFO, ShortcutInfo.class);
        if (shortcutInfo != null) {
            dragToBubbleController.onItemDropped(shortcutInfo);
            return;
        }
        UserHandle userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER", UserHandle.class);
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("android.intent.extra.PENDING_INTENT", PendingIntent.class);
        if (pendingIntent == null || userHandle == null) {
            return;
        }
        dragToBubbleController.onItemDropped(pendingIntent, userHandle);
    }

    private void hideDragSurface(final SurfaceControl surfaceControl) {
        final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        DragLayout$$ExternalSyntheticLambda2 dragLayout$$ExternalSyntheticLambda2 = new DragLayout$$ExternalSyntheticLambda2();
        dragLayout$$ExternalSyntheticLambda2.f$0 = transaction;
        dragLayout$$ExternalSyntheticLambda2.f$1 = surfaceControl;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(dragLayout$$ExternalSyntheticLambda2);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.draganddrop.DragLayout.1
            private boolean mCanceled = false;

            private void cleanUpSurface() {
                transaction.remove(surfaceControl);
                transaction.apply();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                cleanUpSurface();
                this.mCanceled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.mCanceled) {
                    return;
                }
                cleanUpSurface();
            }
        });
        valueAnimatorOfFloat.start();
    }

    private boolean interceptBubbleBarEvent(int i, int i2) {
        DragToBubbleController dragToBubbleController = this.mDragToBubbleController;
        boolean z = dragToBubbleController != null && dragToBubbleController.onDragUpdate(i, i2);
        if (z && !this.mIsOverBubblesDropZone && this.mCurrentTarget != null) {
            animateToNoTarget();
            this.mCurrentTarget = null;
        }
        this.mIsOverBubblesDropZone = z;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hide$4(Runnable runnable, DragEvent dragEvent) {
        if (runnable != null) {
            runnable.run();
        }
        int action = dragEvent.getAction();
        if (action == 3 || action == 4) {
            this.mSession = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hideDragSurface$5(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, ValueAnimator valueAnimator) {
        transaction.setAlpha(surfaceControl, 1.0f - valueAnimator.getAnimatedFraction());
        transaction.apply();
    }

    private /* synthetic */ void lambda$onApplyWindowInsets$0(DropZoneView dropZoneView) {
        dropZoneView.setBottomInset(this.mInsets.bottom);
    }

    private static /* synthetic */ void lambda$onApplyWindowInsets$1(DropZoneView[] dropZoneViewArr, DropZoneView dropZoneView) {
        dropZoneViewArr[0] = dropZoneView;
        dropZoneView.setBottomInset(0.0f);
    }

    private static /* synthetic */ boolean lambda$updateContainerMarginsForSingleTask$2(DropZoneView dropZoneView, DropZoneView dropZoneView2) {
        return dropZoneView2 != dropZoneView;
    }

    private void recomputeDropTargets() {
        if (this.mIsShowing) {
            List<SplitDragPolicy.Target> targets = this.mPolicy.getTargets(this.mInsets);
            for (int i = 0; i < targets.size(); i++) {
                SplitDragPolicy.Target target = targets.get(i);
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -4402086228976389419L, 0L, String.valueOf(target));
                }
                Rect rect = target.drawRegion;
                int i2 = this.mDisplayMargin;
                rect.inset(i2, i2);
            }
        }
    }

    private void update(int i, int i2) {
        if (this.mHasDropped) {
            return;
        }
        if (this.mAllowBubbleTarget && interceptBubbleBarEvent(i, i2)) {
            this.mLastPosition.set(i, i2);
            return;
        }
        SplitDragPolicy.Target targetAtLocation = this.mPolicy.getTargetAtLocation(i, i2);
        if (this.mCurrentTarget != targetAtLocation) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 7852787567981310676L, 0L, String.valueOf(targetAtLocation));
            }
            if (targetAtLocation == null) {
                animateToNoTarget();
            } else {
                SplitDragPolicy.Target target = this.mCurrentTarget;
                if (target == null) {
                    if (this.mPolicy.getNumTargets() == 1) {
                        animateFullscreenContainer(true);
                    } else {
                        animateSplitContainers(true, null);
                        animateHighlight(targetAtLocation);
                    }
                } else if (target.type != targetAtLocation.type) {
                    this.mDropZoneView1.animateSwitch();
                    this.mDropZoneView2.animateSwitch();
                    int i3 = targetAtLocation.type;
                    if (i3 == 1) {
                        this.mDropZoneView1.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_left));
                    } else if (i3 == 2) {
                        this.mDropZoneView1.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_top));
                    } else if (i3 == 3) {
                        this.mDropZoneView2.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_right));
                    } else if (i3 == 4) {
                        this.mDropZoneView2.announceForAccessibility(((LinearLayout) this).mContext.getString(R.string.accessibility_split_bottom));
                    }
                }
            }
            this.mCurrentTarget = targetAtLocation;
        }
        this.mLastPosition.set(i, i2);
    }

    private void updateContainerMargins(boolean z) {
        int i = this.mDisplayMargin;
        float f = i / 2.0f;
        DropZoneView dropZoneView = this.mDropZoneView1;
        if (z) {
            dropZoneView.setContainerMargin(i, i, f, i);
            DropZoneView dropZoneView2 = this.mDropZoneView2;
            int i2 = this.mDisplayMargin;
            dropZoneView2.setContainerMargin(f, i2, i2, i2);
            return;
        }
        dropZoneView.setContainerMargin(i, i, i, f);
        DropZoneView dropZoneView3 = this.mDropZoneView2;
        int i3 = this.mDisplayMargin;
        dropZoneView3.setContainerMargin(i3, f, i3, i3);
    }

    private void updateContainerMarginsForSingleTask() {
        DropZoneView dropZoneView = this.mDropZoneView1;
        int i = this.mDisplayMargin;
        dropZoneView.setContainerMargin(i, i, i, i);
        this.mDropZoneView2.setContainerMargin(0.0f, 0.0f, 0.0f, 0.0f);
    }

    private void updateDropZoneSizes(Rect rect, Rect rect2) {
        if (rect == null || rect2 == null) {
            resetDropZoneTranslations();
        } else {
            setDropZoneTranslations(rect.left, rect.top);
        }
        int i = this.mDividerSize / 2;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mDropZoneView1.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mDropZoneView2.getLayoutParams();
        if (this.mIsLeftRightSplit) {
            layoutParams.width = rect != null ? rect.width() + i : -1;
            layoutParams2.width = rect2 != null ? rect2.width() + i : -1;
            layoutParams.height = -1;
            layoutParams2.height = -1;
        } else {
            layoutParams.width = -1;
            layoutParams2.width = -1;
            layoutParams.height = rect != null ? rect.height() + i : -1;
            layoutParams2.height = rect2 != null ? rect2.height() + i : -1;
        }
        layoutParams.weight = rect != null ? 0.0f : 1.0f;
        layoutParams2.weight = rect2 != null ? 0.0f : 1.0f;
        this.mDropZoneView1.setLayoutParams(layoutParams);
        this.mDropZoneView2.setLayoutParams(layoutParams2);
    }

    private void updateDropZoneSizesForSingleTask() {
        resetDropZoneTranslations();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mDropZoneView1.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mDropZoneView2.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams2.width = 0;
        layoutParams2.height = 0;
        layoutParams.weight = 1.0f;
        layoutParams2.weight = 0.0f;
        this.mDropZoneView1.setLayoutParams(layoutParams);
        this.mDropZoneView2.setLayoutParams(layoutParams2);
    }

    private void updateTouchableRegion() {
        this.mTouchableRegion.setEmpty();
        DragSession dragSession = this.mSession;
        if (dragSession == null || dragSession.launchableIntent == null) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z = this.mIsLeftRightSplit;
        Region region = this.mTouchableRegion;
        if (z) {
            region.union(new Rect(0, 0, this.mInsets.left + this.mLaunchIntentEdgeMargin, measuredHeight));
            this.mTouchableRegion.union(new Rect((measuredWidth - this.mInsets.right) - this.mLaunchIntentEdgeMargin, 0, measuredWidth, measuredHeight));
        } else {
            region.union(new Rect(0, 0, measuredWidth, this.mInsets.top + this.mLaunchIntentEdgeMargin));
            this.mTouchableRegion.union(new Rect(0, (measuredHeight - this.mInsets.bottom) - this.mLaunchIntentEdgeMargin, measuredWidth, measuredHeight));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, 1623513373423843019L, 5L, Long.valueOf(measuredWidth), Long.valueOf(measuredHeight), String.valueOf(this.mTouchableRegion));
        }
        requestApplyInsets();
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void addDraggingView(ViewGroup viewGroup) {
        viewGroup.addView(this, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.android.wm.shell.draganddrop.DragZoneAnimator
    public void animateDragTargets(List<? extends BiConsumer<SplitDragPolicy.Target, View>> list) {
        for (Map.Entry<SplitDragPolicy.Target, DropZoneView> entry : this.mTargetDropMap.entrySet()) {
            list.get(0).accept(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public boolean drop(DragEvent dragEvent, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken, Runnable runnable) {
        SplitDragPolicy.Target target = this.mCurrentTarget;
        boolean z = target != null || this.mIsOverBubblesDropZone;
        this.mHasDropped = true;
        Intent intent = this.mSession.appData;
        if (target != null) {
            this.mPolicy.onDropped(target, windowContainerToken);
        } else if (this.mAllowBubbleTarget && intent != null && this.mIsOverBubblesDropZone) {
            DragToBubbleController dragToBubbleController = this.mDragToBubbleController;
            Objects.requireNonNull(dragToBubbleController);
            handleDropOnBubbleBar(intent, dragToBubbleController);
        }
        this.mIsOverBubblesDropZone = false;
        hide(dragEvent, runnable);
        if (z) {
            hideDragSurface(surfaceControl);
        }
        return z;
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "DragLayout:");
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mIsLeftRightSplitInPortrait=");
        StringBuilder sbM = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mAllowLeftRightSplitInPortrait, printWriter, strM, "mIsLeftRightSplit="), this.mIsLeftRightSplit, printWriter, strM, "mDisplayMargin="), this.mDisplayMargin, printWriter, strM, "mDividerSize="), this.mDividerSize, printWriter, strM, "mIsShowing="), this.mIsShowing, printWriter, strM, "mHasDropped="), this.mHasDropped, printWriter, strM, "mCurrentTarget=");
        sbM.append(this.mCurrentTarget);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mInsets=" + this.mInsets);
        printWriter.println(strM + "mTouchableRegion=" + this.mTouchableRegion);
    }

    public DragLayoutExt getExtImpl() {
        return this.mExtImpl;
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public boolean hasDropped() {
        return this.mHasDropped;
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void hide(DragEvent dragEvent, Runnable runnable) {
        this.mIsShowing = false;
        this.mLastPosition.set(-1, -1);
        DragLayout$$ExternalSyntheticLambda1 dragLayout$$ExternalSyntheticLambda1 = new DragLayout$$ExternalSyntheticLambda1();
        dragLayout$$ExternalSyntheticLambda1.f$0 = this;
        dragLayout$$ExternalSyntheticLambda1.f$1 = runnable;
        dragLayout$$ExternalSyntheticLambda1.f$2 = dragEvent;
        VarHandle.storeStoreFence();
        animateSplitContainers(false, dragLayout$$ExternalSyntheticLambda1);
        if (this.mIsOverBubblesDropZone) {
            this.mIsOverBubblesDropZone = false;
            DragToBubbleController dragToBubbleController = this.mDragToBubbleController;
            Objects.requireNonNull(dragToBubbleController);
            dragToBubbleController.hideDropTargets();
        }
        this.mDropZoneView1.setForceIgnoreBottomMargin(false);
        this.mDropZoneView2.setForceIgnoreBottomMargin(false);
        updateContainerMargins(this.mIsLeftRightSplit);
        this.mCurrentTarget = null;
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public boolean isInPocketStudioMode(DragEvent dragEvent) {
        return this.mExtImpl.isInPocketStudioMode(dragEvent);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.mInsets = windowInsets.getInsets(WindowInsets.Type.tappableElement() | WindowInsets.Type.displayCutout());
        recomputeDropTargets();
        SplitScreenController splitScreenController = this.mSplitScreenController;
        if (splitScreenController == null || !splitScreenController.isLeftRightSplit()) {
            this.mDropZoneView1.setBottomInset(0.0f);
            this.mDropZoneView2.setBottomInset(this.mInsets.bottom);
        } else {
            this.mDropZoneView1.setBottomInset(this.mInsets.bottom);
            this.mDropZoneView2.setBottomInset(this.mInsets.bottom);
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTouchableRegion = Region.obtain();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        DragSession dragSession = this.mSession;
        if (dragSession == null || dragSession.launchableIntent == null) {
            return;
        }
        internalInsetsInfo.touchableRegion.set(this.mTouchableRegion);
        internalInsetsInfo.setTouchableInsets(3);
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void onConfigChanged(Configuration configuration) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        DragSession dragSession = this.mSession;
        boolean zIsLeftRightSplit = SplitScreenUtils.isLeftRightSplit(this.mAllowLeftRightSplitInPortrait, configuration, (dragSession == null || (runningTaskInfo = dragSession.runningTaskInfo) == null) ? 0 : runningTaskInfo.displayId);
        if (zIsLeftRightSplit != this.mIsLeftRightSplit) {
            this.mIsLeftRightSplit = zIsLeftRightSplit;
            setOrientation(!zIsLeftRightSplit ? 1 : 0);
            updateContainerMargins(this.mIsLeftRightSplit);
        }
        int iDiff = configuration.diff(this.mLastConfiguration);
        if ((Integer.MIN_VALUE & iDiff) != 0 || (iDiff & 512) != 0) {
            this.mDropZoneView1.onThemeChange();
            this.mDropZoneView2.onThemeChange();
        }
        this.mLastConfiguration.setTo(configuration);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        this.mTouchableRegion.recycle();
    }

    @Override // android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        super.onDragEvent(dragEvent);
        SurfaceControl dragSurface = dragEvent.getDragSurface();
        if (dragSurface == null) {
            return false;
        }
        dragSurface.release();
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateTouchableRegion();
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void prepare(DragSession dragSession, InstanceId instanceId) {
        this.mPolicy.start(dragSession, instanceId);
        updateSession(dragSession);
    }

    public void resetDropZoneTranslations() {
        setDropZoneTranslations(0, 0);
    }

    public void setDropZoneTranslations(int i, int i2) {
        float f = i;
        this.mDropZoneView1.setTranslationX(f);
        float f2 = i2;
        this.mDropZoneView1.setTranslationY(f2);
        this.mDropZoneView2.setTranslationX(f);
        this.mDropZoneView2.setTranslationY(f2);
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void show() {
        this.mIsShowing = true;
        recomputeDropTargets();
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void updateSession(DragSession dragSession) {
        Intent intent;
        boolean z = this.mSession != null;
        this.mSession = dragSession;
        this.mHasDropped = false;
        this.mCurrentTarget = null;
        this.mAllowBubbleTarget = this.mDragToBubbleController != null && ((intent = dragSession.appData) == null || !intent.getBooleanExtra(DragAndDropConstants.IS_FROM_NOTIFICATION, false));
        SplitScreenController splitScreenController = this.mSplitScreenController;
        if (splitScreenController == null || !splitScreenController.isSplitScreenVisible()) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mSession.runningTaskInfo;
            if (runningTaskInfo != null) {
                if (runningTaskInfo.getActivityType() == 1) {
                    Drawable icon = this.mIconProvider.getIcon(runningTaskInfo.topActivityInfo);
                    int resizingBackgroundColor = getResizingBackgroundColor(runningTaskInfo);
                    this.mDropZoneView1.setAppInfo(resizingBackgroundColor, icon);
                    this.mDropZoneView2.setAppInfo(resizingBackgroundColor, icon);
                    this.mDropZoneView1.setForceIgnoreBottomMargin(false);
                    this.mDropZoneView2.setForceIgnoreBottomMargin(false);
                    updateDropZoneSizes(null, null);
                } else {
                    this.mDropZoneView1.setForceIgnoreBottomMargin(true);
                    updateDropZoneSizesForSingleTask();
                    updateContainerMarginsForSingleTask();
                }
            }
        } else {
            Arrays.stream(this.mSplitScreenController.getAllTaskInfos()).anyMatch(new DragLayout$$ExternalSyntheticLambda0());
            ActivityManager.RunningTaskInfo taskInfo = this.mSplitScreenController.getTaskInfo(0);
            ActivityManager.RunningTaskInfo taskInfo2 = this.mSplitScreenController.getTaskInfo(1);
            if (taskInfo != null && taskInfo2 != null) {
                Drawable icon2 = this.mIconProvider.getIcon(taskInfo.topActivityInfo);
                int resizingBackgroundColor2 = getResizingBackgroundColor(taskInfo);
                Drawable icon3 = this.mIconProvider.getIcon(taskInfo2.topActivityInfo);
                int resizingBackgroundColor3 = getResizingBackgroundColor(taskInfo2);
                this.mDropZoneView1.setAppInfo(resizingBackgroundColor2, icon2);
                this.mDropZoneView2.setAppInfo(resizingBackgroundColor3, icon3);
            }
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            this.mSplitScreenController.getStageBounds(rect, rect2);
            updateDropZoneSizes(rect, rect2);
        }
        requestLayout();
        if (z) {
            recomputeDropTargets();
            Point point = this.mLastPosition;
            update(point.x, point.y);
        }
    }

    @Override // com.android.wm.shell.draganddrop.DragLayoutProvider
    public void update(DragEvent dragEvent) {
        update((int) dragEvent.getX(), (int) dragEvent.getY());
    }
}

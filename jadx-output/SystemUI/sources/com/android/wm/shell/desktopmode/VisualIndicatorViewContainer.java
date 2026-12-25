package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.window.DesktopExperienceFlags;
import android.window.InputTransferToken;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.desktopmode.VisualIndicatorViewContainer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellDesktopThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@VisibleForTesting
/* loaded from: classes7.dex */
public final class VisualIndicatorViewContainer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "VisualIndicatorViewContainer";
    private View barIndicatorView;
    private final BubbleDropTargetBoundsProvider bubbleBoundsProvider;
    private final ShellExecutor desktopExecutor;
    private final SurfaceControl.Builder indicatorBuilder;
    private SurfaceControl indicatorLeash;
    private View indicatorView;
    private SurfaceControlViewHost indicatorViewHost;
    private boolean isReleased;
    private final ShellExecutor mainExecutor;
    private final SnapEventHandler snapEventHandler;
    private final WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory;
    private final SyncTransactionQueue syncQueue;

    public /* synthetic */ VisualIndicatorViewContainer(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, SurfaceControl.Builder builder, SyncTransactionQueue syncTransactionQueue, WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, SnapEventHandler snapEventHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(shellExecutor, shellExecutor2, builder, syncTransactionQueue, (i & 16) != 0 ? new WindowDecoration.SurfaceControlViewHostFactory() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.1
        } : surfaceControlViewHostFactory, bubbleDropTargetBoundsProvider, snapEventHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Animator addBarIndicatorAnimation(Animator animator, DesktopModeVisualIndicator.IndicatorType indicatorType, DesktopModeVisualIndicator.IndicatorType indicatorType2) {
        View view;
        View orCreateBubbleBarIndicator;
        if (isBubbleType(indicatorType2) && (orCreateBubbleBarIndicator = getOrCreateBubbleBarIndicator(indicatorType2)) != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(animator, fadeBarIndicatorIn(orCreateBubbleBarIndicator));
            return animatorSet;
        }
        if (!isBubbleType(indicatorType) || (view = this.barIndicatorView) == null) {
            return animator;
        }
        this.barIndicatorView = null;
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animator, fadeBarIndicatorOut(view));
        return animatorSet2;
    }

    private final Animator fadeBarIndicatorIn(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return VisualIndicatorAnimator.Companion.fadeBoundsIn(view, new Rect(0, 0, layoutParams.width, layoutParams.height));
    }

    private final Animator fadeBarIndicatorOut(final View view) {
        VisualIndicatorAnimator visualIndicatorAnimatorFadeBoundsOut = VisualIndicatorAnimator.Companion.fadeBoundsOut(view, new Rect(0, 0, view.getWidth(), view.getHeight()));
        visualIndicatorAnimatorFadeBoundsOut.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$fadeBarIndicatorOut$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                View indicatorView = this.this$0.getIndicatorView();
                FrameLayout frameLayout = indicatorView instanceof FrameLayout ? (FrameLayout) indicatorView : null;
                if (frameLayout != null) {
                    frameLayout.removeView(view);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return visualIndicatorAnimatorFadeBoundsOut;
    }

    @VisibleForTesting
    public static /* synthetic */ void getIndicatorView$annotations() {
    }

    private final View getOrCreateBubbleBarIndicator(DesktopModeVisualIndicator.IndicatorType indicatorType) {
        Rect barDropTargetBounds;
        View view = this.indicatorView;
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        if (frameLayout == null) {
            return null;
        }
        boolean z = indicatorType == DesktopModeVisualIndicator.IndicatorType.TO_BUBBLE_LEFT_INDICATOR;
        BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider = this.bubbleBoundsProvider;
        if (bubbleDropTargetBoundsProvider == null || (barDropTargetBounds = bubbleDropTargetBoundsProvider.getBarDropTargetBounds(z)) == null) {
            return null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(barDropTargetBounds.width(), barDropTargetBounds.height());
        layoutParams.leftMargin = barDropTargetBounds.left;
        layoutParams.topMargin = barDropTargetBounds.top;
        View view2 = this.barIndicatorView;
        if (view2 == null) {
            View view3 = new View(frameLayout.getContext());
            view3.setBackgroundResource(R.drawable.desktop_windowing_transition_background);
            frameLayout.addView(view3, layoutParams);
            this.barIndicatorView = view3;
        } else if (view2 != null) {
            view2.setLayoutParams(layoutParams);
        }
        return this.barIndicatorView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isBubbleType(DesktopModeVisualIndicator.IndicatorType indicatorType) {
        return indicatorType == DesktopModeVisualIndicator.IndicatorType.TO_BUBBLE_LEFT_INDICATOR || indicatorType == DesktopModeVisualIndicator.IndicatorType.TO_BUBBLE_RIGHT_INDICATOR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showIndicator(final SurfaceControl surfaceControl, final SurfaceControl surfaceControl2) {
        this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.showIndicator.1
            @Override // java.lang.Runnable
            public final void run() {
                VisualIndicatorViewContainer.this.indicatorLeash = surfaceControl2;
                final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                transaction.show(VisualIndicatorViewContainer.this.indicatorLeash);
                transaction.setRelativeLayer(VisualIndicatorViewContainer.this.indicatorLeash, surfaceControl, -1);
                VisualIndicatorViewContainer.this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.showIndicator.1.1
                    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
                    public final void runWithTransaction(SurfaceControl.Transaction transaction2) {
                        transaction2.merge(transaction);
                        transaction.close();
                    }
                });
            }
        });
    }

    @ShellMainThread
    public final void createView(final Context context, final Display display, final DisplayLayout displayLayout, final ActivityManager.RunningTaskInfo runningTaskInfo, final SurfaceControl surfaceControl) {
        if (this.isReleased) {
            return;
        }
        this.desktopExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.createView.1
            @Override // java.lang.Runnable
            public final void run() {
                int iHeight;
                int iWidth;
                SurfaceControlViewHost surfaceControlViewHost;
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
                    iWidth = displayLayout.width();
                    iHeight = displayLayout.height();
                } else {
                    int i = displayMetrics.widthPixels;
                    iHeight = displayMetrics.heightPixels;
                    iWidth = i;
                }
                this.setIndicatorView(BubbleFlagHelper.enableBubbleToFullscreen() ? new FrameLayout(context) : new View(context));
                SurfaceControl surfaceControlBuild = this.indicatorBuilder.setName("Desktop Mode Visual Indicator").setContainerLayer().setCallsite("DesktopModeVisualIndicator.createView").build();
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iWidth, iHeight, 2, 8, -2);
                layoutParams.setTitle("Desktop Mode Visual Indicator");
                layoutParams.setTrustedOverlay();
                layoutParams.inputFeatures |= 1;
                WindowlessWindowManager windowlessWindowManager = new WindowlessWindowManager(runningTaskInfo.configuration, surfaceControlBuild, (InputTransferToken) null);
                VisualIndicatorViewContainer visualIndicatorViewContainer = this;
                visualIndicatorViewContainer.indicatorViewHost = visualIndicatorViewContainer.surfaceControlViewHostFactory.create(context, display, windowlessWindowManager, VisualIndicatorViewContainer.TAG);
                View indicatorView = this.getIndicatorView();
                if (indicatorView != null && (surfaceControlViewHost = this.indicatorViewHost) != null) {
                    surfaceControlViewHost.setView(indicatorView, layoutParams);
                }
                this.showIndicator(surfaceControl, surfaceControlBuild);
            }
        });
    }

    public final void fadeInIndicator(final DisplayLayout displayLayout, final DesktopModeVisualIndicator.IndicatorType indicatorType, final int i) {
        if (this.isReleased) {
            return;
        }
        this.desktopExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.fadeInIndicator.1
            @Override // java.lang.Runnable
            public final void run() {
                VisualIndicatorViewContainer visualIndicatorViewContainer = VisualIndicatorViewContainer.this;
                visualIndicatorViewContainer.fadeInIndicatorInternal(displayLayout, indicatorType, i, visualIndicatorViewContainer.snapEventHandler);
            }
        });
    }

    @VisibleForTesting
    public final void fadeInIndicatorInternal(DisplayLayout displayLayout, DesktopModeVisualIndicator.IndicatorType indicatorType, int i, SnapEventHandler snapEventHandler) {
        this.desktopExecutor.assertCurrentThread();
        View view = this.indicatorView;
        if (view != null) {
            view.setBackgroundResource(R.drawable.desktop_windowing_transition_background);
            Animator animatorFadeBoundsIn = VisualIndicatorAnimator.Companion.fadeBoundsIn(view, indicatorType, displayLayout, this.bubbleBoundsProvider, i, snapEventHandler);
            if (BubbleFlagHelper.enableBubbleToFullscreen()) {
                animatorFadeBoundsIn = addBarIndicatorAnimation(animatorFadeBoundsIn, DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR, indicatorType);
            }
            animatorFadeBoundsIn.start();
        }
    }

    public final void fadeOutIndicator(final DisplayLayout displayLayout, final DesktopModeVisualIndicator.IndicatorType indicatorType, final Runnable runnable, final int i, final SnapEventHandler snapEventHandler) {
        if (indicatorType != DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR) {
            this.desktopExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.fadeOutIndicator.1
                @Override // java.lang.Runnable
                public final void run() {
                    View indicatorView = VisualIndicatorViewContainer.this.getIndicatorView();
                    if (indicatorView != null) {
                        DesktopModeVisualIndicator.IndicatorType indicatorType2 = indicatorType;
                        DisplayLayout displayLayout2 = displayLayout;
                        final VisualIndicatorViewContainer visualIndicatorViewContainer = VisualIndicatorViewContainer.this;
                        int i2 = i;
                        SnapEventHandler snapEventHandler2 = snapEventHandler;
                        final Runnable runnable2 = runnable;
                        Animator animatorFadeBoundsOut = VisualIndicatorAnimator.Companion.fadeBoundsOut(indicatorView, DesktopModeVisualIndicator.IndicatorType.valueOf(indicatorType2.name()), displayLayout2, visualIndicatorViewContainer.bubbleBoundsProvider, i2, snapEventHandler2);
                        if (BubbleFlagHelper.enableBubbleToFullscreen()) {
                            animatorFadeBoundsOut = visualIndicatorViewContainer.addBarIndicatorAnimation(animatorFadeBoundsOut, indicatorType2, DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR);
                        }
                        animatorFadeBoundsOut.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$fadeOutIndicator$1$1$1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                if (runnable2 != null) {
                                    visualIndicatorViewContainer.mainExecutor.execute(runnable2);
                                }
                            }
                        });
                        animatorFadeBoundsOut.start();
                    }
                }
            });
        } else if (runnable != null) {
            runnable.run();
        }
    }

    @VisibleForTesting
    public final Rect getIndicatorBounds() {
        Drawable background;
        Rect bounds;
        View view = this.indicatorView;
        return (view == null || (background = view.getBackground()) == null || (bounds = background.getBounds()) == null) ? new Rect() : bounds;
    }

    public final View getIndicatorView() {
        return this.indicatorView;
    }

    @ShellMainThread
    public final void releaseVisualIndicator() {
        if (this.isReleased) {
            return;
        }
        this.desktopExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.releaseVisualIndicator.1
            @Override // java.lang.Runnable
            public final void run() {
                SurfaceControlViewHost surfaceControlViewHost = VisualIndicatorViewContainer.this.indicatorViewHost;
                if (surfaceControlViewHost != null) {
                    surfaceControlViewHost.release();
                }
                VisualIndicatorViewContainer.this.indicatorViewHost = null;
            }
        });
        SurfaceControl surfaceControl = this.indicatorLeash;
        if (surfaceControl != null) {
            final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.remove(surfaceControl);
            this.indicatorLeash = null;
            this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$releaseVisualIndicator$2$1
                @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
                public final void runWithTransaction(SurfaceControl.Transaction transaction2) {
                    transaction2.merge(transaction);
                    transaction.close();
                }
            });
        }
        this.isReleased = true;
    }

    public final void reparentLeash(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        SurfaceControl surfaceControl2 = this.indicatorLeash;
        if (surfaceControl2 == null) {
            return;
        }
        transaction.reparent(surfaceControl2, surfaceControl);
    }

    public final void setIndicatorView(View view) {
        this.indicatorView = view;
    }

    @ShellMainThread
    public final void transitionIndicator(final int i, final DisplayController displayController, final DesktopModeVisualIndicator.IndicatorType indicatorType, final DesktopModeVisualIndicator.IndicatorType indicatorType2) {
        if (indicatorType == indicatorType2 || this.isReleased) {
            return;
        }
        this.desktopExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.transitionIndicator.1
            @Override // java.lang.Runnable
            public final void run() {
                DisplayLayout displayLayout = displayController.getDisplayLayout(i);
                if (displayLayout == null) {
                    ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "%s: null display layout for displayId=%d", new Object[]{VisualIndicatorViewContainer.TAG, Integer.valueOf(i)});
                    return;
                }
                DesktopModeVisualIndicator.IndicatorType indicatorType3 = indicatorType;
                DesktopModeVisualIndicator.IndicatorType indicatorType4 = DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR;
                if (indicatorType3 == indicatorType4) {
                    VisualIndicatorViewContainer visualIndicatorViewContainer = this;
                    visualIndicatorViewContainer.fadeInIndicatorInternal(displayLayout, indicatorType2, i, visualIndicatorViewContainer.snapEventHandler);
                    return;
                }
                if (indicatorType2 == indicatorType4) {
                    VisualIndicatorViewContainer visualIndicatorViewContainer2 = this;
                    visualIndicatorViewContainer2.fadeOutIndicator(displayLayout, indicatorType3, null, i, visualIndicatorViewContainer2.snapEventHandler);
                    return;
                }
                DesktopModeVisualIndicator.IndicatorType indicatorTypeValueOf = DesktopModeVisualIndicator.IndicatorType.valueOf(indicatorType3.name());
                View indicatorView = this.getIndicatorView();
                if (indicatorView == null) {
                    return;
                }
                Animator animatorAnimateIndicatorType = VisualIndicatorAnimator.Companion.animateIndicatorType(indicatorView, displayLayout, indicatorTypeValueOf, indicatorType2, this.bubbleBoundsProvider, i, this.snapEventHandler);
                if (BubbleFlagHelper.enableBubbleToFullscreen() && (this.isBubbleType(indicatorType) || this.isBubbleType(indicatorType2))) {
                    animatorAnimateIndicatorType = this.addBarIndicatorAnimation(animatorAnimateIndicatorType, indicatorType, indicatorType2);
                }
                animatorAnimateIndicatorType.start();
            }
        });
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public final class VisualIndicatorAnimator extends ValueAnimator {
        public static final Companion Companion = new Companion(null);
        private static final int FULLSCREEN_INDICATOR_DURATION = 200;
        private static final float FULLSCREEN_SCALE_ADJUSTMENT_PERCENT = 0.015f;
        private static final float INDICATOR_FINAL_OPACITY = 0.35f;
        private static final int MAXIMUM_OPACITY = 255;
        private final Rect indicatorEndBounds;
        private final Rect indicatorStartBounds;
        private final View indicatorView;
        private final RectEvaluator mRectEvaluator;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class AlphaAnimType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ AlphaAnimType[] $VALUES;
            public static final AlphaAnimType ALPHA_FADE_IN_ANIM = new AlphaAnimType("ALPHA_FADE_IN_ANIM", 0);
            public static final AlphaAnimType ALPHA_FADE_OUT_ANIM = new AlphaAnimType("ALPHA_FADE_OUT_ANIM", 1);
            public static final AlphaAnimType ALPHA_NO_CHANGE_ANIM = new AlphaAnimType("ALPHA_NO_CHANGE_ANIM", 2);

            private static final /* synthetic */ AlphaAnimType[] $values() {
                return new AlphaAnimType[]{ALPHA_FADE_IN_ANIM, ALPHA_FADE_OUT_ANIM, ALPHA_NO_CHANGE_ANIM};
            }

            static {
                AlphaAnimType[] alphaAnimTypeArr$values = $values();
                $VALUES = alphaAnimTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(alphaAnimTypeArr$values);
            }

            private AlphaAnimType(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static AlphaAnimType valueOf(String str) {
                return (AlphaAnimType) Enum.valueOf(AlphaAnimType.class, str);
            }

            public static AlphaAnimType[] values() {
                return (AlphaAnimType[]) $VALUES.clone();
            }
        }

        public VisualIndicatorAnimator(View view, Rect rect, Rect rect2) {
            this.indicatorView = view;
            this.indicatorStartBounds = new Rect(rect);
            this.indicatorEndBounds = rect2;
            setFloatValues(0.0f, 1.0f);
            this.mRectEvaluator = new RectEvaluator(new Rect());
        }

        @VisibleForTesting
        public static /* synthetic */ void getIndicatorEndBounds$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getIndicatorStartBounds$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @ShellDesktopThread
        public final void updateBounds(float f, View view) {
            Drawable background;
            if (Intrinsics.areEqual(this.indicatorStartBounds, this.indicatorEndBounds)) {
                return;
            }
            Rect rectEvaluate = this.mRectEvaluator.evaluate(f, this.indicatorStartBounds, this.indicatorEndBounds);
            if (view == null || (background = view.getBackground()) == null) {
                return;
            }
            background.setBounds(rectEvaluate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @ShellDesktopThread
        public final void updateIndicatorAlpha(float f, View view) {
            LayerDrawable layerDrawable = (LayerDrawable) (view != null ? view.getBackground() : null);
            float f2 = 255.0f * f;
            layerDrawable.findDrawableByLayerId(R.id.indicator_stroke).setAlpha((int) f2);
            layerDrawable.findDrawableByLayerId(R.id.indicator_solid).setAlpha((int) (f2 * INDICATOR_FINAL_OPACITY));
        }

        public final Rect getIndicatorEndBounds() {
            return this.indicatorEndBounds;
        }

        public final Rect getIndicatorStartBounds() {
            return this.indicatorStartBounds;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[DesktopModeVisualIndicator.IndicatorType.values().length];
                    try {
                        iArr[DesktopModeVisualIndicator.IndicatorType.TO_FULLSCREEN_INDICATOR.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[DesktopModeVisualIndicator.IndicatorType.TO_DESKTOP_INDICATOR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_LEFT_INDICATOR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_RIGHT_INDICATOR.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[DesktopModeVisualIndicator.IndicatorType.TO_BUBBLE_LEFT_INDICATOR.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[DesktopModeVisualIndicator.IndicatorType.TO_BUBBLE_RIGHT_INDICATOR.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final Rect getIndicatorBounds(DisplayLayout displayLayout, DesktopModeVisualIndicator.IndicatorType indicatorType, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, int i, SnapEventHandler snapEventHandler) {
                Rect bubbleBarExpandedViewDropTargetBounds;
                Rect bubbleBarExpandedViewDropTargetBounds2;
                Rect rect = new Rect();
                displayLayout.getStableBounds(rect);
                int i2 = rect.top;
                switch (WhenMappings.$EnumSwitchMapping$0[indicatorType.ordinal()]) {
                    case 1:
                        rect.top += i2;
                        rect.bottom -= i2;
                        rect.left += i2;
                        rect.right -= i2;
                        return rect;
                    case 2:
                        float f = 1.0f - DesktopModeUtils.DESKTOP_MODE_INITIAL_BOUNDS_SCALE;
                        return new Rect((int) ((rect.width() * f) / 2.0f), (int) ((rect.height() * f) / 2.0f), (int) (rect.width() - ((rect.width() * f) / 2.0f)), (int) (rect.height() - ((f * rect.height()) / 2.0f)));
                    case 3:
                        return new Rect(i2, i2, snapEventHandler.getLeftSnapBoundsIfTiled(i).right - i2, rect.height());
                    case 4:
                        return new Rect(snapEventHandler.getRightSnapBoundsIfTiled(i).left + i2, i2, rect.width() - i2, rect.height());
                    case 5:
                        return (bubbleDropTargetBoundsProvider == null || (bubbleBarExpandedViewDropTargetBounds = bubbleDropTargetBoundsProvider.getBubbleBarExpandedViewDropTargetBounds(true)) == null) ? new Rect() : bubbleBarExpandedViewDropTargetBounds;
                    case 6:
                        return (bubbleDropTargetBoundsProvider == null || (bubbleBarExpandedViewDropTargetBounds2 = bubbleDropTargetBoundsProvider.getBubbleBarExpandedViewDropTargetBounds(false)) == null) ? new Rect() : bubbleBarExpandedViewDropTargetBounds2;
                    default:
                        Path$$ExternalSyntheticBUOutline0.m("Invalid indicator type provided.");
                        return null;
                }
            }

            private final Rect getMinBounds(Rect rect) {
                return new Rect((int) ((rect.width() * VisualIndicatorAnimator.FULLSCREEN_SCALE_ADJUSTMENT_PERCENT) + rect.left), (int) ((rect.height() * VisualIndicatorAnimator.FULLSCREEN_SCALE_ADJUSTMENT_PERCENT) + rect.top), (int) (rect.right - (rect.width() * VisualIndicatorAnimator.FULLSCREEN_SCALE_ADJUSTMENT_PERCENT)), (int) (rect.bottom - (rect.height() * VisualIndicatorAnimator.FULLSCREEN_SCALE_ADJUSTMENT_PERCENT)));
            }

            private final void setupIndicatorAnimation(final VisualIndicatorAnimator visualIndicatorAnimator, final AlphaAnimType alphaAnimType) {
                visualIndicatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        visualIndicatorAnimator.updateBounds(valueAnimator.getAnimatedFraction(), visualIndicatorAnimator.indicatorView);
                        VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType alphaAnimType2 = alphaAnimType;
                        if (alphaAnimType2 == VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType.ALPHA_FADE_IN_ANIM) {
                            visualIndicatorAnimator.updateIndicatorAlpha(valueAnimator.getAnimatedFraction(), visualIndicatorAnimator.indicatorView);
                        } else if (alphaAnimType2 == VisualIndicatorViewContainer.VisualIndicatorAnimator.AlphaAnimType.ALPHA_FADE_OUT_ANIM) {
                            visualIndicatorAnimator.updateIndicatorAlpha(1.0f - valueAnimator.getAnimatedFraction(), visualIndicatorAnimator.indicatorView);
                        }
                    }
                });
                visualIndicatorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        visualIndicatorAnimator.indicatorView.getBackground().setBounds(visualIndicatorAnimator.getIndicatorEndBounds());
                    }
                });
                visualIndicatorAnimator.setDuration(200L);
            }

            @ShellDesktopThread
            public final VisualIndicatorAnimator animateIndicatorType(View view, DisplayLayout displayLayout, DesktopModeVisualIndicator.IndicatorType indicatorType, DesktopModeVisualIndicator.IndicatorType indicatorType2, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, int i, SnapEventHandler snapEventHandler) {
                VisualIndicatorAnimator visualIndicatorAnimator = new VisualIndicatorAnimator(view, getIndicatorBounds(displayLayout, indicatorType, bubbleDropTargetBoundsProvider, i, snapEventHandler), getIndicatorBounds(displayLayout, indicatorType2, bubbleDropTargetBoundsProvider, i, snapEventHandler));
                visualIndicatorAnimator.setInterpolator(new DecelerateInterpolator());
                setupIndicatorAnimation(visualIndicatorAnimator, AlphaAnimType.ALPHA_NO_CHANGE_ANIM);
                return visualIndicatorAnimator;
            }

            @ShellDesktopThread
            public final VisualIndicatorAnimator fadeBoundsIn(View view, Rect rect) {
                Rect minBounds = getMinBounds(rect);
                view.getBackground().setBounds(minBounds);
                VisualIndicatorAnimator visualIndicatorAnimator = new VisualIndicatorAnimator(view, minBounds, rect);
                visualIndicatorAnimator.setInterpolator(new DecelerateInterpolator());
                setupIndicatorAnimation(visualIndicatorAnimator, AlphaAnimType.ALPHA_FADE_IN_ANIM);
                return visualIndicatorAnimator;
            }

            @ShellDesktopThread
            public final VisualIndicatorAnimator fadeBoundsOut(View view, Rect rect) {
                Rect minBounds = getMinBounds(rect);
                view.getBackground().setBounds(rect);
                VisualIndicatorAnimator visualIndicatorAnimator = new VisualIndicatorAnimator(view, rect, minBounds);
                visualIndicatorAnimator.setInterpolator(new DecelerateInterpolator());
                setupIndicatorAnimation(visualIndicatorAnimator, AlphaAnimType.ALPHA_FADE_OUT_ANIM);
                return visualIndicatorAnimator;
            }

            private Companion() {
            }

            @ShellDesktopThread
            public final VisualIndicatorAnimator fadeBoundsIn(View view, DesktopModeVisualIndicator.IndicatorType indicatorType, DisplayLayout displayLayout, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, int i, SnapEventHandler snapEventHandler) {
                return fadeBoundsIn(view, getIndicatorBounds(displayLayout, indicatorType, bubbleDropTargetBoundsProvider, i, snapEventHandler));
            }

            @ShellDesktopThread
            public final VisualIndicatorAnimator fadeBoundsOut(View view, DesktopModeVisualIndicator.IndicatorType indicatorType, DisplayLayout displayLayout, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, int i, SnapEventHandler snapEventHandler) {
                return fadeBoundsOut(view, getIndicatorBounds(displayLayout, indicatorType, bubbleDropTargetBoundsProvider, i, snapEventHandler));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public VisualIndicatorViewContainer(@ShellDesktopThread ShellExecutor shellExecutor, @ShellMainThread ShellExecutor shellExecutor2, SurfaceControl.Builder builder, SyncTransactionQueue syncTransactionQueue, WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, SnapEventHandler snapEventHandler) {
        this.desktopExecutor = shellExecutor;
        this.mainExecutor = shellExecutor2;
        this.indicatorBuilder = builder;
        this.syncQueue = syncTransactionQueue;
        this.surfaceControlViewHostFactory = surfaceControlViewHostFactory;
        this.bubbleBoundsProvider = bubbleDropTargetBoundsProvider;
        this.snapEventHandler = snapEventHandler;
    }

    public VisualIndicatorViewContainer(@ShellDesktopThread ShellExecutor shellExecutor, @ShellMainThread ShellExecutor shellExecutor2, SurfaceControl.Builder builder, SyncTransactionQueue syncTransactionQueue, BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, SnapEventHandler snapEventHandler) {
        this(shellExecutor, shellExecutor2, builder, syncTransactionQueue, null, bubbleDropTargetBoundsProvider, snapEventHandler, 16, null);
    }
}

package com.android.systemui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.res.ColorStateList;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.animation.back.BackAnimationSpecForSysUiKt;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.util.DialogKt;
import com.android.systemui.util.DialogKt$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@VisibleForTesting
/* loaded from: classes6.dex */
public final class AnimatedDialog {
    private TransitionAnimator.Animation animation;
    private final AnimatedBoundsLayoutListener backgroundLayoutListener;
    private final DialogTransitionAnimator.Callback callback;
    private DialogCuj cuj;
    private final Lazy decorView$delegate;
    private View.OnLayoutChangeListener decorViewLayoutListener;
    private final Dialog dialog;
    private ViewGroup dialogContentWithBackground;
    private Object dialogIdentity;
    private ViewGroup dialogTouchInterceptorView;
    public boolean dismissRequested;
    public boolean exitAnimationDisabled;
    public final boolean forceDisableSynchronization;
    public boolean hasInstrumentedJank;
    private final InteractionJankMonitor interactionJankMonitor;
    public boolean isDismissing;
    public boolean isLaunching;
    public boolean isOriginalDialogViewLaidOut;
    public boolean isSourceDrawnInDialog;
    private final Function1 onDialogDismissed;
    public int originalDialogBackgroundColor;
    private final AnimatedDialog parentAnimatedDialog;
    private Function1 resolveController;
    private DialogTransitionAnimator.Controller startController;
    private final TransitionAnimator transitionAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatedBoundsLayoutListener implements View.OnLayoutChangeListener {
        public static final Companion Companion = new Companion();
        private ValueAnimator currentAnimator;
        private Rect lastBounds;
        private Rect lastParentBounds;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Rect rect = this.lastParentBounds;
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            this.lastParentBounds = new Rect(viewGroup.getLeft(), viewGroup.getTop(), viewGroup.getRight(), viewGroup.getBottom());
            if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                Rect rect2 = this.lastBounds;
                if (rect2 != null) {
                    view.setLeft(rect2.left);
                    view.setTop(rect2.top);
                    view.setRight(rect2.right);
                    view.setBottom(rect2.bottom);
                    return;
                }
                return;
            }
            if (this.lastBounds == null) {
                this.lastBounds = new Rect(i5, i6, i7, i8);
            }
            Rect rect3 = this.lastBounds;
            rect3.getClass();
            int i9 = rect3.left;
            int i10 = rect3.top;
            int i11 = rect3.right;
            int i12 = rect3.bottom;
            ValueAnimator valueAnimator = this.currentAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            ValueAnimator valueAnimator2 = this.currentAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.currentAnimator = null;
            if (!Intrinsics.areEqual(this.lastParentBounds, rect) && rect != null) {
                Rect rect4 = this.lastBounds;
                if (rect4 != null) {
                    rect4.set(i, i2, i3, i4);
                    return;
                }
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.AnimatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.this$0.currentAnimator = null;
                }
            });
            AnimatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2 animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2 = new AnimatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2();
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$bounds = rect3;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startLeft = i9;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$left = i;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startTop = i10;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$top = i2;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startRight = i11;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$right = i3;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$startBottom = i12;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$bottom = i4;
            animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2.$view = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(animatedDialog$AnimatedBoundsLayoutListener$onLayoutChange$animator$1$2);
            this.currentAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.AnimatedDialog$moveSourceDrawingToDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DialogTransitionAnimator.Controller $controller;
        public /* synthetic */ AnimatedDialog this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.moveSourceDrawingToDialog(this.$controller);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.AnimatedDialog$start$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnApplyWindowInsetsListenerC11921 implements View.OnApplyWindowInsetsListener {
        public /* synthetic */ boolean $wasFittingDisplayCutoutMode;
        public /* synthetic */ boolean $wasFittingNavigationBars;

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            Insets insets = windowInsets.getInsets((this.$wasFittingNavigationBars && this.$wasFittingDisplayCutoutMode) ? WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars() : this.$wasFittingDisplayCutoutMode ? WindowInsets.Type.displayCutout() : WindowInsets.Type.navigationBars());
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
            return WindowInsets.CONSUMED;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.AnimatedDialog$start$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnLayoutChangeListener {
        public /* synthetic */ ViewGroup $dialogContentWithBackground;
        public /* synthetic */ AnimatedDialog this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.$dialogContentWithBackground.removeOnLayoutChangeListener(this);
            AnimatedDialog animatedDialog = this.this$0;
            animatedDialog.isOriginalDialogViewLaidOut = true;
            DialogTransitionAnimator.Controller controller = animatedDialog.startController;
            if (controller != null) {
                this.this$0.maybeStartLaunchAnimation(controller);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.AnimatedDialog$start$3, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $tmp0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((AnimatedDialog) this.$tmp0).onDialogDismissed();
                    break;
                case 1:
                    ((AnimatedDialog) this.$tmp0).onDialogDismissed();
                    break;
                default:
                    ((AnimatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0) this.$tmp0).invoke();
                    break;
            }
        }
    }

    public static ViewGroup $r8$lambda$5mle9JNgdu9gh5M7pdiVOJytf1s(AnimatedDialog animatedDialog) {
        Window window = animatedDialog.dialog.getWindow();
        window.getClass();
        return (ViewGroup) window.getDecorView();
    }

    public static Unit $r8$lambda$LrR5QKyloJQygwKNC8biDYmpbH4(AnimatedDialog animatedDialog, boolean z) {
        if (z) {
            animatedDialog.dialog.hide();
        }
        animatedDialog.dialog.setDismissOverride(null);
        animatedDialog.dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$i_5QMz9c92yexueRnplIc2LIofc(AnimatedDialog animatedDialog, DialogTransitionAnimator.Controller controller) {
        animatedDialog.isLaunching = false;
        if (animatedDialog.dismissRequested) {
            animatedDialog.dialog.dismiss();
        }
        if (animatedDialog.backgroundLayoutListener != null) {
            ViewGroup viewGroup = animatedDialog.dialogContentWithBackground;
            viewGroup.getClass();
            viewGroup.addOnLayoutChangeListener(animatedDialog.backgroundLayoutListener);
        }
        if (animatedDialog.hasInstrumentedJank) {
            InteractionJankMonitor interactionJankMonitor = animatedDialog.interactionJankMonitor;
            DialogCuj cuj = controller.getCuj();
            cuj.getClass();
            interactionJankMonitor.end(cuj.getCujType());
        }
        ViewGroup viewGroup2 = animatedDialog.dialogTouchInterceptorView;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$jSWaGmVJOw76mUhrszsckCb0dqY(AnimatedDialog$$ExternalSyntheticLambda1 animatedDialog$$ExternalSyntheticLambda1, AnimatedDialog animatedDialog) {
        animatedDialog$$ExternalSyntheticLambda1.invoke(Boolean.TRUE);
        animatedDialog.onDialogDismissed.invoke(animatedDialog);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$kXcGyldN6dyPWsqx1r5cLRSqrto(AnimatedDialog animatedDialog, DialogTransitionAnimator.Controller controller, AnimatedDialog$$ExternalSyntheticLambda1 animatedDialog$$ExternalSyntheticLambda1) {
        ViewGroup viewGroup = animatedDialog.dialogContentWithBackground;
        viewGroup.getClass();
        viewGroup.setVisibility(4);
        AnimatedBoundsLayoutListener animatedBoundsLayoutListener = animatedDialog.backgroundLayoutListener;
        if (animatedBoundsLayoutListener != null) {
            viewGroup.removeOnLayoutChangeListener(animatedBoundsLayoutListener);
        }
        controller.stopDrawingInOverlay();
        TransitionAnimator.Companion.getClass();
        AnimatedDialog$$ExternalSyntheticLambda2 animatedDialog$$ExternalSyntheticLambda2 = new AnimatedDialog$$ExternalSyntheticLambda2(2);
        animatedDialog$$ExternalSyntheticLambda2.f$1 = animatedDialog$$ExternalSyntheticLambda1;
        animatedDialog$$ExternalSyntheticLambda2.f$0 = animatedDialog;
        VarHandle.storeStoreFence();
        animatedDialog.synchronizeNextDraw(controller, animatedDialog$$ExternalSyntheticLambda2);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$tmPukjOuEzBa0ZCJQ2BHDM3tUZc(AnimatedDialog animatedDialog) {
        Window window = animatedDialog.dialog.getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        Window window2 = animatedDialog.dialog.getWindow();
        if (window2 != null) {
            window2.addFlags(16);
        }
        return Unit.INSTANCE;
    }

    public AnimatedDialog(TransitionAnimator transitionAnimator, DialogTransitionAnimator.Callback callback, InteractionJankMonitor interactionJankMonitor, Function1 function1, Object obj, DialogCuj dialogCuj, Function1 function12, Dialog dialog, boolean z, AnimatedDialog animatedDialog, boolean z2) {
        this.transitionAnimator = transitionAnimator;
        this.callback = callback;
        this.interactionJankMonitor = interactionJankMonitor;
        this.resolveController = function1;
        this.dialogIdentity = obj;
        this.cuj = dialogCuj;
        this.onDialogDismissed = function12;
        this.dialog = dialog;
        this.parentAnimatedDialog = animatedDialog;
        this.forceDisableSynchronization = z2;
        AnimatedDialog$$ExternalSyntheticLambda0 animatedDialog$$ExternalSyntheticLambda0 = new AnimatedDialog$$ExternalSyntheticLambda0(0);
        animatedDialog$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.decorView$delegate = LazyKt__LazyJVMKt.lazy(animatedDialog$$ExternalSyntheticLambda0);
        this.originalDialogBackgroundColor = -16777216;
        this.isLaunching = true;
        this.backgroundLayoutListener = z ? new AnimatedBoundsLayoutListener() : null;
    }

    public static final void access$updateTouchInterceptorViewConstraints(AnimatedDialog animatedDialog, TransitionAnimator.State state) {
        ViewGroup viewGroup = animatedDialog.dialogTouchInterceptorView;
        if (viewGroup != null) {
            int right = state.getRight() - state.getLeft();
            int bottom = state.getBottom() - state.getTop();
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.MarginLayoutParams(right, bottom);
            } else {
                layoutParams.width = right;
                layoutParams.height = bottom;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = state.getLeft();
                int top = state.getTop();
                ViewParent parent = viewGroup.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                marginLayoutParams.topMargin = top - (viewGroup2 != null ? viewGroup2.getPaddingTop() : 0);
            }
            viewGroup.setLayoutParams(layoutParams);
        }
    }

    public static ViewGroup findFirstViewGroupWithBackground(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getBackground() != null) {
            return viewGroup;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewGroup viewGroupFindFirstViewGroupWithBackground = findFirstViewGroupWithBackground(viewGroup.getChildAt(i));
            if (viewGroupFindFirstViewGroupWithBackground != null) {
                return viewGroupFindFirstViewGroupWithBackground;
            }
        }
        return null;
    }

    @VisibleForTesting
    public static /* synthetic */ void getAnimation$annotations() {
    }

    private final ViewGroup getDecorView() {
        return (ViewGroup) this.decorView$delegate.getValue();
    }

    public final TransitionAnimator.Animation getAnimation() {
        return this.animation;
    }

    public final DialogCuj getCuj() {
        return this.cuj;
    }

    public final Dialog getDialog() {
        return this.dialog;
    }

    public final ViewGroup getDialogContentWithBackground() {
        return this.dialogContentWithBackground;
    }

    public final Object getDialogIdentity() {
        return this.dialogIdentity;
    }

    public final boolean getExitAnimationDisabled() {
        return this.exitAnimationDisabled;
    }

    public final Function1 getResolveController() {
        return this.resolveController;
    }

    public final void maybeStartLaunchAnimation(DialogTransitionAnimator.Controller controller) {
        Log.d("DialogTransitionAnimator", "maybeStartLaunchAnimation " + this.isSourceDrawnInDialog + ", " + this.isOriginalDialogViewLaidOut);
        if (this.isSourceDrawnInDialog && this.isOriginalDialogViewLaidOut) {
            DialogCuj cuj = controller.getCuj();
            int i = 1;
            if (cuj != null) {
                InteractionJankMonitor.Configuration.Builder builderWithView = InteractionJankMonitor.Configuration.Builder.withView(cuj.getCujType(), getDecorView());
                if (cuj.getTag() != null) {
                    builderWithView.setTag(cuj.getTag());
                }
                this.interactionJankMonitor.begin(builderWithView);
                this.hasInstrumentedJank = true;
            }
            Window window = this.dialog.getWindow();
            if (window != null) {
                window.addFlags(2);
            }
            AnimatedDialog$$ExternalSyntheticLambda2 animatedDialog$$ExternalSyntheticLambda2 = new AnimatedDialog$$ExternalSyntheticLambda2(i);
            animatedDialog$$ExternalSyntheticLambda2.f$0 = this;
            animatedDialog$$ExternalSyntheticLambda2.f$1 = controller;
            VarHandle.storeStoreFence();
            startAnimation(controller, true, new AnimatedDialog$$ExternalSyntheticLambda8(), animatedDialog$$ExternalSyntheticLambda2);
        }
    }

    public final void moveSourceDrawingToDialog(DialogTransitionAnimator.Controller controller) {
        if (getDecorView().getViewRootImpl() == null) {
            ViewGroup decorView = getDecorView();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$controller = controller;
            VarHandle.storeStoreFence();
            decorView.post(anonymousClass1);
            return;
        }
        controller.startDrawingInOverlayOf(getDecorView());
        AnimatedDialog$$ExternalSyntheticLambda2 animatedDialog$$ExternalSyntheticLambda2 = new AnimatedDialog$$ExternalSyntheticLambda2(0);
        animatedDialog$$ExternalSyntheticLambda2.f$0 = this;
        animatedDialog$$ExternalSyntheticLambda2.f$1 = controller;
        VarHandle.storeStoreFence();
        synchronizeNextDraw(controller, animatedDialog$$ExternalSyntheticLambda2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDialogDismissed() {
        /*
            r8 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 1
            if (r0 != 0) goto L27
            android.app.Dialog r0 = r8.dialog
            android.content.Context r0 = r0.getContext()
            java.util.concurrent.Executor r0 = r0.getMainExecutor()
            com.android.systemui.animation.AnimatedDialog$start$3 r2 = new com.android.systemui.animation.AnimatedDialog$start$3
            r2.<init>(r1)
            r2.$tmp0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.execute(r2)
            return
        L27:
            boolean r0 = r8.isLaunching
            java.lang.String r2 = "DialogTransitionAnimator"
            if (r0 == 0) goto L35
            r8.dismissRequested = r1
            java.lang.String r8 = "onDialogDismissed  dismissRequested"
            android.util.Log.d(r2, r8)
            return
        L35:
            boolean r0 = r8.isDismissing
            if (r0 == 0) goto L3f
            java.lang.String r8 = "onDialogDismissed  isDismissing"
            android.util.Log.d(r2, r8)
            return
        L3f:
            r8.isDismissing = r1
            com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda1 r0 = new com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            android.view.View$OnLayoutChangeListener r3 = r8.decorViewLayoutListener
            if (r3 == 0) goto L58
            android.view.ViewGroup r3 = r8.getDecorView()
            android.view.View$OnLayoutChangeListener r4 = r8.decorViewLayoutListener
            r3.removeOnLayoutChangeListener(r4)
        L58:
            kotlin.jvm.functions.Function1 r3 = r8.resolveController
            com.android.systemui.animation.DialogCuj r4 = r8.cuj
            java.lang.Object r3 = r3.invoke(r4)
            com.android.systemui.animation.DialogTransitionAnimator$Controller r3 = (com.android.systemui.animation.DialogTransitionAnimator.Controller) r3
            boolean r4 = r8.exitAnimationDisabled
            r5 = 0
            if (r4 != 0) goto L89
            android.app.Dialog r4 = r8.dialog
            boolean r4 = r4.isShowing()
            if (r4 != 0) goto L70
            goto L89
        L70:
            com.android.systemui.animation.DialogTransitionAnimator$Callback r4 = r8.callback
            com.android.systemui.statusbar.dagger.CentralSurfacesDependenciesModule$1 r4 = (com.android.systemui.statusbar.dagger.CentralSurfacesDependenciesModule.AnonymousClass1) r4
            r4.getClass()
            android.service.dreams.IDreamManager r4 = r4.val$dreamManager     // Catch: android.os.RemoteException -> L7e
            boolean r4 = r4.isDreaming()     // Catch: android.os.RemoteException -> L7e
            goto L87
        L7e:
            r4 = move-exception
            java.lang.String r6 = "DialogTransitionAnimator.Callback"
            java.lang.String r7 = "dreamManager.isDreaming failed"
            android.util.Log.e(r6, r7, r4)
            r4 = r5
        L87:
            if (r4 == 0) goto L8b
        L89:
            r4 = r5
            goto L91
        L8b:
            if (r3 == 0) goto L89
            boolean r4 = r3.shouldAnimateExit()
        L91:
            if (r4 == 0) goto Lb7
            if (r3 != 0) goto L96
            goto Lb7
        L96:
            java.lang.String r4 = "hideDialogIntoView startAnimation"
            android.util.Log.i(r2, r4)
            com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda0 r2 = new com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda0
            r2.<init>(r1)
            r2.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda5 r1 = new com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda5
            r1.<init>()
            r1.f$0 = r8
            r1.f$1 = r3
            r1.f$2 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.startAnimation(r3, r5, r2, r1)
            goto Ld5
        Lb7:
            if (r3 == 0) goto Lbc
            r3.onExitAnimationCancelled()
        Lbc:
            if (r3 == 0) goto Lc4
            com.android.systemui.animation.TransitionAnimator$Companion r1 = com.android.systemui.animation.TransitionAnimator.Companion
            r1.getClass()
            goto Lcb
        Lc4:
            com.android.systemui.animation.DialogTransitionAnimator$Controller r1 = r8.startController
            if (r1 == 0) goto Lcb
            r1.onExitAnimationCancelled()
        Lcb:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.invoke(r1)
            kotlin.jvm.functions.Function1 r0 = r8.onDialogDismissed
            r0.invoke(r8)
        Ld5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.AnimatedDialog.onDialogDismissed():void");
    }

    public final void prepareForStackDismiss() {
        AnimatedDialog animatedDialog = this.parentAnimatedDialog;
        if (animatedDialog == null) {
            return;
        }
        animatedDialog.exitAnimationDisabled = true;
        animatedDialog.dialog.hide();
        this.parentAnimatedDialog.prepareForStackDismiss();
        this.parentAnimatedDialog.dialog.dismiss();
    }

    public final void setAnimation(TransitionAnimator.Animation animation) {
        this.animation = animation;
    }

    public final void setCuj(DialogCuj dialogCuj) {
        this.cuj = dialogCuj;
    }

    public final void setDialogContentWithBackground(ViewGroup viewGroup) {
        this.dialogContentWithBackground = viewGroup;
    }

    public final void setDialogIdentity(Object obj) {
        this.dialogIdentity = obj;
    }

    public final void setExitAnimationDisabled(boolean z) {
        this.exitAnimationDisabled = z;
    }

    public final void setResolveController(Function1 function1) {
        this.resolveController = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View, android.view.ViewGroup, java.lang.Object] */
    public final void start() {
        LaunchableView launchableView;
        ColorStateList color;
        this.dialog.create();
        DialogTransitionAnimator.Controller controller = (DialogTransitionAnimator.Controller) this.resolveController.invoke(this.cuj);
        this.startController = controller;
        Dialog dialog = this.dialog;
        if (controller == null) {
            dialog.show();
            return;
        }
        Window window = dialog.getWindow();
        window.getClass();
        int i = 0;
        if (window.getAttributes().width == -1 && window.getAttributes().height == -1) {
            int childCount = getDecorView().getChildCount();
            ViewGroup viewGroupFindFirstViewGroupWithBackground = null;
            int i2 = 0;
            while (i2 < childCount) {
                viewGroupFindFirstViewGroupWithBackground = findFirstViewGroupWithBackground(getDecorView().getChildAt(i2));
                if (viewGroupFindFirstViewGroupWithBackground != null) {
                    break;
                }
                i2++;
                viewGroupFindFirstViewGroupWithBackground = viewGroupFindFirstViewGroupWithBackground;
            }
            if (viewGroupFindFirstViewGroupWithBackground == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Unable to find ViewGroup with background");
                return;
            }
            boolean z = viewGroupFindFirstViewGroupWithBackground instanceof LaunchableView;
            launchableView = viewGroupFindFirstViewGroupWithBackground;
            if (!z) {
                Log.e("DialogTransitionAnimator", "The animated ViewGroup with background must implement LaunchableView");
                launchableView = viewGroupFindFirstViewGroupWithBackground;
            }
        } else {
            Triple<LaunchableFrameLayout, LaunchableFrameLayout, View.OnLayoutChangeListener> tripleMaybeForceFullscreen = DialogKt.maybeForceFullscreen(this.dialog, false);
            tripleMaybeForceFullscreen.getClass();
            LaunchableFrameLayout launchableFrameLayout = (LaunchableFrameLayout) tripleMaybeForceFullscreen.component1();
            LaunchableFrameLayout launchableFrameLayout2 = (LaunchableFrameLayout) tripleMaybeForceFullscreen.component2();
            this.decorViewLayoutListener = (View.OnLayoutChangeListener) tripleMaybeForceFullscreen.component3();
            this.dialogTouchInterceptorView = launchableFrameLayout2;
            launchableView = launchableFrameLayout;
        }
        this.dialogContentWithBackground = launchableView;
        launchableView.setTag(R.id.tag_dialog_background, Boolean.TRUE);
        Drawable background = launchableView.getBackground();
        GhostedViewTransitionAnimatorController.Companion companion = GhostedViewTransitionAnimatorController.Companion;
        background.getClass();
        GradientDrawable gradientDrawableFindGradientDrawable = companion.findGradientDrawable(background);
        this.originalDialogBackgroundColor = (gradientDrawableFindGradientDrawable == null || (color = gradientDrawableFindGradientDrawable.getColor()) == null) ? -16777216 : color.getDefaultColor();
        if (launchableView instanceof LaunchableView) {
            launchableView.setShouldBlockVisibilityChanges(true);
        }
        launchableView.setTransitionVisibility(4);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.windowAnimations = R.style.Animation_LaunchAnimation;
        boolean z2 = attributes.layoutInDisplayCutoutMode == 2;
        attributes.layoutInDisplayCutoutMode = 3;
        boolean z3 = (attributes.getFitInsetsTypes() & WindowInsets.Type.navigationBars()) != 0;
        attributes.setFitInsetsTypes(attributes.getFitInsetsTypes() & (~WindowInsets.Type.navigationBars()));
        window.setAttributes(window.getAttributes());
        window.setDecorFitsSystemWindows(false);
        if (z3 || z2) {
            ViewGroup viewGroup = (ViewGroup) launchableView.getParent();
            ViewOnApplyWindowInsetsListenerC11921 viewOnApplyWindowInsetsListenerC11921 = new ViewOnApplyWindowInsetsListenerC11921();
            viewOnApplyWindowInsetsListenerC11921.$wasFittingNavigationBars = z3;
            viewOnApplyWindowInsetsListenerC11921.$wasFittingDisplayCutoutMode = z2;
            VarHandle.storeStoreFence();
            viewGroup.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC11921);
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$dialogContentWithBackground = launchableView;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        launchableView.addOnLayoutChangeListener(anonymousClass2);
        window.clearFlags(2);
        Dialog dialog2 = this.dialog;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(i);
        anonymousClass3.$tmp0 = this;
        VarHandle.storeStoreFence();
        dialog2.setDismissOverride(anonymousClass3);
        Dialog dialog3 = this.dialog;
        BackAnimationSpec.Companion companion2 = BackAnimationSpec.Companion;
        DialogKt$$ExternalSyntheticLambda1 dialogKt$$ExternalSyntheticLambda1 = new DialogKt$$ExternalSyntheticLambda1(1);
        dialogKt$$ExternalSyntheticLambda1.f$0 = launchableView;
        VarHandle.storeStoreFence();
        DialogKt.registerAnimationOnBackInvoked(dialog3, launchableView, BackAnimationSpecForSysUiKt.floatingSystemSurfacesForSysUi(companion2, dialogKt$$ExternalSyntheticLambda1));
        this.dialog.show();
        DialogTransitionAnimator.Controller controller2 = this.startController;
        if (controller2 != null) {
            moveSourceDrawingToDialog(controller2);
        }
    }

    public final void startAnimation(DialogTransitionAnimator.Controller controller, boolean z, Function0 function0, Function0 function02) {
        TransitionAnimator.Controller ghostedViewTransitionAnimatorController;
        TransitionAnimator.Controller controllerCreateExitController;
        if (z) {
            ghostedViewTransitionAnimatorController = controller.createTransitionController();
        } else {
            ViewGroup viewGroup = this.dialogContentWithBackground;
            viewGroup.getClass();
            ghostedViewTransitionAnimatorController = new GhostedViewTransitionAnimatorController((View) viewGroup, (Integer) null, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2046);
        }
        if (z) {
            ViewGroup viewGroup2 = this.dialogContentWithBackground;
            viewGroup2.getClass();
            controllerCreateExitController = new GhostedViewTransitionAnimatorController((View) viewGroup2, (Integer) null, (ActivityTransitionAnimator.TransitionCookie) null, (ComponentName) null, (Integer) null, false, (InteractionJankMonitor) null, (Float) null, false, (Float) null, 2046);
        } else {
            controllerCreateExitController = controller.createExitController();
        }
        ghostedViewTransitionAnimatorController.setTransitionContainer(getDecorView());
        controllerCreateExitController.setTransitionContainer(getDecorView());
        TransitionAnimator.State stateCreateAnimatorState = controllerCreateExitController.createAnimatorState();
        AnimatedDialog$startAnimation$controller$1 animatedDialog$startAnimation$controller$1 = new AnimatedDialog$startAnimation$controller$1();
        animatedDialog$startAnimation$controller$1.$startController = ghostedViewTransitionAnimatorController;
        animatedDialog$startAnimation$controller$1.$endController = controllerCreateExitController;
        animatedDialog$startAnimation$controller$1.this$0 = this;
        animatedDialog$startAnimation$controller$1.$onLaunchAnimationStart = function0;
        animatedDialog$startAnimation$controller$1.$onLaunchAnimationEnd = function02;
        animatedDialog$startAnimation$controller$1.$endState = stateCreateAnimatorState;
        VarHandle.storeStoreFence();
        TransitionAnimator transitionAnimator = this.transitionAnimator;
        AnimatedDialog$$ExternalSyntheticLambda0 animatedDialog$$ExternalSyntheticLambda0 = new AnimatedDialog$$ExternalSyntheticLambda0(2);
        animatedDialog$$ExternalSyntheticLambda0.f$0 = controllerCreateExitController;
        VarHandle.storeStoreFence();
        Integer numValueOf = Integer.valueOf(this.originalDialogBackgroundColor);
        PointF pointF = new PointF(0.0f, 0.0f);
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        this.animation = transitionAnimator.startAnimation(animatedDialog$startAnimation$controller$1, animatedDialog$$ExternalSyntheticLambda0, numValueOf, (256 & 8) != 0 ? new TransitionAnimator$$ExternalSyntheticLambda5(2) : null, (256 & 16) != 0 ? false : false, pointF, (256 & 64) != 0 ? -1L : 0L, z ? companion.getLAUNCH_SPRING_PARAMS() : companion.getCOLLAPSE_SPRING_PARAMS(), (256 & 256) == 0);
    }

    public final void synchronizeNextDraw(DialogTransitionAnimator.Controller controller, Function0 function0) {
        ViewRootImpl viewRoot = controller.getViewRoot();
        View view = viewRoot != null ? viewRoot.getView() : null;
        if (this.forceDisableSynchronization || view == null) {
            function0.invoke();
            return;
        }
        Log.d("DialogTransitionAnimator", "synchronizeNextDraw");
        ViewRootSync.INSTANCE.synchronizeNextDraw(view, getDecorView(), function0);
        getDecorView().invalidate();
        view.invalidate();
    }
}

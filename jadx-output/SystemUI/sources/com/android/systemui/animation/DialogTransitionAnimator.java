package com.android.systemui.animation;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.Window;
import android.window.WindowAnimationState;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.statusbar.dagger.CentralSurfacesDependenciesModule;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DialogTransitionAnimator {
    private static final TransitionAnimator.Interpolators INTERPOLATORS;
    private final Callback callback;
    private final InteractionJankMonitor interactionJankMonitor;
    public final boolean isForTesting;
    private final Executor mainExecutor;
    private final HashSet<AnimatedDialog> openedDialogs;
    private final TransitionAnimator transitionAnimator;
    public static final Companion Companion = new Companion();
    private static final TransitionAnimator.Timings TIMINGS = ActivityTransitionAnimator.TIMINGS;
    private static final TransitionAnimator.SpringParams LAUNCH_SPRING_PARAMS = new TransitionAnimator.SpringParams(700.0f, 1.1f, 700.0f, 1.1f, 700.0f, 1.3f);
    private static final TransitionAnimator.SpringParams COLLAPSE_SPRING_PARAMS = new TransitionAnimator.SpringParams(380.0f, 0.9f, 380.0f, 0.87f, 380.0f, 0.9f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TransitionAnimator.SpringParams getCOLLAPSE_SPRING_PARAMS() {
            return DialogTransitionAnimator.COLLAPSE_SPRING_PARAMS;
        }

        public final TransitionAnimator.SpringParams getLAUNCH_SPRING_PARAMS() {
            return DialogTransitionAnimator.LAUNCH_SPRING_PARAMS;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface Controller {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public final Controller fromView(View view, DialogCuj dialogCuj) {
                if (!(view instanceof LaunchableView)) {
                    Log.d("DialogTransitionAnimator", "fromView: Skipping animation as view " + view + " is not a LaunchableView");
                    return null;
                }
                if (view.getParent() instanceof ViewGroup) {
                    return new ViewDialogTransitionAnimatorController(view, dialogCuj);
                }
                Log.e("DialogTransitionAnimator", "Skipping animation as view " + view + " is not attached to a ViewGroup", new Exception());
                return null;
            }
        }

        TransitionAnimator.Controller createExitController();

        TransitionAnimator.Controller createTransitionController();

        DialogCuj getCuj();

        Object getDialogIdentity();

        ViewRootImpl getViewRoot();

        @Deprecated
        InteractionJankMonitor.Configuration.Builder jankConfigurationBuilder();

        void onExitAnimationCancelled();

        boolean shouldAnimateExit();

        void startDrawingInOverlayOf(ViewGroup viewGroup);

        void stopDrawingInOverlay();
    }

    /* renamed from: $r8$lambda$Wrj-1qPWg4B4ikANohTz0QcLYFQ, reason: not valid java name */
    public static Unit m5466$r8$lambda$Wrj1qPWg4B4ikANohTz0QcLYFQ(DialogTransitionAnimator dialogTransitionAnimator, AnimatedDialog animatedDialog) {
        dialogTransitionAnimator.openedDialogs.remove(animatedDialog);
        return Unit.INSTANCE;
    }

    static {
        ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
        INTERPOLATORS = TransitionAnimator.Interpolators.copy$default(companion.getINTERPOLATORS(), companion.getINTERPOLATORS().getPositionInterpolator(), null, null, 13);
    }

    public /* synthetic */ DialogTransitionAnimator(Executor executor, Callback callback, InteractionJankMonitor interactionJankMonitor, TransitionAnimator transitionAnimator, int i) {
        if ((i & 8) != 0) {
            TransitionAnimator.Timings timings = TIMINGS;
            TransitionAnimator.Interpolators interpolators = INTERPOLATORS;
            TransitionAnimator.Companion companion = TransitionAnimator.Companion;
            transitionAnimator = new TransitionAnimator(executor, timings, interpolators, companion.getSPRING_TIMINGS(), companion.getSPRING_INTERPOLATORS(), null, 32);
        }
        this(executor, callback, interactionJankMonitor, transitionAnimator, false);
    }

    @VisibleForTesting
    public static /* synthetic */ void getOpenedDialogs$annotations() {
    }

    public static /* synthetic */ void showFromView$default(DialogTransitionAnimator dialogTransitionAnimator, Dialog dialog, View view, DialogCuj dialogCuj, int i) {
        if ((i & 4) != 0) {
            dialogCuj = null;
        }
        dialogTransitionAnimator.showFromView(dialog, view, dialogCuj, (i & 8) == 0);
    }

    public final AnonymousClass1 createActivityTransitionController(AnimatedDialog animatedDialog, Integer num) {
        ViewGroup dialogContentWithBackground;
        ActivityTransitionAnimator.Controller controllerFromView$default;
        animatedDialog.setExitAnimationDisabled(true);
        Dialog dialog = animatedDialog.getDialog();
        if (!dialog.isShowing()) {
            return null;
        }
        if ((!((CentralSurfacesDependenciesModule.AnonymousClass1) this.callback).val$keyguardStateController.isUnlocked() && !((Boolean) ((AlternateBouncerInteractor) ((CentralSurfacesDependenciesModule.AnonymousClass1) this.callback).val$alternateBouncerInteractor.get()).getCanShowAlternateBouncer().getValue()).booleanValue()) || (dialogContentWithBackground = animatedDialog.getDialogContentWithBackground()) == null || (controllerFromView$default = ActivityTransitionAnimator.Controller.Companion.fromView$default(ActivityTransitionAnimator.Controller.Companion, dialogContentWithBackground, num, null, null, null, 60)) == null) {
            return null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$controller = controllerFromView$default;
        anonymousClass1.$dialog = dialog;
        anonymousClass1.$animatedDialog = animatedDialog;
        anonymousClass1.$$delegate_0 = controllerFromView$default;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final void disableAllCurrentDialogsExitAnimations() {
        Iterator<T> it = this.openedDialogs.iterator();
        while (it.hasNext()) {
            ((AnimatedDialog) it.next()).setExitAnimationDisabled(true);
        }
    }

    public final void dismissStack(DialogInterface dialogInterface) {
        Object next;
        Iterator<T> it = this.openedDialogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((AnimatedDialog) next).getDialog(), dialogInterface)) {
                    break;
                }
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog != null) {
            animatedDialog.prepareForStackDismiss();
        }
        dialogInterface.dismiss();
    }

    public final HashSet<AnimatedDialog> getOpenedDialogs() {
        return this.openedDialogs;
    }

    public final boolean show(Dialog dialog, Function1 function1, DialogCuj dialogCuj, boolean z) {
        Object obj;
        Object next;
        ViewGroup dialogContentWithBackground;
        Controller controllerFromView;
        View decorView;
        int i = 0;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Path$$ExternalSyntheticBUOutline0.m$1("showFromView must be called from the main thread and dialog must be created in the main thread");
            return false;
        }
        Controller controller = (Controller) function1.invoke(dialogCuj);
        if (controller == null) {
            dialog.show();
            return true;
        }
        Iterator<T> it = this.openedDialogs.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Window window = ((AnimatedDialog) next).getDialog().getWindow();
            if (Intrinsics.areEqual((window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewRootImpl(), controller.getViewRoot())) {
                break;
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog != null && (dialogContentWithBackground = animatedDialog.getDialogContentWithBackground()) != null && (controllerFromView = Controller.Companion.fromView(dialogContentWithBackground, controller.getCuj())) != null) {
            controller = controllerFromView;
        }
        Iterator<T> it2 = this.openedDialogs.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((AnimatedDialog) next2).getDialogIdentity(), controller.getDialogIdentity())) {
                obj = next2;
                break;
            }
        }
        AnimatedDialog animatedDialog2 = (AnimatedDialog) obj;
        if (animatedDialog2 != null) {
            Log.e("DialogTransitionAnimator", "Not running dialog launch animation from source as it is already expanded into a dialog");
            if (animatedDialog2.isDismissing) {
                return false;
            }
            dialog.show();
            return true;
        }
        TransitionAnimator transitionAnimator = this.transitionAnimator;
        Callback callback = this.callback;
        InteractionJankMonitor interactionJankMonitor = this.interactionJankMonitor;
        DialogCuj cuj = controller.getCuj();
        Object dialogIdentity = controller.getDialogIdentity();
        DialogTransitionAnimator$$ExternalSyntheticLambda0 dialogTransitionAnimator$$ExternalSyntheticLambda0 = new DialogTransitionAnimator$$ExternalSyntheticLambda0(i);
        dialogTransitionAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AnimatedDialog animatedDialog3 = new AnimatedDialog(transitionAnimator, callback, interactionJankMonitor, function1, dialogIdentity, cuj, dialogTransitionAnimator$$ExternalSyntheticLambda0, dialog, z, animatedDialog, this.isForTesting);
        this.openedDialogs.add(animatedDialog3);
        animatedDialog3.start();
        return true;
    }

    public final void showFromDialog(Dialog dialog, Dialog dialog2, DialogCuj dialogCuj, boolean z) {
        Object next;
        Iterator<T> it = this.openedDialogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((AnimatedDialog) next).getDialog(), dialog2)) {
                    break;
                }
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        ViewGroup dialogContentWithBackground = animatedDialog != null ? animatedDialog.getDialogContentWithBackground() : null;
        if (dialogContentWithBackground != null) {
            showFromView(dialog, dialogContentWithBackground, dialogCuj, z);
            return;
        }
        Log.w("DialogTransitionAnimator", "Showing dialog " + dialog + " normally as the dialog it is shown from was not shown using DialogTransitionAnimator");
        dialog.show();
    }

    public final void showFromView(Dialog dialog, View view, DialogCuj dialogCuj, boolean z) {
        Controller controllerFromView = Controller.Companion.fromView(view, dialogCuj);
        if (controllerFromView == null) {
            dialog.show();
        } else {
            show(dialog, controllerFromView, z);
        }
    }

    public final void showFromView(Dialog dialog, View view, DialogCuj dialogCuj) {
        showFromView$default(this, dialog, view, dialogCuj, 8);
    }

    public final void showFromView(Dialog dialog, View view) {
        showFromView$default(this, dialog, view, null, 12);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.DialogTransitionAnimator$createActivityTransitionController$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ActivityTransitionAnimator.Controller {
        public /* synthetic */ ActivityTransitionAnimator.Controller $$delegate_0;
        public /* synthetic */ AnimatedDialog $animatedDialog;
        public /* synthetic */ ActivityTransitionAnimator.Controller $controller;
        public /* synthetic */ Dialog $dialog;

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            return this.$$delegate_0.createAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return this.$$delegate_0.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void forceSetShadeSurfaceAlpha(float f) {
            this.$$delegate_0.forceSetShadeSurfaceAlpha(f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ComponentName getComponent() {
            return this.$$delegate_0.getComponent();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Interpolators getCouiInterpolators() {
            return this.$$delegate_0.getCouiInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public float[] getCouiSpringConfig() {
            return this.$$delegate_0.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Interpolators getCustomInterpolators() {
            return this.$$delegate_0.getCustomInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringParams getCustomSpringParams() {
            return this.$$delegate_0.getCustomSpringParams();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return this.$$delegate_0.getCustomSpringTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public TransitionAnimator.Timings getCustomTimings() {
            return this.$$delegate_0.getCustomTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceDrawHole() {
            return this.$$delegate_0.getForceDrawHole();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getForceUseWindowCorner() {
            return this.$$delegate_0.getForceUseWindowCorner();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getManagesLaunchWindowLayerLocally() {
            return this.$$delegate_0.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public View getOpeningWindowSyncView() {
            return this.$$delegate_0.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public SurfaceControl getShadeSurfaceControl() {
            return this.$$delegate_0.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public boolean getSkipAppWindowFadeIn() {
            return this.$$delegate_0.getSkipAppWindowFadeIn();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public PointF getStartVelocity() {
            return this.$$delegate_0.getStartVelocity();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return this.$$delegate_0.getTransitionContainer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return this.$$delegate_0.getTransitionCookie();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public WindowAnimationState getWindowAnimatorState() {
            return this.$$delegate_0.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getWindowFadeInAfterDrawable() {
            return this.$$delegate_0.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public Bundle getZoomBundle() {
            return this.$$delegate_0.getZoomBundle();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isBelowAnimatingWindow() {
            return this.$$delegate_0.isBelowAnimatingWindow();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isCancelAnimator() {
            return this.$$delegate_0.isCancelAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isCanceledReplaceByEnded() {
            return this.$$delegate_0.isCanceledReplaceByEnded();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDelayFinishCallbackCall() {
            return this.$$delegate_0.isDelayFinishCallbackCall();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isDialogLaunch() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final Boolean isFlingToZoomAnimator() {
            return this.$$delegate_0.isFlingToZoomAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.$$delegate_0.isLaunching();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isMoreSettingAnimator() {
            return this.$$delegate_0.isMoreSettingAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isNotificationAnimator() {
            return this.$$delegate_0.isNotificationAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isOplusKgdAnimator() {
            return this.$$delegate_0.isOplusKgdAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isQsLaunchingAnimator() {
            return this.$$delegate_0.isQsLaunchingAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isReparentLayer() {
            return this.$$delegate_0.isReparentLayer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isSeedlingAnimator() {
            return this.$$delegate_0.isSeedlingAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isSeedlingCardAnimator() {
            return this.$$delegate_0.isSeedlingCardAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isSpruceOpenAnimator() {
            return this.$$delegate_0.isSpruceOpenAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final boolean isValid() {
            return this.$$delegate_0.isValid();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isWidgetAnimator() {
            return this.$$delegate_0.isWidgetAnimator();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return this.$$delegate_0.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return this.$$delegate_0.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onDispose() {
            this.$$delegate_0.onDispose();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onIntentStarted(boolean z) {
            this.$controller.onIntentStarted(z);
            if (z) {
                return;
            }
            this.$dialog.dismiss();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationCancelled(Boolean bool) {
            this.$controller.onTransitionAnimationCancelled(null);
            Dialog dialog = this.$dialog;
            AnimatedDialog animatedDialog = this.$animatedDialog;
            DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 = new DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1();
            dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1.$tmp0 = animatedDialog;
            VarHandle.storeStoreFence();
            dialog.setDismissOverride(dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1);
            this.$dialog.dismiss();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            this.$controller.onTransitionAnimationEnd(z);
            this.$dialog.hide();
            Dialog dialog = this.$dialog;
            AnimatedDialog animatedDialog = this.$animatedDialog;
            DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1 = new DialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1();
            dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1.$tmp0 = animatedDialog;
            VarHandle.storeStoreFence();
            dialog.setDismissOverride(dialogTransitionAnimator$createActivityTransitionController$1$enableDialogDismiss$1);
            this.$dialog.dismiss();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            this.$$delegate_0.onTransitionAnimationEndStateCustom(state);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            this.$$delegate_0.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            this.$controller.onTransitionAnimationStart(z);
            this.$dialog.setDismissOverride(DialogTransitionAnimator$createActivityTransitionController$1$disableDialogDismiss$1.INSTANCE);
            this.$animatedDialog.prepareForStackDismiss();
            Window window = this.$dialog.getWindow();
            if (window != null) {
                window.clearFlags(2);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
            this.$$delegate_0.onTransitionAnimationStartQs(z, animatedSurface, function1);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            this.$$delegate_0.onTransitionAnimationStartWithWindow(z, animatedSurface);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationTakeover() {
            this.$$delegate_0.onTransitionAnimationTakeover();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public void setFlingToZoomAnimator(Boolean bool) {
            this.$$delegate_0.setFlingToZoomAnimator(bool);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
            this.$$delegate_0.setTransitionContainer(viewGroup);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z, boolean z2) {
            this.$$delegate_0.onTransitionAnimationEnd(z, z2);
        }
    }

    public DialogTransitionAnimator(Executor executor, Callback callback, InteractionJankMonitor interactionJankMonitor, TransitionAnimator transitionAnimator) {
        this(executor, callback, interactionJankMonitor, transitionAnimator, 16);
    }

    public DialogTransitionAnimator(Executor executor, Callback callback, InteractionJankMonitor interactionJankMonitor, TransitionAnimator transitionAnimator, boolean z) {
        this.mainExecutor = executor;
        this.callback = callback;
        this.interactionJankMonitor = interactionJankMonitor;
        this.transitionAnimator = transitionAnimator;
        this.isForTesting = z;
        this.openedDialogs = new HashSet<>();
    }

    public DialogTransitionAnimator(Executor executor, Callback callback, InteractionJankMonitor interactionJankMonitor) {
        this(executor, callback, interactionJankMonitor, (TransitionAnimator) null, 24);
    }

    public final ActivityTransitionAnimator.Controller createActivityTransitionController(View view, Integer num) {
        Object next;
        View decorView;
        Iterator<T> it = this.openedDialogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Window window = ((AnimatedDialog) next).getDialog().getWindow();
            if (Intrinsics.areEqual((window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewRootImpl(), view.getViewRootImpl())) {
                break;
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog == null) {
            return null;
        }
        return createActivityTransitionController(animatedDialog, num);
    }

    public final ActivityTransitionAnimator.Controller createActivityTransitionController(Dialog dialog) {
        return createActivityTransitionController(dialog, (Integer) null);
    }

    public final ActivityTransitionAnimator.Controller createActivityTransitionController(Dialog dialog, Integer num) {
        Object next;
        Iterator<T> it = this.openedDialogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((AnimatedDialog) next).getDialog(), dialog)) {
                break;
            }
        }
        AnimatedDialog animatedDialog = (AnimatedDialog) next;
        if (animatedDialog == null) {
            return null;
        }
        return createActivityTransitionController(animatedDialog, num);
    }

    public final ActivityTransitionAnimator.Controller createActivityTransitionController(View view) {
        return createActivityTransitionController(view, (Integer) null);
    }

    public final boolean show(Dialog dialog, Controller controller, boolean z) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            DialogTransitionAnimator$$ExternalSyntheticLambda0 dialogTransitionAnimator$$ExternalSyntheticLambda0 = new DialogTransitionAnimator$$ExternalSyntheticLambda0(1);
            dialogTransitionAnimator$$ExternalSyntheticLambda0.f$0 = controller;
            VarHandle.storeStoreFence();
            return show(dialog, dialogTransitionAnimator$$ExternalSyntheticLambda0, controller.getCuj(), z);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("showFromView must be called from the main thread and dialog must be created in the main thread");
        return false;
    }

    public final boolean show(Dialog dialog, Function1 function1) {
        return show(dialog, function1, null, false);
    }

    public final boolean show(Dialog dialog, Function1 function1, DialogCuj dialogCuj) {
        return show(dialog, function1, dialogCuj, false);
    }

    public final boolean show(Dialog dialog, Controller controller) {
        return show(dialog, controller, false);
    }
}

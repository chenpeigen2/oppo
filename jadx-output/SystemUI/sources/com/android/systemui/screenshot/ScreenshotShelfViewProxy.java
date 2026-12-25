package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.RemoteException;
import android.os.UserHandle;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ScrollCaptureResponse;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.window.DesktopExperienceFlags;
import android.window.WindowContext;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder;
import com.android.systemui.screenshot.ui.viewmodel.AnimationState;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfViewProxy {
    public static final Companion Companion = new Companion();
    private static final DesktopExperienceFlags.DesktopExperienceFlag SCREENSHOT_DISMISSAL_SPRING = new DesktopExperienceFlags.DesktopExperienceFlag(ScreenshotShelfViewProxy$Companion$SCREENSHOT_DISMISSAL_SPRING$1.INSTANCE, true, "com.android.systemui.screenshot_dismissal_spring");
    private final ScreenshotAnimationController animationController;
    private ScreenshotViewCallback callbacks;
    private final WindowContext context;
    public final int displayId;
    private InputChannelCompat$InputEventReceiver inputEventReceiver;
    private InputMonitorCompat inputMonitor;
    public boolean isDismissing;
    private final UiEventLogger logger;
    private String packageName;
    private ScreenshotData screenshot;
    private final View screenshotPreview;
    private final ThumbnailObserver thumbnailObserver;
    private final ScreenshotShelfView view;
    private final ScreenshotViewModel viewModel;
    private final ScreenshotWindow window;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotShelfViewProxy$6, reason: invalid class name */
    public final class AnonymousClass6 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ScreenshotShelfViewProxy this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ScreenshotShelfViewProxy.access$startInputListening(this.this$0);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.stopInputListening();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DesktopExperienceFlags.DesktopExperienceFlag getSCREENSHOT_DISMISSAL_SPRING() {
            return ScreenshotShelfViewProxy.SCREENSHOT_DISMISSAL_SPRING;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ScreenshotShelfViewProxy getProxy(ScreenshotWindow screenshotWindow, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScreenshotViewCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotShelfViewProxy$prepareEntranceAnimation$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ Runnable $runnable;
        public /* synthetic */ ScreenshotShelfViewProxy this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            Reflection.getOrCreateKotlinClass(AnonymousClass1.class).getSimpleName();
            this.this$0.getView().getViewTreeObserver().removeOnPreDrawListener(this);
            this.$runnable.run();
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotShelfViewProxy$prepareScrollingTransition$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC15661 implements Runnable {
        public /* synthetic */ Runnable $onTransitionPrepared;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onTransitionPrepared.run();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotShelfViewProxy$setOnKeyListener$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnKeyListenerC15671 implements View.OnKeyListener {
        public /* synthetic */ Function1 $onDismissRequested;

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 && i != 111) {
                return false;
            }
            Reflection.getOrCreateKotlinClass(ViewOnKeyListenerC15671.class).getSimpleName();
            this.$onDismissRequested.invoke(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
            return true;
        }
    }

    public static Unit $r8$lambda$0BHHIkMxpN71Pb80aCTJ5grCHUE(ScreenshotShelfViewProxy screenshotShelfViewProxy) throws RemoteException {
        screenshotShelfViewProxy.isDismissing = false;
        ScreenshotViewCallback screenshotViewCallback = screenshotShelfViewProxy.callbacks;
        if (screenshotViewCallback != null) {
            ((ScreenshotController$reloadAssets$1) screenshotViewCallback).this$0.finishDismiss();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$FU4Z9fwdE6mlCDqJlkCj0ajMUnc(ScreenshotShelfViewProxy screenshotShelfViewProxy) {
        screenshotShelfViewProxy.viewModel.setAnimationState(AnimationState.ENTRANCE_REVEAL);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$ou3Pg3sr9HpZViddTr6xrx74Ynk(ScreenshotShelfViewProxy screenshotShelfViewProxy) {
        ScreenshotViewCallback screenshotViewCallback = screenshotShelfViewProxy.callbacks;
        if (screenshotViewCallback != null) {
            ((ScreenshotController$reloadAssets$1) screenshotViewCallback).this$0.screenshotHandler.resetTimeout();
        }
        return Unit.INSTANCE;
    }

    public ScreenshotShelfViewProxy(UiEventLogger uiEventLogger, ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ThumbnailObserver thumbnailObserver, ScreenshotWindow screenshotWindow, int i) {
        this.logger = uiEventLogger;
        this.viewModel = screenshotViewModel;
        this.thumbnailObserver = thumbnailObserver;
        this.window = screenshotWindow;
        this.displayId = i;
        WindowContext context = screenshotWindow.getContext();
        this.context = context;
        ScreenshotShelfView screenshotShelfView = (ScreenshotShelfView) LayoutInflater.from(context).inflate(R.layout.screenshot_shelf, (ViewGroup) null);
        this.view = screenshotShelfView;
        this.packageName = "";
        ScreenshotAnimationController screenshotAnimationController = new ScreenshotAnimationController(screenshotShelfView, screenshotViewModel);
        this.animationController = screenshotAnimationController;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda2 screenshotShelfViewProxy$$ExternalSyntheticLambda2 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda2();
        screenshotShelfViewProxy$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda0 screenshotShelfViewProxy$$ExternalSyntheticLambda0 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda0(2);
        screenshotShelfViewProxy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        screenshotShelfViewBinder.bind(screenshotShelfView, screenshotViewModel, screenshotAnimationController, layoutInflaterFrom, screenshotShelfViewProxy$$ExternalSyntheticLambda2, screenshotShelfViewProxy$$ExternalSyntheticLambda0);
        updateInsets();
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda4 screenshotShelfViewProxy$$ExternalSyntheticLambda4 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda4(0);
        screenshotShelfViewProxy$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        ScreenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1 screenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1 = new ScreenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1();
        screenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1.this$0 = this;
        screenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1.$onDismissRequested = screenshotShelfViewProxy$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        ScreenshotShelfViewProxy$addPredictiveBackListener$1 screenshotShelfViewProxy$addPredictiveBackListener$1 = new ScreenshotShelfViewProxy$addPredictiveBackListener$1();
        screenshotShelfViewProxy$addPredictiveBackListener$1.this$0 = this;
        screenshotShelfViewProxy$addPredictiveBackListener$1.$onBackInvokedCallback = screenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1;
        VarHandle.storeStoreFence();
        screenshotShelfView.addOnAttachStateChangeListener(screenshotShelfViewProxy$addPredictiveBackListener$1);
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda4 screenshotShelfViewProxy$$ExternalSyntheticLambda42 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda4(1);
        screenshotShelfViewProxy$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        setOnKeyListener(screenshotShelfViewProxy$$ExternalSyntheticLambda42);
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy.class).getSimpleName();
        this.screenshotPreview = screenshotShelfView.getScreenshotPreview();
        thumbnailObserver.setViews(screenshotShelfView.getBlurredScreenshotPreview(), screenshotShelfView.requireViewById(R.id.screenshot_preview_border));
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        screenshotShelfView.addOnAttachStateChangeListener(anonymousClass6);
    }

    public static final void access$startInputListening(ScreenshotShelfViewProxy screenshotShelfViewProxy) {
        screenshotShelfViewProxy.stopInputListening();
        InputMonitorCompat inputMonitorCompat = new InputMonitorCompat("Screenshot", screenshotShelfViewProxy.displayId);
        Looper mainLooper = Looper.getMainLooper();
        Choreographer choreographer = Choreographer.getInstance();
        ScreenshotShelfViewProxy$startInputListening$1$1 screenshotShelfViewProxy$startInputListening$1$1 = new ScreenshotShelfViewProxy$startInputListening$1$1();
        screenshotShelfViewProxy$startInputListening$1$1.this$0 = screenshotShelfViewProxy;
        VarHandle.storeStoreFence();
        screenshotShelfViewProxy.inputEventReceiver = inputMonitorCompat.getInputReceiver(mainLooper, choreographer, screenshotShelfViewProxy$startInputListening$1$1);
        screenshotShelfViewProxy.inputMonitor = inputMonitorCompat;
    }

    private final void setOnKeyListener(Function1 function1) {
        ScreenshotShelfView screenshotShelfView = this.view;
        ViewOnKeyListenerC15671 viewOnKeyListenerC15671 = new ViewOnKeyListenerC15671();
        viewOnKeyListenerC15671.$onDismissRequested = function1;
        VarHandle.storeStoreFence();
        screenshotShelfView.setOnKeyListener(viewOnKeyListenerC15671);
    }

    public final Animator createScreenshotDropInAnimation(Rect rect, boolean z) {
        ScreenshotAnimationController screenshotAnimationController = this.animationController;
        int i = 1;
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda0 screenshotShelfViewProxy$$ExternalSyntheticLambda0 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda0(i);
        screenshotShelfViewProxy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Animator entranceAnimation = screenshotAnimationController.getEntranceAnimation(rect, z, screenshotShelfViewProxy$$ExternalSyntheticLambda0);
        ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(2);
        screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        entranceAnimation.addListener(screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1);
        ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$12 = new ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(i);
        screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$12.this$0 = this;
        VarHandle.storeStoreFence();
        entranceAnimation.addListener(screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$12);
        return entranceAnimation;
    }

    public final void fadeForSharedTransition() {
        setSavingAnnouncement("");
        this.animationController.fadeForSharedTransition();
    }

    public final ScreenshotViewCallback getCallbacks() {
        return this.callbacks;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final ScreenshotData getScreenshot() {
        return this.screenshot;
    }

    public final View getScreenshotPreview() {
        return this.screenshotPreview;
    }

    public final ScreenshotShelfView getView() {
        return this.view;
    }

    public final boolean isAttachedToWindow() {
        return this.view.isAttachedToWindow();
    }

    public final void prepareEntranceAnimation(Runnable runnable) {
        ViewTreeObserver viewTreeObserver = this.view.getViewTreeObserver();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$runnable = runnable;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(anonymousClass1);
    }

    public final void prepareScrollingTransition(ScrollCaptureResponse scrollCaptureResponse, Bitmap bitmap, boolean z, Runnable runnable) {
        setSavingAnnouncement("");
        this.viewModel.setScrollingScrimBitmap(bitmap);
        ScreenshotViewModel screenshotViewModel = this.viewModel;
        Rect rect = new Rect(scrollCaptureResponse.getBoundsInWindow());
        Rect windowBounds = scrollCaptureResponse.getWindowBounds();
        rect.offset(windowBounds != null ? windowBounds.left : 0, windowBounds != null ? windowBounds.top : 0);
        rect.intersect(new Rect(0, 0, this.context.getResources().getDisplayMetrics().widthPixels, this.context.getResources().getDisplayMetrics().heightPixels));
        screenshotViewModel.setScrollableRect(rect);
        this.animationController.fadeForLongScreenshotTransition();
        ScreenshotShelfView screenshotShelfView = this.view;
        RunnableC15661 runnableC15661 = new RunnableC15661();
        runnableC15661.$onTransitionPrepared = runnable;
        VarHandle.storeStoreFence();
        screenshotShelfView.post(runnableC15661);
    }

    public final void requestDismissal(ScreenshotEvent screenshotEvent, Float f) {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy.class).getSimpleName();
        if (this.isDismissing) {
            Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy.class).getSimpleName();
            return;
        }
        int i = 0;
        if (screenshotEvent != null) {
            this.logger.log(screenshotEvent, 0, this.packageName);
        }
        boolean zIsTrue = SCREENSHOT_DISMISSAL_SPRING.isTrue();
        ScreenshotAnimationController screenshotAnimationController = this.animationController;
        if (!zIsTrue) {
            Animator swipeDismissAnimation = screenshotAnimationController.getSwipeDismissAnimation(f);
            swipeDismissAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.screenshot.ScreenshotShelfViewProxy.requestDismissal.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) throws RemoteException {
                    ScreenshotShelfViewProxy.this.setDismissing(false);
                    ScreenshotViewCallback callbacks = ScreenshotShelfViewProxy.this.getCallbacks();
                    if (callbacks != null) {
                        ((ScreenshotController$reloadAssets$1) callbacks).this$0.finishDismiss();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    ScreenshotShelfViewProxy.this.setDismissing(true);
                }
            });
            swipeDismissAnimation.start();
        } else {
            ScreenshotShelfViewProxy$$ExternalSyntheticLambda0 screenshotShelfViewProxy$$ExternalSyntheticLambda0 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda0(i);
            screenshotShelfViewProxy$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            screenshotAnimationController.startDismissal(f, screenshotShelfViewProxy$$ExternalSyntheticLambda0);
            this.isDismissing = true;
        }
    }

    public final void requestFocus() {
        this.view.requestFocus();
    }

    public final void reset() {
        this.animationController.cancel();
        this.viewModel.reset();
    }

    public final void restoreNonScrollingUi() {
        this.viewModel.setScrollableRect(null);
        this.viewModel.setScrollingScrimBitmap(null);
        this.animationController.restoreUI();
        ScreenshotViewCallback screenshotViewCallback = this.callbacks;
        if (screenshotViewCallback != null) {
            ((ScreenshotController$reloadAssets$1) screenshotViewCallback).this$0.screenshotHandler.resetTimeout();
        }
    }

    public final void setCallbacks(ScreenshotViewCallback screenshotViewCallback) {
        this.callbacks = screenshotViewCallback;
    }

    public final void setDismissing(boolean z) {
        this.isDismissing = z;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPendingSharedTransition(boolean z) {
    }

    public final void setSavingAnnouncement(String str) {
        this.view.setSavingAnnouncement(str);
    }

    public final void setScreenshot(ScreenshotData screenshotData) {
        if (screenshotData != null) {
            this.viewModel.setScreenshotBitmap(screenshotData.getBitmap());
            Drawable drawable = AppCompatResources.getDrawable(this.context, R.drawable.overlay_badge_background);
            UserHandle userHandle = screenshotData.getUserHandle();
            if (drawable != null && userHandle != null) {
                this.viewModel.setScreenshotBadge(this.context.getPackageManager().getUserBadgedIcon(drawable, userHandle));
            }
        }
        this.screenshot = screenshotData;
    }

    public final void startLongScreenshotTransition(Rect rect, Runnable runnable, ScrollCaptureController.LongScreenshot longScreenshot) {
        Animator animatorRunLongScreenshotTransition = this.animationController.runLongScreenshotTransition(rect, longScreenshot, runnable);
        ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(0);
        screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorRunLongScreenshotTransition.addListener(screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1);
        animatorRunLongScreenshotTransition.start();
    }

    public final void stopInputListening() {
        InputMonitorCompat inputMonitorCompat = this.inputMonitor;
        if (inputMonitorCompat != null) {
            inputMonitorCompat.dispose();
        }
        this.inputMonitor = null;
        InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = this.inputEventReceiver;
        if (inputChannelCompat$InputEventReceiver != null) {
            inputChannelCompat$InputEventReceiver.dispose();
        }
        this.inputEventReceiver = null;
    }

    public final void updateInsets() {
        this.view.updateInsets(this.window.getWindowInsets());
    }

    public final void requestDismissal(ScreenshotEvent screenshotEvent) {
        requestDismissal(screenshotEvent, null);
    }
}

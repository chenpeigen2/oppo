package com.android.keyguard;

import android.app.Presentation;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler;
import com.oplus.transition.ShellContinuousTransitionController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConnectedDisplayConstraintLayoutKeyguardPresentation extends Presentation {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ConnectedDisplayKeyguardPresentation";
    private DisposableHandle bindHandle;
    private View clock;
    private final ClockEventController clockEventController;
    public int mMarginLeft;
    public int mMarginTop;
    private Runnable mMoveTextRunnable;
    public int mUsableHeight;
    public int mUsableWidth;
    private final Lazy oplusKeyguardDisplayManagerExLazy;
    public FrameLayout rootView;
    private final SysUIKeyEventHandler sysuiKeyEventHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ConnectedDisplayConstraintLayoutKeyguardPresentation create(Display display);
    }

    public ConnectedDisplayConstraintLayoutKeyguardPresentation(Display display, Context context, ClockEventController clockEventController, SysUIKeyEventHandler sysUIKeyEventHandler, Lazy lazy) {
        super(context, display, R.style.Theme_SystemUI_KeyguardPresentation, 2009);
        this.clockEventController = clockEventController;
        this.sysuiKeyEventHandler = sysUIKeyEventHandler;
        this.oplusKeyguardDisplayManagerExLazy = lazy;
        ConnectedDisplayConstraintLayoutKeyguardPresentation$mMoveTextRunnable$1 connectedDisplayConstraintLayoutKeyguardPresentation$mMoveTextRunnable$1 = new ConnectedDisplayConstraintLayoutKeyguardPresentation$mMoveTextRunnable$1();
        connectedDisplayConstraintLayoutKeyguardPresentation$mMoveTextRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMoveTextRunnable = connectedDisplayConstraintLayoutKeyguardPresentation$mMoveTextRunnable$1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.sysuiKeyEventHandler.dispatchKeyEvent(keyEvent);
    }

    public final Runnable getMMoveTextRunnable() {
        return this.mMoveTextRunnable;
    }

    public final FrameLayout getRootView() {
        FrameLayout frameLayout = this.rootView;
        if (frameLayout != null) {
            return frameLayout;
        }
        return null;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((OplusKeyguardDisplayManagerEx) this.oplusKeyguardDisplayManagerExLazy.get()).onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        updateBounds();
        setContentView(LayoutInflater.from(getContext()).inflate(((OplusKeyguardDisplayManagerEx) this.oplusKeyguardDisplayManagerExLazy.get()).getLayoutId(), (ViewGroup) null));
        Window window = getWindow();
        if (window == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("No window available");
            return;
        }
        window.getDecorView().setSystemUiVisibility(1792);
        window.getAttributes().setFitInsetsTypes(0);
        window.setNavigationBarContrastEnforced(false);
        window.setNavigationBarColor(0);
        View viewRequireViewById = requireViewById(R.id.clock);
        this.clock = viewRequireViewById;
        if (viewRequireViewById != null) {
            viewRequireViewById.post(this.mMoveTextRunnable);
        }
        ((OplusKeyguardDisplayManagerEx) this.oplusKeyguardDisplayManagerExLazy.get()).doOnCreate(this);
        Window window2 = getWindow();
        if (window2 == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("No window available");
            return;
        }
        WindowManager.LayoutParams attributes = window2.getAttributes();
        attributes.flags |= ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE;
        attributes.setTitle("ConnectedPcPresentation");
        window2.setAttributes(attributes);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.clock;
        if (view != null) {
            view.removeCallbacks(this.mMoveTextRunnable);
        }
        ((OplusKeyguardDisplayManagerEx) this.oplusKeyguardDisplayManagerExLazy.get()).onDetachedFromWindow();
    }

    @Override // android.app.Presentation
    public final void onDisplayChanged() {
        Window window = getWindow();
        if (window == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("no window available.");
        } else {
            updateBounds();
            window.getDecorView().requestLayout();
        }
    }

    public final void setMMoveTextRunnable(Runnable runnable) {
        this.mMoveTextRunnable = runnable;
    }

    public final void setRootView(FrameLayout frameLayout) {
        this.rootView = frameLayout;
    }

    public final void updateBounds() {
        WindowManager windowManager;
        WindowMetrics maximumWindowMetrics;
        Window window = getWindow();
        Rect bounds = (window == null || (windowManager = window.getWindowManager()) == null || (maximumWindowMetrics = windowManager.getMaximumWindowMetrics()) == null) ? null : maximumWindowMetrics.getBounds();
        if (bounds != null) {
            this.mUsableWidth = (bounds.width() * 80) / 100;
            this.mUsableHeight = (bounds.height() * 80) / 100;
            this.mMarginLeft = (bounds.width() * 20) / 200;
            this.mMarginTop = (bounds.height() * 20) / 200;
        }
    }
}

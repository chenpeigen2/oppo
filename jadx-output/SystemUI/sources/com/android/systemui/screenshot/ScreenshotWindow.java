package com.android.systemui.screenshot;

import android.R;
import android.content.Context;
import android.os.IBinder;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.window.WindowContext;
import com.android.internal.policy.PhoneWindow;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScreenshotWindow {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScreenshotWindow";
    public boolean attachRequested;
    public boolean detachRequested;
    private final Display display;
    private final WindowManager.LayoutParams params;
    private final PhoneWindow window;
    private final Context windowContext;
    public final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ScreenshotWindow create(Display display);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotWindow$removeWindow$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ScreenshotWindow this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.removeWindow();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ScreenshotWindow$whenWindowAttached$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewTreeObserverOnWindowAttachListenerC15711 implements ViewTreeObserver.OnWindowAttachListener {
        public /* synthetic */ Runnable $action;
        public /* synthetic */ View $decorView;
        public /* synthetic */ ScreenshotWindow this$0;

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowAttached() {
            this.this$0.attachRequested = false;
            this.$decorView.getViewTreeObserver().removeOnWindowAttachListener(this);
            this.$action.run();
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowDetached() {
        }
    }

    public ScreenshotWindow(Context context, Display display) {
        this.display = display;
        Context contextCreateWindowContext = context.createDisplayContext(display).createWindowContext(2036, null);
        this.windowContext = contextCreateWindowContext;
        WindowManager windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
        this.windowManager = windowManager;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 0, 0, 2036, 918816, -3);
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.privateFlags |= 536870912;
        layoutParams.setTitle("ScreenshotUI");
        this.params = layoutParams;
        PhoneWindow phoneWindow = new PhoneWindow(contextCreateWindowContext);
        this.window = phoneWindow;
        phoneWindow.requestFeature(1);
        phoneWindow.requestFeature(13);
        phoneWindow.setBackgroundDrawableResource(R.color.transparent);
        phoneWindow.setWindowManager(windowManager, (IBinder) null, (String) null);
    }

    public final void attachWindow() {
        View decorView = this.window.getDecorView();
        if (decorView.isAttachedToWindow() || this.attachRequested) {
            return;
        }
        this.attachRequested = true;
        this.windowManager.addView(decorView, this.params);
        decorView.requestApplyInsets();
        ViewGroup viewGroup = (ViewGroup) decorView.requireViewById(R.id.content);
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        viewGroup.setOnApplyWindowInsetsListener(ScreenshotWindow$attachWindow$1$1.INSTANCE);
    }

    public final WindowContext getContext() {
        return this.window.getContext();
    }

    public final PhoneWindow getWindow() {
        return this.window;
    }

    public final WindowInsets getWindowInsets() {
        return this.windowManager.getCurrentWindowMetrics().getWindowInsets();
    }

    public final IBinder getWindowToken() {
        return this.window.getDecorView().getWindowToken();
    }

    public final void removeWindow() {
        View viewPeekDecorView = this.window.peekDecorView();
        if (viewPeekDecorView != null && viewPeekDecorView.isAttachedToWindow()) {
            this.windowManager.removeViewImmediate(viewPeekDecorView);
            this.detachRequested = false;
        }
        if (!this.attachRequested || this.detachRequested) {
            return;
        }
        this.detachRequested = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        whenWindowAttached(anonymousClass1);
    }

    public final void setActivityConfigCallback(ViewRootImpl.ActivityConfigCallback activityConfigCallback) {
        this.window.peekDecorView().getViewRootImpl().setActivityConfigCallback(activityConfigCallback);
    }

    public final void setContentView(View view) {
        this.window.setContentView(view);
    }

    public final void setFocusable(boolean z) {
        View viewPeekDecorView;
        WindowManager.LayoutParams layoutParams = this.params;
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-9);
        } else {
            layoutParams.flags = i | 8;
        }
        if (layoutParams.flags == i || (viewPeekDecorView = this.window.peekDecorView()) == null || !viewPeekDecorView.isAttachedToWindow()) {
            return;
        }
        this.windowManager.updateViewLayout(viewPeekDecorView, this.params);
    }

    public final void whenWindowAttached(Runnable runnable) {
        View decorView = this.window.getDecorView();
        if (decorView.isAttachedToWindow()) {
            runnable.run();
            return;
        }
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        ViewTreeObserverOnWindowAttachListenerC15711 viewTreeObserverOnWindowAttachListenerC15711 = new ViewTreeObserverOnWindowAttachListenerC15711();
        viewTreeObserverOnWindowAttachListenerC15711.this$0 = this;
        viewTreeObserverOnWindowAttachListenerC15711.$decorView = decorView;
        viewTreeObserverOnWindowAttachListenerC15711.$action = runnable;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnWindowAttachListener(viewTreeObserverOnWindowAttachListenerC15711);
    }
}

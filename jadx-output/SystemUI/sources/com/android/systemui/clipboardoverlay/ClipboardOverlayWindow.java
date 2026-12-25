package com.android.systemui.clipboardoverlay;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.IBinder;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.android.internal.policy.PhoneWindow;
import com.android.systemui.screenshot.FloatingWindowUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClipboardOverlayWindow extends PhoneWindow implements ViewRootImpl.ActivityConfigCallback {
    public final Context mContext;
    public boolean mKeyboardVisible;
    public ClipboardOverlayController$$ExternalSyntheticLambda0 mOnKeyboardChangeListener;
    public ClipboardOverlayController$$ExternalSyntheticLambda1 mOnOrientationChangeListener;
    public final int mOrientation;
    public final WindowManager.LayoutParams mWindowLayoutParams;
    public final WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayWindow$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnWindowAttachListener {
        public /* synthetic */ Runnable val$action;
        public /* synthetic */ View val$decorView;

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowAttached() {
            this.val$decorView.getViewTreeObserver().removeOnWindowAttachListener(this);
            this.val$action.run();
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowDetached() {
        }
    }

    public ClipboardOverlayWindow(Context context, WindowManager windowManager) {
        super(context);
        this.mContext = context;
        this.mOrientation = context.getResources().getConfiguration().orientation;
        requestFeature(1);
        requestFeature(13);
        setBackgroundDrawableResource(R.color.transparent);
        this.mWindowManager = windowManager;
        WindowManager.LayoutParams floatingWindowParams = FloatingWindowUtil.getFloatingWindowParams();
        this.mWindowLayoutParams = floatingWindowParams;
        floatingWindowParams.setTitle("ClipboardOverlay");
        setWindowManager(windowManager, (IBinder) null, (String) null);
        setWindowFocusable(false);
    }

    private void setWindowFocusable(boolean z) {
        View viewPeekDecorView;
        WindowManager.LayoutParams layoutParams = this.mWindowLayoutParams;
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-9);
        } else {
            layoutParams.flags = i | 8;
        }
        if (layoutParams.flags == i || (viewPeekDecorView = peekDecorView()) == null || !viewPeekDecorView.isAttachedToWindow()) {
            return;
        }
        this.mWindowManager.updateViewLayout(viewPeekDecorView, this.mWindowLayoutParams);
    }

    public WindowInsets getWindowInsets() {
        return this.mWindowManager.getCurrentWindowMetrics().getWindowInsets();
    }

    public final void onConfigurationChanged(Configuration configuration, int i) {
        if (this.mContext.getResources().getConfiguration().orientation != this.mOrientation) {
            this.mOnOrientationChangeListener.run();
        }
    }

    public final void withWindowAttached(Runnable runnable) {
        View decorView = getDecorView();
        if (decorView.isAttachedToWindow()) {
            runnable.run();
            return;
        }
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$decorView = decorView;
        anonymousClass1.val$action = runnable;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnWindowAttachListener(anonymousClass1);
    }
}

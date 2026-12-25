package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public Runnable mRunnable;
    public View mView;
    public ViewTreeObserver mViewTreeObserver;

    public static OneShotPreDrawListener add(View view, Runnable runnable) {
        if (view == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("view == null");
            return null;
        }
        OneShotPreDrawListener oneShotPreDrawListener = new OneShotPreDrawListener();
        oneShotPreDrawListener.mView = view;
        oneShotPreDrawListener.mViewTreeObserver = view.getViewTreeObserver();
        oneShotPreDrawListener.mRunnable = runnable;
        VarHandle.storeStoreFence();
        view.getViewTreeObserver().addOnPreDrawListener(oneShotPreDrawListener);
        view.addOnAttachStateChangeListener(oneShotPreDrawListener);
        return oneShotPreDrawListener;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (this.mViewTreeObserver.isAlive()) {
            this.mViewTreeObserver.removeOnPreDrawListener(this);
        } else {
            this.mView.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.mView.removeOnAttachStateChangeListener(this);
        this.mRunnable.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.mViewTreeObserver = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (this.mViewTreeObserver.isAlive()) {
            this.mViewTreeObserver.removeOnPreDrawListener(this);
        } else {
            this.mView.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.mView.removeOnAttachStateChangeListener(this);
    }
}

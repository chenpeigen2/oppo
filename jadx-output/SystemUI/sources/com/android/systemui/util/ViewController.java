package com.android.systemui.util;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.WindowManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ViewController {
    public boolean mInited;
    public final AnonymousClass1 mOnAttachStateListener;
    public final View mView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ViewController$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ViewController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.onViewAttached();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.onViewDetached();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnConfigurationChangedListener {
        void onConfigurationChange(Configuration configuration);
    }

    public ViewController(View view) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnAttachStateListener = anonymousClass1;
        this.mView = view;
    }

    public void destroy() {
        this.mView.removeOnAttachStateChangeListener(this.mOnAttachStateListener);
    }

    public void doInit() {
        init();
    }

    public Context getContext() {
        return this.mView.getContext();
    }

    public Resources getResources() {
        return this.mView.getResources();
    }

    public void init() {
        if (this.mInited) {
            return;
        }
        try {
            onInit();
            this.mInited = true;
            boolean zIsAttachedToWindow = isAttachedToWindow();
            AnonymousClass1 anonymousClass1 = this.mOnAttachStateListener;
            if (zIsAttachedToWindow) {
                anonymousClass1.onViewAttachedToWindow(this.mView);
            }
            View view = this.mView;
            if (view != null) {
                view.addOnAttachStateChangeListener(anonymousClass1);
            }
        } catch (WindowManager.InvalidDisplayException e) {
            LogUtil.e(LogUtil.TAG_COMMON, "ViewController", "init failed:" + e.getMessage());
        }
    }

    public final boolean isAttachedToWindow() {
        View view = this.mView;
        return view != null && view.isAttachedToWindow();
    }

    public void onInit() {
    }

    public abstract void onViewAttached();

    public abstract void onViewDetached();

    public void start() {
        init();
    }
}

package com.oplus.systemui.keyguard;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardViewMediatorExImpl$windowFocusListener$1 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        ViewTreeObserver viewTreeObserver;
        ViewGroup windowRootView = ((NotificationShadeWindowControllerImpl) this.this$0.notificationShadeWindowController.get()).getWindowRootView();
        if (windowRootView != null && (viewTreeObserver = windowRootView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this);
        }
        this.this$0.windowFocusListenerRegistered = false;
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = this.this$0;
        OplusKeyguardViewMediatorExImpl.AnonymousClass1 anonymousClass1 = new OplusKeyguardViewMediatorExImpl.AnonymousClass1(13);
        anonymousClass1.this$0 = oplusKeyguardViewMediatorExImpl;
        VarHandle.storeStoreFence();
        companion.postOnMainThread(anonymousClass1);
        Runnable runnable = this.this$0.updateKgdStateTask;
        if (runnable != null) {
            companion.getWorkHandler().post(runnable);
        }
        this.this$0.updateKgdStateTask = null;
    }
}

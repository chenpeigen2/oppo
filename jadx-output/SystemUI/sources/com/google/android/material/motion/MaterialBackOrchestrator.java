package com.google.android.material.motion;

import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.BackEventCompat;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MaterialBackOrchestrator {
    public final Api34BackCallbackDelegate backCallbackDelegate = new Api34BackCallbackDelegate();
    public final MaterialBackHandler backHandler;
    public final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public abstract class Api33BackCallbackDelegate {
        public Api34BackCallbackDelegate.AnonymousClass1 onBackInvokedCallback;

        public void startListeningForBackCallbacks(MaterialBackHandler materialBackHandler, View view, boolean z) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.onBackInvokedCallback == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                Api34BackCallbackDelegate.AnonymousClass1 anonymousClass1 = new Api34BackCallbackDelegate.AnonymousClass1();
                anonymousClass1.this$0 = (Api34BackCallbackDelegate) this;
                anonymousClass1.val$backHandler = materialBackHandler;
                VarHandle.storeStoreFence();
                this.onBackInvokedCallback = anonymousClass1;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z ? 1000000 : 0, anonymousClass1);
            }
        }

        public void stopListeningForBackCallbacks(View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.onBackInvokedCallback == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.onBackInvokedCallback);
            this.onBackInvokedCallback = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Api34BackCallbackDelegate extends Api33BackCallbackDelegate {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.android.material.motion.MaterialBackOrchestrator$Api34BackCallbackDelegate$1, reason: invalid class name */
        public final class AnonymousClass1 implements OnBackAnimationCallback {
            public /* synthetic */ Api34BackCallbackDelegate this$0;
            public /* synthetic */ MaterialBackHandler val$backHandler;

            @Override // android.window.OnBackAnimationCallback
            public final void onBackCancelled() {
                if (this.this$0.onBackInvokedCallback != null) {
                    this.val$backHandler.cancelBackProgress();
                }
            }

            @Override // android.window.OnBackInvokedCallback
            public final void onBackInvoked() {
                this.val$backHandler.handleBackInvoked();
            }

            @Override // android.window.OnBackAnimationCallback
            public final void onBackProgressed(BackEvent backEvent) {
                if (this.this$0.onBackInvokedCallback != null) {
                    this.val$backHandler.updateBackProgress(new BackEventCompat(backEvent));
                }
            }

            @Override // android.window.OnBackAnimationCallback
            public final void onBackStarted(BackEvent backEvent) {
                if (this.this$0.onBackInvokedCallback != null) {
                    this.val$backHandler.startBackProgress(new BackEventCompat(backEvent));
                }
            }
        }
    }

    public MaterialBackOrchestrator(MaterialBackHandler materialBackHandler, View view) {
        this.backHandler = materialBackHandler;
        this.view = view;
    }
}

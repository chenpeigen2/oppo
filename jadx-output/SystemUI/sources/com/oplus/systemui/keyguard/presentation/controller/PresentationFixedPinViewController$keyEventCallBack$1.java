package com.oplus.systemui.keyguard.presentation.controller;

import android.os.OplusKeyEventManager;
import android.view.KeyEvent;
import com.oplus.systemui.keyguard.presentation.view.PresentationFixedPinView;
import java.lang.invoke.VarHandle;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationFixedPinViewController$keyEventCallBack$1 implements OplusKeyEventManager.OnKeyEventObserver {
    public /* synthetic */ PresentationFixedPinViewController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.presentation.controller.PresentationFixedPinViewController$keyEventCallBack$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ KeyEvent $event;
        public /* synthetic */ PresentationFixedPinViewController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.onKeyDown(this.$event.getKeyCode(), this.$event);
        }
    }

    public final void onKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            PresentationFixedPinViewController presentationFixedPinViewController = this.this$0;
            KProperty[] kPropertyArr = PresentationFixedPinViewController.$$delegatedProperties;
            PresentationFixedPinView presentationFixedPinView = (PresentationFixedPinView) presentationFixedPinViewController.mView;
            if (presentationFixedPinView != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = presentationFixedPinViewController;
                anonymousClass1.$event = keyEvent;
                VarHandle.storeStoreFence();
                presentationFixedPinView.post(anonymousClass1);
            }
        }
    }
}

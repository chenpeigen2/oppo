package com.oplus.keyguard.security.view;

import android.widget.Button;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardInputViewController$setResetButtonVisible$1$1 {
    public /* synthetic */ OplusKeyguardInputViewController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputViewController$setResetButtonVisible$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $isValid;
        public /* synthetic */ OplusKeyguardInputViewController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
            if (oplusKeyguardInputViewController.isSettingResetButtonVisible) {
                if (this.$isValid) {
                    Button button = oplusKeyguardInputViewController.resetPassButton;
                    if (button != null) {
                        button.setVisibility(0);
                    }
                } else {
                    Button button2 = oplusKeyguardInputViewController.resetPassButton;
                    if (button2 != null) {
                        button2.setVisibility(8);
                    }
                }
                this.this$0.isSettingResetButtonVisible = false;
            }
        }
    }

    public final void onChecked(boolean z) {
        OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
        OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = oplusKeyguardInputViewController;
        anonymousClass1.$isValid = z;
        VarHandle.storeStoreFence();
        companion.runOnUiThread(anonymousClass1);
    }
}

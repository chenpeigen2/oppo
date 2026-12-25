package com.android.keyguard;

import android.os.Trace;
import android.view.WindowInsetsAnimationController;
import com.android.keyguard.KeyguardPasswordView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardPasswordView$1$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardPasswordView.AnonymousClass1.C00661 f$0;
    public /* synthetic */ WindowInsetsAnimationController f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardPasswordView.AnonymousClass1.C00661 c00661 = this.f$0;
        WindowInsetsAnimationController windowInsetsAnimationController = this.f$1;
        Runnable runnable = this.f$2;
        Trace.beginSection("KeyguardPasswordView#onAnimationEnd");
        windowInsetsAnimationController.finish(false);
        KeyguardPasswordView keyguardPasswordView = KeyguardPasswordView.AnonymousClass1.this.this$0;
        Runnable runnable2 = keyguardPasswordView.mOnFinishImeAnimationRunnable;
        if (runnable2 != null) {
            runnable2.run();
            keyguardPasswordView.mOnFinishImeAnimationRunnable = null;
        }
        runnable.run();
        KeyguardPasswordView.AnonymousClass1.this.this$0.mDisappearAnimationListener = null;
        Trace.endSection();
    }
}

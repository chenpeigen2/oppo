package com.oplus.systemui.keyguard.wallpaper.pictorial;

import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.concurrent.CountDownLatch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardRequestProvider$dismissWithTip$1$1 implements Runnable {
    public /* synthetic */ String[] $formatArgs;
    public /* synthetic */ KeyguardViewMediator $it;
    public /* synthetic */ Integer $type;
    public /* synthetic */ OplusKeyguardRequestProvider this$0;

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        final OplusKeyguardRequestProvider oplusKeyguardRequestProvider = this.this$0;
        IKeyguardDismissCallback iKeyguardDismissCallback = new IKeyguardDismissCallback.Stub() { // from class: com.oplus.systemui.keyguard.wallpaper.pictorial.OplusKeyguardRequestProvider$dismissWithTip$1$1$callback$1
            public void onDismissCancelled() {
                KgdLogUtil.i("OplusKeyguardRequestProvider", "[dismissWithTip] onDismissCancelled");
                oplusKeyguardRequestProvider.keyguardResult = 2;
                CountDownLatch countDownLatch2 = oplusKeyguardRequestProvider.dismissCountDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }

            public void onDismissError() {
                KgdLogUtil.i("OplusKeyguardRequestProvider", "[dismissWithTip] onDismissError");
                oplusKeyguardRequestProvider.keyguardResult = 0;
                CountDownLatch countDownLatch2 = oplusKeyguardRequestProvider.dismissCountDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }

            public void onDismissSucceeded() {
                KgdLogUtil.i("OplusKeyguardRequestProvider", "[dismissWithTip] onDismissSucceeded");
                oplusKeyguardRequestProvider.keyguardResult = 1;
                CountDownLatch countDownLatch2 = oplusKeyguardRequestProvider.dismissCountDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }
        };
        this.this$0.getMPictorialControllerExImpl().parseRequestDismissKeyguardMsg(this.$type, this.$formatArgs);
        if (!this.$it.dismiss(iKeyguardDismissCallback, null) || (countDownLatch = this.this$0.dismissCountDownLatch) == null) {
            return;
        }
        countDownLatch.countDown();
    }
}

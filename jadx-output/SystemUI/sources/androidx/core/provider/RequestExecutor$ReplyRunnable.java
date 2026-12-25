package androidx.core.provider;

import android.os.Handler;
import androidx.core.provider.FontRequestWorker;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RequestExecutor$ReplyRunnable implements Runnable {
    public FontRequestWorker.AnonymousClass1 mCallable;
    public FontRequestWorker.AnonymousClass2 mConsumer;
    public Handler mHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.provider.RequestExecutor$ReplyRunnable$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FontRequestWorker.AnonymousClass2 val$consumer;
        public /* synthetic */ Object val$result;

        @Override // java.lang.Runnable
        public final void run() {
            this.val$consumer.accept(this.val$result);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.mCallable.call();
        } catch (Exception unused) {
            objCall = null;
        }
        FontRequestWorker.AnonymousClass2 anonymousClass2 = this.mConsumer;
        Handler handler = this.mHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$consumer = anonymousClass2;
        anonymousClass1.val$result = objCall;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}

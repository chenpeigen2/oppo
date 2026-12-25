package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonDisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HandlerContext extends HandlerDispatcher {
    private final Handler handler;
    private final HandlerContext immediate;
    public final boolean invokeImmediately;
    private final String name;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.android.HandlerContext$invokeOnTimeout$1, reason: invalid class name */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ Runnable $block;
        public /* synthetic */ HandlerContext this$0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            this.this$0.handler.removeCallbacks(this.$block);
        }
    }

    public static Unit $r8$lambda$8IfebSFb5AVlFKf4_C4PPfTRiaQ(HandlerContext handlerContext, HandlerContext$scheduleResumeAfterDelay$block$1 handlerContext$scheduleResumeAfterDelay$block$1) {
        handlerContext.handler.removeCallbacks(handlerContext$scheduleResumeAfterDelay$block$1);
        return Unit.INSTANCE;
    }

    public HandlerContext(Handler handler, String str, boolean z) {
        this.handler = handler;
        this.name = str;
        this.invokeImmediately = z;
        this.immediate = z ? this : new HandlerContext(handler, str, true);
    }

    public final void cancelOnRejection(CoroutineContext coroutineContext, Runnable runnable) {
        JobKt.cancel(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Dispatchers.getIO().mo11160dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public void mo11160dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.handler.post(runnable)) {
            return;
        }
        cancelOnRejection(coroutineContext, runnable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HandlerContext)) {
            return false;
        }
        HandlerContext handlerContext = (HandlerContext) obj;
        return handlerContext.handler == this.handler && handlerContext.invokeImmediately == this.invokeImmediately;
    }

    public final int hashCode() {
        return (this.invokeImmediately ? 1231 : 1237) ^ System.identityHashCode(this.handler);
    }

    @Override // kotlinx.coroutines.android.HandlerDispatcher, kotlinx.coroutines.Delay
    public DisposableHandle invokeOnTimeout(long j, Runnable runnable, CoroutineContext coroutineContext) {
        Handler handler = this.handler;
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (!handler.postDelayed(runnable, j)) {
            cancelOnRejection(coroutineContext, runnable);
            return NonDisposableHandle.INSTANCE;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$block = runnable;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return (this.invokeImmediately && Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.android.HandlerDispatcher, kotlinx.coroutines.Delay
    /* renamed from: scheduleResumeAfterDelay */
    public void mo11161scheduleResumeAfterDelay(long j, CancellableContinuation cancellableContinuation) {
        HandlerContext$scheduleResumeAfterDelay$block$1 handlerContext$scheduleResumeAfterDelay$block$1 = new HandlerContext$scheduleResumeAfterDelay$block$1();
        handlerContext$scheduleResumeAfterDelay$block$1.$continuation = cancellableContinuation;
        handlerContext$scheduleResumeAfterDelay$block$1.this$0 = this;
        VarHandle.storeStoreFence();
        Handler handler = this.handler;
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (!handler.postDelayed(handlerContext$scheduleResumeAfterDelay$block$1, j)) {
            cancelOnRejection(cancellableContinuation.getContext(), handlerContext$scheduleResumeAfterDelay$block$1);
            return;
        }
        HandlerContext$$ExternalSyntheticLambda0 handlerContext$$ExternalSyntheticLambda0 = new HandlerContext$$ExternalSyntheticLambda0();
        handlerContext$$ExternalSyntheticLambda0.f$0 = this;
        handlerContext$$ExternalSyntheticLambda0.f$1 = handlerContext$scheduleResumeAfterDelay$block$1;
        VarHandle.storeStoreFence();
        cancellableContinuation.invokeOnCancellation(handlerContext$$ExternalSyntheticLambda0);
    }

    @Override // kotlinx.coroutines.MainCoroutineDispatcher, kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String stringInternalImpl = toStringInternalImpl();
        if (stringInternalImpl == null) {
            stringInternalImpl = this.name;
            if (stringInternalImpl == null) {
                stringInternalImpl = this.handler.toString();
            }
            if (this.invokeImmediately) {
                return Bundler$$ExternalSyntheticOutline0.m(stringInternalImpl, ".immediate");
            }
        }
        return stringInternalImpl;
    }

    @Override // kotlinx.coroutines.android.HandlerDispatcher, kotlinx.coroutines.MainCoroutineDispatcher
    public HandlerContext getImmediate() {
        return this.immediate;
    }

    public HandlerContext(Handler handler, String str) {
        this(handler, str, false);
    }
}

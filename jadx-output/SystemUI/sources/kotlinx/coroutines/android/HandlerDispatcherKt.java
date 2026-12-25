package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class HandlerDispatcherKt {
    public static final HandlerDispatcher Main;
    private static volatile Choreographer choreographer;

    static {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(new HandlerContext(asHandler(Looper.getMainLooper(), true), null));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Main = (HandlerDispatcher) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }

    public static final void access$updateChoreographerAndPostFrameCallback(CancellableContinuationImpl cancellableContinuationImpl) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            choreographer2.getClass();
            choreographer = choreographer2;
        }
        HandlerDispatcherKt$postFrameCallback$1 handlerDispatcherKt$postFrameCallback$1 = new HandlerDispatcherKt$postFrameCallback$1();
        handlerDispatcherKt$postFrameCallback$1.$cont = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        choreographer2.postFrameCallback(handlerDispatcherKt$postFrameCallback$1);
    }

    public static final Handler asHandler(Looper looper, boolean z) {
        return z ? (Handler) Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper) : new Handler(looper);
    }

    public static final Object awaitFrame(Continuation continuation) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 != null) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            HandlerDispatcherKt$postFrameCallback$1 handlerDispatcherKt$postFrameCallback$1 = new HandlerDispatcherKt$postFrameCallback$1();
            handlerDispatcherKt$postFrameCallback$1.$cont = cancellableContinuationImpl;
            VarHandle.storeStoreFence();
            choreographer2.postFrameCallback(handlerDispatcherKt$postFrameCallback$1);
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }
        CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl2.initCancellability();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            access$updateChoreographerAndPostFrameCallback(cancellableContinuationImpl2);
        } else {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            CoroutineContext context = cancellableContinuationImpl2.getContext();
            HandlerDispatcherKt$awaitFrameSlowPath$2$1 handlerDispatcherKt$awaitFrameSlowPath$2$1 = new HandlerDispatcherKt$awaitFrameSlowPath$2$1();
            handlerDispatcherKt$awaitFrameSlowPath$2$1.$cont = cancellableContinuationImpl2;
            VarHandle.storeStoreFence();
            main.mo11160dispatch(context, handlerDispatcherKt$awaitFrameSlowPath$2$1);
        }
        Object result2 = cancellableContinuationImpl2.getResult();
        if (result2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result2;
    }

    public static final HandlerDispatcher from(Handler handler) {
        return from(handler, null);
    }

    @Deprecated
    public static /* synthetic */ void getMain$annotations() {
    }

    public static final HandlerDispatcher from(Handler handler, String str) {
        return new HandlerContext(handler, str);
    }
}

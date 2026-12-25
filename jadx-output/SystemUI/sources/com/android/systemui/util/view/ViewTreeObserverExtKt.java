package com.android.systemui.util.view;

import android.view.ViewTreeObserver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ViewTreeObserverExtKt {
    public static final Object listenToComputeInternalInsets(ViewTreeObserver viewTreeObserver, Function1 function1, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ViewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1 viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1 = new ViewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1();
        viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1.$fillBounds = function1;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnComputeInternalInsetsListener(viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1);
        ViewTreeObserverExtKt$listenToComputeInternalInsets$2$1 viewTreeObserverExtKt$listenToComputeInternalInsets$2$1 = new ViewTreeObserverExtKt$listenToComputeInternalInsets$2$1();
        viewTreeObserverExtKt$listenToComputeInternalInsets$2$1.$this_listenToComputeInternalInsets = viewTreeObserver;
        viewTreeObserverExtKt$listenToComputeInternalInsets$2$1.$listener = viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(viewTreeObserverExtKt$listenToComputeInternalInsets$2$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}

package kotlinx.coroutines.selects;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.Segment;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SelectInstanceInternal extends SelectInstance, Waiter {
    @Override // kotlinx.coroutines.selects.SelectInstance
    /* synthetic */ void disposeOnCompletion(DisposableHandle disposableHandle);

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* synthetic */ CoroutineContext getContext();

    /* synthetic */ void invokeOnCancellation(Segment segment, int i);

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* synthetic */ void selectInRegistrationPhase(Object obj);

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* synthetic */ boolean trySelect(Object obj, Object obj2);
}

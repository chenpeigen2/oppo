package androidx.compose.runtime;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ProduceStateScope extends MutableState, CoroutineScope {
    Object awaitDispose(Function0 function0, Continuation continuation);

    @Override // androidx.compose.runtime.MutableState
    /* synthetic */ Function1 component2();

    @Override // kotlinx.coroutines.CoroutineScope
    /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // androidx.compose.runtime.MutableState, androidx.compose.runtime.State
    /* synthetic */ Object getValue();

    @Override // androidx.compose.runtime.MutableState
    /* synthetic */ void setValue(Object obj);
}

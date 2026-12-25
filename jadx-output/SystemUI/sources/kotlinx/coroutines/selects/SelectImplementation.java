package kotlinx.coroutines.selects;

import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.compose.ComposeInitializer$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.Segment;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SelectImplementation implements CancelHandler, SelectBuilder, SelectInstanceInternal {
    private final CoroutineContext context;
    private Object disposableHandleOrSegment;
    private final AtomicRef state = AtomicFU.atomic(SelectKt.STATE_REG);
    private List<ClauseData> clauses = new ArrayList(2);
    public int indexInSegment = -1;
    private Object internalResult = SelectKt.NO_RESULT;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ClauseData {
        private final Object block;
        public final Object clauseObject;
        public Object disposableHandleOrSegment;
        public int indexInSegment = -1;
        public final Function3 onCancellationConstructor;
        private final Object param;
        private final Function3 processResFunc;
        private final Function3 regFunc;

        public ClauseData(Object obj, Function3 function3, Function3 function32, Object obj2, Object obj3, Function3 function33) {
            this.clauseObject = obj;
            this.regFunc = function3;
            this.processResFunc = function32;
            this.param = obj2;
            this.block = obj3;
            this.onCancellationConstructor = function33;
        }

        public final Function3 createOnCancellationAction(SelectInstance selectInstance, Object obj) {
            Function3 function3 = this.onCancellationConstructor;
            if (function3 != null) {
                return (Function3) function3.invoke(selectInstance, this.param, obj);
            }
            return null;
        }

        public final void dispose() {
            Object obj = this.disposableHandleOrSegment;
            if (obj instanceof Segment) {
                ((Segment) obj).onCancellation(this.indexInSegment, null, SelectImplementation.this.getContext());
                return;
            }
            DisposableHandle disposableHandle = obj instanceof DisposableHandle ? (DisposableHandle) obj : null;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
        }

        public final Object invokeBlock(Object obj, Continuation continuation) {
            Object obj2 = this.block;
            return this.param == SelectKt.getPARAM_CLAUSE_0() ? ((Function1) obj2).invoke(continuation) : ((Function2) obj2).invoke(obj, continuation);
        }

        public final Object processResult(Object obj) {
            return this.processResFunc.invoke(this.clauseObject, this.param, obj);
        }

        public final boolean tryRegisterAsWaiter(SelectImplementation selectImplementation) {
            this.regFunc.invoke(this.clauseObject, selectImplementation, this.param);
            return selectImplementation.internalResult == SelectKt.NO_RESULT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectImplementation.this.doSelectSuspend(this);
        }
    }

    public SelectImplementation(CoroutineContext coroutineContext) {
        this.context = coroutineContext;
    }

    private final boolean getInRegistrationPhase() {
        Object value = this.state.getValue();
        return value == SelectKt.STATE_REG || (value instanceof List);
    }

    public final Object complete(Continuation continuation) {
        ClauseData clauseData = (ClauseData) this.state.getValue();
        Object obj = this.internalResult;
        List<ClauseData> list = this.clauses;
        if (list != null) {
            for (ClauseData clauseData2 : list) {
                if (clauseData2 != clauseData) {
                    clauseData2.dispose();
                }
            }
            this.state.setValue(SelectKt.STATE_COMPLETED);
            this.internalResult = SelectKt.NO_RESULT;
            this.clauses = null;
        }
        return clauseData.invokeBlock(clauseData.processResult(obj), continuation);
    }

    @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
    public void disposeOnCompletion(DisposableHandle disposableHandle) {
        this.disposableHandleOrSegment = disposableHandle;
    }

    public Object doSelect(Continuation continuation) {
        return this.state.getValue() instanceof ClauseData ? complete(continuation) : doSelectSuspend(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doSelectSuspend(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof kotlinx.coroutines.selects.SelectImplementation.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = (kotlinx.coroutines.selects.SelectImplementation.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbe
        L38:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.label = r5
            kotlinx.coroutines.CancellableContinuationImpl r10 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r10.<init>(r2, r5)
            r10.initCancellability()
            kotlinx.atomicfu.AtomicRef r2 = r9.state
        L4b:
            java.lang.Object r6 = r2.getValue()
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            if (r6 != r7) goto L61
            kotlinx.atomicfu.AtomicRef r7 = r9.state
            boolean r6 = r7.compareAndSet(r6, r10)
            if (r6 == 0) goto L4b
            kotlinx.coroutines.CancellableContinuationKt.invokeOnCancellation(r10, r9)
            goto La5
        L61:
            boolean r7 = r6 instanceof java.util.List
            if (r7 == 0) goto L94
            kotlinx.atomicfu.AtomicRef r7 = r9.state
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.selects.SelectKt.access$getSTATE_REG$p()
            boolean r7 = r7.compareAndSet(r6, r8)
            if (r7 == 0) goto L4b
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L7a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L4b
            java.lang.Object r7 = r6.next()
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r7 = r9.findClause(r7)
            r7.getClass()
            r7.disposableHandleOrSegment = r3
            r8 = -1
            r7.indexInSegment = r8
            r9.register(r7, r5)
            goto L7a
        L94:
            boolean r2 = r6 instanceof kotlinx.coroutines.selects.SelectImplementation.ClauseData
            if (r2 == 0) goto Lc8
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r6 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r6
            java.lang.Object r3 = r9.internalResult
            kotlin.jvm.functions.Function3 r3 = r6.createOnCancellationAction(r9, r3)
            r10.resume(r2, r3)
        La5:
            java.lang.Object r10 = r10.getResult()
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r10 != r2) goto Lb2
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        Lb2:
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r10 != r2) goto Lb9
            goto Lbb
        Lb9:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
        Lbb:
            if (r10 != r1) goto Lbe
            goto Lc6
        Lbe:
            r0.label = r4
            java.lang.Object r9 = r9.complete(r0)
            if (r9 != r1) goto Lc7
        Lc6:
            return r1
        Lc7:
            return r9
        Lc8:
            java.lang.String r9 = "unexpected state: "
            java.lang.String r9 = androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(r6, r9)
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.doSelectSuspend(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ClauseData findClause(Object obj) {
        Object next;
        List<ClauseData> list = this.clauses;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ClauseData) next).clauseObject == obj) {
                break;
            }
        }
        ClauseData clauseData = (ClauseData) next;
        if (clauseData != null) {
            return clauseData;
        }
        ComposeInitializer$$ExternalSyntheticBUOutline0.m("Clause with object ", obj, " is not found");
        return null;
    }

    @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
    public CoroutineContext getContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.CancelHandler
    public void invoke(Throwable th) {
        Object value;
        AtomicRef atomicRef = this.state;
        do {
            value = atomicRef.getValue();
            if (value == SelectKt.STATE_COMPLETED) {
                return;
            }
        } while (!atomicRef.compareAndSet(value, SelectKt.STATE_CANCELLED));
        List<ClauseData> list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((ClauseData) it.next()).dispose();
        }
        this.internalResult = SelectKt.NO_RESULT;
        this.clauses = null;
    }

    @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.Waiter
    public void invokeOnCancellation(Segment segment, int i) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = i;
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    @Deprecated
    public void onTimeout(long j, Function1 function1) {
        super.onTimeout(j, function1);
    }

    public final void register(ClauseData clauseData, boolean z) {
        if (this.state.getValue() instanceof ClauseData) {
            return;
        }
        if (!z) {
            Object obj = clauseData.clauseObject;
            List<ClauseData> list = this.clauses;
            list.getClass();
            List<ClauseData> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((ClauseData) it.next()).clauseObject == obj) {
                        Path$$ExternalSyntheticBUOutline0.m((Object) OpaqueKey$$ExternalSyntheticOutline0.m(obj, "Cannot use select clauses on the same object: "));
                        return;
                    }
                }
            }
        }
        if (!clauseData.tryRegisterAsWaiter(this)) {
            this.state.setValue(clauseData);
            return;
        }
        if (!z) {
            List<ClauseData> list3 = this.clauses;
            list3.getClass();
            list3.add(clauseData);
        }
        clauseData.disposableHandleOrSegment = this.disposableHandleOrSegment;
        clauseData.indexInSegment = this.indexInSegment;
        this.disposableHandleOrSegment = null;
        this.indexInSegment = -1;
    }

    @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
    public void selectInRegistrationPhase(Object obj) {
        this.internalResult = obj;
    }

    @Override // kotlinx.coroutines.selects.SelectInstanceInternal, kotlinx.coroutines.selects.SelectInstance
    public boolean trySelect(Object obj, Object obj2) {
        return trySelectInternal(obj, obj2) == 0;
    }

    public final TrySelectDetailedResult trySelectDetailed(Object obj, Object obj2) {
        int iTrySelectInternal = trySelectInternal(obj, obj2);
        int i = SelectKt.$r8$clinit;
        if (iTrySelectInternal == 0) {
            return TrySelectDetailedResult.SUCCESSFUL;
        }
        if (iTrySelectInternal == 1) {
            return TrySelectDetailedResult.REREGISTER;
        }
        if (iTrySelectInternal == 2) {
            return TrySelectDetailedResult.CANCELLED;
        }
        if (iTrySelectInternal == 3) {
            return TrySelectDetailedResult.ALREADY_SELECTED;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(iTrySelectInternal, "Unexpected internal result: "));
        return null;
    }

    public final int trySelectInternal(Object obj, Object obj2) {
        while (true) {
            Object value = this.state.getValue();
            if (value instanceof CancellableContinuation) {
                ClauseData clauseDataFindClause = findClause(obj);
                if (clauseDataFindClause == null) {
                    continue;
                } else {
                    Function3 function3CreateOnCancellationAction = clauseDataFindClause.createOnCancellationAction(this, obj2);
                    if (this.state.compareAndSet(value, clauseDataFindClause)) {
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) value;
                        this.internalResult = obj2;
                        int i = SelectKt.$r8$clinit;
                        Object objTryResume = cancellableContinuation.tryResume(Unit.INSTANCE, null, function3CreateOnCancellationAction);
                        if (objTryResume == null) {
                            this.internalResult = SelectKt.NO_RESULT;
                            return 2;
                        }
                        cancellableContinuation.completeResume(objTryResume);
                        return 0;
                    }
                }
            } else {
                if (Intrinsics.areEqual(value, SelectKt.STATE_COMPLETED) || (value instanceof ClauseData)) {
                    return 3;
                }
                if (Intrinsics.areEqual(value, SelectKt.STATE_CANCELLED)) {
                    return 2;
                }
                if (Intrinsics.areEqual(value, SelectKt.STATE_REG)) {
                    if (this.state.compareAndSet(value, CollectionsKt__CollectionsJVMKt.listOf(obj))) {
                        return 1;
                    }
                } else {
                    if (!(value instanceof List)) {
                        Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(value, "Unexpected state: "));
                        return 0;
                    }
                    if (this.state.compareAndSet(value, CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) value, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public void invoke(SelectClause0 selectClause0, Function1 function1) {
        register(new ClauseData(selectClause0.getClauseObject(), selectClause0.getRegFunc(), selectClause0.getProcessResFunc(), SelectKt.getPARAM_CLAUSE_0(), function1, selectClause0.getOnCancellationConstructor()), false);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <Q> void invoke(SelectClause1 selectClause1, Function2 function2) {
        register(new ClauseData(selectClause1.getClauseObject(), selectClause1.getRegFunc(), selectClause1.getProcessResFunc(), null, function2, selectClause1.getOnCancellationConstructor()), false);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(SelectClause2 selectClause2, P p, Function2 function2) {
        register(new ClauseData(selectClause2.getClauseObject(), selectClause2.getRegFunc(), selectClause2.getProcessResFunc(), p, function2, selectClause2.getOnCancellationConstructor()), false);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <P, Q> void invoke(SelectClause2 selectClause2, Function2 function2) {
        super.invoke(selectClause2, function2);
    }
}

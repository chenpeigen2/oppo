package com.android.systemui.lifecycle;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Hydrator extends ExclusiveActivatable {
    private final List<NamedActivatable> children = new ArrayList();
    private final TableLogBuffer tableLogBuffer;
    private final String traceName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NamedActivatable {
        private final Activatable activatable;
        private final String traceName;

        public NamedActivatable(String str, Activatable activatable) {
            this.traceName = str;
            this.activatable = activatable;
        }

        public final String component1() {
            return this.traceName;
        }

        public final Activatable component2() {
            return this.activatable;
        }

        public final NamedActivatable copy(String str, Activatable activatable) {
            return new NamedActivatable(str, activatable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NamedActivatable)) {
                return false;
            }
            NamedActivatable namedActivatable = (NamedActivatable) obj;
            return Intrinsics.areEqual(this.traceName, namedActivatable.traceName) && Intrinsics.areEqual(this.activatable, namedActivatable.activatable);
        }

        public final Activatable getActivatable() {
            return this.activatable;
        }

        public final String getTraceName() {
            return this.traceName;
        }

        public final int hashCode() {
            String str = this.traceName;
            return this.activatable.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return "NamedActivatable(traceName=" + this.traceName + ", activatable=" + this.activatable + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateDelegateProvider {
        private final String explicitTraceName;
        public final Object initialValue;
        private final Flow sourceFlow;

        public StateDelegateProvider(Object obj, Flow flow, String str) {
            this.initialValue = obj;
            this.sourceFlow = flow;
            this.explicitTraceName = str;
        }

        public final ReadOnlyProperty provideDelegate(Object obj, KProperty kProperty) {
            String name = this.explicitTraceName;
            if (name == null) {
                name = kProperty.getName();
            }
            State stateHydratedStateOf = Hydrator.this.hydratedStateOf(name, this.initialValue, this.sourceFlow);
            Hydrator$StateDelegateProvider$provideDelegate$1 hydrator$StateDelegateProvider$provideDelegate$1 = new Hydrator$StateDelegateProvider$provideDelegate$1();
            hydrator$StateDelegateProvider$provideDelegate$1.$internalState = stateHydratedStateOf;
            VarHandle.storeStoreFence();
            return hydrator$StateDelegateProvider$provideDelegate$1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3, reason: invalid class name */
    public final class AnonymousClass3 extends ExclusiveActivatable {
        public final /* synthetic */ MutableState $mutableState;
        public final /* synthetic */ Flow $source;
        public final /* synthetic */ String $traceName;
        public final /* synthetic */ Hydrator this$0;

        public AnonymousClass3(Flow flow, String str, MutableState mutableState, Hydrator hydrator) {
            this.$source = flow;
            this.$traceName = str;
            this.$mutableState = mutableState;
            this.this$0 = hydrator;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
        
            if (kotlinx.coroutines.DelayKt.awaitCancellation(r0) == r1) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // com.android.systemui.lifecycle.ExclusiveActivatable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object onActivated(kotlin.coroutines.Continuation r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1 r0 = (com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1 r0 = new com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1
                r0.<init>(r6, r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L37
                if (r2 == r5) goto L33
                if (r2 == r4) goto L2f
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r3
            L2f:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L62
            L33:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L59
            L37:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$2 r7 = new com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$2
                r7.<init>()
                java.lang.String r2 = r6.$traceName
                r7.$traceName = r2
                androidx.compose.runtime.MutableState r2 = r6.$mutableState
                r7.$mutableState = r2
                com.android.systemui.lifecycle.Hydrator r2 = r6.this$0
                r7.this$0 = r2
                java.lang.invoke.VarHandle.storeStoreFence()
                r0.label = r5
                kotlinx.coroutines.flow.Flow r6 = r6.$source
                java.lang.Object r6 = r6.collect(r7, r0)
                if (r6 != r1) goto L59
                goto L61
            L59:
                r0.label = r4
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)
                if (r6 != r1) goto L62
            L61:
                return r1
            L62:
                kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.Hydrator.AnonymousClass3.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.Hydrator$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = Hydrator.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            String unused = Hydrator.this.traceName;
            for (NamedActivatable namedActivatable : Hydrator.this.children) {
                if (namedActivatable.getTraceName() != null) {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, namedActivatable.getTraceName(), null, null, new Hydrator$onActivated$2$1$1$1(namedActivatable, null), 6);
                } else {
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new Hydrator$onActivated$2$1$1$2(namedActivatable, null), 7);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public Hydrator(String str, TableLogBuffer tableLogBuffer) {
        this.traceName = str;
        this.tableLogBuffer = tableLogBuffer;
    }

    public final <T> State hydratedStateOf(String str, T t, Flow flow) {
        TableLogBuffer tableLogBuffer;
        if (isActive()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot call hydratedStateOf after Hydrator is already active.");
            return null;
        }
        MutableState mutableStateMutableStateOf = SnapshotStateKt.mutableStateOf(t, SnapshotStateKt.structuralEqualityPolicy());
        if (str != null && (tableLogBuffer = this.tableLogBuffer) != null) {
            tableLogBuffer.logChange(this.traceName, str, t != null ? t.toString() : null, true);
        }
        this.children.add(new NamedActivatable(str, new AnonymousClass3(flow, str, mutableStateMutableStateOf, this)));
        return mutableStateMutableStateOf;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> State hydratedStateOf(String str, StateFlow stateFlow) {
        return hydratedStateOf(str, stateFlow.getValue(), stateFlow);
    }

    public final <T> StateDelegateProvider hydratedStateOf(T t, Flow flow) {
        return new StateDelegateProvider(t, flow, null);
    }

    public final <T> StateDelegateProvider hydratedStateOf(StateFlow stateFlow) {
        return new StateDelegateProvider(stateFlow.getValue(), stateFlow, null);
    }
}

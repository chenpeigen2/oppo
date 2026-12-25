package com.android.systemui.navigationbar.gestural.domain;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.navigationbar.gestural.data.respository.GestureRepository;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GestureInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GustureInteractor";
    private final MutableStateFlow _localGestureBlockedMatchers;
    private final Flow _topActivity;
    private final ActivityManagerWrapper activityManagerWrapper;
    private final CoroutineContext backgroundCoroutineContext;
    private final GestureRepository gestureRepository;
    private final CoroutineDispatcher mainDispatcher;
    private final CoroutineScope scope;
    private final TaskStackChangeListeners taskStackChangeListeners;
    private final Flow topActivityBlocked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Scope {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scope[] $VALUES;
        public static final Scope Global;
        public static final Scope Local;

        static {
            Scope scope = new Scope("Local", 0);
            Local = scope;
            Scope scope2 = new Scope("Global", 1);
            Global = scope2;
            Scope[] scopeArr = {scope, scope2};
            $VALUES = scopeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scopeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Scope valueOf(String str) {
            return (Scope) Enum.valueOf(Scope.class, str);
        }

        public static Scope[] values() {
            return (Scope[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.domain.GestureInteractor$addGestureBlockedMatcher$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Scope $gestureScope;
        final /* synthetic */ TaskMatcher $matcher;
        int label;
        final /* synthetic */ GestureInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Scope scope, GestureInteractor gestureInteractor, TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$gestureScope = scope;
            this.this$0 = gestureInteractor;
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$gestureScope, this.this$0, this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
        
            if (r6.addGestureBlockedMatcher(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L19
                if (r1 == r4) goto Lf
                if (r1 != r3) goto L13
            Lf:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5f
            L13:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                return r2
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor$Scope r6 = r5.$gestureScope
                int r6 = r6.ordinal()
                if (r6 == 0) goto L3b
                if (r6 != r4) goto L37
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                com.android.systemui.navigationbar.gestural.data.respository.GestureRepository r6 = com.android.systemui.navigationbar.gestural.domain.GestureInteractor.access$getGestureRepository$p(r6)
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r1 = r5.$matcher
                r5.label = r3
                java.lang.Object r5 = r6.addGestureBlockedMatcher(r1, r5)
                if (r5 != r0) goto L5f
                goto L5e
            L37:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r2
            L3b:
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                kotlinx.coroutines.flow.MutableStateFlow r6 = com.android.systemui.navigationbar.gestural.domain.GestureInteractor.access$get_localGestureBlockedMatchers$p(r6)
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r1 = r5.this$0
                kotlinx.coroutines.flow.MutableStateFlow r1 = com.android.systemui.navigationbar.gestural.domain.GestureInteractor.access$get_localGestureBlockedMatchers$p(r1)
                java.lang.Object r1 = r1.getValue()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Set r1 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableSet(r1)
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r2 = r5.$matcher
                r1.add(r2)
                r5.label = r4
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.domain.GestureInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.domain.GestureInteractor$removeGestureBlockedMatcher$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14711 extends SuspendLambda implements Function2 {
        final /* synthetic */ Scope $gestureScope;
        final /* synthetic */ TaskMatcher $matcher;
        int label;
        final /* synthetic */ GestureInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14711(Scope scope, GestureInteractor gestureInteractor, TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$gestureScope = scope;
            this.this$0 = gestureInteractor;
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C14711(this.$gestureScope, this.this$0, this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14711) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
        
            if (r6.removeGestureBlockedMatcher(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L19
                if (r1 == r4) goto Lf
                if (r1 != r3) goto L13
            Lf:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5f
            L13:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                return r2
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor$Scope r6 = r5.$gestureScope
                int r6 = r6.ordinal()
                if (r6 == 0) goto L3b
                if (r6 != r4) goto L37
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                com.android.systemui.navigationbar.gestural.data.respository.GestureRepository r6 = com.android.systemui.navigationbar.gestural.domain.GestureInteractor.access$getGestureRepository$p(r6)
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r1 = r5.$matcher
                r5.label = r3
                java.lang.Object r5 = r6.removeGestureBlockedMatcher(r1, r5)
                if (r5 != r0) goto L5f
                goto L5e
            L37:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r2
            L3b:
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                kotlinx.coroutines.flow.MutableStateFlow r6 = com.android.systemui.navigationbar.gestural.domain.GestureInteractor.access$get_localGestureBlockedMatchers$p(r6)
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r1 = r5.this$0
                kotlinx.coroutines.flow.MutableStateFlow r1 = com.android.systemui.navigationbar.gestural.domain.GestureInteractor.access$get_localGestureBlockedMatchers$p(r1)
                java.lang.Object r1 = r1.getValue()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Set r1 = kotlin.collections.CollectionsKt___CollectionsKt.toMutableSet(r1)
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r2 = r5.$matcher
                r1.remove(r2)
                r5.label = r4
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.domain.GestureInteractor.C14711.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public GestureInteractor(GestureRepository gestureRepository, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext, CoroutineScope coroutineScope, ActivityManagerWrapper activityManagerWrapper, TaskStackChangeListeners taskStackChangeListeners) {
        this.gestureRepository = gestureRepository;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.activityManagerWrapper = activityManagerWrapper;
        this.taskStackChangeListeners = taskStackChangeListeners;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SetsKt__SetsKt.emptySet());
        this._localGestureBlockedMatchers = MutableStateFlow;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.mapLatest(FlowKt.onStart(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new GestureInteractor$_topActivity$1(this, null)), coroutineDispatcher), new GestureInteractor$special$$inlined$emitOnStart$1(2, null)), new GestureInteractor$_topActivity$2(this, null)));
        this._topActivity = flowDistinctUntilChanged;
        this.topActivityBlocked = FlowKt.combine(flowDistinctUntilChanged, gestureRepository.getGestureBlockedMatchers(), FlowKt.asStateFlow(MutableStateFlow), new GestureInteractor$topActivityBlocked$1(4, null));
    }

    public final void addGestureBlockedMatcher(TaskMatcher taskMatcher, Scope scope) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(scope, this, taskMatcher, null), 7);
    }

    public final Flow getTopActivityBlocked() {
        return this.topActivityBlocked;
    }

    public final void removeGestureBlockedMatcher(TaskMatcher taskMatcher, Scope scope) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C14711(scope, this, taskMatcher, null), 7);
    }
}

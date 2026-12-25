package com.android.systemui.navigationbar.gestural.data.respository;

import com.android.systemui.navigationbar.gestural.domain.TaskMatcher;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GestureRepositoryImpl implements GestureRepository {
    private final MutableStateFlow _gestureBlockedMatchers = StateFlowKt.MutableStateFlow(SetsKt__SetsKt.emptySet());
    private final CoroutineDispatcher mainDispatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.data.respository.GestureRepositoryImpl$addGestureBlockedMatcher$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ TaskMatcher $matcher;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GestureRepositoryImpl.this.new AnonymousClass2(this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Set set = (Set) GestureRepositoryImpl.this._gestureBlockedMatchers.getValue();
            if (set.contains(this.$matcher)) {
                return Unit.INSTANCE;
            }
            MutableStateFlow mutableStateFlow = GestureRepositoryImpl.this._gestureBlockedMatchers;
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
            mutableSet.add(this.$matcher);
            mutableStateFlow.setValue(mutableSet);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.data.respository.GestureRepositoryImpl$removeGestureBlockedMatcher$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14702 extends SuspendLambda implements Function2 {
        final /* synthetic */ TaskMatcher $matcher;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14702(TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GestureRepositoryImpl.this.new C14702(this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14702) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Set set = (Set) GestureRepositoryImpl.this._gestureBlockedMatchers.getValue();
            if (!set.contains(this.$matcher)) {
                return Unit.INSTANCE;
            }
            MutableStateFlow mutableStateFlow = GestureRepositoryImpl.this._gestureBlockedMatchers;
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
            mutableSet.remove(this.$matcher);
            mutableStateFlow.setValue(mutableSet);
            return Unit.INSTANCE;
        }
    }

    public GestureRepositoryImpl(CoroutineDispatcher coroutineDispatcher) {
        this.mainDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.navigationbar.gestural.data.respository.GestureRepository
    public Object addGestureBlockedMatcher(TaskMatcher taskMatcher, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new AnonymousClass2(taskMatcher, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.navigationbar.gestural.data.respository.GestureRepository
    public StateFlow getGestureBlockedMatchers() {
        return this._gestureBlockedMatchers;
    }

    @Override // com.android.systemui.navigationbar.gestural.data.respository.GestureRepository
    public Object removeGestureBlockedMatcher(TaskMatcher taskMatcher, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new C14702(taskMatcher, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}

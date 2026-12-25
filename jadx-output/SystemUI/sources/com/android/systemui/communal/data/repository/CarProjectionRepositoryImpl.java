package com.android.systemui.communal.data.repository;

import android.app.UiModeManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CarProjectionRepositoryImpl implements CarProjectionRepository {
    private final CoroutineDispatcher bgDispatcher;
    private final Flow projectionActive;
    private final UiModeManager uiModeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.CarProjectionRepositoryImpl$isProjectionActive$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CarProjectionRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((CarProjectionRepositoryImpl.this.uiModeManager.getActiveProjectionTypes() & 1) != 0);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public CarProjectionRepositoryImpl(UiModeManager uiModeManager, CoroutineDispatcher coroutineDispatcher) {
        this.uiModeManager = uiModeManager;
        this.bgDispatcher = coroutineDispatcher;
        Flow flowOnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new CarProjectionRepositoryImpl$projectionActive$1(this, null)), new CarProjectionRepositoryImpl$special$$inlined$emitOnStart$1(2, null));
        CarProjectionRepositoryImpl$special$$inlined$map$1 carProjectionRepositoryImpl$special$$inlined$map$1 = new CarProjectionRepositoryImpl$special$$inlined$map$1();
        carProjectionRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        carProjectionRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.projectionActive = FlowKt.flowOn(carProjectionRepositoryImpl$special$$inlined$map$1, coroutineDispatcher);
    }

    @Override // com.android.systemui.communal.data.repository.CarProjectionRepository
    public Flow getProjectionActive() {
        return this.projectionActive;
    }

    @Override // com.android.systemui.communal.data.repository.CarProjectionRepository
    public Object isProjectionActive(Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(null), continuation);
    }
}

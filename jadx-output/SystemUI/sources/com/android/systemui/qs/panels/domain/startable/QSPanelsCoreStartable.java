package com.android.systemui.qs.panels.domain.startable;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.qs.panels.domain.interactor.QSPreferencesInteractor;
import com.android.systemui.qs.pipeline.data.repository.TileSpecRepository;
import com.android.systemui.qs.pipeline.shared.TilesUpgradePath;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSPanelsCoreStartable implements CoreStartable {
    private final CoroutineScope backgroundApplicationScope;
    private final QSPreferencesInteractor preferenceInteractor;
    private final TileSpecRepository tileSpecRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.domain.startable.QSPanelsCoreStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.domain.startable.QSPanelsCoreStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C03411 implements FlowCollector {
            public /* synthetic */ QSPanelsCoreStartable this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Pair pair = (Pair) obj;
                this.this$0.preferenceInteractor.setInitialOrUpgradeLargeTilesSpecs((TilesUpgradePath) pair.component1(), ((Number) pair.component2()).intValue());
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSPanelsCoreStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(QSPanelsCoreStartable.this.tileSpecRepository.getTilesUpgradePath());
                QSPanelsCoreStartable qSPanelsCoreStartable = QSPanelsCoreStartable.this;
                C03411 c03411 = new C03411();
                c03411.this$0 = qSPanelsCoreStartable;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowReceiveAsFlow.collect(c03411, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public QSPanelsCoreStartable(TileSpecRepository tileSpecRepository, QSPreferencesInteractor qSPreferencesInteractor, CoroutineScope coroutineScope) {
        this.tileSpecRepository = tileSpecRepository;
        this.preferenceInteractor = qSPreferencesInteractor;
        this.backgroundApplicationScope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, "QSPanelsCoreStartable.startingLargeTiles", null, null, new AnonymousClass1(null), 6);
    }
}

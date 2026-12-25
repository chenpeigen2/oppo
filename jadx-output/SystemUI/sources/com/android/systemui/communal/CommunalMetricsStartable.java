package com.android.systemui.communal;

import android.app.StatsManager;
import android.util.StatsEvent;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.log.CommunalMetricsLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalMetricsStartable implements CoreStartable, StatsManager.StatsPullAtomCallback {
    private final Executor bgExecutor;
    private final CommunalInteractor communalInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final CommunalMetricsLogger metricsLogger;
    private final StatsManager statsManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.CommunalMetricsStartable$onPullAtom$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalMetricsStartable.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow widgetContent = CommunalMetricsStartable.this.communalInteractor.getWidgetContent();
                this.label = 1;
                obj = FlowKt.first(widgetContent, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((CommunalContentModel.WidgetContent) it.next()).getComponentName().flattenToString());
            }
            return arrayList;
        }
    }

    public CommunalMetricsStartable(Executor executor, CommunalSettingsInteractor communalSettingsInteractor, CommunalInteractor communalInteractor, StatsManager statsManager, CommunalMetricsLogger communalMetricsLogger) {
        this.bgExecutor = executor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalInteractor = communalInteractor;
        this.statsManager = statsManager;
        this.metricsLogger = communalMetricsLogger;
    }

    public int onPullAtom(int i, List<StatsEvent> list) {
        if (i != 10226) {
            return 1;
        }
        this.metricsLogger.logWidgetsSnapshot(list, (List) CoroutineTracingKt.runBlockingTraced$default(null, new AnonymousClass2(null), 3));
        return 0;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            this.statsManager.setPullAtomCallback(10226, (StatsManager.PullAtomMetadata) null, this.bgExecutor, this);
        }
    }
}

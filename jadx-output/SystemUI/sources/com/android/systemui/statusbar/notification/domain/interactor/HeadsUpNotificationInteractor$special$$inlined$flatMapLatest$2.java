package com.android.systemui.statusbar.notification.domain.interactor;

import com.android.systemui.statusbar.notification.data.repository.HeadsUpRowRepository;
import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpNotificationInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HeadsUpNotificationInteractor$special$$inlined$flatMapLatest$2 headsUpNotificationInteractor$special$$inlined$flatMapLatest$2 = new HeadsUpNotificationInteractor$special$$inlined$flatMapLatest$2(3, (Continuation) obj3);
        headsUpNotificationInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        headsUpNotificationInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return headsUpNotificationInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Set set = (Set) obj2;
            if (set.isEmpty()) {
                flowFlowOf = FlowKt.flowOf(TopPinnedState.NothingPinned.INSTANCE);
            } else {
                Set set2 = set;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = (HeadsUpManagerImpl.HeadsUpEntry) ((HeadsUpRowRepository) it.next());
                    StateFlow pinnedStatus = headsUpEntry.getPinnedStatus();
                    HeadsUpNotificationInteractor$topHeadsUpRowIfPinned$lambda$2$$inlined$map$1 headsUpNotificationInteractor$topHeadsUpRowIfPinned$lambda$2$$inlined$map$1 = new HeadsUpNotificationInteractor$topHeadsUpRowIfPinned$lambda$2$$inlined$map$1(i2);
                    headsUpNotificationInteractor$topHeadsUpRowIfPinned$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = pinnedStatus;
                    headsUpNotificationInteractor$topHeadsUpRowIfPinned$lambda$2$$inlined$map$1.$repository$inlined = headsUpEntry;
                    VarHandle.storeStoreFence();
                    arrayList.add(headsUpNotificationInteractor$topHeadsUpRowIfPinned$lambda$2$$inlined$map$1);
                }
                Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
                HeadsUpNotificationInteractor$special$$inlined$map$1 headsUpNotificationInteractor$special$$inlined$map$1 = new HeadsUpNotificationInteractor$special$$inlined$map$1(2);
                headsUpNotificationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
                VarHandle.storeStoreFence();
                flowFlowOf = headsUpNotificationInteractor$special$$inlined$map$1;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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

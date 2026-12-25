package com.android.systemui.qs.tiles.impl.alarm.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.policy.NextAlarmController;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.util.time.DateFormatUtil;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlarmTileDataInteractor implements QSTileDataInteractor {
    private final NextAlarmController alarmController;
    private final DateFormatUtil dateFormatUtil;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.alarm.domain.interactor.AlarmTileDataInteractor$tileData$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AlarmTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AlarmTileDataInteractor alarmTileDataInteractor = AlarmTileDataInteractor.this;
                AlarmTileDataInteractor$tileData$1$alarmCallback$1 alarmTileDataInteractor$tileData$1$alarmCallback$1 = new AlarmTileDataInteractor$tileData$1$alarmCallback$1();
                alarmTileDataInteractor$tileData$1$alarmCallback$1.this$0 = alarmTileDataInteractor;
                alarmTileDataInteractor$tileData$1$alarmCallback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ((NextAlarmControllerImpl) alarmTileDataInteractor.alarmController).addCallback(alarmTileDataInteractor$tileData$1$alarmCallback$1);
                AlarmTileDataInteractor alarmTileDataInteractor2 = AlarmTileDataInteractor.this;
                AlarmTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 alarmTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new AlarmTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                alarmTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = alarmTileDataInteractor2;
                alarmTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = alarmTileDataInteractor$tileData$1$alarmCallback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(alarmTileDataInteractor$tileData$1$alarmCallback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, alarmTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public AlarmTileDataInteractor(NextAlarmController nextAlarmController, DateFormatUtil dateFormatUtil) {
        this.alarmController = nextAlarmController;
        this.dateFormatUtil = dateFormatUtil;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));
    }
}

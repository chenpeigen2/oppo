package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.model.SensorPrivacyToggleTileModel;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SensorPrivacyToggleTileDataInteractor implements QSTileDataInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "SensorPrivacyToggleTileException";
    private final CoroutineContext bgCoroutineContext;
    private final IndividualSensorPrivacyController privacyController;
    public final int sensorId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SensorPrivacyToggleTileDataInteractor create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$availability$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SensorPrivacyToggleTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
        
            if (r2.emit(r6, r5) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = r5.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r5.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4e
            L16:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L1d:
                java.lang.Object r2 = r5.L$1
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3c
            L25:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor r6 = com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor.this
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r2
                r5.L$1 = r0
                r5.label = r4
                java.lang.Object r6 = com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor.access$isAvailable(r6, r5)
                if (r6 != r1) goto L3b
                goto L4d
            L3b:
                r2 = r0
            L3c:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r0
                r0 = 0
                r5.L$1 = r0
                r5.label = r3
                java.lang.Object r5 = r2.emit(r6, r5)
                if (r5 != r1) goto L4e
            L4d:
                return r1
            L4e:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$tileData$1, reason: invalid class name and case insensitive filesystem */
    final class C15261 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C15261(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C15261 c15261 = SensorPrivacyToggleTileDataInteractor.this.new C15261(continuation);
            c15261.L$0 = obj;
            return c15261;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15261) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor = SensorPrivacyToggleTileDataInteractor.this;
                SensorPrivacyToggleTileDataInteractor$tileData$1$callback$1 sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1 = new SensorPrivacyToggleTileDataInteractor$tileData$1$callback$1();
                sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1.this$0 = sensorPrivacyToggleTileDataInteractor;
                sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTileDataInteractor.privacyController).addCallback(sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1);
                SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor2 = SensorPrivacyToggleTileDataInteractor.this;
                SensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new SensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = sensorPrivacyToggleTileDataInteractor2;
                sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(sensorPrivacyToggleTileDataInteractor$tileData$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, sensorPrivacyToggleTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor.SensorPrivacyToggleTileDataInteractor$tileData$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SensorPrivacyToggleTileDataInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zIsSensorBlocked = ((IndividualSensorPrivacyControllerImpl) SensorPrivacyToggleTileDataInteractor.this.privacyController).isSensorBlocked(SensorPrivacyToggleTileDataInteractor.this.sensorId);
                SensorPrivacyToggleTileModel sensorPrivacyToggleTileModel = new SensorPrivacyToggleTileModel();
                sensorPrivacyToggleTileModel.isBlocked = zIsSensorBlocked;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(sensorPrivacyToggleTileModel, this) == coroutine_suspended) {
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

    public SensorPrivacyToggleTileDataInteractor(CoroutineContext coroutineContext, IndividualSensorPrivacyController individualSensorPrivacyController, int i) {
        this.bgCoroutineContext = coroutineContext;
        this.privacyController = individualSensorPrivacyController;
        this.sensorId = i;
    }

    public static final Object access$isAvailable(SensorPrivacyToggleTileDataInteractor sensorPrivacyToggleTileDataInteractor, Continuation continuation) {
        return ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTileDataInteractor.privacyController).mSensorPrivacyManager.supportsSensorToggle(sensorPrivacyToggleTileDataInteractor.sensorId) ? BuildersKt.withContext(sensorPrivacyToggleTileDataInteractor.bgCoroutineContext, new SensorPrivacyToggleTileDataInteractor$isSensorDeviceConfigSet$2(sensorPrivacyToggleTileDataInteractor, null), continuation) : Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(null)), this.bgCoroutineContext);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new C15261(null)), new AnonymousClass2(null))), this.bgCoroutineContext);
    }
}

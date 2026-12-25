package com.android.systemui.qs.tiles.impl.qr.domain.interactor;

import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.qr.domain.model.QRCodeScannerTileModel;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QRCodeScannerTileDataInteractor implements QSTileDataInteractor {
    private final CoroutineContext bgCoroutineContext;
    private final QRCodeScannerController qrController;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.qr.domain.interactor.QRCodeScannerTileDataInteractor$tileData$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = QRCodeScannerTileDataInteractor.this.new AnonymousClass1(continuation);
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
                QRCodeScannerTileDataInteractor.this.qrController.registerQRCodeScannerChangeObservers(0);
                QRCodeScannerTileDataInteractor qRCodeScannerTileDataInteractor = QRCodeScannerTileDataInteractor.this;
                QRCodeScannerTileDataInteractor$tileData$1$callback$1 qRCodeScannerTileDataInteractor$tileData$1$callback$1 = new QRCodeScannerTileDataInteractor$tileData$1$callback$1();
                qRCodeScannerTileDataInteractor$tileData$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                qRCodeScannerTileDataInteractor$tileData$1$callback$1.this$0 = qRCodeScannerTileDataInteractor;
                VarHandle.storeStoreFence();
                qRCodeScannerTileDataInteractor.qrController.addCallback((QRCodeScannerController.Callback) qRCodeScannerTileDataInteractor$tileData$1$callback$1);
                QRCodeScannerTileDataInteractor qRCodeScannerTileDataInteractor2 = QRCodeScannerTileDataInteractor.this;
                QRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new QRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = qRCodeScannerTileDataInteractor2;
                qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = qRCodeScannerTileDataInteractor$tileData$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(qRCodeScannerTileDataInteractor$tileData$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, qRCodeScannerTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.impl.qr.domain.interactor.QRCodeScannerTileDataInteractor$tileData$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = QRCodeScannerTileDataInteractor.this.new AnonymousClass2(continuation);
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
                QRCodeScannerTileModel qRCodeScannerTileModelAccess$generateModel = QRCodeScannerTileDataInteractor.access$generateModel(QRCodeScannerTileDataInteractor.this);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(qRCodeScannerTileModelAccess$generateModel, this) == coroutine_suspended) {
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

    public QRCodeScannerTileDataInteractor(CoroutineContext coroutineContext, CoroutineScope coroutineScope, QRCodeScannerController qRCodeScannerController) {
        this.bgCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.qrController = qRCodeScannerController;
    }

    public static final QRCodeScannerTileModel access$generateModel(QRCodeScannerTileDataInteractor qRCodeScannerTileDataInteractor) {
        Intent intent = qRCodeScannerTileDataInteractor.qrController.getIntent();
        return (!qRCodeScannerTileDataInteractor.qrController.isAbleToLaunchScannerActivity() || intent == null) ? QRCodeScannerTileModel.TemporarilyUnavailable.INSTANCE : new QRCodeScannerTileModel.Available(intent);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.valueOf(this.qrController.isCameraAvailable()));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), new AnonymousClass2(null)), this.bgCoroutineContext);
    }
}

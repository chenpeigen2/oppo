package com.oplus.systemui.statusbar.pipeline.battery.data.repository;

import android.os.BatteryManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class BatteryRepositoryImpl$batteryLevel$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BatteryRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl$batteryLevel$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
        final /* synthetic */ Ref$IntRef $level;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ BatteryRepositoryImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.data.repository.BatteryRepositoryImpl$batteryLevel$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C09351 extends SuspendLambda implements Function2 {
            final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
            final /* synthetic */ int $initLevel;
            final /* synthetic */ Ref$IntRef $level;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C09351(int i, Ref$IntRef ref$IntRef, ProducerScope producerScope, Continuation continuation) {
                super(2, continuation);
                this.$initLevel = i;
                this.$level = ref$IntRef;
                this.$$this$conflatedCallbackFlow = producerScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C09351(this.$initLevel, this.$level, this.$$this$conflatedCallbackFlow, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C09351) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, "BatteryRepository", TextFieldBuffer$$ExternalSyntheticOutline0.m(this.$initLevel, this.$level.element, "main init initLevel: ", " level: "), null, 8);
                Ref$IntRef ref$IntRef = this.$level;
                if (ref$IntRef.element <= 0 && (i = this.$initLevel) > 0) {
                    if (i < 0) {
                        i = 0;
                    }
                    if (i > 100) {
                        i = 100;
                    }
                    ref$IntRef.element = i;
                    LogUtil.i$default(LogUtil.TAG_STATUSBAR, "BatteryRepository", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "init level: "), null, 8);
                    this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boxing.boxInt(this.$level.element));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BatteryRepositoryImpl batteryRepositoryImpl, Ref$IntRef ref$IntRef, ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.this$0 = batteryRepositoryImpl;
            this.$level = ref$IntRef;
            this.$$this$conflatedCallbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$level, this.$$this$conflatedCallbackFlow, continuation);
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
                Object systemService = this.this$0.context.getSystemService("batterymanager");
                BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
                int intProperty = batteryManager != null ? batteryManager.getIntProperty(4) : 0;
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, "BatteryRepository", TextFieldBuffer$$ExternalSyntheticOutline0.m(intProperty, this.$level.element, "IO init initLevel: ", " level: "), null, 8);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C09351 c09351 = new C09351(intProperty, this.$level, this.$$this$conflatedCallbackFlow, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(batteryManager);
                this.I$0 = intProperty;
                this.label = 1;
                if (BuildersKt.withContext(main, c09351, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryRepositoryImpl$batteryLevel$1(BatteryRepositoryImpl batteryRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = batteryRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BatteryRepositoryImpl$batteryLevel$1 batteryRepositoryImpl$batteryLevel$1 = new BatteryRepositoryImpl$batteryLevel$1(this.this$0, continuation);
        batteryRepositoryImpl$batteryLevel$1.L$0 = obj;
        return batteryRepositoryImpl$batteryLevel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BatteryRepositoryImpl$batteryLevel$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            BatteryRepositoryImpl batteryRepositoryImpl = this.this$0;
            BatteryRepositoryImpl$batteryLevel$1$listener$1 batteryRepositoryImpl$batteryLevel$1$listener$1 = new BatteryRepositoryImpl$batteryLevel$1$listener$1();
            batteryRepositoryImpl$batteryLevel$1$listener$1.this$0 = batteryRepositoryImpl;
            batteryRepositoryImpl$batteryLevel$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            OplusBatteryController.Companion.getInstance().registerIBatteryStateChanged(batteryRepositoryImpl$batteryLevel$1$listener$1);
            if (ref$IntRef.element <= 0) {
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(this.this$0, ref$IntRef, producerScope, null), 3);
            }
            BatteryRepositoryImpl$chargeState$1$$ExternalSyntheticLambda0 batteryRepositoryImpl$chargeState$1$$ExternalSyntheticLambda0 = new BatteryRepositoryImpl$chargeState$1$$ExternalSyntheticLambda0(1);
            batteryRepositoryImpl$chargeState$1$$ExternalSyntheticLambda0.f$0 = batteryRepositoryImpl$batteryLevel$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$IntRef);
            this.L$2 = SpillingKt.nullOutSpilledVariable(batteryRepositoryImpl$batteryLevel$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, batteryRepositoryImpl$chargeState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

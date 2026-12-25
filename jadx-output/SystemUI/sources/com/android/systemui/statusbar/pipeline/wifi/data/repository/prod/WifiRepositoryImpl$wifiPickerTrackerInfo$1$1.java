package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.content.Context;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WifiRepositoryImpl$wifiPickerTrackerInfo$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $currentContext;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WifiRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$wifiPickerTrackerInfo$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ WifiPickerTracker $newWifiPickerTracker;
        public /* synthetic */ WifiRepositoryImpl this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Executor executor = this.this$0.mainExecutor;
            WifiPickerTracker wifiPickerTracker = this.$newWifiPickerTracker;
            WifiRepositoryImpl$lifecycle$1$1 wifiRepositoryImpl$lifecycle$1$1 = new WifiRepositoryImpl$lifecycle$1$1(1);
            wifiRepositoryImpl$lifecycle$1$1.$it = wifiPickerTracker;
            VarHandle.storeStoreFence();
            executor.execute(wifiRepositoryImpl$lifecycle$1$1);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiRepositoryImpl$wifiPickerTrackerInfo$1$1(WifiRepositoryImpl wifiRepositoryImpl, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wifiRepositoryImpl;
        this.$currentContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WifiRepositoryImpl$wifiPickerTrackerInfo$1$1 wifiRepositoryImpl$wifiPickerTrackerInfo$1$1 = new WifiRepositoryImpl$wifiPickerTrackerInfo$1$1(this.this$0, this.$currentContext, continuation);
        wifiRepositoryImpl$wifiPickerTrackerInfo$1$1.L$0 = obj;
        return wifiRepositoryImpl$wifiPickerTrackerInfo$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WifiRepositoryImpl$wifiPickerTrackerInfo$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WifiRepositoryImpl wifiRepositoryImpl = this.this$0;
            WifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1 wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1 = new WifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1();
            wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1.this$0 = wifiRepositoryImpl;
            wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            WifiPickerTracker wifiPickerTracker = wifiRepositoryImpl.wifiPickerTracker;
            if (wifiPickerTracker != null) {
                wifiPickerTracker.close();
            }
            WifiPickerTracker wifiPickerTrackerCreate = this.this$0.wifiPickerTrackerFactory.create(this.$currentContext, this.this$0.getLifecycle(), wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1, "WifiRepository");
            if (wifiPickerTrackerCreate != null) {
                wifiPickerTrackerCreate.mIsScanningDisabled = true;
                wifiPickerTrackerCreate.mInjector.mIsVerboseLoggingDisabledByClient = true;
            }
            this.this$0.wifiPickerTracker = wifiPickerTrackerCreate;
            WifiRepositoryImpl wifiRepositoryImpl2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = wifiRepositoryImpl2;
            anonymousClass1.$newWifiPickerTracker = wifiPickerTrackerCreate;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(wifiRepositoryImpl$wifiPickerTrackerInfo$1$1$callback$1);
            this.L$2 = SpillingKt.nullOutSpilledVariable(wifiPickerTrackerCreate);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutine_suspended) {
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

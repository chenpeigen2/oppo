package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiScanEntry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WifiRepositoryImpl$wifiScanResults$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WifiRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiRepositoryImpl$wifiScanResults$1(WifiRepositoryImpl wifiRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wifiRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WifiRepositoryImpl$wifiScanResults$1 wifiRepositoryImpl$wifiScanResults$1 = new WifiRepositoryImpl$wifiScanResults$1(this.this$0, continuation);
        wifiRepositoryImpl$wifiScanResults$1.L$0 = obj;
        return wifiRepositoryImpl$wifiScanResults$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WifiRepositoryImpl$wifiScanResults$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final WifiRepositoryImpl wifiRepositoryImpl = this.this$0;
            WifiManager.ScanResultsCallback scanResultsCallback = new WifiManager.ScanResultsCallback() { // from class: com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl$wifiScanResults$1$callback$1
                @Override // android.net.wifi.WifiManager.ScanResultsCallback
                public final void onScanResultsAvailable() {
                    WifiRepositoryImpl.access$logScanResults(wifiRepositoryImpl);
                    ProducerScope producerScope2 = producerScope;
                    List<ScanResult> scanResults = wifiRepositoryImpl.wifiManager.getScanResults();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanResults, 10));
                    Iterator<T> it = scanResults.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new WifiScanEntry(((ScanResult) it.next()).SSID));
                    }
                    producerScope2.mo11133trySendJP2dKIU(arrayList);
                }
            };
            this.this$0.wifiManager.registerScanResultsCallback(ExecutorsKt.asExecutor(this.this$0.bgDispatcher), scanResultsCallback);
            WifiRepositoryImpl wifiRepositoryImpl2 = this.this$0;
            WifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0 wifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0 = new WifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0(i2);
            wifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0.f$0 = wifiRepositoryImpl2;
            wifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0.f$1 = scanResultsCallback;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(scanResultsCallback);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, wifiRepositoryImpl$wifiActivity$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

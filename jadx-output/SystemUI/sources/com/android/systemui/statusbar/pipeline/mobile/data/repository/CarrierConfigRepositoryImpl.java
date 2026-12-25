package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.content.IntentFilter;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.telephony.CarrierConfigManager;
import android.util.SparseArray;
import androidx.core.util.SparseArrayKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CarrierConfigRepositoryImpl implements CarrierConfigRepository, Dumpable {
    private final CarrierConfigManager carrierConfigManager;
    private final Flow carrierConfigStream;
    private final SparseArray<SystemUiCarrierConfig> configs;
    private final Lazy defaultConfig$delegate = LazyKt__LazyJVMKt.lazy(new CarrierConfigRepositoryImpl$$ExternalSyntheticLambda0());
    private final Lazy defaultConfigForLogs$delegate;
    public boolean isListening;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepositoryImpl$startObservingCarrierConfigUpdates$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ CarrierConfigRepositoryImpl this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            CarrierConfigRepositoryImpl carrierConfigRepositoryImpl = this.this$0;
            int iIntValue = ((Number) pair.getFirst()).intValue();
            carrierConfigRepositoryImpl.getOrCreateConfigForSubId(Integer.valueOf(iIntValue)).processNewCarrierConfig((PersistableBundle) pair.getSecond());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$rqKqM3lPWuby5El2-8sVFhbRjmI, reason: not valid java name */
    public static SystemUiCarrierConfig m6792$r8$lambda$rqKqM3lPWuby5El28sVFhbRjmI(CarrierConfigRepositoryImpl carrierConfigRepositoryImpl) {
        return new SystemUiCarrierConfig(-1, carrierConfigRepositoryImpl.getDefaultConfig());
    }

    public CarrierConfigRepositoryImpl(BroadcastDispatcher broadcastDispatcher, CarrierConfigManager carrierConfigManager, DumpManager dumpManager, MobileInputLogger mobileInputLogger) {
        this.carrierConfigManager = carrierConfigManager;
        CarrierConfigRepositoryImpl$$ExternalSyntheticLambda1 carrierConfigRepositoryImpl$$ExternalSyntheticLambda1 = new CarrierConfigRepositoryImpl$$ExternalSyntheticLambda1();
        carrierConfigRepositoryImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaultConfigForLogs$delegate = LazyKt__LazyJVMKt.lazy(carrierConfigRepositoryImpl$$ExternalSyntheticLambda1);
        this.configs = new SparseArray<>();
        dumpManager.registerNormalDumpable(this);
        Flow flowOnEach = FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.telephony.action.CARRIER_CONFIG_CHANGED"), (UserHandle) null, 0, new CarrierConfigRepositoryImpl$$ExternalSyntheticLambda2(), 14), new CarrierConfigRepositoryImpl$carrierConfigStream$2(mobileInputLogger, null));
        CarrierConfigRepositoryImpl$special$$inlined$filter$1 carrierConfigRepositoryImpl$special$$inlined$filter$1 = new CarrierConfigRepositoryImpl$special$$inlined$filter$1();
        carrierConfigRepositoryImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowOnEach;
        VarHandle.storeStoreFence();
        CarrierConfigRepositoryImpl$special$$inlined$mapNotNull$1 carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1 = new CarrierConfigRepositoryImpl$special$$inlined$mapNotNull$1();
        carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = carrierConfigRepositoryImpl$special$$inlined$filter$1;
        carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.carrierConfigStream = carrierConfigRepositoryImpl$special$$inlined$mapNotNull$1;
    }

    public static /* synthetic */ void getCarrierConfigStream$annotations() {
    }

    private final PersistableBundle getDefaultConfig() {
        return (PersistableBundle) this.defaultConfig$delegate.getValue();
    }

    private final SystemUiCarrierConfig getDefaultConfigForLogs() {
        return (SystemUiCarrierConfig) this.defaultConfigForLogs$delegate.getValue();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isListening: ", this.isListening);
        if (this.configs.size() == 0) {
            printWriter.println("no carrier configs loaded");
            return;
        }
        printWriter.println("Carrier configs by subId");
        IntIterator intIteratorKeyIterator = SparseArrayKt.keyIterator(this.configs);
        while (intIteratorKeyIterator.hasNext()) {
            int iIntValue = ((Number) intIteratorKeyIterator.next()).intValue();
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  subId=", iIntValue, printWriter);
            SystemUiCarrierConfig systemUiCarrierConfig = this.configs.get(iIntValue);
            if (systemUiCarrierConfig == null) {
                printWriter.println("    config=null (config was removed during dump)");
            } else {
                ActionReceiver$$ExternalSyntheticOutline1.m("    config=", systemUiCarrierConfig.toStringConsideringDefaults(), printWriter);
            }
        }
        printWriter.println("Default config:");
        printWriter.println("  " + getDefaultConfigForLogs());
    }

    public final Flow getCarrierConfigStream() {
        return this.carrierConfigStream;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepository
    public SystemUiCarrierConfig getOrCreateConfigForSubId(Integer num) {
        int iIntValue = num != null ? num.intValue() : -1;
        SystemUiCarrierConfig systemUiCarrierConfig = this.configs.get(iIntValue);
        if (systemUiCarrierConfig == null) {
            systemUiCarrierConfig = new SystemUiCarrierConfig(iIntValue, getDefaultConfig());
            CarrierConfigManager carrierConfigManager = this.carrierConfigManager;
            PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(iIntValue) : null;
            if (configForSubId != null) {
                systemUiCarrierConfig.processNewCarrierConfig(configForSubId);
            }
            this.configs.put(iIntValue, systemUiCarrierConfig);
        }
        return systemUiCarrierConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepository
    public Object startObservingCarrierConfigUpdates(Continuation continuation) {
        this.isListening = true;
        Flow flow = this.carrierConfigStream;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}

package com.android.systemui.keyguard.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl f$1;

    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                CoroutineScope coroutineScope = (CoroutineScope) this.f$0;
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = this.f$1;
                break;
            case 1:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl2 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl2.getKeyguardUpdateMonitor().removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$authenticationStatus$1$callback$1) this.f$0);
                break;
            case 2:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl3 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl3.getAuthController().removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$availableFpSensorType$1$callback$1) this.f$0);
                break;
            case 3:
                ChannelExt.INSTANCE.trySendWithFailureLogging((ProducerScope) this.f$0, Boolean.valueOf(this.f$1.getKeyguardUpdateMonitor().isFingerprintLockedOut()), DeviceEntryFingerprintAuthRepositoryImpl.TAG, "onLockedOutStateChanged");
                break;
            case 4:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl4 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl4.getKeyguardUpdateMonitor().removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$isLockedOut$2$1$callback$1) this.f$0);
                break;
            case 5:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl5 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl5.getKeyguardUpdateMonitor().removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1) this.f$0);
                break;
            default:
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl6 = this.f$1;
                deviceEntryFingerprintAuthRepositoryImpl6.getKeyguardUpdateMonitor().removeCallback((DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1) this.f$0);
                break;
        }
        return Unit.INSTANCE;
    }
}

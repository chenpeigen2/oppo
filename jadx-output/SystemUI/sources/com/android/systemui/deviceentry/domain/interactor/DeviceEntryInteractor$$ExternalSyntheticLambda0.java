package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DeviceEntryInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceEntryInteractor f$0;

    public /* synthetic */ DeviceEntryInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DeviceEntryInteractor deviceEntryInteractor = this.f$0;
        switch (i) {
            case 0:
                return DeviceEntryInteractor.$r8$lambda$4wW_QjVzFFRiDcNQE65hC7elO0Q(deviceEntryInteractor);
            case 1:
                return DeviceEntryInteractor.$r8$lambda$EPvFvdarYgeHOh8FI44gAtIOr54(deviceEntryInteractor);
            case 2:
                return DeviceEntryInteractor.$r8$lambda$CaKSaqh7yauzqkYqELFtT8l127k(deviceEntryInteractor);
            case 3:
                return FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.combine(deviceEntryInteractor.isDeviceEnteredDirectly(), (StateFlow) deviceEntryInteractor.isDeviceEnteredOnBackStack$delegate.getValue(), new DeviceEntryInteractor$isDeviceEntered$2$1(3, null)), (TableLogBuffer) deviceEntryInteractor.tableLogBuffer.get(), "", "isDeviceEntered", false), deviceEntryInteractor.applicationScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
            default:
                return DeviceEntryInteractor.m5711$r8$lambda$mWjK61ueMmMsyEzEheqSPcRE5c(deviceEntryInteractor);
        }
    }
}

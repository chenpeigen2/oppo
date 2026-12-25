package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepository;
import com.android.systemui.statusbar.policy.data.repository.DeviceProvisioningRepositoryImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceProvisioningInteractor {
    private final Flow isDeviceProvisioned;
    private final DeviceProvisioningRepository repository;

    public DeviceProvisioningInteractor(DeviceProvisioningRepository deviceProvisioningRepository) {
        this.repository = deviceProvisioningRepository;
        this.isDeviceProvisioned = deviceProvisioningRepository.isDeviceProvisioned();
    }

    public final DeviceProvisioningRepository.ProvisionedTimestamp getProvisionedTimestamp() {
        return this.repository.getProvisionedTimestamp();
    }

    public final Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        Object objCollect = FlowKt.collect(DiffableExtensionsKt.logDiffsForTable(this.isDeviceProvisioned, tableLogBuffer, "", "deviceProvisioned", m6859isDeviceProvisioned()), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* renamed from: isDeviceProvisioned, reason: collision with other method in class */
    public final boolean m6859isDeviceProvisioned() {
        return ((DeviceProvisioningRepositoryImpl) this.repository).m6858isDeviceProvisioned();
    }

    public final Flow isDeviceProvisioned() {
        return this.isDeviceProvisioned;
    }
}

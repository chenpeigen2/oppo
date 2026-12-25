package com.android.systemui.bouncer.data.repository;

import android.R;
import android.content.res.Resources;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EmergencyServicesRepository {
    private final CoroutineScope applicationScope;
    private final StateFlow enableEmergencyCallWhileSimLocked;
    private final Resources resources;

    public EmergencyServicesRepository(CoroutineScope coroutineScope, Resources resources, ConfigurationRepository configurationRepository) {
        this.applicationScope = coroutineScope;
        this.resources = resources;
        Flow onConfigurationChange = configurationRepository.getOnConfigurationChange();
        EmergencyServicesRepository$special$$inlined$map$1 emergencyServicesRepository$special$$inlined$map$1 = new EmergencyServicesRepository$special$$inlined$map$1();
        emergencyServicesRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = onConfigurationChange;
        emergencyServicesRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.enableEmergencyCallWhileSimLocked = FlowKt.stateIn(emergencyServicesRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.valueOf(getEnableEmergencyCallWhileSimLocked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getEnableEmergencyCallWhileSimLocked() {
        return this.resources.getBoolean(R.bool.config_lidControlsScreenLock);
    }

    /* renamed from: getEnableEmergencyCallWhileSimLocked, reason: collision with other method in class */
    public final StateFlow m5495getEnableEmergencyCallWhileSimLocked() {
        return this.enableEmergencyCallWhileSimLocked;
    }
}

package com.android.systemui.display.data.repository;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import android.view.DisplayInfo;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.display.shared.model.DisplayRotationKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayStateRepositoryImpl implements DisplayStateRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "DisplayStateRepositoryImpl";
    private final ConfigurationRepository configurationRepository;
    private final Context context;
    private final StateFlow currentDisplayInfo;
    private final StateFlow currentDisplaySize;
    private final StateFlow currentRotation;
    private final StateFlow isExtraLargeScreen;
    private final StateFlow isInRearDisplayMode;
    private final StateFlow isLargeScreen;
    public final boolean isReverseDefaultRotation;
    private final StateFlow isWideScreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public DisplayStateRepositoryImpl(CoroutineScope coroutineScope, Context context, ConfigurationRepository configurationRepository, DeviceStateRepository deviceStateRepository, DisplayRepository displayRepository) throws Resources.NotFoundException {
        this.context = context;
        this.configurationRepository = configurationRepository;
        boolean z = context.getResources().getBoolean(R.bool.config_useAutoSuspend);
        this.isReverseDefaultRotation = z;
        StateFlow state = deviceStateRepository.getState();
        int i = 0;
        DisplayStateRepositoryImpl$special$$inlined$map$1 displayStateRepositoryImpl$special$$inlined$map$1 = new DisplayStateRepositoryImpl$special$$inlined$map$1(i);
        displayStateRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = state;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isInRearDisplayMode = FlowKt.stateIn(displayStateRepositoryImpl$special$$inlined$map$1, coroutineScope, eagerly, bool);
        Flow displayChangeEvent = displayRepository.getDisplayChangeEvent();
        int i2 = 1;
        DisplayStateRepositoryImpl$special$$inlined$map$2 displayStateRepositoryImpl$special$$inlined$map$2 = new DisplayStateRepositoryImpl$special$$inlined$map$2(i2);
        displayStateRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = displayChangeEvent;
        displayStateRepositoryImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        DisplayStateRepositoryImpl$special$$inlined$map$2 displayStateRepositoryImpl$special$$inlined$map$22 = new DisplayStateRepositoryImpl$special$$inlined$map$2(i);
        displayStateRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = displayStateRepositoryImpl$special$$inlined$map$2;
        displayStateRepositoryImpl$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn = FlowKt.stateIn(displayStateRepositoryImpl$special$$inlined$map$22, coroutineScope, companion.getEagerly(), getDisplayInfo());
        this.currentDisplayInfo = stateFlowStateIn;
        int i3 = 2;
        DisplayStateRepositoryImpl$special$$inlined$map$2 displayStateRepositoryImpl$special$$inlined$map$23 = new DisplayStateRepositoryImpl$special$$inlined$map$2(i3);
        displayStateRepositoryImpl$special$$inlined$map$23.$this_unsafeTransform$inlined = stateFlowStateIn;
        displayStateRepositoryImpl$special$$inlined$map$23.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        int i4 = ((DisplayInfo) stateFlowStateIn.getValue()).rotation;
        this.currentRotation = FlowKt.stateIn(displayStateRepositoryImpl$special$$inlined$map$23, coroutineScope, sharingStartedWhileSubscribed$default, DisplayRotationKt.toDisplayRotation(z ? (i4 + 1) % 4 : i4));
        DisplayStateRepositoryImpl$special$$inlined$map$1 displayStateRepositoryImpl$special$$inlined$map$12 = new DisplayStateRepositoryImpl$special$$inlined$map$1(i2);
        displayStateRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.currentDisplaySize = FlowKt.stateIn(displayStateRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new Size(((DisplayInfo) stateFlowStateIn.getValue()).getNaturalWidth(), ((DisplayInfo) stateFlowStateIn.getValue()).getNaturalHeight()));
        Flow configurationValues = configurationRepository.getConfigurationValues();
        DisplayStateRepositoryImpl$special$$inlined$map$5 displayStateRepositoryImpl$special$$inlined$map$5 = new DisplayStateRepositoryImpl$special$$inlined$map$5(i);
        displayStateRepositoryImpl$special$$inlined$map$5.$this_unsafeTransform$inlined = configurationValues;
        VarHandle.storeStoreFence();
        this.isLargeScreen = FlowKt.stateIn(displayStateRepositoryImpl$special$$inlined$map$5, coroutineScope, companion.getEagerly(), bool);
        Flow configurationValues2 = configurationRepository.getConfigurationValues();
        DisplayStateRepositoryImpl$special$$inlined$map$5 displayStateRepositoryImpl$special$$inlined$map$52 = new DisplayStateRepositoryImpl$special$$inlined$map$5(i2);
        displayStateRepositoryImpl$special$$inlined$map$52.$this_unsafeTransform$inlined = configurationValues2;
        VarHandle.storeStoreFence();
        this.isExtraLargeScreen = FlowKt.stateIn(displayStateRepositoryImpl$special$$inlined$map$52, coroutineScope, companion.getEagerly(), bool);
        Flow configurationValues3 = configurationRepository.getConfigurationValues();
        DisplayStateRepositoryImpl$special$$inlined$map$5 displayStateRepositoryImpl$special$$inlined$map$53 = new DisplayStateRepositoryImpl$special$$inlined$map$5(i3);
        displayStateRepositoryImpl$special$$inlined$map$53.$this_unsafeTransform$inlined = configurationValues3;
        VarHandle.storeStoreFence();
        this.isWideScreen = FlowKt.stateIn(displayStateRepositoryImpl$special$$inlined$map$53, coroutineScope, companion.getEagerly(), bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DisplayInfo getDisplayInfo() {
        DisplayInfo displayInfo = new DisplayInfo();
        this.context.getDisplay().getDisplayInfo(displayInfo);
        return displayInfo;
    }

    public final ConfigurationRepository getConfigurationRepository() {
        return this.configurationRepository;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.display.data.repository.DisplayStateRepository
    public StateFlow getCurrentDisplaySize() {
        return this.currentDisplaySize;
    }

    @Override // com.android.systemui.display.data.repository.DisplayStateRepository
    public StateFlow getCurrentRotation() {
        return this.currentRotation;
    }

    @Override // com.android.systemui.display.data.repository.DisplayStateRepository
    public StateFlow isExtraLargeScreen() {
        return this.isExtraLargeScreen;
    }

    @Override // com.android.systemui.display.data.repository.DisplayStateRepository
    public StateFlow isInRearDisplayMode() {
        return this.isInRearDisplayMode;
    }

    @Override // com.android.systemui.display.data.repository.DisplayStateRepository
    public StateFlow isLargeScreen() {
        return this.isLargeScreen;
    }

    @Override // com.android.systemui.display.data.repository.DisplayStateRepository
    public StateFlow isWideScreen() {
        return this.isWideScreen;
    }
}

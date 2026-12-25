package com.android.systemui.common.ui.data.repository;

import android.content.Context;
import android.util.DisplayUtils;
import android.view.Display;
import android.view.DisplayInfo;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.wrapper.DisplayUtilsWrapper;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConfigurationRepositoryImpl implements ConfigurationRepository {
    private final ConfigurationController configurationController;
    private final Context context;
    private final DisplayUtilsWrapper displayUtils;
    private final StateFlow onMovedToDisplay;
    private final StateFlow scaleForResolution;
    private final CoroutineScope scope;
    private final MutableStateFlow displayInfo = StateFlowKt.MutableStateFlow(new DisplayInfo());
    private final Flow onAnyConfigurationChange = FlowConflatedKt.conflatedCallbackFlow(new ConfigurationRepositoryImpl$onAnyConfigurationChange$1(this, null));
    private final Flow onConfigurationChange = FlowConflatedKt.conflatedCallbackFlow(new ConfigurationRepositoryImpl$onConfigurationChange$1(this, null));
    private final Flow configurationValues = FlowConflatedKt.conflatedCallbackFlow(new ConfigurationRepositoryImpl$configurationValues$1(this, null));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ConfigurationRepositoryImpl create(Context context, ConfigurationController configurationController);
    }

    public ConfigurationRepositoryImpl(ConfigurationController configurationController, Context context, CoroutineScope coroutineScope, DisplayUtilsWrapper displayUtilsWrapper) {
        this.configurationController = configurationController;
        this.context = context;
        this.scope = coroutineScope;
        this.displayUtils = displayUtilsWrapper;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new ConfigurationRepositoryImpl$onMovedToDisplay$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.onMovedToDisplay = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, companion.getEagerly(), 0);
        Flow onConfigurationChange = getOnConfigurationChange();
        ConfigurationRepositoryImpl$$ExternalSyntheticLambda0 configurationRepositoryImpl$$ExternalSyntheticLambda0 = new ConfigurationRepositoryImpl$$ExternalSyntheticLambda0();
        configurationRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(onConfigurationChange);
        ConfigurationRepositoryImpl$special$$inlined$mapDirect$1 configurationRepositoryImpl$special$$inlined$mapDirect$1 = new ConfigurationRepositoryImpl$special$$inlined$mapDirect$1();
        configurationRepositoryImpl$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        configurationRepositoryImpl$special$$inlined$mapDirect$1.$callee$inlined = configurationRepositoryImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.scaleForResolution = FlowKt.stateIn(FlowKt.distinctUntilChanged(configurationRepositoryImpl$special$$inlined$mapDirect$1), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Float.valueOf(getResolutionScale()));
    }

    @Override // com.android.systemui.common.ui.data.repository.ConfigurationRepository
    public Flow getConfigurationValues() {
        return this.configurationValues;
    }

    public final int getDimensionPixelSize(int i) {
        return this.context.getResources().getDimensionPixelSize(i);
    }

    @Override // com.android.systemui.common.ui.data.repository.ConfigurationRepository
    public Flow getOnAnyConfigurationChange() {
        return this.onAnyConfigurationChange;
    }

    @Override // com.android.systemui.common.ui.data.repository.ConfigurationRepository
    public Flow getOnConfigurationChange() {
        return this.onConfigurationChange;
    }

    @Override // com.android.systemui.common.ui.data.repository.ConfigurationRepository
    public StateFlow getOnMovedToDisplay() {
        return this.onMovedToDisplay;
    }

    @Override // com.android.systemui.common.ui.data.repository.ConfigurationRepository
    public float getResolutionScale() {
        Display display = this.context.getDisplay();
        if (display != null) {
            display.getDisplayInfo((DisplayInfo) this.displayInfo.getValue());
        }
        Display.Mode maximumResolutionDisplayMode = this.displayUtils.getMaximumResolutionDisplayMode(((DisplayInfo) this.displayInfo.getValue()).supportedModes);
        if (maximumResolutionDisplayMode == null) {
            return 1.0f;
        }
        DisplayUtilsWrapper displayUtilsWrapper = this.displayUtils;
        int physicalWidth = maximumResolutionDisplayMode.getPhysicalWidth();
        int physicalHeight = maximumResolutionDisplayMode.getPhysicalHeight();
        int naturalWidth = ((DisplayInfo) this.displayInfo.getValue()).getNaturalWidth();
        int naturalHeight = ((DisplayInfo) this.displayInfo.getValue()).getNaturalHeight();
        displayUtilsWrapper.getClass();
        float physicalPixelDisplaySizeRatio = DisplayUtils.getPhysicalPixelDisplaySizeRatio(physicalWidth, physicalHeight, naturalWidth, naturalHeight);
        if (physicalPixelDisplaySizeRatio == Float.POSITIVE_INFINITY) {
            return 1.0f;
        }
        return physicalPixelDisplaySizeRatio;
    }

    @Override // com.android.systemui.common.ui.data.repository.ConfigurationRepository
    public StateFlow getScaleForResolution() {
        return this.scaleForResolution;
    }
}

package com.android.systemui.volume.dialog.settings.domain;

import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSettingsButtonInteractor {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String QS_SHADE_EXPAND_REASON = "Volume dialog settings button clicked";
    private final CoroutineScope coroutineScope;
    private final DeviceProvisionedController deviceProvisionedController;
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    private final StateFlow isVisible;
    private final ShadeInteractor shadeInteractor;
    private final VolumeDialogVisibilityInteractor visibilityInteractor;
    private final VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public VolumeDialogSettingsButtonInteractor(CoroutineScope coroutineScope, DeviceProvisionedController deviceProvisionedController, VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, ShadeInteractor shadeInteractor, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.coroutineScope = coroutineScope;
        this.deviceProvisionedController = deviceProvisionedController;
        this.volumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.shadeInteractor = shadeInteractor;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(volumeDialogVisibilityInteractor.getDialogVisibility(), Reflection.getOrCreateKotlinClass(VolumeDialogVisibilityModel.Visible.class));
        VolumeDialogSettingsButtonInteractor$special$$inlined$map$1 volumeDialogSettingsButtonInteractor$special$$inlined$map$1 = new VolumeDialogSettingsButtonInteractor$special$$inlined$map$1();
        volumeDialogSettingsButtonInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterIsInstance;
        volumeDialogSettingsButtonInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isVisible = FlowKt.stateIn(FlowExtKt.flowName(volumeDialogSettingsButtonInteractor$special$$inlined$map$1, "VDSBI#isVisible"), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    public final void isExpandedAudioTileDetailsEnabled() {
        this.expandedAudioTileDetailsFeatureInteractor.getClass();
    }

    public final StateFlow isVisible() {
        return this.isVisible;
    }

    public final void onButtonClicked() {
        isExpandedAudioTileDetailsEnabled();
        this.volumePanelGlobalStateInteractor.setVisible(true);
        this.visibilityInteractor.dismissDialog(5);
    }
}

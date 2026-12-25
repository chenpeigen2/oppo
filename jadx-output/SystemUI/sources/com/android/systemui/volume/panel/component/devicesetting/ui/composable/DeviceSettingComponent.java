package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.animation.Expandable;
import com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingPopup;
import com.android.systemui.volume.panel.component.devicesetting.ui.viewmodel.DeviceSettingComponentViewModel;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceSettingComponent implements ComposeVolumePanelUiComponent {
    private final DeviceSettingPopup.Factory popupFactory;
    private final Function0 viewModelFactory;
    private final VolumePanelLogger volumePanelLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DeviceSettingComponent create(Function0 function0);
    }

    public static Unit $r8$lambda$78icwMpeWyZvQSybfBaFuQM5Gsc(DeviceSettingComponent deviceSettingComponent, MutableIntState mutableIntState, Expandable expandable) {
        deviceSettingComponent.popupFactory.create(deviceSettingComponent.viewModelFactory).show(expandable, ((SnapshotMutableIntStateImpl) mutableIntState).getIntValue());
        return Unit.INSTANCE;
    }

    public static DeviceSettingComponentViewModel $r8$lambda$no2rt_qIjbEJ3NRn7HIMcbNivGs(DeviceSettingComponent deviceSettingComponent) {
        return (DeviceSettingComponentViewModel) deviceSettingComponent.viewModelFactory.invoke();
    }

    public DeviceSettingComponent(Function0 function0, DeviceSettingPopup.Factory factory, VolumePanelLogger volumePanelLogger) {
        this.viewModelFactory = function0;
        this.popupFactory = factory;
        this.volumePanelLogger = volumePanelLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0217  */
    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingComponent.Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}

package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.animation.Expandable;
import com.android.systemui.volume.panel.component.devicesetting.ui.viewmodel.DeviceSettingComponentViewModel;
import com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceSettingPopup {
    private final Function0 viewModelFactory;
    private final VolumePanelPopup volumePanelPopup;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DeviceSettingPopup create(Function0 function0);
    }

    public static DeviceSettingComponentViewModel $r8$lambda$aVMShJ_f13V0j4RqO17Ie9hLGl4(DeviceSettingPopup deviceSettingPopup) {
        return (DeviceSettingComponentViewModel) deviceSettingPopup.viewModelFactory.invoke();
    }

    public DeviceSettingPopup(Function0 function0, VolumePanelPopup volumePanelPopup) {
        this.viewModelFactory = function0;
        this.volumePanelPopup = volumePanelPopup;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Body(com.android.systemui.statusbar.phone.SystemUIDialog r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingPopup.Body(com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Content(com.android.systemui.statusbar.phone.SystemUIDialog r24, com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingPopup.Content(com.android.systemui.statusbar.phone.SystemUIDialog, com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel, androidx.compose.runtime.Composer, int):void");
    }

    public final void show(Expandable expandable, int i) {
        VolumePanelPopup volumePanelPopup = this.volumePanelPopup;
        DeviceSettingPopup$$ExternalSyntheticLambda2 deviceSettingPopup$$ExternalSyntheticLambda2 = new DeviceSettingPopup$$ExternalSyntheticLambda2();
        deviceSettingPopup$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        volumePanelPopup.show(expandable, i | 80, ComposableLambdaKt.composableLambdaInstance(1702716386, true, deviceSettingPopup$$ExternalSyntheticLambda2));
    }
}

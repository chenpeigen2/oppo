package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopup$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceSettingPopup f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ DeviceSettingModel f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ DeviceSettingPopup$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                DeviceSettingPopup deviceSettingPopup = this.f$0;
                SystemUIDialog systemUIDialog = this.f$1;
                DeviceSettingModel deviceSettingModel = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                deviceSettingPopup.Content(systemUIDialog, deviceSettingModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                DeviceSettingPopup deviceSettingPopup2 = this.f$0;
                SystemUIDialog systemUIDialog2 = this.f$1;
                DeviceSettingModel deviceSettingModel2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                deviceSettingPopup2.Content(systemUIDialog2, deviceSettingModel2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}

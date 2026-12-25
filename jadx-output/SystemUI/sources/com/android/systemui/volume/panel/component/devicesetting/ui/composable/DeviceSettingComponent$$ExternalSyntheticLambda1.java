package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingStateModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingComponent$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceSettingModel.ActionSwitchPreference f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ DeviceSettingComponent$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DeviceSettingModel.ActionSwitchPreference actionSwitchPreference = this.f$0;
                boolean z = this.f$1;
                Function1 updateState = actionSwitchPreference.getUpdateState();
                if (updateState != null) {
                    updateState.invoke(new DeviceSettingStateModel.ActionSwitchPreferenceState(!z));
                }
                break;
            default:
                boolean z2 = this.f$1;
                DeviceSettingModel.ActionSwitchPreference actionSwitchPreference2 = this.f$0;
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4080getSwitcho7Vup1c());
                SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, z2 ? ToggleableState.On : ToggleableState.Off);
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, actionSwitchPreference2.getTitle());
                break;
        }
        return Unit.INSTANCE;
    }
}

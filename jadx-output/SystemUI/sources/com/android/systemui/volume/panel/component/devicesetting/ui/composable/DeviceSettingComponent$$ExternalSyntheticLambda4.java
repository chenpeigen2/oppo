package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import com.android.settingslib.bluetooth.devicesettings.shared.model.ToggleModel;
import com.android.systemui.animation.Expandable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingComponent$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DeviceSettingComponent$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DeviceSettingComponent.$r8$lambda$78icwMpeWyZvQSybfBaFuQM5Gsc((DeviceSettingComponent) this.f$0, (MutableIntState) this.f$1, (Expandable) obj);
            default:
                DeviceSettingModel.MultiTogglePreference multiTogglePreference = (DeviceSettingModel.MultiTogglePreference) this.f$0;
                ToggleModel toggleModel = (ToggleModel) this.f$1;
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4074getButtono7Vup1c());
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, multiTogglePreference.getTitle());
                SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, toggleModel.getLabel());
                return Unit.INSTANCE;
        }
    }
}

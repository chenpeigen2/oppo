package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.settingslib.bluetooth.devicesettings.shared.model.DeviceSettingModel;
import com.android.settingslib.bluetooth.devicesettings.shared.model.ToggleModel;
import com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarScope;
import com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarScopeImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopup$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ DeviceSettingModel.MultiTogglePreference f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        DeviceSettingModel.MultiTogglePreference multiTogglePreference = this.f$1;
        VolumePanelRadioButtonBarScope volumePanelRadioButtonBarScope = (VolumePanelRadioButtonBarScope) obj;
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            ToggleModel toggleModel = (ToggleModel) list.get(i2);
            int i3 = 1;
            boolean z = i2 == multiTogglePreference.getState().getSelectedIndex();
            String label = toggleModel.getLabel();
            DeviceSettingPopup$$ExternalSyntheticLambda7 deviceSettingPopup$$ExternalSyntheticLambda7 = new DeviceSettingPopup$$ExternalSyntheticLambda7();
            deviceSettingPopup$$ExternalSyntheticLambda7.f$0 = multiTogglePreference;
            deviceSettingPopup$$ExternalSyntheticLambda7.f$1 = i2;
            VarHandle.storeStoreFence();
            DeviceSettingPopup$$ExternalSyntheticLambda8 deviceSettingPopup$$ExternalSyntheticLambda8 = new DeviceSettingPopup$$ExternalSyntheticLambda8(i);
            deviceSettingPopup$$ExternalSyntheticLambda8.f$0 = toggleModel;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1874184604, true, deviceSettingPopup$$ExternalSyntheticLambda8);
            DeviceSettingPopup$$ExternalSyntheticLambda8 deviceSettingPopup$$ExternalSyntheticLambda82 = new DeviceSettingPopup$$ExternalSyntheticLambda8(i3);
            deviceSettingPopup$$ExternalSyntheticLambda82.f$0 = toggleModel;
            VarHandle.storeStoreFence();
            ((VolumePanelRadioButtonBarScopeImpl) volumePanelRadioButtonBarScope).item(z, deviceSettingPopup$$ExternalSyntheticLambda7, composableLambdaComposableLambdaInstance, ComposableLambdaKt.composableLambdaInstance(1012571941, true, deviceSettingPopup$$ExternalSyntheticLambda82), label);
            i2++;
        }
        return Unit.INSTANCE;
    }
}

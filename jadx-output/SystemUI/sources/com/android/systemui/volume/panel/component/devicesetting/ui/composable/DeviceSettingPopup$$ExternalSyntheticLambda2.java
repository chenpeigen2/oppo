package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopup$$ExternalSyntheticLambda2 implements Function4 {
    public /* synthetic */ DeviceSettingPopup f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DeviceSettingPopup deviceSettingPopup = this.f$0;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1702716386, iIntValue, -1, "com.android.systemui.volume.panel.component.devicesetting.ui.composable.DeviceSettingPopup.show.<anonymous> (DeviceSettingPopup.kt:62)");
        }
        deviceSettingPopup.Body(systemUIDialog, composer, (iIntValue >> 3) & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}

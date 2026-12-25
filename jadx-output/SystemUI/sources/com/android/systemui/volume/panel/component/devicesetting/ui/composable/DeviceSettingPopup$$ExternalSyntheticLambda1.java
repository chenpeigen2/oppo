package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopup$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ DeviceSettingPopup f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DeviceSettingPopup deviceSettingPopup = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        deviceSettingPopup.Body(systemUIDialog, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}

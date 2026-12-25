package com.android.systemui.volume.panel.component.devicesetting.ui.composable;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceSettingPopup$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DeviceSettingPopup$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return DeviceSettingPopup.$r8$lambda$aVMShJ_f13V0j4RqO17Ie9hLGl4((DeviceSettingPopup) obj);
            default:
                ((SystemUIDialog) obj).dismiss();
                return Unit.INSTANCE;
        }
    }
}

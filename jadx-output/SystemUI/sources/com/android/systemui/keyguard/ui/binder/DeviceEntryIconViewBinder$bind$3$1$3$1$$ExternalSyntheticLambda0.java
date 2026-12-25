package com.android.systemui.keyguard.ui.binder;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DeviceEntryIconViewBinder$bind$3$1$3$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceEntryIconView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        int integer;
        int i = this.$r8$classId;
        DeviceEntryIconView deviceEntryIconView = this.f$0;
        switch (i) {
            case 0:
                integer = deviceEntryIconView.getResources().getInteger(R.integer.config_udfpsDeviceEntryIconLongPress);
                break;
            default:
                integer = deviceEntryIconView.getResources().getInteger(R.integer.config_lockIconLongPress);
                break;
        }
        return Long.valueOf(integer);
    }
}

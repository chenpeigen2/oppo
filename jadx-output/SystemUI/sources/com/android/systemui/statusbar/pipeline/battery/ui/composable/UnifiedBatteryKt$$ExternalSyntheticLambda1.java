package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BatteryViewModel f$0;

    public /* synthetic */ UnifiedBatteryKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BatteryViewModel batteryViewModel = this.f$0;
        switch (i) {
            case 0:
                return batteryViewModel.getLevel();
            case 1:
                return Boolean.valueOf(batteryViewModel.isFull());
            default:
                return batteryViewModel.getGlyphList();
        }
    }
}

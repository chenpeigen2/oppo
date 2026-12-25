package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import android.graphics.Rect;
import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ BatteryViewModel f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        BatteryViewModel batteryViewModel = this.f$1;
        return ((IsAreaDark) function0.invoke()).isDarkTheme((Rect) this.f$2.getValue()) ? batteryViewModel.getColorProfile().getDark() : batteryViewModel.getColorProfile().getLight();
    }
}

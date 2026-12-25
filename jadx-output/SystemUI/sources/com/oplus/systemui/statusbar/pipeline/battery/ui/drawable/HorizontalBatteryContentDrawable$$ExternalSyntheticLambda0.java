package com.oplus.systemui.statusbar.pipeline.battery.ui.drawable;

import com.android.systemui.R;
import com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.HorizontalBatteryContentDrawable;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HorizontalBatteryContentDrawable$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HorizontalBatteryContentDrawable f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HorizontalBatteryContentDrawable horizontalBatteryContentDrawable = this.f$0;
        HorizontalBatteryContentDrawable.Companion companion = HorizontalBatteryContentDrawable.Companion;
        return Float.valueOf(horizontalBatteryContentDrawable.getContext().getResources().getDimension(R.dimen.battery_percent_in_text_offset_x));
    }
}

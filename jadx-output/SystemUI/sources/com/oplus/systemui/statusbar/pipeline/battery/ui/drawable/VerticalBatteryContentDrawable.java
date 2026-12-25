package com.oplus.systemui.statusbar.pipeline.battery.ui.drawable;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VerticalBatteryContentDrawable extends BatteryBarDrawableBase {
    public static final Companion Companion = new Companion();
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public VerticalBatteryContentDrawable(Context context, int i) {
        super(context, i);
        this.context = context;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryBarDrawableBase
    public Context getContext() {
        return this.context;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryBarDrawableBase
    public Drawable getFrameDrawable() {
        return getMContext().getDrawable(R.drawable.stat_battery_vertical_frame);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryBarDrawableBase
    public Drawable getOutSideDrawable() {
        return getMContext().getDrawable(R.drawable.stat_battery_vertical_bg);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryBarDrawableBase
    public Drawable getProgressDrawable() {
        return getMContext().getDrawable(R.drawable.stat_battery_vertical_progress);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryBarDrawableBase
    public final int getProgressLevel(int i) {
        return (int) (((((i * 12.67f) / 100.0f) + 2.0f) / 16.0f) * 10000.0f);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.battery.ui.drawable.BatteryBarDrawableBase
    public final void updatePadding() {
        setPaddingLeft(getContext().getResources().getDimension(R.dimen.status_bar_battery_vertical_padding_left));
        setPaddingTop(getContext().getResources().getDimension(R.dimen.status_bar_battery_vertical_padding_top));
        setPaddingRight(getContext().getResources().getDimension(R.dimen.status_bar_battery_vertical_padding_right));
        setPaddingBottom(getContext().getResources().getDimension(R.dimen.status_bar_battery_vertical_padding_bottom));
    }
}

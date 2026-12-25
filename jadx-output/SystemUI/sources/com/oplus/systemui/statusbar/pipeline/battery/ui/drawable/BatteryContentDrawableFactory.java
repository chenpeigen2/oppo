package com.oplus.systemui.statusbar.pipeline.battery.ui.drawable;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BatteryContentDrawableFactory {
    public static final BatteryContentDrawableFactory INSTANCE = new BatteryContentDrawableFactory();

    public final BatteryContentDrawableBase createContentDrawable(Context context, int i, int i2) {
        return i != 1 ? i != 3 ? i != 4 ? new BatteryContentDrawableBase(context, i2) : new CircleBatteryContentDrawable(context, i2) : new VerticalBatteryContentDrawable(context, i2) : new HorizontalBatteryContentDrawable(context, i2);
    }
}

package com.android.systemui.statusbar.phone;

import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusDarkIconDispatcherEx {
    private final Context context;

    public OplusDarkIconDispatcherEx(Context context) {
        this.context = context;
    }

    public int getTintAnimationDuration() {
        return 100;
    }

    public int updateIconTint() {
        return this.context.getColor(R.color.dark_mode_icon_color_single_tone);
    }

    public int updateLightIconTint() {
        return this.context.getColor(R.color.light_mode_icon_color_single_tone);
    }
}

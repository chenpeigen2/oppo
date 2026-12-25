package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.OplusDarkIconDispatcherEx;
import com.oplusos.systemui.util.OpUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusDarkIconDispatcherExImpl extends OplusDarkIconDispatcherEx {
    private final Context context;

    public OplusDarkIconDispatcherExImpl(Context context) {
        super(context);
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.phone.OplusDarkIconDispatcherEx
    public final int updateIconTint() {
        boolean z = OpUtils.sIsClosedSuperFirewall;
        Context context = this.context;
        return z ? context.getColor(R.color.dark_mode_icon_color_single_tone_cts) : context.getColor(R.color.dark_mode_icon_color_single_tone);
    }

    @Override // com.android.systemui.statusbar.phone.OplusDarkIconDispatcherEx
    public final int updateLightIconTint() {
        boolean z = OpUtils.sIsClosedSuperFirewall;
        Context context = this.context;
        return z ? context.getColor(R.color.light_mode_icon_color_single_tone_cts) : context.getColor(R.color.light_mode_icon_color_single_tone);
    }
}

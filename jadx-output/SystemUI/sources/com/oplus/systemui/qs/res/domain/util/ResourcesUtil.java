package com.oplus.systemui.qs.res.domain.util;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ResourcesUtil {
    public static final ResourcesUtil INSTANCE = new ResourcesUtil();

    public static final int getCustomizerNormalBgColor(Context context) {
        return context.getColor(R.color.oplus_qs_customizer_normal_bg_color);
    }

    public static final int getQuickEntranceNormalBgColor(Context context) {
        return context.getColor(R.color.oplus_qs_entrance_normal_bg_color);
    }

    public static final int lockDpi(Context context, int i) {
        return (int) ((context.getResources().getDimensionPixelOffset(i) * (KeyguardUtils.Companion.getInitialDisplayDensity() / 160.0f)) / context.getResources().getDisplayMetrics().density);
    }
}

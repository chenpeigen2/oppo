package com.oplus.systemui.qs.base.util;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.android.systemui.R;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeviceUtil {
    public static final DeviceUtil INSTANCE = new DeviceUtil();

    public static final int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final int getNavigationBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static final boolean isLandscape(Context context) {
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    public static final boolean isRtl() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static final boolean shouldChangePrivacyPlace(Resources resources) {
        return resources.getBoolean(R.bool.config_privacy_place_support);
    }

    public static final boolean shouldUseLargeFoldConfig(Resources resources) {
        return resources.getBoolean(R.bool.config_fold_large);
    }
}

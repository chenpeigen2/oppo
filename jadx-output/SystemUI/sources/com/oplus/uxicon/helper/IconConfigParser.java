package com.oplus.uxicon.helper;

import android.content.res.Resources;
import android.util.Log;
import com.airbnb.lottie.animation.content.BaseStrokeContent$$ExternalSyntheticOutline0;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class IconConfigParser {
    public static IconConfig parserConfig(Resources resources, Long l) {
        int i;
        double d;
        if (l.longValue() == -1) {
            return null;
        }
        IconConfig iconConfig = new IconConfig();
        iconConfig.setForeign((l.intValue() & 15) == 1);
        long jLongValue = l.longValue();
        int iIntValue = Long.valueOf(jLongValue >> 4).intValue() & 15;
        iconConfig.setTheme(iIntValue);
        iconConfig.setArtPlusOn(Long.valueOf(jLongValue >> 8).intValue() & 7);
        iconConfig.setSingleColorInternalChange((Long.valueOf(jLongValue >> 11).intValue() & 1) == 1);
        iconConfig.setIconShape(Long.valueOf(jLongValue >> 12).intValue() & 15);
        int iIntValue2 = Long.valueOf(jLongValue >> 16).intValue() & 65535;
        if (iIntValue2 == 0) {
            int iM = (int) BaseStrokeContent$$ExternalSyntheticOutline0.m(resources.getDimensionPixelSize(R.dimen.icon_sample_size), 1.0f, resources.getDisplayMetrics().density, 100.0f);
            i = 65535;
            d = 0.5d;
            if (Math.abs(r8 - iM) > 0.5d) {
                iM++;
            }
            iIntValue2 = iM;
        } else {
            i = 65535;
            d = 0.5d;
        }
        iconConfig.setIconSize(iIntValue2);
        int iIntValue3 = Long.valueOf(jLongValue >> 32).intValue() & i;
        if (iIntValue3 == 0) {
            iIntValue3 = (int) BaseStrokeContent$$ExternalSyntheticOutline0.m(resources.getDimensionPixelSize(R.dimen.icon_sample_size), 1.0f, resources.getDisplayMetrics().density, 100.0f);
            if (Math.abs(r0 - iIntValue3) > d) {
                iIntValue3++;
            }
        }
        iconConfig.setForegroundSize(iIntValue3);
        iconConfig.setIconRadius(Long.valueOf(jLongValue >> 48).intValue() & 4095);
        iconConfig.setMonoFollowWallpaper((Long.valueOf(jLongValue >> 60).intValue() & 1) == 1 && (iIntValue == 3 || iIntValue == 8));
        iconConfig.setDarkModeIcon(Long.valueOf(jLongValue >> 61).intValue() & 1);
        iconConfig.setLocalSpecial((Long.valueOf(jLongValue >> 62).intValue() & 1) == 1);
        Log.d("IconConfigParser", "parseConfig::icon config =: ".concat(iconConfig.toString()));
        return iconConfig;
    }
}

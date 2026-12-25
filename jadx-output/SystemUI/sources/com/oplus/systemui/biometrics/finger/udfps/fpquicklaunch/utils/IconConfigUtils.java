package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.app.ActivityManager;
import android.content.res.OplusBaseConfigurationAddon;
import android.content.res.Resources;
import com.airbnb.lottie.animation.content.BaseStrokeContent$$ExternalSyntheticOutline0;
import com.oplus.uxicon.helper.IconConfig;
import com.oplus.uxicon.helper.IconConfigParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IconConfigUtils {
    public static final IconConfigUtils INSTANCE = new IconConfigUtils();
    private static final String TAG = "IconConfigUtils";

    public static final float getForegroundIconSize(Resources resources) {
        IconConfig iconConfig = IconConfigParser.parserConfig(resources, Long.valueOf(OplusBaseConfigurationAddon.getUxIconConfig(ActivityManager.getService().getConfiguration())));
        int iM = (int) BaseStrokeContent$$ExternalSyntheticOutline0.m(iconConfig.getForegroundSize(), 1.0f, 100.0f, resources.getConfiguration().densityDpi / 160.0f);
        if (Math.abs(r5 - iM) > 0.5d) {
            iM++;
        }
        return iM;
    }

    public static final float getStyleIconSize(Resources resources) {
        int iconSize;
        IconConfig iconConfig = IconConfigParser.parserConfig(resources, Long.valueOf(OplusBaseConfigurationAddon.getUxIconConfig(ActivityManager.getService().getConfiguration())));
        float f = resources.getConfiguration().densityDpi / 160.0f;
        if (iconConfig.getTheme() == 1) {
            iconSize = (int) BaseStrokeContent$$ExternalSyntheticOutline0.m(iconConfig.getIconSize(), 1.0f, 5600.0f, iconConfig.getForegroundSize() * 1.0f);
        } else {
            iconSize = iconConfig.getIconSize();
        }
        int iM = (int) BaseStrokeContent$$ExternalSyntheticOutline0.m(iconSize, 1.0f, 100.0f, f);
        if (Math.abs(r5 - iM) > 0.5d) {
            iM++;
        }
        return iM;
    }
}

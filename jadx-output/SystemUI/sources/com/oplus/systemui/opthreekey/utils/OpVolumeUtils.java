package com.oplus.systemui.opthreekey.utils;

import android.content.res.Resources;
import com.android.systemui.R;
import com.oplus.onehanded.OneHandedConstant;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OpVolumeUtils {
    public static int sOplusScreenResolution;

    static {
        FeatureOption.INSTANCE.getClass();
        FeatureOption.isPanicVersion();
    }

    public static int getDimensionPixelSize(Resources resources, int i, int i2) throws Resources.NotFoundException {
        if (resources == null) {
            return 0;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(i);
        if (!resources.getBoolean(R.bool.config_isThreeKeySystemUI)) {
            int i3 = sOplusScreenResolution;
            if (i3 == 1440) {
                return Math.round((dimensionPixelSize * (i3 != 1440 ? OneHandedConstant.DEFAULT_SCREEN_WIDTH : 1440)) / i2);
            }
        }
        return dimensionPixelSize;
    }

    public static int getScreenResolution() {
        return sOplusScreenResolution;
    }
}

package com.oplus.flashback.settings.utils;

import android.content.Context;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.keyguard.util.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackDeviceManager {
    public final boolean mIsFoldDisplay;

    public FlashBackDeviceManager(Context context) {
        this.mIsFoldDisplay = false;
        if (context != null) {
            int identifier = context.getResources().getIdentifier(FeatureOption.FOLD_CONFIG_KEY, "bool", "android");
            this.mIsFoldDisplay = identifier > 0 ? context.getResources().getBoolean(identifier) : false;
        }
    }

    public boolean getIsFoldDisplay() {
        StringBuilder sb = new StringBuilder("getIsFoldDisplay ");
        boolean z = this.mIsFoldDisplay;
        sb.append(z);
        LogUtils.d("FlashBackDeviceManager", sb.toString());
        return z;
    }
}

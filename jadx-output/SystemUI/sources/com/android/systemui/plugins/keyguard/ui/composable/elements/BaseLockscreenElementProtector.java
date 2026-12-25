package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.util.Log;
import com.android.systemui.plugins.PluginProtector;
import com.android.systemui.plugins.ProtectedPluginListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BaseLockscreenElementProtector {
    private static final String CLASS = "BaseLockscreenElement";
    private static final String TAG = "BaseLockscreenElementProtector";

    private BaseLockscreenElementProtector() {
    }

    public static BaseLockscreenElement protect(BaseLockscreenElement baseLockscreenElement, ProtectedPluginListener protectedPluginListener) {
        BaseLockscreenElement baseLockscreenElement2 = (BaseLockscreenElement) PluginProtector.tryProtect(baseLockscreenElement, protectedPluginListener);
        if (baseLockscreenElement2 != null) {
            return baseLockscreenElement2;
        }
        Log.wtf(TAG, "Failed to protect: " + baseLockscreenElement);
        return baseLockscreenElement;
    }
}

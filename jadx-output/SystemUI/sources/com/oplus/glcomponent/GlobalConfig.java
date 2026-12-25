package com.oplus.glcomponent;

import android.content.Context;
import com.oplus.glcomponent.utils.Debugger;
import com.oplus.glcomponent.utils.FileUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalConfig {
    public static final GlobalConfig INSTANCE;

    static {
        GlobalConfig globalConfig = new GlobalConfig();
        INSTANCE = globalConfig;
        System.loadLibrary("effects-lib");
        globalConfig.useHwTexture();
    }

    private GlobalConfig() {
    }

    private final native boolean useHwTexture();

    public final void initGlobalConfig(Context context) {
        FileUtil.INSTANCE.init(context.getAssets(), context.getResources());
        Debugger.INSTANCE.registerLogSwitchObserver(context.getApplicationContext());
    }
}

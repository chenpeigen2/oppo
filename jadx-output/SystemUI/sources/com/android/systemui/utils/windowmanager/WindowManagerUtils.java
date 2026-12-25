package com.android.systemui.utils.windowmanager;

import android.content.Context;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerUtils {
    public static final WindowManagerUtils INSTANCE = new WindowManagerUtils();

    public static final WindowManager getWindowManager(Context context) {
        Object systemService = context.getSystemService((Class<Object>) WindowManager.class);
        systemService.getClass();
        return (WindowManager) systemService;
    }
}

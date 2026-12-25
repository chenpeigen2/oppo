package com.oplus.zoom.common;

import android.content.ComponentName;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomPackageListManager {
    private static final String TAG = "ZoomPackageListManager";
    private static volatile ZoomPackageListManager sInstance;
    private static final ArrayList<String> UNSUPPORT_ZOOM_MENU_PACKAGE_LIST = new ArrayList<>(Arrays.asList("com.oplus.safecenter"));
    private static final ArrayList<String> UNSUPPORT_FLOAT_ZOOM_LIST = new ArrayList<>(Arrays.asList("com.oplus.safecenter"));

    public static ZoomPackageListManager getInstance() {
        if (sInstance == null) {
            synchronized (ZoomPackageListManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ZoomPackageListManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static boolean isUnSupportFloatZoom(ComponentName componentName) {
        return componentName != null && UNSUPPORT_FLOAT_ZOOM_LIST.contains(componentName.getPackageName());
    }

    public static boolean isUnSupportZoomMenu(ComponentName componentName) {
        return componentName != null && UNSUPPORT_ZOOM_MENU_PACKAGE_LIST.contains(componentName.getPackageName());
    }

    public static boolean isUnSupportFloatZoom(String str) {
        return str != null && UNSUPPORT_FLOAT_ZOOM_LIST.contains(str);
    }

    public static boolean isUnSupportZoomMenu(String str) {
        return str != null && UNSUPPORT_ZOOM_MENU_PACKAGE_LIST.contains(str);
    }
}

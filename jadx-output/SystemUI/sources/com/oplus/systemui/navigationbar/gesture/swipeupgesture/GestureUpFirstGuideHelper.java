package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import com.oplusos.systemui.common.util.ThreadManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GestureUpFirstGuideHelper {
    public static volatile GestureUpFirstGuideHelper sHelper;
    public GestureUpFirstGuideDialog mDialog;

    public static GestureUpFirstGuideHelper getInstance() {
        if (sHelper == null) {
            synchronized (GestureUpFirstGuideHelper.class) {
                try {
                    if (sHelper == null) {
                        sHelper = new GestureUpFirstGuideHelper();
                        ThreadManager.getInstance().start();
                    }
                } finally {
                }
            }
        }
        return sHelper;
    }
}

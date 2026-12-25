package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.view.OplusWindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EventInterceptManager {
    public static volatile EventInterceptManager sInstance;
    public OplusWindowManager mOplusWindowManager;

    public static EventInterceptManager getInstance() {
        if (sInstance == null) {
            synchronized (EventInterceptManager.class) {
                try {
                    if (sInstance == null) {
                        EventInterceptManager eventInterceptManager = new EventInterceptManager();
                        eventInterceptManager.mOplusWindowManager = null;
                        eventInterceptManager.mOplusWindowManager = new OplusWindowManager();
                        sInstance = eventInterceptManager;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }
}

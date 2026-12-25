package com.android.systemui.ambient.touch;

import android.graphics.Rect;
import android.graphics.Region;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TouchHandler {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TouchSession {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Callback {
            void onRemoved();
        }

        int getActiveSessionCount();

        Rect getBounds();
    }

    default void getTouchInitiationRegion(Rect rect, Region region, Rect rect2) {
    }

    default Boolean isEnabled() {
        return Boolean.TRUE;
    }

    default void onDestroy() {
    }

    void onSessionStart(TouchSession touchSession);

    default void setIsEnabled(Boolean bool) {
    }
}

package com.android.systemui.plugins.keyguard.ui.clocks;

import android.content.res.Configuration;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import com.android.systemui.plugins.annotations.SimpleProperty;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @ProtectedReturn(statement = "return 0;")
        @Deprecated
        public static int getClockOffsetY(ClockController clockController) {
            return ClockController.super.getClockOffsetY();
        }

        @Deprecated
        public static void release(ClockController clockController) {
            ClockController.super.release();
        }

        @Deprecated
        public static void updateContext(ClockController clockController, Configuration configuration) {
            ClockController.super.updateContext(configuration);
        }
    }

    void dump(PrintWriter printWriter);

    @ProtectedReturn(statement = "return 0;")
    default int getClockOffsetY() {
        return 0;
    }

    @SimpleProperty
    ClockConfig getConfig();

    @SimpleProperty
    ClockEventListeners getEventListeners();

    @SimpleProperty
    ClockEvents getEvents();

    @SimpleProperty
    ClockFaceController getLargeClock();

    @SimpleProperty
    ClockFaceController getSmallClock();

    void initialize(boolean z, float f, float f2);

    default void release() {
    }

    default void updateContext(Configuration configuration) {
    }
}

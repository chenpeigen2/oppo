package androidx.window.layout.util;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Handler;
import androidx.window.layout.WindowMetricsCalculator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface EngagementModeHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final EngagementModeHelper getInstance(Context context) {
            return new EngagementModeHelperImpl(context, new InputHelperImpl(context), WindowMetricsCalculator.Companion.getOrCreate());
        }
    }

    int[] getInputDeviceIds();

    boolean hasLargeEnoughDisplay(Context context);

    boolean isMouseDeviceEnabled(int i);

    boolean isPhysicalKeyboardDevice(int i);

    boolean isPointerMode(Context context);

    void registerInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener, Handler handler);

    void unregisterInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener);
}

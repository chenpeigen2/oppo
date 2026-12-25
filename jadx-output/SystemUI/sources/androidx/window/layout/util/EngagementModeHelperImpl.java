package androidx.window.layout.util;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Display;
import androidx.window.layout.WindowMetrics;
import androidx.window.layout.WindowMetricsCalculator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EngagementModeHelperImpl implements EngagementModeHelper {
    public static final Companion Companion = new Companion(0);
    private final InputHelper inputHelper;
    private final WindowMetricsCalculator windowMetricsCalculator;

    public EngagementModeHelperImpl(Context context, InputHelper inputHelper, WindowMetricsCalculator windowMetricsCalculator) {
        this.inputHelper = inputHelper;
        this.windowMetricsCalculator = windowMetricsCalculator;
    }

    public final DisplayMetrics getDisplayMetrics(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display display = context.getDisplay();
            if (display != null) {
                display.getRealMetrics(displayMetrics);
                return displayMetrics;
            }
        } catch (UnsupportedOperationException unused) {
        }
        return context.getResources().getDisplayMetrics();
    }

    @Override // androidx.window.layout.util.EngagementModeHelper
    public int[] getInputDeviceIds() {
        return this.inputHelper.getInputDeviceIds();
    }

    @Override // androidx.window.layout.util.EngagementModeHelper
    public boolean hasLargeEnoughDisplay(Context context) {
        WindowMetrics windowMetricsComputeMaximumWindowMetrics = this.windowMetricsCalculator.computeMaximumWindowMetrics(context);
        DisplayMetrics displayMetrics = getDisplayMetrics(context);
        return Math.pow(((double) windowMetricsComputeMaximumWindowMetrics.getBounds().height()) / ((double) displayMetrics.ydpi), 2.0d) + Math.pow(((double) windowMetricsComputeMaximumWindowMetrics.getBounds().width()) / ((double) displayMetrics.xdpi), 2.0d) >= 121.0d;
    }

    @Override // androidx.window.layout.util.EngagementModeHelper
    public final boolean isMouseDeviceEnabled(int i) {
        return this.inputHelper.supportsSource(i, 8194) && this.inputHelper.isEnabled(i) && !this.inputHelper.supportsSource(i, 16386);
    }

    @Override // androidx.window.layout.util.EngagementModeHelper
    public final boolean isPhysicalKeyboardDevice(int i) {
        return !this.inputHelper.isVirtual(i) && this.inputHelper.supportsSource(i, 257) && this.inputHelper.getKeyboardType(i) == 2 && this.inputHelper.isEnabled(i);
    }

    @Override // androidx.window.layout.util.EngagementModeHelper
    public boolean isPointerMode(Context context) {
        int[] inputDeviceIds = this.inputHelper.getInputDeviceIds();
        int length = inputDeviceIds.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (!isMouseDeviceEnabled(inputDeviceIds[i])) {
                i++;
            } else if (hasLargeEnoughDisplay(context)) {
                for (int i2 : this.inputHelper.getInputDeviceIds()) {
                    if (isPhysicalKeyboardDevice(i2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.window.layout.util.EngagementModeHelper
    public void registerInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener, Handler handler) {
        this.inputHelper.registerInputDeviceListener(inputDeviceListener, handler);
    }

    @Override // androidx.window.layout.util.EngagementModeHelper
    public void unregisterInputDeviceListener(InputManager.InputDeviceListener inputDeviceListener) {
        this.inputHelper.unregisterInputDeviceListener(inputDeviceListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }
}

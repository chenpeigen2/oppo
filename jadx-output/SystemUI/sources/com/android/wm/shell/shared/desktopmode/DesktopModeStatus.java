package com.android.wm.shell.shared.desktopmode;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.SystemProperties;
import android.view.Display;
import android.view.WindowManager;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.internal.R$bool;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated(forRemoval = true)
/* loaded from: classes7.dex */
public class DesktopModeStatus {
    public static final String ENTER_DESKTOP_BY_DEFAULT_ON_FREEFORM_DISPLAY_SYS_PROP = "persist.wm.debug.enter_desktop_by_default_on_freeform_display";

    @Nullable
    private static Boolean sIsLargeScreenDevice;
    private static final boolean USE_ROUNDED_CORNERS = SystemProperties.getBoolean("persist.wm.debug.desktop_use_rounded_corners", true);
    private static boolean ENFORCE_DEVICE_RESTRICTIONS = SystemProperties.getBoolean(DesktopStateImpl.ENFORCE_DEVICE_RESTRICTIONS_SYS_PROP, true);

    public static boolean canEnterDesktopMode(@NonNull Context context) {
        return (isDeviceEligibleForDesktopMode(context) && ((DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue() || canInternalDisplayHostDesktops(context)) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MODE.isTrue())) || isDesktopModeEnabledByDevOption(context);
    }

    public static boolean canEnterDesktopModeOrShowAppHandle(@NonNull Context context) {
        return canEnterDesktopMode(context) || overridesShowAppHandle(context);
    }

    private static boolean canInternalDisplayHostDesktops(@NonNull Context context) {
        return context.getResources().getBoolean(R$bool.config_canInternalDisplayHostDesktops);
    }

    public static boolean canShowDesktopExperienceDevOption(@NonNull Context context) {
        return isDeviceEligibleForDesktopExperienceDevOption(context);
    }

    public static boolean canShowDesktopModeDevOption(@NonNull Context context) {
        return isDeviceEligibleForDesktopModeDevOption(context);
    }

    private static boolean deviceHasLargeScreen(@NonNull Context context) {
        if (sIsLargeScreenDevice == null) {
            final int i = 0;
            Stream streamFilter = Arrays.stream(((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED")).filter(new Predicate() { // from class: com.android.wm.shell.shared.desktopmode.DesktopModeStatus$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    Display display = (Display) obj;
                    switch (i) {
                        case 0:
                            return DesktopModeStatus.lambda$deviceHasLargeScreen$0(display);
                        default:
                            return DesktopModeStatus.lambda$deviceHasLargeScreen$1(display);
                    }
                }
            });
            final int i2 = 1;
            sIsLargeScreenDevice = Boolean.valueOf(streamFilter.anyMatch(new Predicate() { // from class: com.android.wm.shell.shared.desktopmode.DesktopModeStatus$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    Display display = (Display) obj;
                    switch (i2) {
                        case 0:
                            return DesktopModeStatus.lambda$deviceHasLargeScreen$0(display);
                        default:
                            return DesktopModeStatus.lambda$deviceHasLargeScreen$1(display);
                    }
                }
            }));
        }
        return sIsLargeScreenDevice.booleanValue();
    }

    @VisibleForTesting
    public static boolean enforceDeviceRestrictions() {
        return ENFORCE_DEVICE_RESTRICTIONS;
    }

    public static boolean enterDesktopByDefaultOnFreeformDisplay(@NonNull Context context) {
        if (DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_BASED_DEFAULT_TO_DESKTOP_BUGFIX.isTrue()) {
            return true;
        }
        return SystemProperties.getBoolean("persist.wm.debug.enter_desktop_by_default_on_freeform_display", context.getResources().getBoolean(R$bool.config_enterDesktopByDefaultOnFreeformDisplay));
    }

    private static boolean isDesktopModeDevOptionSupported(@NonNull Context context) {
        return context.getResources().getBoolean(R$bool.config_isDesktopModeDevOptionSupported);
    }

    private static boolean isDesktopModeEnabledByDevOption(@NonNull Context context) {
        return DesktopModeFlags.isDesktopModeForcedEnabled() && canShowDesktopModeDevOption(context);
    }

    private static boolean isDesktopModeSupported(@NonNull Context context) {
        return context.getResources().getBoolean(R$bool.config_isDesktopModeSupported);
    }

    public static boolean isDesktopModeSupportedOnDisplay(Context context, Display display) {
        WindowManager windowManager;
        if (!canEnterDesktopMode(context)) {
            return false;
        }
        if (enforceDeviceRestrictions()) {
            return display.getType() == 1 ? canInternalDisplayHostDesktops(context) : DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() && (windowManager = (WindowManager) context.getSystemService(WindowManager.class)) != null && windowManager.isEligibleForDesktopMode(display.getDisplayId());
        }
        return true;
    }

    private static boolean isDeviceEligibleForDesktopExperienceDevOption(@NonNull Context context) {
        return !enforceDeviceRestrictions() || isDesktopModeSupported(context) || isDesktopModeDevOptionSupported(context);
    }

    public static boolean isDeviceEligibleForDesktopMode(@NonNull Context context) {
        if (enforceDeviceRestrictions()) {
            return isDesktopModeSupported(context);
        }
        return true;
    }

    private static boolean isDeviceEligibleForDesktopModeDevOption(@NonNull Context context) {
        if (enforceDeviceRestrictions()) {
            return (isDesktopModeSupported(context) && canInternalDisplayHostDesktops(context)) || isDesktopModeDevOptionSupported(context);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deviceHasLargeScreen$0(Display display) {
        return display.getType() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deviceHasLargeScreen$1(Display display) {
        return display.getMinSizeDimensionDp() >= 600.0f;
    }

    public static boolean overridesShowAppHandle(@NonNull Context context) {
        return BubbleFlagHelper.enableBubbleToFullscreen() && deviceHasLargeScreen(context);
    }

    public static boolean shouldDevOptionBeEnabledByDefault(Context context) {
        return isDeviceEligibleForDesktopMode(context);
    }

    public static boolean useRoundedCorners() {
        return USE_ROUNDED_CORNERS;
    }
}

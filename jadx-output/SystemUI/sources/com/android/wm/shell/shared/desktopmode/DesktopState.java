package com.android.wm.shell.shared.desktopmode;

import android.content.Context;
import android.view.Display;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DesktopState {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final DesktopState fromContext(Context context) {
            return new DesktopStateImpl(context);
        }

        public final DesktopState getInstance(Context context) {
            return DesktopStateImpl.Companion.getInstance(context);
        }
    }

    @Deprecated
    static /* synthetic */ void enableMultipleDesktops$annotations() {
    }

    @Deprecated
    static /* synthetic */ void enterDesktopByDefaultOnFreeformDisplay$annotations() {
    }

    static DesktopState fromContext(Context context) {
        return Companion.fromContext(context);
    }

    static DesktopState getInstance(Context context) {
        return Companion.getInstance(context);
    }

    boolean canEnterDesktopMode();

    default boolean canEnterDesktopModeOrShowAppHandle() {
        return canEnterDesktopMode() || overridesShowAppHandle();
    }

    boolean canShowDesktopExperienceDevOption();

    boolean canShowDesktopModeDevOption();

    default void destroy() {
    }

    boolean enableMultipleDesktops();

    boolean enterDesktopByDefaultOnFreeformDisplay();

    boolean getShouldShowHomeBehindDesktop();

    boolean isDesktopModeSupportedOnDisplay(int i);

    boolean isDesktopModeSupportedOnDisplay(Display display);

    boolean isDeviceEligibleForDesktopMode();

    boolean isFreeformEnabled();

    boolean isProjectedMode();

    boolean overridesShowAppHandle();
}

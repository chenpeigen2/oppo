package com.android.wm.shell.shared.desktopmode;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import android.window.DesktopExperienceFlags;
import com.android.internal.annotations.VisibleForTesting;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
/* loaded from: classes2.dex */
public final class DesktopStateImpl implements DesktopState {
    public static final Companion Companion = new Companion(null);
    public static final String ENFORCE_DEVICE_RESTRICTIONS_SYS_PROP = "persist.wm.debug.desktop_mode_enforce_device_restrictions";
    public static final String ENTER_DESKTOP_BY_DEFAULT_ON_FREEFORM_DISPLAY_SYS_PROP = "persist.wm.debug.enter_desktop_by_default_on_freeform_display";
    private static final String SHOW_HOME_BEHIND_DESKTOP_SYS_PROP = "persist.wm.debug.show_home_behind_desktop";
    private static volatile DesktopState instance;
    private final boolean canEnterDesktopMode;
    private final boolean canInternalDisplayHostDesktops;
    private final boolean canShowDesktopExperienceDevOption;
    private final boolean canShowDesktopModeDevOption;
    private final boolean deviceHasLargeScreen;
    private final DisplayManager displayManager;
    private final boolean enableMultipleDesktops;
    private final boolean enforceDeviceRestrictions;
    private final boolean enterDesktopByDefaultOnFreeformDisplay;
    private final boolean hasFreeformDevOption;
    private final boolean hasFreeformFeature;
    private final boolean isDesktopModeDevOptionSupported;
    private final boolean isDesktopModeEnabledByDevOption;
    private final boolean isDesktopModeSupported;
    private final boolean isDeviceEligibleForDesktopExperienceDevOption;
    private final boolean isDeviceEligibleForDesktopModeDevOption;
    private final boolean isFreeformEnabled;
    private final boolean overridesShowAppHandle;
    private final Lazy projectedModeState$delegate;
    private final boolean shouldShowHomeBehindDesktop;
    private final WindowManager windowManager;

    /* JADX WARN: Removed duplicated region for block: B:60:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DesktopStateImpl(android.content.Context r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.shared.desktopmode.DesktopStateImpl.<init>(android.content.Context):void");
    }

    private final ProjectedModeState getProjectedModeState() {
        return (ProjectedModeState) this.projectedModeState$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProjectedModeState projectedModeState_delegate$lambda$0(Context context, DesktopStateImpl desktopStateImpl) {
        return new ProjectedModeState(context, desktopStateImpl);
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public void destroy() {
        getProjectedModeState().destroy();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    /* renamed from: getCanEnterDesktopMode, reason: merged with bridge method [inline-methods] */
    public boolean canEnterDesktopMode() {
        return this.canEnterDesktopMode;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    /* renamed from: getCanShowDesktopExperienceDevOption, reason: merged with bridge method [inline-methods] */
    public boolean canShowDesktopExperienceDevOption() {
        return this.canShowDesktopExperienceDevOption;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    /* renamed from: getCanShowDesktopModeDevOption, reason: merged with bridge method [inline-methods] */
    public boolean canShowDesktopModeDevOption() {
        return this.canShowDesktopModeDevOption;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    /* renamed from: getEnableMultipleDesktops, reason: merged with bridge method [inline-methods] */
    public boolean enableMultipleDesktops() {
        return this.enableMultipleDesktops;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    /* renamed from: getEnterDesktopByDefaultOnFreeformDisplay, reason: merged with bridge method [inline-methods] */
    public boolean enterDesktopByDefaultOnFreeformDisplay() {
        return this.enterDesktopByDefaultOnFreeformDisplay;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    /* renamed from: getOverridesShowAppHandle, reason: merged with bridge method [inline-methods] */
    public boolean overridesShowAppHandle() {
        return this.overridesShowAppHandle;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean getShouldShowHomeBehindDesktop() {
        return this.shouldShowHomeBehindDesktop;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDesktopModeSupportedOnDisplay(Display display) {
        WindowManager windowManager;
        if (!canEnterDesktopMode()) {
            return false;
        }
        if (!this.enforceDeviceRestrictions) {
            return true;
        }
        if (display.getType() == 1) {
            return this.canInternalDisplayHostDesktops;
        }
        if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue() && (windowManager = this.windowManager) != null) {
            return windowManager.isEligibleForDesktopMode(display.getDisplayId());
        }
        return false;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDeviceEligibleForDesktopMode() {
        if (this.enforceDeviceRestrictions) {
            return this.isDesktopModeSupported;
        }
        return true;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isFreeformEnabled() {
        return this.isFreeformEnabled;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isProjectedMode() {
        return getProjectedModeState().isProjectedMode();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getENFORCE_DEVICE_RESTRICTIONS_SYS_PROP$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getENTER_DESKTOP_BY_DEFAULT_ON_FREEFORM_DISPLAY_SYS_PROP$annotations() {
        }

        public final DesktopState getInstance(Context context) {
            DesktopState desktopState;
            DesktopState desktopState2 = DesktopStateImpl.instance;
            if (desktopState2 != null) {
                return desktopState2;
            }
            synchronized (this) {
                try {
                    if (DesktopStateImpl.instance == null) {
                        DesktopStateImpl.instance = new DesktopStateImpl(context);
                    }
                    desktopState = DesktopStateImpl.instance;
                    desktopState.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return desktopState;
        }

        private Companion() {
        }
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDesktopModeSupportedOnDisplay(int i) {
        Display display;
        DisplayManager displayManager = this.displayManager;
        if (displayManager == null || (display = displayManager.getDisplay(i)) == null) {
            return false;
        }
        return isDesktopModeSupportedOnDisplay(display);
    }
}

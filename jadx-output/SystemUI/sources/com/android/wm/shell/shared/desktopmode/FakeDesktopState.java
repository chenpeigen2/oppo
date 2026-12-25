package com.android.wm.shell.shared.desktopmode;

import android.view.Display;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FakeDesktopState implements DesktopState {
    private boolean canEnterDesktopMode;
    private boolean canShowDesktopExperienceDevOption;
    private boolean canShowDesktopModeDevOption;
    private boolean enableMultipleDesktops;
    private boolean enterDesktopByDefaultOnFreeformDisplay;
    private boolean isDeviceEligibleForDesktopMode;
    private boolean isFreeformEnabled;
    private boolean isProjected;
    private final Map<Integer, Boolean> overrideDesktopModeSupportPerDisplay = new LinkedHashMap();
    private boolean overridesShowAppHandle;
    private boolean shouldShowHomeBehindDesktop;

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

    public final Map<Integer, Boolean> getOverrideDesktopModeSupportPerDisplay() {
        return this.overrideDesktopModeSupportPerDisplay;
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
    public boolean isDesktopModeSupportedOnDisplay(int i) {
        Boolean bool = this.overrideDesktopModeSupportPerDisplay.get(Integer.valueOf(i));
        return bool != null ? bool.booleanValue() : canEnterDesktopMode();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDeviceEligibleForDesktopMode() {
        return this.isDeviceEligibleForDesktopMode;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isFreeformEnabled() {
        return this.isFreeformEnabled;
    }

    public final boolean isProjected() {
        return this.isProjected;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isProjectedMode() {
        return this.isProjected;
    }

    public void setCanEnterDesktopMode(boolean z) {
        this.canEnterDesktopMode = z;
        if (z) {
            setFreeformEnabled(true);
        }
    }

    public void setCanShowDesktopExperienceDevOption(boolean z) {
        this.canShowDesktopExperienceDevOption = z;
    }

    public void setCanShowDesktopModeDevOption(boolean z) {
        this.canShowDesktopModeDevOption = z;
    }

    public void setDeviceEligibleForDesktopMode(boolean z) {
        this.isDeviceEligibleForDesktopMode = z;
    }

    public void setEnableMultipleDesktops(boolean z) {
        this.enableMultipleDesktops = z;
    }

    public void setEnterDesktopByDefaultOnFreeformDisplay(boolean z) {
        this.enterDesktopByDefaultOnFreeformDisplay = z;
    }

    public void setFreeformEnabled(boolean z) {
        this.isFreeformEnabled = z;
    }

    public void setOverridesShowAppHandle(boolean z) {
        this.overridesShowAppHandle = z;
    }

    public final void setProjected(boolean z) {
        this.isProjected = z;
    }

    public void setShouldShowHomeBehindDesktop(boolean z) {
        this.shouldShowHomeBehindDesktop = z;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public boolean isDesktopModeSupportedOnDisplay(Display display) {
        return isDesktopModeSupportedOnDisplay(display.getDisplayId());
    }
}

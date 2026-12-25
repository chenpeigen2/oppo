package com.android.wm.shell.shared.desktopmode;

import android.app.TaskInfo;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FakeDesktopConfig implements DesktopConfig {
    private boolean defaultSetBackground;
    private int maxDeskLimit;
    private int maxTaskLimit;
    private boolean useAppToWebBuildTimeGenericLinks;
    private boolean useDesktopOverrideDensity;
    private int windowDecorPreWarmSize;
    private int windowDecorScvhPoolSize;
    private boolean isVeiledResizeEnabled = true;
    private boolean useRoundedCorners = true;
    private boolean useWindowShadowWhenFocused = true;
    private boolean useWindowShadowWhenUnfocused = true;
    private final Map<Integer, Boolean> overrideSetBackgroundPerTaskId = new LinkedHashMap();
    private int desktopDensityOverride = 284;

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public void dump(PrintWriter printWriter, String str) {
    }

    public final boolean getDefaultSetBackground() {
        return this.defaultSetBackground;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public int getDesktopDensityOverride() {
        return this.desktopDensityOverride;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public int getMaxDeskLimit() {
        return this.maxDeskLimit;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public int getMaxTaskLimit() {
        return this.maxTaskLimit;
    }

    public final Map<Integer, Boolean> getOverrideSetBackgroundPerTaskId() {
        return this.overrideSetBackgroundPerTaskId;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    /* renamed from: getUseAppToWebBuildTimeGenericLinks, reason: merged with bridge method [inline-methods] */
    public boolean useAppToWebBuildTimeGenericLinks() {
        return this.useAppToWebBuildTimeGenericLinks;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    /* renamed from: getUseDesktopOverrideDensity, reason: merged with bridge method [inline-methods] */
    public boolean useDesktopOverrideDensity() {
        return this.useDesktopOverrideDensity;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    /* renamed from: getUseRoundedCorners, reason: merged with bridge method [inline-methods] */
    public boolean useRoundedCorners() {
        return this.useRoundedCorners;
    }

    public final boolean getUseWindowShadowWhenFocused() {
        return this.useWindowShadowWhenFocused;
    }

    public final boolean getUseWindowShadowWhenUnfocused() {
        return this.useWindowShadowWhenUnfocused;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public int getWindowDecorPreWarmSize() {
        return this.windowDecorPreWarmSize;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public int getWindowDecorScvhPoolSize() {
        return this.windowDecorScvhPoolSize;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public boolean isVeiledResizeEnabled() {
        return this.isVeiledResizeEnabled;
    }

    public final void setDefaultSetBackground(boolean z) {
        this.defaultSetBackground = z;
    }

    public void setDesktopDensityOverride(int i) {
        this.desktopDensityOverride = i;
    }

    public void setMaxDeskLimit(int i) {
        this.maxDeskLimit = i;
    }

    public void setMaxTaskLimit(int i) {
        this.maxTaskLimit = i;
    }

    public void setUseAppToWebBuildTimeGenericLinks(boolean z) {
        this.useAppToWebBuildTimeGenericLinks = z;
    }

    public void setUseDesktopOverrideDensity(boolean z) {
        this.useDesktopOverrideDensity = z;
    }

    public void setUseRoundedCorners(boolean z) {
        this.useRoundedCorners = z;
    }

    public final void setUseWindowShadowWhenFocused(boolean z) {
        this.useWindowShadowWhenFocused = z;
    }

    public final void setUseWindowShadowWhenUnfocused(boolean z) {
        this.useWindowShadowWhenUnfocused = z;
    }

    public void setVeiledResizeEnabled(boolean z) {
        this.isVeiledResizeEnabled = z;
    }

    public void setWindowDecorPreWarmSize(int i) {
        this.windowDecorPreWarmSize = i;
    }

    public void setWindowDecorScvhPoolSize(int i) {
        this.windowDecorScvhPoolSize = i;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public boolean shouldSetBackground(TaskInfo taskInfo) {
        Boolean bool = this.overrideSetBackgroundPerTaskId.get(Integer.valueOf(taskInfo.taskId));
        return bool != null ? bool.booleanValue() : this.defaultSetBackground;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public boolean useWindowShadow(boolean z) {
        return z ? this.useWindowShadowWhenFocused : this.useWindowShadowWhenUnfocused;
    }
}

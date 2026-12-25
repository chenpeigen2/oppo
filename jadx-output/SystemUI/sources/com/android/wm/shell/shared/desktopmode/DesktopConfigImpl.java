package com.android.wm.shell.shared.desktopmode;

import android.app.TaskInfo;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemProperties;
import android.util.IndentingPrintWriter;
import com.android.internal.R$integer;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
/* loaded from: classes4.dex */
public final class DesktopConfigImpl implements DesktopConfig {
    private static final int DESKTOP_DENSITY_MAX = 1000;
    private static final int DESKTOP_DENSITY_MIN = 100;
    private static final String MAX_DESK_LIMIT_SYS_PROP = "persist.wm.debug.desktop_max_desk_limit";
    private static final String MAX_TASK_LIMIT_SYS_PROP = "persist.wm.debug.desktop_max_task_limit";
    private static final String TAG = "DesktopConfig";
    private static final int WINDOW_DECOR_PRE_WARM_SIZE = 2;
    private static final String WINDOW_DECOR_PRE_WARM_SIZE_SYS_PROP = "persist.wm.debug.desktop_window_decor_pre_warm_size";
    private final Context context;
    private final int desktopDensityOverride;
    private final DesktopState desktopState;
    private final boolean isVeiledResizeEnabled;
    private final int maxDeskLimit;
    private final int maxTaskLimit;
    private final boolean useAppToWebBuildTimeGenericLinks;
    private final boolean useDesktopOverrideDensity;
    private final boolean useRoundedCorners;
    private final int windowDecorPreWarmSize;
    public static final Companion Companion = new Companion(null);
    private static final boolean USE_WINDOW_SHADOWS = SystemProperties.getBoolean("persist.wm.debug.desktop_use_window_shadows", true);
    private static final boolean USE_WINDOW_SHADOWS_FOCUSED_WINDOW = SystemProperties.getBoolean("persist.wm.debug.desktop_use_window_shadows_focused_window", false);
    private static final boolean DESKTOP_DENSITY_OVERRIDE_ENABLED = SystemProperties.getBoolean("persist.wm.debug.desktop_mode_density_enabled", false);
    private static final int DESKTOP_DENSITY_OVERRIDE = SystemProperties.getInt("persist.wm.debug.desktop_mode_density", 284);

    public DesktopConfigImpl(Context context, DesktopState desktopState) {
        this.context = context;
        this.desktopState = desktopState;
        this.useDesktopOverrideDensity = DESKTOP_DENSITY_OVERRIDE_ENABLED && isValidDesktopDensityOverrideSet();
        this.windowDecorPreWarmSize = SystemProperties.getInt(WINDOW_DECOR_PRE_WARM_SIZE_SYS_PROP, 2);
        this.isVeiledResizeEnabled = SystemProperties.getBoolean("persist.wm.debug.desktop_veiled_resizing", true);
        this.useAppToWebBuildTimeGenericLinks = SystemProperties.getBoolean("persist.wm.debug.use_app_to_web_build_time_generic_links", true);
        this.useRoundedCorners = SystemProperties.getBoolean("persist.wm.debug.desktop_use_rounded_corners", true);
        this.maxTaskLimit = SystemProperties.getInt(MAX_TASK_LIMIT_SYS_PROP, context.getResources().getInteger(R$integer.config_maxDesktopWindowingActiveTasks));
        this.maxDeskLimit = SystemProperties.getInt(MAX_DESK_LIMIT_SYS_PROP, context.getResources().getInteger(R$integer.config_maxDesktopWindowingDesks));
        this.desktopDensityOverride = SystemProperties.getInt("persist.wm.debug.desktop_mode_density", 284);
    }

    private final boolean isValidDesktopDensityOverrideSet() {
        int i = DESKTOP_DENSITY_OVERRIDE;
        return i >= 100 && i <= 1000;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public void dump(PrintWriter printWriter, String str) throws Resources.NotFoundException {
        new IndentingPrintWriter(printWriter, "  ", str).increaseIndent();
        printWriter.println(TAG);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("maxTaskLimit=", getMaxTaskLimit(), printWriter);
        printWriter.print("maxTaskLimit config override=" + this.context.getResources().getInteger(R$integer.config_maxDesktopWindowingActiveTasks));
        SystemProperties.Handle handleFind = SystemProperties.find(MAX_TASK_LIMIT_SYS_PROP);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("maxTaskLimit sysprop=", handleFind != null ? Integer.valueOf(handleFind.getInt(-1)) : "null", printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "showAppHandle config override=", this.desktopState.overridesShowAppHandle());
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

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public int getWindowDecorPreWarmSize() {
        return this.windowDecorPreWarmSize;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public int getWindowDecorScvhPoolSize() {
        if (getMaxTaskLimit() > 0) {
            return getMaxTaskLimit();
        }
        return 0;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public boolean isVeiledResizeEnabled() {
        return this.isVeiledResizeEnabled;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public boolean shouldSetBackground(TaskInfo taskInfo) {
        return taskInfo.isFreeform();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopConfig
    public boolean useWindowShadow(boolean z) {
        if (USE_WINDOW_SHADOWS) {
            return true;
        }
        return z && USE_WINDOW_SHADOWS_FOCUSED_WINDOW;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DesktopConfigImpl(Context context) {
        this(context, DesktopState.Companion.fromContext(context));
    }
}

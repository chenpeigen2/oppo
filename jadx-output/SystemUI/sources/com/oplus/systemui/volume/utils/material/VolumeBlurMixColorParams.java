package com.oplus.systemui.volume.utils.material;

import android.app.ActivityThread;
import android.content.Context;
import android.graphics.Color;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.CrossBackAnimationExt;
import com.oplus.systemui.volume.utils.material.VolumeBlurLightParams;
import com.oplusos.systemui.common.olivelink.AndroidColor;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeBlurMixColorParams {
    public static final String OLIVE_LINK_SERVER_NAME = "VolumeBlurMix";
    private static volatile Context appContext;
    public static volatile boolean changeListenerRegistered;
    private static volatile Function0 mixRefreshAction;
    public static volatile boolean oliveInitialized;
    public static final VolumeBlurMixColorParams INSTANCE = new VolumeBlurMixColorParams();
    private static final Color DEFAULT_BAR_LIGHT_TOP = Color.valueOf(Color.parseColor(CrossBackAnimationExt.BACKGROUND_COLOR_NIGHT));
    private static final Color DEFAULT_BAR_LIGHT_BOTTOM = Color.valueOf(Color.parseColor("#4D595959"));
    private static final Color DEFAULT_BAR_PANEL_FG_LIGHT_TOP = Color.valueOf(Color.parseColor("#19404040"));
    private static final Color DEFAULT_BAR_PANEL_FG_LIGHT_BOTTOM = Color.valueOf(Color.parseColor("#4D737373"));
    private static final Color DEFAULT_BAR_PANEL_FG_DARK_TOP = Color.valueOf(Color.parseColor("#40404040"));
    private static final Color DEFAULT_BAR_PANEL_FG_DARK_BOTTOM = Color.valueOf(Color.parseColor("#667B7B7B"));
    private static final Color DEFAULT_BAR_PANEL_FG_LIGHT_NO_STROKE_TOP = Color.valueOf(Color.parseColor("#80404040"));
    private static final Color DEFAULT_BAR_PANEL_FG_LIGHT_NO_STROKE_BOTTOM = Color.valueOf(Color.parseColor("#B2737373"));
    private static final Color DEFAULT_BAR_PANEL_FG_DARK_NO_STROKE_TOP = Color.valueOf(Color.parseColor("#5A404040"));
    private static final Color DEFAULT_BAR_PANEL_FG_DARK_NO_STROKE_BOTTOM = Color.valueOf(Color.parseColor("#B27B7B7B"));
    private static final Color DEFAULT_SIDE_PROGRESS_TOP = Color.valueOf(Color.parseColor("#80CCCCCC"));
    private static final Color DEFAULT_SIDE_PROGRESS_BOTTOM = Color.valueOf(Color.parseColor("#80A6A6A6"));
    private static final Color DEFAULT_PROGRESS_LIGHT_TOP = Color.valueOf(Color.parseColor("#73E6E6E6"));
    private static final Color DEFAULT_PROGRESS_LIGHT_BOTTOM = Color.valueOf(Color.parseColor("#40CCCCCC"));
    private static final Color DEFAULT_PROGRESS_DARK_TOP = Color.valueOf(Color.parseColor("#7DE6E6E6"));
    private static final Color DEFAULT_PROGRESS_DARK_BOTTOM = Color.valueOf(Color.parseColor("#40CCCCCC"));
    private static final Color DEFAULT_SETTINGS_LIGHT_TOP = Color.valueOf(Color.parseColor("#19404040"));
    private static final Color DEFAULT_SETTINGS_LIGHT_BOTTOM = Color.valueOf(Color.parseColor("#4D737373"));
    private static final Color DEFAULT_SETTINGS_DARK_TOP = Color.valueOf(Color.parseColor("#40404040"));
    private static final Color DEFAULT_SETTINGS_DARK_BOTTOM = Color.valueOf(Color.parseColor("#667B7B7B"));
    private static final Color DEFAULT_SETTINGS_LIGHT_NO_STROKE_TOP = Color.valueOf(Color.parseColor("#80404040"));
    private static final Color DEFAULT_SETTINGS_LIGHT_NO_STROKE_BOTTOM = Color.valueOf(Color.parseColor("#B2737373"));
    private static final Color DEFAULT_SETTINGS_DARK_NO_STROKE_TOP = Color.valueOf(Color.parseColor("#5A404040"));
    private static final Color DEFAULT_SETTINGS_DARK_NO_STROKE_BOTTOM = Color.valueOf(Color.parseColor("#B27B7B7B"));
    private static final Color DEFAULT_PANEL_LIGHT_TOP = Color.valueOf(Color.parseColor("#92000000"));
    private static final Color DEFAULT_PANEL_LIGHT_BOTTOM = Color.valueOf(Color.parseColor("#66999999"));
    private static final Color DEFAULT_PANEL_DARK_TOP = Color.valueOf(Color.parseColor("#A6000000"));
    private static final Color DEFAULT_PANEL_DARK_BOTTOM = Color.valueOf(Color.parseColor("#33999999"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class BarForegroundColors extends OLiveLinkGroup {
        public static final BarForegroundColors INSTANCE;
        private static final AndroidColor bottomLayerLight;
        private static final AndroidColor topLayerLight;

        static {
            BarForegroundColors barForegroundColors = new BarForegroundColors(VolumeBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "01.音量条前色");
            INSTANCE = barForegroundColors;
            topLayerLight = barForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(barForegroundColors.getGroupName(), ":侧边_DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_BAR_LIGHT_TOP);
            bottomLayerLight = barForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(barForegroundColors.getGroupName(), ":侧边_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_BAR_LIGHT_BOTTOM);
        }

        public final AndroidColor getBottomLayerLight() {
            return bottomLayerLight;
        }

        public final AndroidColor getTopLayerLight() {
            return topLayerLight;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BarPanelForegroundColors extends OLiveLinkGroup {
        public static final BarPanelForegroundColors INSTANCE;
        private static final AndroidColor bottomLayerDark;
        private static final AndroidColor bottomLayerLight;
        private static final AndroidColor topLayerDark;
        private static final AndroidColor topLayerLight;

        static {
            BarPanelForegroundColors barPanelForegroundColors = new BarPanelForegroundColors(VolumeBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "03.音量条面板态前色");
            INSTANCE = barPanelForegroundColors;
            topLayerLight = barPanelForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(barPanelForegroundColors.getGroupName(), ":亮色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_BAR_PANEL_FG_LIGHT_TOP);
            bottomLayerLight = barPanelForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(barPanelForegroundColors.getGroupName(), ":亮色_DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_BAR_PANEL_FG_LIGHT_BOTTOM);
            topLayerDark = barPanelForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(barPanelForegroundColors.getGroupName(), ":暗色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_BAR_PANEL_FG_DARK_TOP);
            bottomLayerDark = barPanelForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(barPanelForegroundColors.getGroupName(), ":暗色_DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_BAR_PANEL_FG_DARK_BOTTOM);
        }

        public final AndroidColor getBottomLayerDark() {
            return bottomLayerDark;
        }

        public final AndroidColor getBottomLayerLight() {
            return bottomLayerLight;
        }

        public final AndroidColor getTopLayerDark() {
            return topLayerDark;
        }

        public final AndroidColor getTopLayerLight() {
            return topLayerLight;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public class OLiveLinkGroup {
        private final String groupName;
        private final String serverName;

        public OLiveLinkGroup(String str, String str2) {
            this.serverName = str;
            this.groupName = str2;
        }

        public final AndroidColor color(String str, Color color) {
            return OliveLinkConnector.INSTANCE.color(this.serverName, str, this.groupName, color, "");
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final String getServerName() {
            return this.serverName;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PanelBackgroundColors extends OLiveLinkGroup {
        public static final PanelBackgroundColors INSTANCE;
        private static final AndroidColor bottomLayerDark;
        private static final AndroidColor bottomLayerLight;
        private static final AndroidColor topLayerDark;
        private static final AndroidColor topLayerLight;

        static {
            PanelBackgroundColors panelBackgroundColors = new PanelBackgroundColors(VolumeBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "02.音量面板底色");
            INSTANCE = panelBackgroundColors;
            topLayerLight = panelBackgroundColors.color(Bundler$$ExternalSyntheticOutline0.m(panelBackgroundColors.getGroupName(), ":亮色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_PANEL_LIGHT_TOP);
            bottomLayerLight = panelBackgroundColors.color(Bundler$$ExternalSyntheticOutline0.m(panelBackgroundColors.getGroupName(), ":亮色_OVERLAY"), VolumeBlurMixColorParams.DEFAULT_PANEL_LIGHT_BOTTOM);
            topLayerDark = panelBackgroundColors.color(Bundler$$ExternalSyntheticOutline0.m(panelBackgroundColors.getGroupName(), ":暗色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_PANEL_DARK_TOP);
            bottomLayerDark = panelBackgroundColors.color(Bundler$$ExternalSyntheticOutline0.m(panelBackgroundColors.getGroupName(), ":暗色_OVERLAY"), VolumeBlurMixColorParams.DEFAULT_PANEL_DARK_BOTTOM);
        }

        public final AndroidColor getBottomLayerDark() {
            return bottomLayerDark;
        }

        public final AndroidColor getBottomLayerLight() {
            return bottomLayerLight;
        }

        public final AndroidColor getTopLayerDark() {
            return topLayerDark;
        }

        public final AndroidColor getTopLayerLight() {
            return topLayerLight;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProgressForegroundColors extends OLiveLinkGroup {
        public static final ProgressForegroundColors INSTANCE;
        private static final AndroidColor bottomLayerDark;
        private static final AndroidColor bottomLayerLight;
        private static final AndroidColor topLayerDark;
        private static final AndroidColor topLayerLight;

        static {
            ProgressForegroundColors progressForegroundColors = new ProgressForegroundColors(VolumeBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "07.音量条面板Progress前色");
            INSTANCE = progressForegroundColors;
            topLayerLight = progressForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(progressForegroundColors.getGroupName(), ":亮色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_PROGRESS_LIGHT_TOP);
            bottomLayerLight = progressForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(progressForegroundColors.getGroupName(), ":亮色_DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_PROGRESS_LIGHT_BOTTOM);
            topLayerDark = progressForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(progressForegroundColors.getGroupName(), ":暗色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_PROGRESS_DARK_TOP);
            bottomLayerDark = progressForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(progressForegroundColors.getGroupName(), ":暗色_DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_PROGRESS_DARK_BOTTOM);
        }

        public final AndroidColor getBottomLayerDark() {
            return bottomLayerDark;
        }

        public final AndroidColor getBottomLayerLight() {
            return bottomLayerLight;
        }

        public final AndroidColor getTopLayerDark() {
            return topLayerDark;
        }

        public final AndroidColor getTopLayerLight() {
            return topLayerLight;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsButtonColors extends OLiveLinkGroup {
        public static final SettingsButtonColors INSTANCE;
        private static final AndroidColor bottomLayerDark;
        private static final AndroidColor bottomLayerLight;
        private static final AndroidColor topLayerDark;
        private static final AndroidColor topLayerLight;

        static {
            SettingsButtonColors settingsButtonColors = new SettingsButtonColors(VolumeBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "05.音量设置按钮前色");
            INSTANCE = settingsButtonColors;
            topLayerLight = settingsButtonColors.color(Bundler$$ExternalSyntheticOutline0.m(settingsButtonColors.getGroupName(), ":亮色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_SETTINGS_LIGHT_TOP);
            bottomLayerLight = settingsButtonColors.color(Bundler$$ExternalSyntheticOutline0.m(settingsButtonColors.getGroupName(), ":亮色_DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_SETTINGS_LIGHT_BOTTOM);
            topLayerDark = settingsButtonColors.color(Bundler$$ExternalSyntheticOutline0.m(settingsButtonColors.getGroupName(), ":暗色_LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_SETTINGS_DARK_TOP);
            bottomLayerDark = settingsButtonColors.color(Bundler$$ExternalSyntheticOutline0.m(settingsButtonColors.getGroupName(), ":暗色_DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_SETTINGS_DARK_BOTTOM);
        }

        public final AndroidColor getBottomLayerDark() {
            return bottomLayerDark;
        }

        public final AndroidColor getBottomLayerLight() {
            return bottomLayerLight;
        }

        public final AndroidColor getTopLayerDark() {
            return topLayerDark;
        }

        public final AndroidColor getTopLayerLight() {
            return topLayerLight;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SideProgressForegroundColors extends OLiveLinkGroup {
        public static final SideProgressForegroundColors INSTANCE;
        private static final AndroidColor bottomLayerLight;
        private static final AndroidColor topLayerLight;

        static {
            SideProgressForegroundColors sideProgressForegroundColors = new SideProgressForegroundColors(VolumeBlurMixColorParams.OLIVE_LINK_SERVER_NAME, "04.侧边音量条Progress前色");
            INSTANCE = sideProgressForegroundColors;
            topLayerLight = sideProgressForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(sideProgressForegroundColors.getGroupName(), ":LUMINOSITY"), VolumeBlurMixColorParams.DEFAULT_SIDE_PROGRESS_TOP);
            bottomLayerLight = sideProgressForegroundColors.color(Bundler$$ExternalSyntheticOutline0.m(sideProgressForegroundColors.getGroupName(), ":DODGE_BG"), VolumeBlurMixColorParams.DEFAULT_SIDE_PROGRESS_BOTTOM);
        }

        public final AndroidColor getBottomLayerLight() {
            return bottomLayerLight;
        }

        public final AndroidColor getTopLayerLight() {
            return topLayerLight;
        }
    }

    /* renamed from: $r8$lambda$yZH-u7fNKc6RMSYGtnka5o2ozdY, reason: not valid java name */
    public static Unit m10612$r8$lambda$yZHu7fNKc6RMSYGtnka5o2ozdY() {
        Function0 function0 = mixRefreshAction;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static void ensureParamsRegistered() {
        BarForegroundColors barForegroundColors = BarForegroundColors.INSTANCE;
        barForegroundColors.getTopLayerLight();
        barForegroundColors.getBottomLayerLight();
        BarPanelForegroundColors barPanelForegroundColors = BarPanelForegroundColors.INSTANCE;
        barPanelForegroundColors.getTopLayerLight();
        barPanelForegroundColors.getBottomLayerLight();
        barPanelForegroundColors.getTopLayerDark();
        barPanelForegroundColors.getBottomLayerDark();
        SideProgressForegroundColors sideProgressForegroundColors = SideProgressForegroundColors.INSTANCE;
        sideProgressForegroundColors.getTopLayerLight();
        sideProgressForegroundColors.getBottomLayerLight();
        ProgressForegroundColors progressForegroundColors = ProgressForegroundColors.INSTANCE;
        progressForegroundColors.getTopLayerLight();
        progressForegroundColors.getBottomLayerLight();
        progressForegroundColors.getTopLayerDark();
        progressForegroundColors.getBottomLayerDark();
        SettingsButtonColors settingsButtonColors = SettingsButtonColors.INSTANCE;
        settingsButtonColors.getTopLayerLight();
        settingsButtonColors.getBottomLayerLight();
        settingsButtonColors.getTopLayerDark();
        settingsButtonColors.getBottomLayerDark();
        PanelBackgroundColors panelBackgroundColors = PanelBackgroundColors.INSTANCE;
        panelBackgroundColors.getTopLayerLight();
        panelBackgroundColors.getBottomLayerLight();
        panelBackgroundColors.getTopLayerDark();
        panelBackgroundColors.getBottomLayerDark();
    }

    public static int resolveBarForegroundBottom$default(VolumeBlurMixColorParams volumeBlurMixColorParams) {
        volumeBlurMixColorParams.ensureInitialized();
        return resolveColor(BarForegroundColors.INSTANCE.getBottomLayerLight().get(), DEFAULT_BAR_LIGHT_BOTTOM);
    }

    public static int resolveBarForegroundTop$default(VolumeBlurMixColorParams volumeBlurMixColorParams) {
        volumeBlurMixColorParams.ensureInitialized();
        return resolveColor(BarForegroundColors.INSTANCE.getTopLayerLight().get(), DEFAULT_BAR_LIGHT_TOP);
    }

    public static int resolveColor(Color color, Color color2) {
        int argb = color.toArgb();
        return argb == 0 ? color2.toArgb() : argb;
    }

    public final void bindProcessOliveTuning(Context context, Function0 function0) {
        ensureInitialized(context);
        mixRefreshAction = function0;
        if (changeListenerRegistered) {
            return;
        }
        synchronized (this) {
            if (changeListenerRegistered) {
                return;
            }
            INSTANCE.registerChangeListener(context.getApplicationContext(), new VolumeBlurMixColorParams$$ExternalSyntheticLambda0());
            changeListenerRegistered = true;
        }
    }

    public final void ensureInitialized(Context context) {
        if (oliveInitialized) {
            return;
        }
        synchronized (this) {
            if (oliveInitialized) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            appContext = applicationContext;
            OliveLinkConnector oliveLinkConnector = OliveLinkConnector.INSTANCE;
            applicationContext.getClass();
            oliveLinkConnector.start(applicationContext, OLIVE_LINK_SERVER_NAME);
            INSTANCE.getClass();
            ensureParamsRegistered();
            VolumeBlurLightParams volumeBlurLightParams = VolumeBlurLightParams.INSTANCE;
            VolumeBlurLightParams.SideBarBackgroundStrokeGroup.INSTANCE.createStrokeLineParams();
            oliveInitialized = true;
        }
    }

    public final void registerChangeListener(Object obj, VolumeBlurMixColorParams$$ExternalSyntheticLambda0 volumeBlurMixColorParams$$ExternalSyntheticLambda0) {
        if (obj != null) {
            ensureInitialized((Context) obj);
        } else {
            ensureInitialized();
        }
        BarForegroundColors barForegroundColors = BarForegroundColors.INSTANCE;
        barForegroundColors.getTopLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        barForegroundColors.getBottomLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        BarPanelForegroundColors barPanelForegroundColors = BarPanelForegroundColors.INSTANCE;
        barPanelForegroundColors.getTopLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        barPanelForegroundColors.getBottomLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        barPanelForegroundColors.getTopLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        barPanelForegroundColors.getBottomLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        SideProgressForegroundColors sideProgressForegroundColors = SideProgressForegroundColors.INSTANCE;
        sideProgressForegroundColors.getTopLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        sideProgressForegroundColors.getBottomLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        ProgressForegroundColors progressForegroundColors = ProgressForegroundColors.INSTANCE;
        progressForegroundColors.getTopLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        progressForegroundColors.getBottomLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        progressForegroundColors.getTopLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        progressForegroundColors.getBottomLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        SettingsButtonColors settingsButtonColors = SettingsButtonColors.INSTANCE;
        settingsButtonColors.getTopLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        settingsButtonColors.getBottomLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        settingsButtonColors.getTopLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        settingsButtonColors.getBottomLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        PanelBackgroundColors panelBackgroundColors = PanelBackgroundColors.INSTANCE;
        panelBackgroundColors.getTopLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        panelBackgroundColors.getBottomLayerLight().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        panelBackgroundColors.getTopLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        panelBackgroundColors.getBottomLayerDark().registerChangeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
        VolumeBlurLightParams.registerSideBarBackgroundStrokeListener(obj, volumeBlurMixColorParams$$ExternalSyntheticLambda0);
    }

    public final int resolveBarPanelForegroundBottom(boolean z, boolean z2) {
        ensureInitialized();
        return !z2 ? z ? DEFAULT_BAR_PANEL_FG_DARK_NO_STROKE_BOTTOM.toArgb() : DEFAULT_BAR_PANEL_FG_LIGHT_NO_STROKE_BOTTOM.toArgb() : z ? resolveColor(BarPanelForegroundColors.INSTANCE.getBottomLayerDark().get(), DEFAULT_BAR_PANEL_FG_DARK_BOTTOM) : resolveColor(BarPanelForegroundColors.INSTANCE.getBottomLayerLight().get(), DEFAULT_BAR_PANEL_FG_LIGHT_BOTTOM);
    }

    public final int resolveBarPanelForegroundTop(boolean z, boolean z2) {
        ensureInitialized();
        return !z2 ? z ? DEFAULT_BAR_PANEL_FG_DARK_NO_STROKE_TOP.toArgb() : DEFAULT_BAR_PANEL_FG_LIGHT_NO_STROKE_TOP.toArgb() : z ? resolveColor(BarPanelForegroundColors.INSTANCE.getTopLayerDark().get(), DEFAULT_BAR_PANEL_FG_DARK_TOP) : resolveColor(BarPanelForegroundColors.INSTANCE.getTopLayerLight().get(), DEFAULT_BAR_PANEL_FG_LIGHT_TOP);
    }

    public final int resolvePanelBackgroundBottom(boolean z) {
        ensureInitialized();
        return resolveColor(z ? PanelBackgroundColors.INSTANCE.getBottomLayerDark().get() : PanelBackgroundColors.INSTANCE.getBottomLayerLight().get(), z ? DEFAULT_PANEL_DARK_BOTTOM : DEFAULT_PANEL_LIGHT_BOTTOM);
    }

    public final int resolvePanelBackgroundTop(boolean z) {
        ensureInitialized();
        return resolveColor(z ? PanelBackgroundColors.INSTANCE.getTopLayerDark().get() : PanelBackgroundColors.INSTANCE.getTopLayerLight().get(), z ? DEFAULT_PANEL_DARK_TOP : DEFAULT_PANEL_LIGHT_TOP);
    }

    public final int resolveProgressForegroundBottom(boolean z) {
        ensureInitialized();
        return resolveColor(z ? ProgressForegroundColors.INSTANCE.getBottomLayerDark().get() : ProgressForegroundColors.INSTANCE.getBottomLayerLight().get(), z ? DEFAULT_PROGRESS_DARK_BOTTOM : DEFAULT_PROGRESS_LIGHT_BOTTOM);
    }

    public final int resolveProgressForegroundTop(boolean z) {
        ensureInitialized();
        return resolveColor(z ? ProgressForegroundColors.INSTANCE.getTopLayerDark().get() : ProgressForegroundColors.INSTANCE.getTopLayerLight().get(), z ? DEFAULT_PROGRESS_DARK_TOP : DEFAULT_PROGRESS_LIGHT_TOP);
    }

    public final int resolveSettingsButtonBottom(boolean z, boolean z2) {
        ensureInitialized();
        if (z2) {
            return resolveColor(z ? SettingsButtonColors.INSTANCE.getBottomLayerDark().get() : SettingsButtonColors.INSTANCE.getBottomLayerLight().get(), z ? DEFAULT_SETTINGS_DARK_BOTTOM : DEFAULT_SETTINGS_LIGHT_BOTTOM);
        }
        return z ? DEFAULT_SETTINGS_DARK_NO_STROKE_BOTTOM.toArgb() : DEFAULT_SETTINGS_LIGHT_NO_STROKE_BOTTOM.toArgb();
    }

    public final int resolveSettingsButtonTop(boolean z, boolean z2) {
        ensureInitialized();
        if (z2) {
            return resolveColor(z ? SettingsButtonColors.INSTANCE.getTopLayerDark().get() : SettingsButtonColors.INSTANCE.getTopLayerLight().get(), z ? DEFAULT_SETTINGS_DARK_TOP : DEFAULT_SETTINGS_LIGHT_TOP);
        }
        return z ? DEFAULT_SETTINGS_DARK_NO_STROKE_TOP.toArgb() : DEFAULT_SETTINGS_LIGHT_NO_STROKE_TOP.toArgb();
    }

    public final int resolveSideProgressForegroundBottom() {
        ensureInitialized();
        return resolveColor(SideProgressForegroundColors.INSTANCE.getBottomLayerLight().get(), DEFAULT_SIDE_PROGRESS_BOTTOM);
    }

    public final int resolveSideProgressForegroundTop() {
        ensureInitialized();
        return resolveColor(SideProgressForegroundColors.INSTANCE.getTopLayerLight().get(), DEFAULT_SIDE_PROGRESS_TOP);
    }

    public final void unbindProcessOliveTuning(Function0 function0) {
        if (mixRefreshAction == function0) {
            mixRefreshAction = null;
        }
    }

    public final void ensureInitialized() {
        if (oliveInitialized) {
            return;
        }
        Context contextCurrentApplication = appContext;
        if (contextCurrentApplication == null && (contextCurrentApplication = ActivityThread.currentApplication()) == null) {
            return;
        }
        ensureInitialized(contextCurrentApplication);
    }
}

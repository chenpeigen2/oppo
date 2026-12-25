package com.oplus.systemui.aod.aodclock.constant;

import android.content.Context;
import com.android.systemui.R;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.BrandUtils;
import com.oplusos.systemui.util.OpUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AodConstants {
    public static float getAodClockAlpha() {
        AodFeatureOption.INSTANCE.getClass();
        return AodFeatureOption.isAodIncreaseBrightness ? 0.8f : 0.7f;
    }

    public static float getAodClockImageAlpha() {
        AodFeatureOption.INSTANCE.getClass();
        return AodFeatureOption.isAodIncreaseBrightness ? 0.8f : 0.62f;
    }

    public static int getAodSurfaceTitleId() {
        return R.string.aod_surface_light;
    }

    public static String getDefaultAodFolder(Context context) {
        if (OpUtils.isPacManVersion()) {
            return context.getString(R.string.aod_clock_default_style_pc);
        }
        BrandUtils.INSTANCE.getClass();
        if (BrandUtils.isOneplus) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                return context.getString(R.string.aod_clock_default_style_oneplus);
            }
        }
        return context.getString(R.string.aod_clock_default_style);
    }

    public static int getDefaultAodFolderId(Context context) {
        if (OpUtils.isPacManVersion()) {
            return context.getResources().getInteger(R.integer.aod_clock_default_style_id_pc);
        }
        BrandUtils.INSTANCE.getClass();
        if (BrandUtils.isOneplus) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                return context.getResources().getInteger(R.integer.aod_clock_default_style_id_oneplus);
            }
        }
        return context.getResources().getInteger(R.integer.aod_clock_default_style_id);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getDefaultAodUserEnergySavingSet() {
        /*
            int r0 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
            if (r0 != 0) goto L32
            com.oplusos.systemui.common.util.BrandUtils r0 = com.oplusos.systemui.common.util.BrandUtils.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.util.BrandUtils.isOneplus
            if (r0 == 0) goto L1a
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
            if (r0 != 0) goto L23
        L1a:
            com.oplusos.systemui.common.feature.AodFeatureOption r0 = com.oplusos.systemui.common.feature.AodFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.AodFeatureOption.isAodSwitchDefaultEnabled
            if (r0 == 0) goto L32
        L23:
            com.oplusos.systemui.common.feature.AodFeatureOption r0 = com.oplusos.systemui.common.feature.AodFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.AodFeatureOption.isPreventedScreenBurn()
            if (r0 == 0) goto L30
            r0 = 2
            return r0
        L30:
            r0 = 1
            return r0
        L32:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.constant.AodConstants.getDefaultAodUserEnergySavingSet():int");
    }

    public static String getDefaultCurvedDisplayNotiColor(Context context) {
        BrandUtils.INSTANCE.getClass();
        if (BrandUtils.isOneplus) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                return context.getResources().getString(R.string.oplus_curved_display_style_default_oneplus);
            }
        }
        return context.getResources().getString(R.string.oplus_curved_display_style_default);
    }

    public static int getDefaultCurvedDisplayNotiSwitch(Context context) {
        BrandUtils.INSTANCE.getClass();
        if (BrandUtils.isOneplus) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                return context.getResources().getInteger(R.integer.oplus_curved_display_notification_switch_default_oneplus);
            }
        }
        return context.getResources().getInteger(R.integer.oplus_curved_display_notification_switch_default);
    }

    public static int getPositionStayMinutes() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet()) {
            return 1;
        }
        AodFeatureOption.INSTANCE.getClass();
        return AodFeatureOption.isPreventBurnNewMech() ? 1 : 2;
    }
}

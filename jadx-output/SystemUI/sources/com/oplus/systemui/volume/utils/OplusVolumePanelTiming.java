package com.oplus.systemui.volume.utils;

import android.content.Context;
import com.android.wm.shell.transition.Transitions;
import com.oplus.flashbacksdk.FlashViewsManager;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusVolumePanelTiming {
    public static final OplusVolumePanelTiming INSTANCE = new OplusVolumePanelTiming();

    public static final long getPanelHideDurationMs(Context context, int i) {
        if (i < 1) {
            i = 1;
        }
        int i2 = i - 1;
        if (i2 < 0) {
            i2 = 0;
        }
        return resolvePanelHideItemDurationMs(context, 0) + (i2 * 15);
    }

    public static final int resolveAnimTotalTime(Context context) {
        if (VolumeBlurManager.INSTANCE.isGaussianBlurDisable(context)) {
            return FlashViewsManager.BITMAP_MAX_WIDTH;
        }
        if (!VolumeLayoutUtil.isLandscape(context)) {
            return 900;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet()) {
            return 900;
        }
        if (!FeatureOption.isLargeScreenFolding() || DeviceStateController.getInstance().isFolding()) {
            return Transitions.TRANSIT_DESKTOP_MODE_TYPES;
        }
        return 900;
    }

    public static final long resolveDismissFallbackTimeoutMs(Context context, int i, float f) {
        float fMax = Math.max(VolumeAnimUtil.DURATION_ROW_HIDE, getPanelHideDurationMs(context, i));
        if (f < 1.0f) {
            f = 1.0f;
        }
        return ((long) (fMax * f)) + 200;
    }

    public static final long resolveExpandItemDurationMs(Context context, int i) {
        long jResolveAnimTotalTime = resolveAnimTotalTime(context) - (i * 100);
        if (jResolveAnimTotalTime < 0) {
            return 0L;
        }
        return jResolveAnimTotalTime;
    }

    public static final long resolveInterruptPanelHideDurationMs(Context context, int i, float f) {
        long panelHideDurationMs = (long) (getPanelHideDurationMs(context, i) * f);
        if (panelHideDurationMs < 200) {
            return 200L;
        }
        return panelHideDurationMs;
    }

    public static final long resolvePanelCollapseItemDurationMs(Context context, int i, boolean z, float f) {
        long jResolvePanelHideItemDurationMs = resolvePanelHideItemDurationMs(context, i);
        if (!z) {
            if (jResolvePanelHideItemDurationMs < 0) {
                return 0L;
            }
            return jResolvePanelHideItemDurationMs;
        }
        long j = (long) (jResolvePanelHideItemDurationMs * f);
        if (j < 200) {
            j = 200;
        }
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    public static final long resolvePanelExpandReferenceDurationMs(Context context) {
        return getPanelHideDurationMs(context, 1) + 200;
    }

    public static final long resolvePanelHideItemDurationMs(Context context, int i) {
        return Math.max(100L, ((resolveAnimTotalTime(context) - (i * 100)) * 2) / 3);
    }
}

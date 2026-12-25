package com.oplus.systemui.volume.utils.material;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurChainLog;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeBlurCaptureRegionManager {
    public static boolean hasLastDriverRegion;
    public static final VolumeBlurCaptureRegionManager INSTANCE = new VolumeBlurCaptureRegionManager();
    private static final Rect lastDriverRegion = new Rect();
    private static final int[] scratchLoc = new int[2];

    public static void applyChildRegion(Rect rect, View view) {
        ViewBlurProxy viewBlurProxy;
        if (!(view instanceof OplusVolumeSeekBar)) {
            AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(view.getBackground());
            viewBlurProxy = autoBlurDrawableFindPlatformAutoBlurDrawable != null ? autoBlurDrawableFindPlatformAutoBlurDrawable.getViewBlurProxy() : null;
            if (viewBlurProxy == null || shouldSkipWrite(viewBlurProxy, rect, false)) {
                return;
            }
            writeRegion(viewBlurProxy, rect, view, ZoomDCSManager.CLOSE_BUTTON);
            return;
        }
        OplusVolumeSeekBar oplusVolumeSeekBar = (OplusVolumeSeekBar) view;
        AutoBlurDrawable autoBlurDrawableFindPlatformAutoBlurDrawable2 = OplusVolumeBlurDrawableFinder.findPlatformAutoBlurDrawable(oplusVolumeSeekBar.getBackground());
        ViewBlurProxy viewBlurProxy2 = autoBlurDrawableFindPlatformAutoBlurDrawable2 != null ? autoBlurDrawableFindPlatformAutoBlurDrawable2.getViewBlurProxy() : null;
        if (viewBlurProxy2 != null && !shouldSkipWrite(viewBlurProxy2, rect, false)) {
            writeRegion(viewBlurProxy2, rect, oplusVolumeSeekBar, "seekbar");
        }
        AutoBlurDrawable autoBlurDrawable = oplusVolumeSeekBar.mProgressBlurDrawable;
        viewBlurProxy = autoBlurDrawable != null ? autoBlurDrawable.getViewBlurProxy() : null;
        if (viewBlurProxy == null || shouldSkipWrite(viewBlurProxy, rect, false)) {
            return;
        }
        writeRegion(viewBlurProxy, rect, oplusVolumeSeekBar, GradientCircularProgressIndicator.STATE_PROGRESS);
    }

    public static void clearLastRegion() {
        hasLastDriverRegion = false;
        lastDriverRegion.setEmpty();
    }

    public static boolean shouldSkipWrite(ViewBlurProxy viewBlurProxy, Rect rect, boolean z) {
        Rect captureRegion = viewBlurProxy.getBlurConfig().getCaptureRegion();
        if (captureRegion != null && captureRegion.equals(rect)) {
            return true;
        }
        if (rect.isEmpty()) {
            return false;
        }
        if (z && hasLastDriverRegion) {
            captureRegion = lastDriverRegion;
        }
        return captureRegion != null && Math.abs(captureRegion.left - rect.left) <= 80 && Math.abs(captureRegion.top - rect.top) <= 80 && Math.abs(captureRegion.right - rect.right) <= 80 && Math.abs(captureRegion.bottom - rect.bottom) <= 80;
    }

    public static void writeRegion(ViewBlurProxy viewBlurProxy, Rect rect, View view, String str) {
        Drawable background;
        Rect captureRegion = viewBlurProxy.getBlurConfig().getCaptureRegion();
        viewBlurProxy.getBlurConfig().setCaptureRegion(new Rect(rect));
        viewBlurProxy.applyBlurConfig();
        VolumeBgBlurChainLog.Phase phase = VolumeBgBlurChainLog.Phase.USE;
        String strM = DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("role=", str, " from=", VolumeBgBlurChainLog.describeRegion(captureRegion), " to="), VolumeBgBlurChainLog.describeRegion(rect), " ");
        if (str.equals(GradientCircularProgressIndicator.STATE_PROGRESS)) {
            background = null;
            OplusVolumeSeekBar oplusVolumeSeekBar = view instanceof OplusVolumeSeekBar ? (OplusVolumeSeekBar) view : null;
            if (oplusVolumeSeekBar != null) {
                background = oplusVolumeSeekBar.mProgressBlurDrawable;
            }
        } else {
            background = view.getBackground();
        }
        VolumeBgBlurChainLog.log(phase, "OverlayBlurCapture.writeRegion", view, VolumeBgBlurChainLog.SURFACE_CAPTURE, strM, background);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyCaptureRegionUpdate(android.view.View r12, boolean r13, java.util.List<? extends android.view.View> r14, java.util.List<? extends android.view.View> r15) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.utils.material.VolumeBlurCaptureRegionManager.applyCaptureRegionUpdate(android.view.View, boolean, java.util.List, java.util.List):void");
    }
}

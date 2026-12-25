package com.android.systemui;

import android.os.Trace;
import com.android.systemui.ScreenDecorations;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenDecorations f$0;

    public /* synthetic */ ScreenDecorations$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScreenDecorations screenDecorations = this.f$0;
        switch (i) {
            case 0:
                int i2 = screenDecorations.mFaceScanningViewId;
                if (screenDecorations.getOverlayView(i2) != null) {
                    screenDecorations.updateOverlayProviderViews(new Integer[]{Integer.valueOf(i2)});
                    break;
                } else {
                    screenDecorations.setupDecorations();
                    break;
                }
            case 1:
                boolean z = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
                Trace.beginSection("ScreenDecorations#onConfigurationChanged");
                screenDecorations.mContext.getDisplay().getDisplayInfo(screenDecorations.mDisplayInfo);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "ScreenDecorations", "onConfigChanged, mDisplaySize:" + screenDecorations.mDisplaySize.x + "," + screenDecorations.mDisplaySize.y + ", mDisplayInfo:" + screenDecorations.mDisplayInfo.getNaturalWidth() + ", " + screenDecorations.mDisplayInfo.getNaturalHeight());
                }
                if (!ScreenDecorations.displaySizeChanged(screenDecorations.mDisplaySize, screenDecorations.mDisplayInfo)) {
                    int i3 = screenDecorations.mRotation;
                    screenDecorations.mPendingConfigChange = false;
                    screenDecorations.updateConfiguration();
                    int i4 = screenDecorations.mRotation;
                    if (i3 != i4) {
                        screenDecorations.mLogger.logRotationChanged(i3, i4);
                    }
                    screenDecorations.setupDecorations();
                    if (screenDecorations.mOverlays != null) {
                        screenDecorations.updateLayoutParams();
                    }
                    Trace.endSection();
                    break;
                } else {
                    screenDecorations.mPendingManualConfigUpdate = true;
                    break;
                }
            case 2:
                boolean z2 = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
                screenDecorations.startOnScreenDecorationsThread();
                break;
            case 3:
                boolean z3 = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
                screenDecorations.removeAllOverlays();
                screenDecorations.removeHwcOverlay();
                screenDecorations.startOnScreenDecorationsThread();
                ScreenDecorations.AnonymousClass4 anonymousClass4 = screenDecorations.mColorInversionSetting;
                screenDecorations.updateColorInversion(anonymousClass4 != null ? anonymousClass4.getValue() : 0);
                break;
            default:
                boolean z4 = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
                screenDecorations.removeAllOverlays();
                screenDecorations.removeHwcOverlay();
                screenDecorations.setupDecorations();
                break;
        }
    }
}

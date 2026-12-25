package com.android.systemui;

import android.os.Trace;
import android.view.View;
import com.android.systemui.decor.OverlayWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenDecorations f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ScreenDecorations$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScreenDecorations screenDecorations = this.f$0;
                View view = (View) this.f$1;
                if (screenDecorations.mOverlays != null && screenDecorations.shouldOptimizeVisibility()) {
                    Trace.beginSection("ScreenDecorations#updateOverlayWindowVisibilityIfViewExists");
                    for (OverlayWindow overlayWindow : screenDecorations.mOverlays) {
                        if (overlayWindow != null && overlayWindow.getView(view.getId()) != null) {
                            overlayWindow.getRootView().setVisibility(screenDecorations.getWindowVisibility(overlayWindow, true));
                            Trace.endSection();
                            break;
                        }
                    }
                    Trace.endSection();
                    break;
                }
                break;
            default:
                ScreenDecorations screenDecorations2 = this.f$0;
                FaceScanningOverlay faceScanningOverlay = (FaceScanningOverlay) this.f$1;
                boolean z = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
                Trace.beginSection("ScreenDecorations#hideOverlayRunnable");
                screenDecorations2.updateOverlayWindowVisibilityIfViewExists(faceScanningOverlay.findViewById(screenDecorations2.mFaceScanningViewId));
                Trace.endSection();
                break;
        }
    }
}

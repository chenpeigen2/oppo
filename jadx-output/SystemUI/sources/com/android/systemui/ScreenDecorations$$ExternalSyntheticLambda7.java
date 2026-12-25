package com.android.systemui;

import com.android.systemui.ScreenDecorations;
import com.android.systemui.decor.ScreenDecorCommand;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenDecorations f$0;
    public /* synthetic */ ScreenDecorCommand f$1;

    public /* synthetic */ ScreenDecorations$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScreenDecorations screenDecorations = this.f$0;
                ScreenDecorCommand screenDecorCommand = this.f$1;
                ScreenDecorHwcLayer screenDecorHwcLayer = screenDecorations.mScreenDecorHwcLayer;
                if (screenDecorHwcLayer != null) {
                    screenDecorHwcLayer.setDebugColor(screenDecorCommand.getColor().intValue());
                }
                ScreenDecorations.AnonymousClass4 anonymousClass4 = screenDecorations.mColorInversionSetting;
                screenDecorations.updateColorInversion(anonymousClass4 != null ? anonymousClass4.getValue() : 0);
                break;
            default:
                ScreenDecorations screenDecorations2 = this.f$0;
                ScreenDecorCommand screenDecorCommand2 = this.f$1;
                boolean z = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
                int iIntValue = screenDecorCommand2.getFaceAuthScreen().intValue();
                ScreenDecorations.DisplayCutoutView displayCutoutView = (ScreenDecorations.DisplayCutoutView) screenDecorations2.getOverlayView(screenDecorations2.mFaceScanningViewId);
                if (displayCutoutView != null) {
                    displayCutoutView.setDebug(true);
                    screenDecorations2.mCameraListener.debugFaceAuth(iIntValue);
                    break;
                }
                break;
        }
    }
}

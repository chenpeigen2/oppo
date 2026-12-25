package com.android.systemui.accessibility;

import android.graphics.Rect;
import com.android.systemui.accessibility.MagnificationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowMagnificationController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WindowMagnificationController windowMagnificationController = this.f$0;
        switch (i) {
            case 0:
                WindowMagnifierCallback windowMagnifierCallback = windowMagnificationController.mWindowMagnifierCallback;
                int i2 = windowMagnificationController.mDisplayId;
                Rect rect = windowMagnificationController.mSourceBounds;
                MagnificationConnectionImpl magnificationConnectionImpl = ((MagnificationImpl.AnonymousClass3) windowMagnifierCallback).this$0.mMagnificationConnectionImpl;
                if (magnificationConnectionImpl != null) {
                    magnificationConnectionImpl.onSourceBoundsChanged(i2, rect);
                    break;
                }
                break;
            case 1:
                if (windowMagnificationController.updateSystemGestureInsetsTop()) {
                    windowMagnificationController.updateSysUIState(false);
                    break;
                }
                break;
            case 2:
                if (windowMagnificationController.isActivated()) {
                    windowMagnificationController.mMirrorView.setStateDescription(windowMagnificationController.formatStateDescription(windowMagnificationController.mScale));
                    break;
                }
                break;
            case 3:
                windowMagnificationController.applyTouchableRegion();
                break;
            default:
                windowMagnificationController.maybeRepositionButton();
                break;
        }
    }
}

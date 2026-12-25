package com.android.systemui.accessibility;

import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationController$$ExternalSyntheticLambda2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowMagnificationController f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.$r8$classId;
        WindowMagnificationController windowMagnificationController = this.f$0;
        switch (i9) {
            case 0:
                View view2 = windowMagnificationController.mMirrorView;
                WindowMagnificationController$$ExternalSyntheticLambda0 windowMagnificationController$$ExternalSyntheticLambda0 = new WindowMagnificationController$$ExternalSyntheticLambda0(3);
                windowMagnificationController$$ExternalSyntheticLambda0.f$0 = windowMagnificationController;
                VarHandle.storeStoreFence();
                view2.post(windowMagnificationController$$ExternalSyntheticLambda0);
                break;
            default:
                if (!windowMagnificationController.mHandler.hasCallbacks(windowMagnificationController.mMirrorViewRunnable)) {
                    windowMagnificationController.mHandler.post(windowMagnificationController.mMirrorViewRunnable);
                    break;
                }
                break;
        }
    }
}

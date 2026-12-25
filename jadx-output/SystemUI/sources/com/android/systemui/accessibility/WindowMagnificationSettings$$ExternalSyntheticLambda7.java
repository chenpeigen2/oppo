package com.android.systemui.accessibility;

import android.view.Choreographer;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda7 implements Choreographer.FrameCallback {
    public /* synthetic */ WindowMagnificationSettings f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        WindowManager.LayoutParams layoutParams = windowMagnificationSettings.mParams;
        layoutParams.x += i;
        layoutParams.y += i2;
        windowMagnificationSettings.updateButtonViewLayoutIfNeeded();
    }
}

package com.android.systemui;

import android.util.Log;
import android.view.ViewTreeObserver;
import com.android.systemui.ScreenDecorations;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScreenDecorations$DisplayCutoutView$$ExternalSyntheticLambda0 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ ScreenDecorations.DisplayCutoutView f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        ScreenDecorations.DisplayCutoutView displayCutoutView = this.f$0;
        Log.i("ScreenDecorations", ScreenDecorations.getWindowTitleByPos(this.f$1) + " drawn in rot " + displayCutoutView.mRotation);
    }
}

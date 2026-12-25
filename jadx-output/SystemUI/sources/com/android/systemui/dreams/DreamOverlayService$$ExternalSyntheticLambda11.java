package com.android.systemui.dreams;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ DreamOverlayService f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DreamOverlayService dreamOverlayService = this.f$0;
        String str = this.f$1;
        Runnable runnable = this.f$2;
        if (!dreamOverlayService.mStarted || dreamOverlayService.mEnded) {
            Log.d("DreamOverlayService", "could not execute when not dreaming:".concat(str));
        } else {
            runnable.run();
        }
    }
}

package com.android.systemui.dreams;

import android.view.WindowManager;
import com.android.systemui.dreams.DreamOverlayService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda1 implements DreamOverlayService.ResetHandler.Callback {
    public /* synthetic */ DreamOverlayService f$0;
    public /* synthetic */ WindowManager.LayoutParams f$1;

    @Override // com.android.systemui.dreams.DreamOverlayService.ResetHandler.Callback
    public final void onComplete() {
        DreamOverlayService dreamOverlayService = this.f$0;
        WindowManager.LayoutParams layoutParams = this.f$1;
        boolean z = DreamOverlayService.DEBUG;
        dreamOverlayService.onStartDream(layoutParams);
    }
}

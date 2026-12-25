package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayService$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DreamOverlayService.AnonymousClass1 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DreamOverlayService.AnonymousClass1 anonymousClass1 = this.f$0;
        boolean z = this.f$1;
        DreamOverlayService dreamOverlayService = anonymousClass1.this$0;
        if (dreamOverlayService.mShadeExpanded == z) {
            return;
        }
        dreamOverlayService.mShadeExpanded = z;
        dreamOverlayService.updateLifecycleStateLocked();
        dreamOverlayService.updateGestureBlockingLocked();
    }
}

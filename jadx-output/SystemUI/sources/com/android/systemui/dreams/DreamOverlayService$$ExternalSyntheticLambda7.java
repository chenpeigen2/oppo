package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayService;
import com.android.systemui.scene.shared.model.Overlays;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DreamOverlayService dreamOverlayService = (DreamOverlayService) this.f$0;
                Set set = (Set) this.f$1;
                boolean z = DreamOverlayService.DEBUG;
                boolean zContains = set.contains(Overlays.Bouncer);
                if (dreamOverlayService.mBouncerShowing != zContains) {
                    dreamOverlayService.mBouncerShowing = zContains;
                    dreamOverlayService.updateLifecycleStateLocked();
                    dreamOverlayService.updateGestureBlockingLocked();
                    break;
                }
                break;
            default:
                DreamOverlayService.AnonymousClass2 anonymousClass2 = (DreamOverlayService.AnonymousClass2) this.f$0;
                Boolean bool = (Boolean) this.f$1;
                if (anonymousClass2.this$0.mCommunalVisible != bool.booleanValue()) {
                    anonymousClass2.this$0.mCommunalVisible = bool.booleanValue();
                    anonymousClass2.this$0.updateLifecycleStateLocked();
                    break;
                }
                break;
        }
    }
}

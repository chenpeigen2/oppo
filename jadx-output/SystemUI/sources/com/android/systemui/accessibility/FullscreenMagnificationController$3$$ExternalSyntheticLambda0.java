package com.android.systemui.accessibility;

import com.android.systemui.accessibility.FullscreenMagnificationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FullscreenMagnificationController$3$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FullscreenMagnificationController$3$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenMagnificationController.AnonymousClass3 anonymousClass3 = (FullscreenMagnificationController.AnonymousClass3) this.f$0;
        switch (i) {
            case 0:
                if (anonymousClass3.this$0.getState() == 2) {
                    anonymousClass3.this$0.setState(3);
                    break;
                }
                break;
            default:
                if (anonymousClass3.this$0.getState() == 1) {
                    anonymousClass3.this$0.cleanUpBorder();
                    break;
                }
                break;
        }
    }
}

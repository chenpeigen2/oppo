package com.oplus.systemui.keyguard.clockstyle;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardStyleClockControllerImpl$screenObserver$1 this$0;

    public /* synthetic */ KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                View keyguardViewRoot = this.this$0.getKeyguardViewRoot();
                if (keyguardViewRoot != null) {
                    keyguardViewRoot.setVisibility(4);
                    break;
                }
                break;
            default:
                View keyguardViewRoot2 = this.this$0.getKeyguardViewRoot();
                if (keyguardViewRoot2 != null) {
                    keyguardViewRoot2.setVisibility(0);
                    break;
                }
                break;
        }
    }
}

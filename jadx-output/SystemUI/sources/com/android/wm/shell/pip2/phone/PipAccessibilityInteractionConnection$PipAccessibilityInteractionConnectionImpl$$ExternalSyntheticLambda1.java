package com.android.wm.shell.pip2.phone;

import android.graphics.Region;
import android.os.Bundle;
import android.view.MagnificationSpec;
import android.view.accessibility.IAccessibilityInteractionConnectionCallback;
import com.android.wm.shell.pip2.phone.PipAccessibilityInteractionConnection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipAccessibilityInteractionConnection$PipAccessibilityInteractionConnectionImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipAccessibilityInteractionConnection.PipAccessibilityInteractionConnectionImpl f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Region f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ IAccessibilityInteractionConnectionCallback f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ long f$8;
    public /* synthetic */ MagnificationSpec f$9;

    public /* synthetic */ PipAccessibilityInteractionConnection$PipAccessibilityInteractionConnectionImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$findAccessibilityNodeInfosByViewId$1(this.f$1, (String) this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9);
                break;
            case 1:
                this.f$0.lambda$findAccessibilityNodeInfosByText$2(this.f$1, (String) this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9);
                break;
            default:
                this.f$0.lambda$findAccessibilityNodeInfoByAccessibilityId$0(this.f$1, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, (Bundle) this.f$2);
                break;
        }
    }
}

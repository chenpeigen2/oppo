package com.oplus.sysuiinlineview.host.view;

import android.os.Bundle;
import android.view.SurfaceControlViewHost;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SysUiInlineHostView f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.onInlineViewCreate((SurfaceControlViewHost.SurfacePackage) this.f$1);
                break;
            default:
                this.f$0.onInlineViewRequest((Bundle) this.f$1);
                break;
        }
    }
}

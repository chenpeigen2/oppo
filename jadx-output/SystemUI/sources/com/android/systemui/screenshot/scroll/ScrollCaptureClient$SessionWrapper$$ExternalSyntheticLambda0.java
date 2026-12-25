package com.android.systemui.screenshot.scroll;

import com.android.systemui.screenshot.scroll.ScrollCaptureClient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollCaptureClient.SessionWrapper f$0;

    public /* synthetic */ ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScrollCaptureClient.SessionWrapper sessionWrapper = this.f$0;
        switch (i) {
            case 0:
                sessionWrapper.lambda$start$0();
                break;
            default:
                sessionWrapper.lambda$requestTile$1();
                break;
        }
    }
}

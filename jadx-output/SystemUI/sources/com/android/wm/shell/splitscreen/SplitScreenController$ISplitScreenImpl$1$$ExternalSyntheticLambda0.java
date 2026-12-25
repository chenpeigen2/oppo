package com.android.wm.shell.splitscreen;

import com.android.wm.shell.common.SingleInstanceRemoteListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$1$$ExternalSyntheticLambda0 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        ((ISplitScreenListener) obj).onTaskStageChanged(this.f$0, this.f$1, this.f$2);
    }
}

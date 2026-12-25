package com.android.wm.shell.transition;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.shared.IHomeTransitionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HomeTransitionObserver$$ExternalSyntheticLambda3 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        HomeTransitionObserver.lambda$notifyHomeVisibilityChanged$2(this.f$0, this.f$1, this.f$2, this.f$3, (IHomeTransitionListener) obj);
    }
}

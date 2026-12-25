package com.android.wm.shell.transition;

import android.view.InsetsState;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.shared.IHomeTransitionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HomeTransitionObserver$1$$ExternalSyntheticLambda0 implements SingleInstanceRemoteListener.RemoteCall {
    public /* synthetic */ InsetsState f$0;

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        ((IHomeTransitionListener) obj).onDisplayInsetsChanged(this.f$0);
    }
}

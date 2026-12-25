package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.pip.IPipAnimationListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipController$IPipImpl$1$$ExternalSyntheticLambda1 implements SingleInstanceRemoteListener.RemoteCall {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PipController$IPipImpl$1$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        IPipAnimationListener iPipAnimationListener = (IPipAnimationListener) obj;
        switch (this.$r8$classId) {
            case 0:
                iPipAnimationListener.onExpandPip();
                break;
            default:
                iPipAnimationListener.onPipAnimationStarted();
                break;
        }
    }
}

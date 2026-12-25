package com.android.wm.shell.pip2.phone;

import android.app.RemoteAction;
import java.util.StringJoiner;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTaskListener$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ StringJoiner f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PipTaskListener.lambda$logRemoteActions$2(this.f$0, (RemoteAction) obj);
    }
}

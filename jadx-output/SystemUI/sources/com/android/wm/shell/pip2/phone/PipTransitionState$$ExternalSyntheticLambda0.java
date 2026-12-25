package com.android.wm.shell.pip2.phone;

import android.os.Bundle;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipTransitionState$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Bundle f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((PipTransitionState.PipTransitionStateChangedListener) obj).onPipTransitionStateChanged(this.f$0, this.f$1, this.f$2);
    }
}

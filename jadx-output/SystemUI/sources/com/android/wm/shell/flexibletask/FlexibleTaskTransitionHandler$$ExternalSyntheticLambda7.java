package com.android.wm.shell.flexibletask;

import android.window.TransitionInfo;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda7 implements BiConsumer {
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.handleCalAnimLayerZOrder((TransitionInfo.Change) obj, ((Integer) obj2).intValue());
    }
}

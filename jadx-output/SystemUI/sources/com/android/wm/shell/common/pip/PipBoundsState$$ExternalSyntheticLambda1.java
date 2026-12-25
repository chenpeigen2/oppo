package com.android.wm.shell.common.pip;

import android.graphics.Rect;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipBoundsState$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ Rect f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PipBoundsState.lambda$setBounds$1(this.f$0, (Consumer) obj, (Executor) obj2);
    }
}

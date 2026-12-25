package com.android.wm.shell.sysui;

import android.graphics.Rect;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ShellController$$ExternalSyntheticLambda3 implements BiConsumer {
    public /* synthetic */ ShellController f$0;
    public /* synthetic */ Rect f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.lambda$onImeBoundsChanged$1(this.f$1, (DisplayImeChangeListener) obj, (Executor) obj2);
    }
}

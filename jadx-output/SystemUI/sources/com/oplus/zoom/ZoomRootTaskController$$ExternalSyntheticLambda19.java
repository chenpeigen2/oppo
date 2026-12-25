package com.oplus.zoom;

import android.content.res.Configuration;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomRootTaskController$$ExternalSyntheticLambda19 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Configuration f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((ZoomRootTaskManager) obj).onDisplayChanged(this.f$0, this.f$1, this.f$2);
    }
}

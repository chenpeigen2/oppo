package com.android.wm.shell.splitscreen;

import android.graphics.Rect;
import com.android.wm.shell.common.TouchInterceptLayer;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda35 implements Consumer {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ StageTaskListener f$1;
    public /* synthetic */ StageTaskListener f$2;
    public /* synthetic */ TouchInterceptLayer f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$switchSplitPosition$7(this.f$1, this.f$2, this.f$3, (Rect) obj);
    }
}

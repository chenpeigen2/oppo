package com.android.systemui;

import android.graphics.Point;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ ScreenDecorations f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.onFaceSensorLocationChanged((Point) obj);
    }
}

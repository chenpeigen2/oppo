package com.android.systemui.ambient.touch;

import android.view.GestureDetector;
import com.android.systemui.ambient.touch.TouchMonitor;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$4$$ExternalSyntheticLambda10 implements Function {
    public /* synthetic */ TouchMonitor.Evaluator f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(this.f$0.evaluate((GestureDetector.OnGestureListener) obj));
    }
}

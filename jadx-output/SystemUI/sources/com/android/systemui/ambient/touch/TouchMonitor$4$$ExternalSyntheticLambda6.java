package com.android.systemui.ambient.touch;

import android.view.GestureDetector;
import com.android.systemui.ambient.touch.TouchMonitor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$4$$ExternalSyntheticLambda6 implements Function {
    public /* synthetic */ TouchMonitor.Evaluator f$0;
    public /* synthetic */ Set f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        TouchMonitor.Evaluator evaluator = this.f$0;
        Set set = this.f$1;
        TouchMonitor.TouchSessionImpl touchSessionImpl = (TouchMonitor.TouchSessionImpl) obj;
        Stream<GestureDetector.OnGestureListener> stream = touchSessionImpl.getGestureListeners().stream();
        TouchMonitor$4$$ExternalSyntheticLambda10 touchMonitor$4$$ExternalSyntheticLambda10 = new TouchMonitor$4$$ExternalSyntheticLambda10();
        touchMonitor$4$$ExternalSyntheticLambda10.f$0 = evaluator;
        VarHandle.storeStoreFence();
        boolean zAnyMatch = stream.map(touchMonitor$4$$ExternalSyntheticLambda10).anyMatch(new TouchMonitor$4$$ExternalSyntheticLambda7(1));
        if (zAnyMatch) {
            set.add(touchSessionImpl);
        }
        return Boolean.valueOf(zAnyMatch);
    }
}

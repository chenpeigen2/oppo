package com.android.systemui.ambient.touch;

import com.android.systemui.ambient.touch.TouchMonitor;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda7 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TouchMonitor$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((TouchMonitor.TouchSessionImpl) obj).hashCode());
            case 1:
                return ((Integer) obj).toString();
            case 2:
                return ((TouchMonitor.TouchSessionImpl) obj).getEventListeners();
            case 3:
                return ((Collection) obj).stream();
            default:
                return ((TouchMonitor.TouchSessionImpl) obj).getGestureListeners();
        }
    }
}

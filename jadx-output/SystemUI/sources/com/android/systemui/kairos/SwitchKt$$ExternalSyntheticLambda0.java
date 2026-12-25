package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SwitchKt$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SwitchKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj3).intValue();
                return (EventsImpl) EventsKt.getInit((Events) obj2).connect((EvalScope) obj);
            case 1:
                ((Integer) obj3).intValue();
                return (EventsImpl) EventsKt.getInit((Events) obj2).connect((EvalScope) obj);
            default:
                return MapsKt__MapsKt.plus((Map) obj2, (Map) obj3);
        }
    }
}

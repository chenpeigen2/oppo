package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.NoScope;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EventsKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function3 function3 = this.f$0;
        Lazy lazy = (Lazy) obj;
        switch (i) {
        }
        return function3.invoke(NoScope.INSTANCE, lazy.getValue(), obj2);
    }
}

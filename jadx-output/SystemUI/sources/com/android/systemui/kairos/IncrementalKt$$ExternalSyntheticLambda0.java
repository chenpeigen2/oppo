package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.InitScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class IncrementalKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Incremental f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Incremental incremental = this.f$0;
        InitScope initScope = (InitScope) obj;
        switch (i) {
            case 0:
                return ((IncrementalImpl) incremental.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(initScope)).getPatches();
            default:
                return (IncrementalImpl) incremental.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(initScope);
        }
    }
}

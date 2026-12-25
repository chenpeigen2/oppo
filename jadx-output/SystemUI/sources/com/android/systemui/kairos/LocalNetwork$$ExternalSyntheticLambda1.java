package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LocalNetwork$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LocalNetwork$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((Function1) obj2).invoke((EvalScope) obj);
            case 1:
                return ((BuildScope) obj).applySpec((Function1) obj2);
            default:
                Job.Key key = Job.Key;
                ((Job) obj2).cancel(null);
                return Unit.INSTANCE;
        }
    }
}

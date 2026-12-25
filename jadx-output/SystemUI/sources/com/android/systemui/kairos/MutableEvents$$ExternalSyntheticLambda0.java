package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MutableEvents$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AtomicReference f$0;

    public /* synthetic */ MutableEvents$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AtomicReference atomicReference = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        switch (i) {
            case 0:
                int i2 = MutableEvents.$r8$clinit;
                if (!atomicReference.compareAndSet(null, evalScope.getNetwork())) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Network mismatch");
                    break;
                } else {
                    break;
                }
            default:
                int i3 = MutableEvents.$r8$clinit;
                if (!atomicReference.compareAndSet(evalScope.getNetwork(), null)) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Network mismatch");
                    break;
                } else {
                    break;
                }
        }
        return null;
    }
}

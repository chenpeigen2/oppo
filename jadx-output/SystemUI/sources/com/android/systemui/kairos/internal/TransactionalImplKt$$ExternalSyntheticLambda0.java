package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.TransactionalImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TransactionalImplKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EvalScope f$0;
    public /* synthetic */ TransactionalImpl.Impl f$1;

    public /* synthetic */ TransactionalImplKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = this.f$0;
                TransactionalImpl.Impl impl = this.f$1;
                TransactionalImplKt$$ExternalSyntheticLambda0 transactionalImplKt$$ExternalSyntheticLambda0 = new TransactionalImplKt$$ExternalSyntheticLambda0(1);
                transactionalImplKt$$ExternalSyntheticLambda0.f$1 = impl;
                transactionalImplKt$$ExternalSyntheticLambda0.f$0 = evalScope;
                VarHandle.storeStoreFence();
                return evalScope.deferAsync(transactionalImplKt$$ExternalSyntheticLambda0);
            default:
                TransactionalImpl.Impl impl2 = this.f$1;
                return impl2.getBlock().invoke(this.f$0);
        }
    }
}

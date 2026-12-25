package com.android.systemui.kairos;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateScopeKt$$ExternalSyntheticLambda37 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.invoke((TransactionScope) obj, this.f$1);
            case 1:
                return this.f$0.invoke((StateScope) obj, this.f$1);
            case 2:
                return this.f$0.invoke((StateScope) obj, this.f$1);
            case 3:
                return this.f$0.invoke((StateScope) obj, this.f$1);
            case 4:
                return (State) this.f$0.invoke((TransactionScope) obj, this.f$1);
            default:
                return this.f$0.invoke((StateScope) obj, this.f$1);
        }
    }
}

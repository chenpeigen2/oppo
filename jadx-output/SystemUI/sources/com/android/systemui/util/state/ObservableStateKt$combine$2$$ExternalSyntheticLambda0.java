package com.android.systemui.util.state;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ObservableStateKt$combine$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ ObservableState f$2;
    public /* synthetic */ ObservableState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.invoke(this.f$1.invoke(obj, this.f$2.getValue(), this.f$3.getValue()));
                break;
            case 1:
                this.f$0.invoke(this.f$1.invoke(this.f$2.getValue(), obj, this.f$3.getValue()));
                break;
            default:
                this.f$0.invoke(this.f$1.invoke(this.f$2.getValue(), this.f$3.getValue(), obj));
                break;
        }
        return Unit.INSTANCE;
    }
}

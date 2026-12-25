package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AbstractClickableNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AbstractClickableNode f$0;

    public /* synthetic */ AbstractClickableNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AbstractClickableNode abstractClickableNode = this.f$0;
        switch (i) {
            case 0:
                return AbstractClickableNode.$r8$lambda$0NYE0E6SUj_qhL0H2zRlte2VELs(abstractClickableNode);
            default:
                abstractClickableNode.onClick.invoke();
                return Boolean.TRUE;
        }
    }
}

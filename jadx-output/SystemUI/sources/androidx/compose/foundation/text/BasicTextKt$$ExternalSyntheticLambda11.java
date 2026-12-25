package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextLinkScope f$0;

    public /* synthetic */ BasicTextKt$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextLinkScope textLinkScope = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(textLinkScope != null ? ((Boolean) textLinkScope.getShouldMeasureLinks().invoke()).booleanValue() : false);
            default:
                return Boolean.valueOf(textLinkScope != null ? ((Boolean) textLinkScope.getShouldMeasureLinks().invoke()).booleanValue() : false);
        }
    }
}

package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldScrollerPosition f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextFieldScrollerPosition textFieldScrollerPosition = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(textFieldScrollerPosition.getOffset() < textFieldScrollerPosition.getMaximum());
            default:
                return Boolean.valueOf(textFieldScrollerPosition.getOffset() > 0.0f);
        }
    }
}

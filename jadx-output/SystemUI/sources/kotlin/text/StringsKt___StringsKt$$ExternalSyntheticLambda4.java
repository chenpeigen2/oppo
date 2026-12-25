package kotlin.text;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class StringsKt___StringsKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ CharSequence f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        CharSequence charSequence = this.f$1;
        Function1 function1 = this.f$2;
        int iIntValue = ((Integer) obj).intValue();
        int length = i + iIntValue;
        if (length < 0 || length > charSequence.length()) {
            length = charSequence.length();
        }
        return function1.invoke(charSequence.subSequence(iIntValue, length));
    }
}

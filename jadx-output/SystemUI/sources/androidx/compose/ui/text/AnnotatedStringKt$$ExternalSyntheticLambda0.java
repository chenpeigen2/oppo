package androidx.compose.ui.text;

import androidx.compose.ui.text.intl.LocaleList;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnnotatedStringKt$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LocaleList f$0;

    public /* synthetic */ AnnotatedStringKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        LocaleList localeList = this.f$0;
        String str = (String) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        switch (i) {
            case 0:
                return iIntValue == 0 ? StringKt.decapitalize(str.substring(iIntValue, iIntValue2), localeList) : str.substring(iIntValue, iIntValue2);
            case 1:
                return iIntValue == 0 ? StringKt.capitalize(str.substring(iIntValue, iIntValue2), localeList) : str.substring(iIntValue, iIntValue2);
            case 2:
                return StringKt.toUpperCase(str.substring(iIntValue, iIntValue2), localeList);
            default:
                return StringKt.toLowerCase(str.substring(iIntValue, iIntValue2), localeList);
        }
    }
}

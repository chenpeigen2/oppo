package androidx.compose.ui.text;

import androidx.collection.MutableIntIntMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class JvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ AnnotatedString f$2;
    public /* synthetic */ MutableIntIntMap f$3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        Function3 function3 = this.f$1;
        AnnotatedString annotatedString = this.f$2;
        MutableIntIntMap mutableIntIntMap = this.f$3;
        List list = (List) obj;
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        ?? r1 = ((String) ref$ObjectRef.element) + ((String) function3.invoke(annotatedString.getText(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
        ref$ObjectRef.element = r1;
        mutableIntIntMap.set(iIntValue2, r1.length());
        return Unit.INSTANCE;
    }
}

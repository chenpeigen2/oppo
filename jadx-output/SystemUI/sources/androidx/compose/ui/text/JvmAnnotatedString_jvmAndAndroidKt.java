package androidx.compose.ui.text;

import androidx.collection.IntIntMapKt;
import androidx.collection.MutableIntIntMap;
import androidx.compose.ui.text.AnnotatedString;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class JvmAnnotatedString_jvmAndAndroidKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final AnnotatedString transform(AnnotatedString annotatedString, Function3 function3) {
        ArrayList arrayList;
        TreeSet treeSetSortedSetOf = SetsKt__SetsJVMKt.sortedSetOf(0, Integer.valueOf(annotatedString.getText().length()));
        List<AnnotatedString.Range> annotations$ui_text = annotatedString.getAnnotations$ui_text();
        if (annotations$ui_text != null) {
            int size = annotations$ui_text.size();
            for (int i = 0; i < size; i++) {
                AnnotatedString.Range range = annotations$ui_text.get(i);
                treeSetSortedSetOf.add(Integer.valueOf(range.getStart()));
                treeSetSortedSetOf.add(Integer.valueOf(range.getEnd()));
            }
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "";
        MutableIntIntMap mutableIntIntMapMutableIntIntMapOf = IntIntMapKt.mutableIntIntMapOf();
        mutableIntIntMapMutableIntIntMapOf.set(0, 0);
        JvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0 jvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0 = new JvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0();
        jvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
        jvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0.f$1 = function3;
        jvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0.f$2 = annotatedString;
        jvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0.f$3 = mutableIntIntMapMutableIntIntMapOf;
        VarHandle.storeStoreFence();
        CollectionsKt___CollectionsKt.windowed(treeSetSortedSetOf, 2, 1, false, jvmAnnotatedString_jvmAndAndroidKt$$ExternalSyntheticLambda0);
        List<AnnotatedString.Range> annotations$ui_text2 = annotatedString.getAnnotations$ui_text();
        if (annotations$ui_text2 != null) {
            arrayList = new ArrayList(annotations$ui_text2.size());
            int size2 = annotations$ui_text2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                AnnotatedString.Range range2 = annotations$ui_text2.get(i2);
                arrayList.add(new AnnotatedString.Range(range2.getItem(), mutableIntIntMapMutableIntIntMapOf.get(range2.getStart()), mutableIntIntMapMutableIntIntMapOf.get(range2.getEnd())));
            }
        } else {
            arrayList = null;
        }
        return new AnnotatedString(arrayList, (String) ref$ObjectRef.element);
    }
}

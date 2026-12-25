package kotlin.collections;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CollectionsKt___CollectionsKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        ((Integer) obj).intValue();
        throw new IndexOutOfBoundsException(TransferableContent$Source$$ExternalSyntheticOutline0.m("Collection doesn't contain element at index ", i, '.'));
    }
}

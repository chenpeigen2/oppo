package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ SelectionRegistrar f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Long l = (Long) obj2;
        if (SelectionRegistrarKt.hasSelection(this.f$0, l.longValue())) {
            return l;
        }
        return null;
    }
}

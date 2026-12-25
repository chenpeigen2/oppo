package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.text.AnnotatedString;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnnotatedStringResolveInlineContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AnnotatedString f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnnotatedString annotatedString = this.f$0;
        List list = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        AnnotatedStringResolveInlineContentKt.InlineChildren(annotatedString, list, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}

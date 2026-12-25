package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ Object[] f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextLinkScope textLinkScope = this.f$0;
        Object[] objArr = this.f$1;
        Function1 function1 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        textLinkScope.StyleAnnotation(objArr, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}

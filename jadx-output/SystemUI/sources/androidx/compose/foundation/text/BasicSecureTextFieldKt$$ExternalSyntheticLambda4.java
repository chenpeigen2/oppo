package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicSecureTextFieldKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Function2 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        BasicSecureTextFieldKt.DisableCutCopy(this.f$0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(7));
        return Unit.INSTANCE;
    }
}

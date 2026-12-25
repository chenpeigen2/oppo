package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CompositionLocalKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ CompositionLocalKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ProvidedValue providedValue = (ProvidedValue) this.f$0;
                Function2 function2 = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                CompositionLocalKt.CompositionLocalProvider(providedValue, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                ProvidedValue[] providedValueArr = (ProvidedValue[]) this.f$0;
                Function2 function22 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                CompositionLocalKt.CompositionLocalProvider(providedValueArr, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                CompositionLocalContext compositionLocalContext = (CompositionLocalContext) this.f$0;
                Function2 function23 = this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).intValue();
                CompositionLocalKt.CompositionLocalProvider(compositionLocalContext, function23, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}

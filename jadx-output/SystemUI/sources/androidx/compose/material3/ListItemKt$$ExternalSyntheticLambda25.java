package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda25 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long f$0;
    public /* synthetic */ TypographyKeyTokens f$1;
    public /* synthetic */ Function2 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                ListItemKt.m1451ProvideTextStyleFromToken3JVO9M(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ListItemKt.m1447ContentDecorator3JVO9M(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ListItemKt.m1450OverlineDecorator3JVO9M(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            default:
                ((Integer) obj2).getClass();
                ListItemKt.m1452SupportingDecorator3JVO9M(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
        }
        return Unit.INSTANCE;
    }
}

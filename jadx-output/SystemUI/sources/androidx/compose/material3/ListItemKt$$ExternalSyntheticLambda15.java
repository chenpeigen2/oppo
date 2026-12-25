package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambda;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda15 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;

    public /* synthetic */ ListItemKt$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ComposableLambda composableLambda = (ComposableLambda) this.f$0;
                ComposableLambda composableLambda2 = (ComposableLambda) this.f$1;
                ComposableLambda composableLambda3 = (ComposableLambda) this.f$2;
                ComposableLambda composableLambda4 = (ComposableLambda) this.f$3;
                ComposableLambda composableLambda5 = (ComposableLambda) this.f$4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1192488737, iIntValue, -1, "androidx.compose.material3.ListItem.<anonymous> (ListItem.kt:213)");
                    }
                    ListItemKt.ListItemLayout(composableLambda, composableLambda2, composableLambda3, composableLambda4, composableLambda5, composer, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                ListItemKt.ListItemLayout((Function2) this.f$0, (Function2) this.f$1, (Function2) this.f$2, (Function2) this.f$3, (Function2) this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(385));
                break;
            default:
                ((Integer) obj2).getClass();
                ListItemKt.CollectInteractionsAsState((InteractionSource) this.f$0, (MutableState) this.f$1, (MutableState) this.f$2, (MutableState) this.f$3, (MutableState) this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(28081));
                break;
        }
        return Unit.INSTANCE;
    }
}

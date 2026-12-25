package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda9 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FiniteAnimationSpec f$0;

    public /* synthetic */ MenuKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        FiniteAnimationSpec finiteAnimationSpec = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (i) {
            case 0:
                composer.startReplaceGroup(-745957716);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-745957716, iIntValue, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:1057)");
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(2839488);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2839488, iIntValue, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:1062)");
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                break;
        }
        return finiteAnimationSpec;
    }
}

package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda18 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SearchBarColors f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ MutableInteractionSource f$10;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    public /* synthetic */ SearchBarKt$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SearchBarColors searchBarColors = this.f$0;
                String str = this.f$1;
                Function1 function1 = this.f$2;
                Function1 function12 = this.f$3;
                boolean z = this.f$4;
                Function1 function13 = this.f$5;
                boolean z2 = this.f$6;
                Function2 function2 = this.f$7;
                Function2 function22 = this.f$8;
                Function2 function23 = this.f$9;
                MutableInteractionSource mutableInteractionSource = this.f$10;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1597173218, iIntValue, -1, "androidx.compose.material3.SearchBar.<anonymous> (SearchBar.kt:2896)");
                    }
                    SearchBarDefaults.INSTANCE.InputField(str, function1, function12, z, function13, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), z2, function2, function22, function23, searchBarColors.getInputFieldColors(), mutableInteractionSource, composer, 196608, 384, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                SearchBarColors searchBarColors2 = this.f$0;
                String str2 = this.f$1;
                Function1 function14 = this.f$2;
                Function1 function15 = this.f$3;
                boolean z3 = this.f$4;
                Function1 function16 = this.f$5;
                boolean z4 = this.f$6;
                Function2 function24 = this.f$7;
                Function2 function25 = this.f$8;
                Function2 function26 = this.f$9;
                MutableInteractionSource mutableInteractionSource2 = this.f$10;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1275782414, iIntValue2, -1, "androidx.compose.material3.DockedSearchBar.<anonymous> (SearchBar.kt:2985)");
                    }
                    SearchBarDefaults.INSTANCE.InputField(str2, function14, function15, z3, function16, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), z4, function24, function25, function26, searchBarColors2.getInputFieldColors(), mutableInteractionSource2, composer2, 196608, 384, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

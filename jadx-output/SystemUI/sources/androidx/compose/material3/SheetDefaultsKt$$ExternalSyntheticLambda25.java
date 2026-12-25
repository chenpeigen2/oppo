package androidx.compose.material3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda25 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SheetState sheetState = this.f$0;
                Function0 function0 = this.f$1;
                if (!sheetState.isVisible()) {
                    function0.invoke();
                }
                break;
            default:
                SheetState sheetState2 = this.f$0;
                Function0 function02 = this.f$1;
                if (!sheetState2.isVisible()) {
                    function02.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

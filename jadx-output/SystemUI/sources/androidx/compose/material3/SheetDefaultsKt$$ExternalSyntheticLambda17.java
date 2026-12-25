package androidx.compose.material3;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda17 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ SheetDefaultsKt$$ExternalSyntheticLambda17(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SheetState sheetState = this.f$0;
                CoroutineScope coroutineScope = this.f$1;
                Function0 function0 = (Function0) this.f$2;
                if (((Boolean) sheetState.getConfirmValueChange$material3().invoke(SheetValue.Hidden)).booleanValue()) {
                    Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new SheetDefaultsKt$BottomSheetImpl$animateToDismiss$1$1$1(sheetState, null), 3);
                    SheetDefaultsKt$$ExternalSyntheticLambda25 sheetDefaultsKt$$ExternalSyntheticLambda25 = new SheetDefaultsKt$$ExternalSyntheticLambda25(1);
                    sheetDefaultsKt$$ExternalSyntheticLambda25.f$0 = sheetState;
                    sheetDefaultsKt$$ExternalSyntheticLambda25.f$1 = function0;
                    VarHandle.storeStoreFence();
                    jobLaunch$default.invokeOnCompletion(sheetDefaultsKt$$ExternalSyntheticLambda25);
                }
                return Unit.INSTANCE;
            case 1:
                SheetState sheetState2 = this.f$0;
                Function0 function02 = (Function0) this.f$2;
                CoroutineScope coroutineScope2 = this.f$1;
                int iOrdinal = sheetState2.getCurrentValue().ordinal();
                if (iOrdinal == 1) {
                    function02.invoke();
                } else if (iOrdinal != 2) {
                    BuildersKt.launch$default(coroutineScope2, null, null, new SheetDefaultsKt$BottomSheetImpl$6$1$1$1$2(sheetState2, null), 3);
                } else {
                    BuildersKt.launch$default(coroutineScope2, null, null, new SheetDefaultsKt$BottomSheetImpl$6$1$1$1$1(sheetState2, null), 3);
                }
                return Unit.INSTANCE;
            default:
                SheetState sheetState3 = this.f$0;
                CoroutineScope coroutineScope3 = this.f$1;
                SheetState sheetState4 = (SheetState) this.f$2;
                if (((Boolean) sheetState3.getConfirmValueChange$material3().invoke(SheetValue.Expanded)).booleanValue()) {
                    BuildersKt.launch$default(coroutineScope3, null, null, new SheetDefaultsKt$BottomSheetImpl$6$1$2$1$1$2$1(sheetState4, null), 3);
                }
                return Boolean.TRUE;
        }
    }
}

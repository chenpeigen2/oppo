package androidx.compose.material3;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Function0 f$2;

    public /* synthetic */ ModalBottomSheetKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SheetState sheetState = this.f$0;
                CoroutineScope coroutineScope = this.f$1;
                Function0 function0 = this.f$2;
                if (((Boolean) sheetState.getConfirmValueChange$material3().invoke(SheetValue.Hidden)).booleanValue()) {
                    Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1(sheetState, null), 3);
                    ModalBottomSheetKt$$ExternalSyntheticLambda6 modalBottomSheetKt$$ExternalSyntheticLambda6 = new ModalBottomSheetKt$$ExternalSyntheticLambda6();
                    modalBottomSheetKt$$ExternalSyntheticLambda6.f$0 = sheetState;
                    modalBottomSheetKt$$ExternalSyntheticLambda6.f$1 = function0;
                    VarHandle.storeStoreFence();
                    jobLaunch$default.invokeOnCompletion(modalBottomSheetKt$$ExternalSyntheticLambda6);
                }
                break;
            default:
                SheetState sheetState2 = this.f$0;
                CoroutineScope coroutineScope2 = this.f$1;
                Function0 function02 = this.f$2;
                if (sheetState2.getCurrentValue() == SheetValue.Expanded && sheetState2.getHasPartiallyExpandedState()) {
                    BuildersKt.launch$default(coroutineScope2, null, null, new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(sheetState2, null), 3);
                } else {
                    Job jobLaunch$default2 = BuildersKt.launch$default(coroutineScope2, null, null, new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$2(sheetState2, null), 3);
                    ModalBottomSheetKt$$ExternalSyntheticLambda7 modalBottomSheetKt$$ExternalSyntheticLambda7 = new ModalBottomSheetKt$$ExternalSyntheticLambda7();
                    modalBottomSheetKt$$ExternalSyntheticLambda7.f$0 = function02;
                    VarHandle.storeStoreFence();
                    jobLaunch$default2.invokeOnCompletion(modalBottomSheetKt$$ExternalSyntheticLambda7);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

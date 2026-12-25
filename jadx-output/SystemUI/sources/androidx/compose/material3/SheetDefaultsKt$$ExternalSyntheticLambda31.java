package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda31 implements Function0 {
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SheetState sheetState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        if (((Boolean) sheetState.getConfirmValueChange$material3().invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
            BuildersKt.launch$default(coroutineScope, null, null, new SheetDefaultsKt$BottomSheetImpl$6$1$2$1$1$3$1(sheetState, null), 3);
        }
        return Boolean.TRUE;
    }
}

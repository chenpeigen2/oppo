package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda27 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SheetState f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ CoroutineScope f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        SheetState sheetState = this.f$1;
        String str = this.f$2;
        String str2 = this.f$3;
        String str3 = this.f$4;
        Function0 function0 = this.f$5;
        CoroutineScope coroutineScope = this.f$6;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (z) {
            SheetDefaultsKt$$ExternalSyntheticLambda29 sheetDefaultsKt$$ExternalSyntheticLambda29 = new SheetDefaultsKt$$ExternalSyntheticLambda29();
            sheetDefaultsKt$$ExternalSyntheticLambda29.f$0 = function0;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.dismiss(semanticsPropertyReceiver, str, sheetDefaultsKt$$ExternalSyntheticLambda29);
            if (sheetState.getCurrentValue() == SheetValue.PartiallyExpanded) {
                SheetDefaultsKt$$ExternalSyntheticLambda17 sheetDefaultsKt$$ExternalSyntheticLambda17 = new SheetDefaultsKt$$ExternalSyntheticLambda17(2);
                sheetDefaultsKt$$ExternalSyntheticLambda17.f$0 = sheetState;
                sheetDefaultsKt$$ExternalSyntheticLambda17.f$1 = coroutineScope;
                sheetDefaultsKt$$ExternalSyntheticLambda17.f$2 = sheetState;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.expand(semanticsPropertyReceiver, str2, sheetDefaultsKt$$ExternalSyntheticLambda17);
            } else if (sheetState.getHasPartiallyExpandedState()) {
                SheetDefaultsKt$$ExternalSyntheticLambda31 sheetDefaultsKt$$ExternalSyntheticLambda31 = new SheetDefaultsKt$$ExternalSyntheticLambda31();
                sheetDefaultsKt$$ExternalSyntheticLambda31.f$0 = sheetState;
                sheetDefaultsKt$$ExternalSyntheticLambda31.f$1 = coroutineScope;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.collapse(semanticsPropertyReceiver, str3, sheetDefaultsKt$$ExternalSyntheticLambda31);
            }
        }
        return Unit.INSTANCE;
    }
}

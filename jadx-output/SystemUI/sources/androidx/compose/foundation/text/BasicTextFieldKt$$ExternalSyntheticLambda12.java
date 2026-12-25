package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.layout.Placeable;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BasicTextFieldKt$BasicTextField$lambda$12$0$$inlined$onDispose$1 basicTextFieldKt$BasicTextField$lambda$12$0$$inlined$onDispose$1 = new BasicTextFieldKt$BasicTextField$lambda$12$0$$inlined$onDispose$1();
                basicTextFieldKt$BasicTextField$lambda$12$0$$inlined$onDispose$1.$textFieldSelectionState$inlined = (TextFieldSelectionState) obj2;
                VarHandle.storeStoreFence();
                return basicTextFieldKt$BasicTextField$lambda$12$0$$inlined$onDispose$1;
            default:
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, (Placeable) obj2, 0, 0, 0.0f, 4, null);
                return Unit.INSTANCE;
        }
    }
}

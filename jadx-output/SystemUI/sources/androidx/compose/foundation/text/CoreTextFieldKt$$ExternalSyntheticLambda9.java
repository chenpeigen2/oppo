package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CoreTextFieldKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                CoreTextFieldKt$CoreTextField$lambda$17$0$$inlined$onDispose$1 coreTextFieldKt$CoreTextField$lambda$17$0$$inlined$onDispose$1 = new CoreTextFieldKt$CoreTextField$lambda$17$0$$inlined$onDispose$1();
                coreTextFieldKt$CoreTextField$lambda$17$0$$inlined$onDispose$1.$manager$inlined = (TextFieldSelectionManager) obj2;
                VarHandle.storeStoreFence();
                break;
            case 1:
                ((TextFieldSelectionManager) obj2).showSelectionToolbar$foundation();
                break;
            default:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                TextLayoutResultProxy layoutResult = ((LegacyTextFieldState) obj2).getLayoutResult();
                if (layoutResult != null) {
                    layoutResult.setDecorationBoxCoordinates(layoutCoordinates);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

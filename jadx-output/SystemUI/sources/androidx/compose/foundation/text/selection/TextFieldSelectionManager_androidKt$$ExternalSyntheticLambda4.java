package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        char c = 1;
        switch (this.$r8$classId) {
            case 0:
                Density density = (Density) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                Modifier.Companion companion = Modifier.Companion;
                TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda8 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda8 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda8();
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda8.f$0 = (Function0) obj;
                VarHandle.storeStoreFence();
                TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4(c == true ? 1 : 0);
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4.f$0 = density;
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4.f$1 = mutableState;
                VarHandle.storeStoreFence();
                break;
            case 1:
                Density density2 = (Density) this.f$0;
                DpSize dpSize = (DpSize) obj;
                ((MutableState) this.f$1).setValue(IntSize.m4573boximpl((density2.mo233roundToPx0680j_4(DpSize.m4542getWidthD9Ej5fM(dpSize.packedValue)) << 32) | (density2.mo233roundToPx0680j_4(DpSize.m4540getHeightD9Ej5fM(dpSize.packedValue)) & 4294967295L)));
                break;
            default:
                Function0 function0 = (Function0) this.f$0;
                Function0 function02 = (Function0) this.f$1;
                TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
                function0.invoke();
                if (function02 != null ? ((Boolean) function02.invoke()).booleanValue() : true) {
                    textContextMenuSession.close();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

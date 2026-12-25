package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ TextFieldSelectionState f$2;
    public /* synthetic */ TextToolbarState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        Function0 function02 = this.f$1;
        TextFieldSelectionState textFieldSelectionState = this.f$2;
        TextToolbarState textToolbarState = this.f$3;
        TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
        function0.invoke();
        if (function02 != null ? ((Boolean) function02.invoke()).booleanValue() : true) {
            textContextMenuSession.close();
        }
        textFieldSelectionState.updateTextToolbarState(textToolbarState);
        return Unit.INSTANCE;
    }
}

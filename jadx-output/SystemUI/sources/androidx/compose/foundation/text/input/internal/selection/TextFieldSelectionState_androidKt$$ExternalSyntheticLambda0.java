package androidx.compose.foundation.text.input.internal.selection;

import android.content.Context;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors;
import androidx.compose.foundation.text.selection.PlatformSelectionBehaviors_androidKt;
import androidx.compose.ui.text.TextRange;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionState_androidKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TextFieldSelectionState f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldSelectionState textFieldSelectionState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Context context = (Context) obj2;
        boolean editable$foundation = textFieldSelectionState.getEditable$foundation();
        CharSequence text = textFieldSelectionState.getTextFieldState$foundation().getVisualText().getText();
        TextRange textRangeM4211boximpl = TextRange.m4211boximpl(textFieldSelectionState.getTextFieldState$foundation().getVisualText().m813getSelectiond9O1mEE());
        PlatformSelectionBehaviors platformSelectionBehaviors$foundation = textFieldSelectionState.getPlatformSelectionBehaviors$foundation();
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda1 textFieldSelectionState_androidKt$$ExternalSyntheticLambda1 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda1();
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda1.f$0 = textFieldSelectionState;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda1.f$1 = coroutineScope;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda1.f$2 = context;
        VarHandle.storeStoreFence();
        PlatformSelectionBehaviors_androidKt.m972addPlatformTextContextMenuItems71BSaZU((TextContextMenuBuilderScope) obj, context, editable$foundation, text, textRangeM4211boximpl, platformSelectionBehaviors$foundation, textFieldSelectionState_androidKt$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }
}

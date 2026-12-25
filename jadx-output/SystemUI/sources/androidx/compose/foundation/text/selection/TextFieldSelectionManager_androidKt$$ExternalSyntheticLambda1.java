package androidx.compose.foundation.text.selection;

import android.content.Context;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ TextFieldSelectionManager f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
        Context context = (Context) obj2;
        boolean editable = textFieldSelectionManager.getEditable();
        AnnotatedString transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation();
        TextRange textRangeM4211boximpl = null;
        String text = transformedText$foundation != null ? transformedText$foundation.getText() : null;
        TextRange textRangeM1017getLatestSelectionMzsxiRA$foundation = textFieldSelectionManager.m1017getLatestSelectionMzsxiRA$foundation();
        if (textRangeM1017getLatestSelectionMzsxiRA$foundation != null) {
            long j = textRangeM1017getLatestSelectionMzsxiRA$foundation.packedValue;
            OffsetMapping offsetMapping$foundation = textFieldSelectionManager.getOffsetMapping$foundation();
            textRangeM4211boximpl = TextRange.m4211boximpl(TextRangeKt.TextRange(offsetMapping$foundation.originalToTransformed((int) (j >> 32)), offsetMapping$foundation.originalToTransformed((int) (j & 4294967295L))));
        }
        PlatformSelectionBehaviors platformSelectionBehaviors$foundation = textFieldSelectionManager.getPlatformSelectionBehaviors$foundation();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2();
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2.f$0 = textFieldSelectionManager;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2.f$1 = coroutineScope;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2.f$2 = context;
        VarHandle.storeStoreFence();
        PlatformSelectionBehaviors_androidKt.m972addPlatformTextContextMenuItems71BSaZU(textContextMenuBuilderScope, context, editable, text, textRangeM4211boximpl, platformSelectionBehaviors$foundation, textFieldSelectionManager_androidKt$$ExternalSyntheticLambda2);
        return Unit.INSTANCE;
    }
}

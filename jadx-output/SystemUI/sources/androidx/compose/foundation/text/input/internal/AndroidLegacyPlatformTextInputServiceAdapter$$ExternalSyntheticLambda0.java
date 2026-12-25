package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TextFieldValue f$0;
    public /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter f$1;
    public /* synthetic */ ImeOptions f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextFieldValue textFieldValue = this.f$0;
        AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = this.f$1;
        ((LegacyTextInputMethodRequest) obj).startInput(textFieldValue, androidLegacyPlatformTextInputServiceAdapter.getTextInputModifierNode(), this.f$2, this.f$3, this.f$4);
        return Unit.INSTANCE;
    }
}

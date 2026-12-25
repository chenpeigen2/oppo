package androidx.compose.foundation.text;

import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDelegate$Companion$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TextDelegate f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextDelegate textDelegate = this.f$0;
        return IntSize.m4573boximpl(TextFieldDelegateKt.computeSizeForDefaultText(textDelegate.getStyle(), textDelegate.getDensity(), textDelegate.getFontFamilyResolver(), TextFieldDelegateKt.EmptyTextReplacement, 1));
    }
}

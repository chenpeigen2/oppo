package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ AnnotatedString f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnnotatedString annotatedStringApplyAnnotators$foundation;
        TextLinkScope textLinkScope = this.f$0;
        return (textLinkScope == null || (annotatedStringApplyAnnotators$foundation = textLinkScope.applyAnnotators$foundation()) == null) ? this.f$1 : annotatedStringApplyAnnotators$foundation;
    }
}

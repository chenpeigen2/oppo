package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.style.StyleOuterNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.text.TextStyle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextStyleProviderNodeKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ TextStyle f$2;

    /* JADX WARN: Type inference failed for: r3v5, types: [T, androidx.compose.ui.text.TextStyle] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        int i = this.f$1;
        TextStyle textStyle = this.f$2;
        TraversableNode traversableNode = (TraversableNode) obj;
        if (traversableNode instanceof StyleOuterNode) {
            ref$ObjectRef.element = ((StyleOuterNode) traversableNode).mo671computeInheritedTextStyleBLjeIk(i, textStyle);
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}

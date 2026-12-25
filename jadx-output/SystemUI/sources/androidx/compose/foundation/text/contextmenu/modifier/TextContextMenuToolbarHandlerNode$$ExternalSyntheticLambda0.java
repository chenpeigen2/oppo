package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TextContextMenuToolbarHandlerNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode = this.f$0;
        return textContextMenuToolbarHandlerNode.isAttached ? TextContextMenuModifierKt.collectTextContextMenuData(textContextMenuToolbarHandlerNode) : TextContextMenuData.Companion.getEmpty();
    }
}

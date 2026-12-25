package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class ContextMenuAreaKt$$ExternalSyntheticOutline0 {
    public static Function2 m(ComposeUiNode.Companion companion, Composer composer, Integer num, Composer composer2) {
        Updater.m2602setimpl(composer, num, companion.getSetCompositeKeyHash());
        Updater.m2601reconcileimpl(composer2, companion.getApplyOnDeactivatedNodeAssertion());
        return companion.getSetModifier();
    }
}

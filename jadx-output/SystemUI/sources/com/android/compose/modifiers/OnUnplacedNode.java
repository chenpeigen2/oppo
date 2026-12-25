package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.UnplacedAwareModifierNode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OnUnplacedNode extends Modifier.Node implements UnplacedAwareModifierNode {
    private Function0 callback;

    public OnUnplacedNode(Function0 function0) {
        this.callback = function0;
    }

    public final Function0 getCallback() {
        return this.callback;
    }

    @Override // androidx.compose.ui.node.UnplacedAwareModifierNode
    public final void onUnplaced() {
        this.callback.invoke();
    }

    public final void setCallback(Function0 function0) {
        this.callback = function0;
    }
}

package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.node.DelegatableNode;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutHelperIndication implements IndicationNodeFactory {
    private final InteractionsConfig interactionsConfig;

    public ShortcutHelperIndication(InteractionsConfig interactionsConfig) {
        this.interactionsConfig = interactionsConfig;
    }

    public final ShortcutHelperIndication copy(InteractionsConfig interactionsConfig) {
        return new ShortcutHelperIndication(interactionsConfig);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public DelegatableNode create(InteractionSource interactionSource) {
        return new ShortcutHelperInteractionsNode(interactionSource, this.interactionsConfig);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShortcutHelperIndication) && Intrinsics.areEqual(this.interactionsConfig, ((ShortcutHelperIndication) obj).interactionsConfig);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final int hashCode() {
        return this.interactionsConfig.hashCode();
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory, androidx.compose.foundation.Indication
    @Deprecated
    public /* bridge */ /* synthetic */ IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer, int i) {
        return super.rememberUpdatedInstance(interactionSource, composer, i);
    }

    public String toString() {
        return "ShortcutHelperIndication(interactionsConfig=" + this.interactionsConfig + ")";
    }
}

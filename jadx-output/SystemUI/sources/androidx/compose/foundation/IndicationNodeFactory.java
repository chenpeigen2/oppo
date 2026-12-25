package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.node.DelegatableNode;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IndicationNodeFactory extends Indication {
    DelegatableNode create(InteractionSource interactionSource);

    boolean equals(Object obj);

    int hashCode();

    @Override // androidx.compose.foundation.Indication
    @Deprecated
    /* bridge */ /* synthetic */ default IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer, int i) {
        return super.rememberUpdatedInstance(interactionSource, composer, i);
    }
}

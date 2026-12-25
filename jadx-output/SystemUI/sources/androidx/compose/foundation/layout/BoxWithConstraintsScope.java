package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BoxWithConstraintsScope extends BoxScope {
    @Override // androidx.compose.foundation.layout.BoxScope
    /* synthetic */ Modifier align(Modifier modifier, Alignment alignment);

    /* renamed from: getConstraints-msEJaDk, reason: not valid java name */
    long mo398getConstraintsmsEJaDk();

    /* renamed from: getMaxHeight-D9Ej5fM, reason: not valid java name */
    float mo399getMaxHeightD9Ej5fM();

    /* renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    float mo400getMaxWidthD9Ej5fM();

    /* renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    float mo401getMinHeightD9Ej5fM();

    /* renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    float mo402getMinWidthD9Ej5fM();

    @Override // androidx.compose.foundation.layout.BoxScope
    /* synthetic */ Modifier matchParentSize(Modifier modifier);
}

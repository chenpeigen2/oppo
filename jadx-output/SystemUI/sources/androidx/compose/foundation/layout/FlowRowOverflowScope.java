package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FlowRowOverflowScope extends FlowRowScope {
    static /* synthetic */ void getShownItemCount$annotations() {
    }

    static /* synthetic */ void getTotalItemCount$annotations() {
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    /* synthetic */ Modifier align(Modifier modifier, Alignment.Vertical vertical);

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    /* synthetic */ Modifier alignBy(Modifier modifier, HorizontalAlignmentLine horizontalAlignmentLine);

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    /* synthetic */ Modifier alignBy(Modifier modifier, Function1 function1);

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    /* synthetic */ Modifier alignByBaseline(Modifier modifier);

    @Override // androidx.compose.foundation.layout.FlowRowScope
    /* synthetic */ Modifier fillMaxRowHeight(Modifier modifier, float f);

    int getShownItemCount();

    int getTotalItemCount();

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    /* synthetic */ Modifier weight(Modifier modifier, float f, boolean z);
}

package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FlowColumnOverflowScope extends FlowColumnScope {
    static /* synthetic */ void getShownItemCount$annotations() {
    }

    static /* synthetic */ void getTotalItemCount$annotations() {
    }

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    /* synthetic */ Modifier align(Modifier modifier, Alignment.Horizontal horizontal);

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    /* synthetic */ Modifier alignBy(Modifier modifier, VerticalAlignmentLine verticalAlignmentLine);

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    /* synthetic */ Modifier alignBy(Modifier modifier, Function1 function1);

    @Override // androidx.compose.foundation.layout.FlowColumnScope
    /* synthetic */ Modifier fillMaxColumnWidth(Modifier modifier, float f);

    int getShownItemCount();

    int getTotalItemCount();

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    /* synthetic */ Modifier weight(Modifier modifier, float f, boolean z);
}

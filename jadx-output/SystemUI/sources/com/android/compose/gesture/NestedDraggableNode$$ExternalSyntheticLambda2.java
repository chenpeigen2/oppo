package com.android.compose.gesture;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.gesture.NestedDraggable;
import com.android.compose.gesture.NestedDraggableNode;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class NestedDraggableNode$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NestedDraggableNode f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ NestedDraggableNode$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return NestedDraggableNode.$r8$lambda$BDjJ4UCfqwGRjy6ZVNiOIjGWA94(this.f$0, (NestedDraggableNode.NestedScrollController) this.f$1, (Offset) obj);
            default:
                return NestedDraggableNode.m4939$r8$lambda$n8n5D0t31FgO7objc8_E_mxme4(this.f$0, (NestedDraggable.Controller) this.f$1, (Offset) obj);
        }
    }
}

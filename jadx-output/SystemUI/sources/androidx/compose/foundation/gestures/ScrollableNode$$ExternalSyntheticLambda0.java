package androidx.compose.foundation.gestures;

import androidx.compose.ui.focus.FocusTargetModifierNodeKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScrollableNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollableNode f$0;

    public /* synthetic */ ScrollableNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ScrollableNode scrollableNode = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(scrollableNode.isAttached);
            default:
                return FocusTargetModifierNodeKt.getFocusedRect(scrollableNode.focusTargetModifierNode);
        }
    }
}

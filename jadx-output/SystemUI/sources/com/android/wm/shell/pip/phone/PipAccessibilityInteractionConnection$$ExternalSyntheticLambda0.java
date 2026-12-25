package com.android.wm.shell.pip.phone;

import android.graphics.Rect;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipAccessibilityInteractionConnection f$0;

    public /* synthetic */ PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        PipAccessibilityInteractionConnection pipAccessibilityInteractionConnection = this.f$0;
        Rect rect = (Rect) obj;
        switch (i) {
            case 0:
                pipAccessibilityInteractionConnection.lambda$setToExpandedBounds$0(rect);
                break;
            default:
                pipAccessibilityInteractionConnection.lambda$setToNormalBounds$1(rect);
                break;
        }
    }
}

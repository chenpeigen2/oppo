package com.android.wm.shell.bubbles;

import android.graphics.PointF;
import android.view.View;
import com.android.wm.shell.bubbles.BubbleStackView;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda13 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleStackView) this.f$0).lambda$updateBubbleOrderInternal$24((List) this.f$1);
                break;
            case 1:
                ((BubbleStackView.AnonymousClass4) this.f$0).lambda$onReleasedInTarget$0((View) this.f$1);
                break;
            default:
                ((BubbleStackView) this.f$0).lambda$animateCollapse$41((PointF) this.f$1);
                break;
        }
    }
}

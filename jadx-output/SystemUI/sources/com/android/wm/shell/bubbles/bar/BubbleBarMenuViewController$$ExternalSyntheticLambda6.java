package com.android.wm.shell.bubbles.bar;

import android.view.View;
import com.android.wm.shell.bubbles.Bubble;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarMenuViewController$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarMenuViewController f$0;
    public /* synthetic */ Bubble f$1;

    public /* synthetic */ BubbleBarMenuViewController$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$createMenuActions$8(this.f$1, view);
                break;
            case 1:
                this.f$0.lambda$createMenuActions$9(this.f$1, view);
                break;
            case 2:
                this.f$0.lambda$createMenuActions$10(this.f$1, view);
                break;
            default:
                this.f$0.lambda$createMenuActions$11(this.f$1, view);
                break;
        }
    }
}

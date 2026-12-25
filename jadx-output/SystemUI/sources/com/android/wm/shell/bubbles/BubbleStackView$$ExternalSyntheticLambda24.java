package com.android.wm.shell.bubbles;

import android.content.res.Resources;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda24 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda24(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        int i = this.$r8$classId;
        BubbleStackView bubbleStackView = this.f$0;
        switch (i) {
            case 0:
                bubbleStackView.lambda$new$6(view);
                break;
            case 1:
                bubbleStackView.lambda$setUpOverflow$13(view);
                break;
            case 2:
                bubbleStackView.lambda$setUpManageMenu$14(view);
                break;
            case 3:
                bubbleStackView.lambda$setUpManageMenu$15(view);
                break;
            case 4:
                bubbleStackView.lambda$setUpManageMenu$16(view);
                break;
            default:
                bubbleStackView.lambda$setUpManageMenu$17(view);
                break;
        }
    }
}

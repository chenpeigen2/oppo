package com.android.wm.shell.bubbles;

import android.content.pm.PackageManager;
import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        int i = this.$r8$classId;
        BubbleStackView bubbleStackView = this.f$0;
        switch (i) {
            case 0:
                bubbleStackView.lambda$onDisplaySizeChanged$20();
                break;
            case 1:
                bubbleStackView.lambda$new$0();
                break;
            case 2:
                bubbleStackView.lambda$new$11();
                break;
            case 3:
                bubbleStackView.lambda$expandBubble$35();
                break;
            case 4:
                bubbleStackView.lambda$new$12();
                break;
            case 5:
                bubbleStackView.lambda$new$2();
                break;
            case 6:
                bubbleStackView.animateShadows();
                break;
            case 7:
                bubbleStackView.lambda$animateCollapse$40();
                break;
            case 8:
                bubbleStackView.lambda$animateInFlyoutForBubble$49();
                break;
            case 9:
                bubbleStackView.lambda$expandBubble$36();
                break;
            case 10:
                bubbleStackView.lambda$onThemeChanged$19();
                break;
            case 11:
                bubbleStackView.lambda$expandBubble$33();
                break;
            case 12:
                bubbleStackView.lambda$animateCollapse$42();
                break;
            case 13:
                bubbleStackView.lambda$animateInFlyoutForBubble$50();
                break;
            case 14:
                bubbleStackView.lambda$animateOverflowExpansion$39();
                break;
            case 15:
                bubbleStackView.lambda$new$3();
                break;
            case 16:
                bubbleStackView.lambda$showManageMenu$53();
                break;
            case 17:
                bubbleStackView.lambda$showManageMenu$54();
                break;
            default:
                bubbleStackView.lambda$animateSwitchBubbles$43();
                break;
        }
    }
}

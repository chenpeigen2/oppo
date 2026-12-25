package com.android.wm.shell.bubbles;

import android.content.pm.ShortcutInfo;
import android.util.SparseArray;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleController) this.f$0).lambda$onInit$1((String) this.f$1);
                break;
            case 1:
                ((BubbleController.AnonymousClass5) this.f$0).lambda$onReceive$0((String) this.f$1);
                break;
            case 2:
                ((BubbleController.AnonymousClass7) this.f$0).lambda$removeBubble$0((BubbleTransitions.BubbleTransition) this.f$1);
                break;
            case 3:
                ((BubbleController.BubblesImpl) this.f$0).lambda$setExpandListener$9((Bubbles.BubbleExpandListener) this.f$1);
                break;
            case 4:
                ((BubbleController.BubblesImpl) this.f$0).lambda$expandStackAndSelectBubble$1((ShortcutInfo) this.f$1);
                break;
            case 5:
                ((BubbleController.BubblesImpl) this.f$0).lambda$setSysuiProxy$8((Bubbles.SysuiProxy) this.f$1);
                break;
            case 6:
                ((BubbleController.BubblesImpl) this.f$0).lambda$onCurrentProfilesChanged$19((SparseArray) this.f$1);
                break;
            case 7:
                ((BubbleController.BubblesImpl) this.f$0).lambda$expandStackAndSelectBubble$2((Bubble) this.f$1);
                break;
            case 8:
                ((BubbleController.IBubblesImpl) this.f$0).lambda$registerBubbleListener$2((IBubblesListener) this.f$1);
                break;
            default:
                ((Consumer) this.f$0).accept((Boolean) this.f$1);
                break;
        }
    }
}

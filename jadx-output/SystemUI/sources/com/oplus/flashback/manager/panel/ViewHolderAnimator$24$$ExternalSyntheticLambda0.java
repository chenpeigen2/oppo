package com.oplus.flashback.manager.panel;

import android.view.Choreographer;
import android.view.View;
import com.oplus.flashback.animation.IOnAnimationEnd;
import com.oplus.flashback.manager.panel.ViewHolderAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ViewHolderAnimator$24$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ IOnAnimationEnd f$3;

    public /* synthetic */ ViewHolderAnimator$24$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.$r8$classId) {
            case 0:
                ViewHolderAnimator.AnonymousClass24 anonymousClass24 = (ViewHolderAnimator.AnonymousClass24) this.f$0;
                View view = this.f$1;
                View view2 = this.f$2;
                FlashViewsWindowManager$$ExternalSyntheticLambda11 flashViewsWindowManager$$ExternalSyntheticLambda11 = (FlashViewsWindowManager$$ExternalSyntheticLambda11) this.f$3;
                ViewHolderAnimator.access$200(ViewHolderAnimator.this, view);
                ViewHolderAnimator.access$200(ViewHolderAnimator.this, view2);
                flashViewsWindowManager$$ExternalSyntheticLambda11.onAnimationEnd();
                break;
            case 1:
                ViewHolderAnimator.AnonymousClass25 anonymousClass25 = (ViewHolderAnimator.AnonymousClass25) this.f$0;
                View view3 = this.f$1;
                View view4 = this.f$2;
                IOnAnimationEnd iOnAnimationEnd = this.f$3;
                ViewHolderAnimator.access$200(anonymousClass25.this$0, view3);
                ViewHolderAnimator.access$200(anonymousClass25.this$0, view4);
                iOnAnimationEnd.onAnimationEnd();
                break;
            case 2:
                ViewHolderAnimator.AnonymousClass25 anonymousClass252 = (ViewHolderAnimator.AnonymousClass25) this.f$0;
                View view5 = this.f$1;
                View view6 = this.f$2;
                IOnAnimationEnd iOnAnimationEnd2 = this.f$3;
                ViewHolderAnimator.access$200(anonymousClass252.this$0, view5);
                ViewHolderAnimator.access$200(anonymousClass252.this$0, view6);
                iOnAnimationEnd2.onAnimationEnd();
                break;
            case 3:
                ViewHolderAnimator.AnonymousClass25 anonymousClass253 = (ViewHolderAnimator.AnonymousClass25) this.f$0;
                View view7 = this.f$1;
                View view8 = this.f$2;
                IOnAnimationEnd iOnAnimationEnd3 = this.f$3;
                ViewHolderAnimator.access$200(anonymousClass253.this$0, view7);
                ViewHolderAnimator.access$200(anonymousClass253.this$0, view8);
                iOnAnimationEnd3.onAnimationEnd();
                break;
            case 4:
                ViewHolderAnimator.AnonymousClass25 anonymousClass254 = (ViewHolderAnimator.AnonymousClass25) this.f$0;
                View view9 = this.f$1;
                View view10 = this.f$2;
                IOnAnimationEnd iOnAnimationEnd4 = this.f$3;
                ViewHolderAnimator.access$200(anonymousClass254.this$0, view9);
                ViewHolderAnimator.access$200(anonymousClass254.this$0, view10);
                iOnAnimationEnd4.onAnimationEnd();
                break;
            case 5:
                ViewHolderAnimator.AnonymousClass25 anonymousClass255 = (ViewHolderAnimator.AnonymousClass25) this.f$0;
                View view11 = this.f$1;
                View view12 = this.f$2;
                IOnAnimationEnd iOnAnimationEnd5 = this.f$3;
                ViewHolderAnimator.access$200(anonymousClass255.this$0, view11);
                ViewHolderAnimator.access$200(anonymousClass255.this$0, view12);
                iOnAnimationEnd5.onAnimationEnd();
                break;
            default:
                ViewHolderAnimator.AnonymousClass25 anonymousClass256 = (ViewHolderAnimator.AnonymousClass25) this.f$0;
                View view13 = this.f$1;
                View view14 = this.f$2;
                IOnAnimationEnd iOnAnimationEnd6 = this.f$3;
                ViewHolderAnimator.access$200(anonymousClass256.this$0, view13);
                ViewHolderAnimator.access$200(anonymousClass256.this$0, view14);
                iOnAnimationEnd6.onAnimationEnd();
                break;
        }
    }
}

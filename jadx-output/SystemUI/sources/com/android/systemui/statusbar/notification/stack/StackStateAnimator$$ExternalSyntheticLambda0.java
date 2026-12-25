package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackStateAnimator f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ExpandableView f$3;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackStateAnimator stackStateAnimator = this.f$0;
                String str = this.f$1;
                boolean z = this.f$2;
                ExpandableView expandableView = this.f$3;
                stackStateAnimator.mLogger.animationStart(str, "ANIMATION_TYPE_REMOVE", z);
                expandableView.setInRemovalAnimation(true);
                break;
            case 1:
                StackStateAnimator stackStateAnimator2 = this.f$0;
                String str2 = this.f$1;
                boolean z2 = this.f$2;
                ExpandableView expandableView2 = this.f$3;
                stackStateAnimator2.mLogger.animationEnd(str2, "ANIMATION_TYPE_REMOVE", z2);
                expandableView2.setInRemovalAnimation(false);
                expandableView2.removeFromTransientContainer();
                break;
            default:
                StackStateAnimator stackStateAnimator3 = this.f$0;
                String str3 = this.f$1;
                boolean z3 = this.f$2;
                ExpandableView expandableView3 = this.f$3;
                stackStateAnimator3.mLogger.animationStart(str3, "ANIMATION_TYPE_HEADS_UP_CYCLING_OUT", z3);
                expandableView3.setInRemovalAnimation(true);
                break;
        }
    }
}

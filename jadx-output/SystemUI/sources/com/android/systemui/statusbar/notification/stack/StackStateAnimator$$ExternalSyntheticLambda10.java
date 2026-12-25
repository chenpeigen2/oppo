package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ StackStateAnimator f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ExpandableView f$3;
    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda1 f$4;

    @Override // java.lang.Runnable
    public final void run() {
        StackStateAnimator stackStateAnimator = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        ExpandableView expandableView = this.f$3;
        StackStateAnimator$$ExternalSyntheticLambda1 stackStateAnimator$$ExternalSyntheticLambda1 = this.f$4;
        stackStateAnimator.mLogger.animationEnd(str, "ANIMATION_TYPE_HEADS_UP_CYCLING_OUT", z);
        expandableView.setInRemovalAnimation(false);
        if (stackStateAnimator$$ExternalSyntheticLambda1 != null) {
            stackStateAnimator$$ExternalSyntheticLambda1.run();
        }
    }
}

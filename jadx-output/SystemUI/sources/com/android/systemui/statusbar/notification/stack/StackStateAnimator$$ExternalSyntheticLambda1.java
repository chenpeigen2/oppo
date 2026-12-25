package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableView f$0;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ExpandableView expandableView = this.f$0;
        switch (i) {
            case 0:
                expandableView.setInRemovalAnimation(true);
                break;
            case 1:
                expandableView.removeFromTransientContainer();
                break;
            case 2:
                expandableView.setInRemovalAnimation(true);
                break;
            default:
                expandableView.setInRemovalAnimation(false);
                expandableView.removeFromTransientContainer();
                break;
        }
    }
}

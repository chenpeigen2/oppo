package com.android.systemui.statusbar.notification.stack;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ExpandableViewState$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ExpandableView f$0;
    public /* synthetic */ View f$1;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        ExpandableView expandableView = this.f$0;
        View view = this.f$1;
        expandableView.setActualHeightAnimating(false);
        if (z || !(view instanceof ExpandableNotificationRow)) {
            return;
        }
        ((ExpandableNotificationRow) view).setGroupExpansionChanging(false);
    }
}

package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import com.oplus.systemui.qs.base.springtransition.IIntTarget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSThreeStageLayout$iconViewTransitionTarget$1 implements IIntTarget {
    public /* synthetic */ OplusQSThreeStageLayout this$0;

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public int get() {
        OplusQSThreeStageLayout oplusQSThreeStageLayout = this.this$0;
        ColorStateList imageTintList = ((ImageView) oplusQSThreeStageLayout.iconViews.get(oplusQSThreeStageLayout.selectedIndex)).getImageTintList();
        if (imageTintList != null) {
            return imageTintList.getDefaultColor();
        }
        return 0;
    }

    @Override // com.oplus.systemui.qs.base.springtransition.IIntTarget
    public void set(int i) {
        OplusQSThreeStageLayout oplusQSThreeStageLayout = this.this$0;
        ColorStateList imageTintList = ((ImageView) oplusQSThreeStageLayout.iconViews.get(oplusQSThreeStageLayout.selectedIndex)).getImageTintList();
        if (imageTintList == null || imageTintList.getDefaultColor() != i) {
            ((ImageView) oplusQSThreeStageLayout.iconViews.get(oplusQSThreeStageLayout.selectedIndex)).setImageTintList(ColorStateList.valueOf(i));
        }
    }
}

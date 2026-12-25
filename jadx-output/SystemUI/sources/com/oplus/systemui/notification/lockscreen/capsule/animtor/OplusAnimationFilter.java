package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusAnimationFilter extends AnimationFilter {
    public boolean animateHorizontalInset;

    public final void applyCombination(List<AnimationEvent> list) {
        reset();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i);
            combineFilter(list.get(i).getFilter());
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.AnimationFilter
    public void combineFilter(AnimationFilter animationFilter) {
        if (animationFilter instanceof OplusAnimationFilter) {
            this.animateHorizontalInset |= ((OplusAnimationFilter) animationFilter).animateHorizontalInset;
        }
        super.combineFilter(animationFilter);
    }

    public final boolean getAnimateHorizontalInset() {
        return this.animateHorizontalInset;
    }

    public final void setAnimateHorizontalInset(boolean z) {
        this.animateHorizontalInset = z;
    }
}

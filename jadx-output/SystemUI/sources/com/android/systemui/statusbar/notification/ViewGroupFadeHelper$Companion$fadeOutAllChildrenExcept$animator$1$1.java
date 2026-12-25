package com.android.systemui.statusbar.notification;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ViewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ViewGroup $root;
    public /* synthetic */ Set $viewsToFadeOut;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Float f = (Float) this.$root.getTag(R.id.view_group_fade_helper_previous_value_tag);
        Float f2 = (Float) valueAnimator.getAnimatedValue();
        float fFloatValue = f2.floatValue();
        for (View view : this.$viewsToFadeOut) {
            if (!Intrinsics.areEqual(view.getAlpha(), f)) {
                view.setTag(R.id.view_group_fade_helper_restore_tag, Float.valueOf(view.getAlpha()));
            }
            view.setAlpha(fFloatValue);
        }
        this.$root.setTag(R.id.view_group_fade_helper_previous_value_tag, f2);
    }
}

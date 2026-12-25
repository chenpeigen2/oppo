package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.MathUtils;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RecyclerViewHeightChangeAnimation$createAnimator$1$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View $view;
    public /* synthetic */ RecyclerViewHeightChangeAnimation this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        float fLerp = MathUtils.lerp(0.0f, 1.0f, f);
        float fLerp2 = MathUtils.lerp(0.8f, 1.0f, f);
        Object tag = this.$view.getTag(R.id.tag_qsedit_update_animator);
        Function2 function2 = TypeIntrinsics.isFunctionOfArity(2, tag) ? (Function2) tag : null;
        View view = this.$view;
        if (function2 == null) {
            view.setScaleX(fLerp2);
            view.setScaleY(fLerp2);
            view.setTransitionAlpha(fLerp);
        } else {
            Object tag2 = view.getTag(R.id.tag_qsedit_update_animator);
            Function2 function22 = TypeIntrinsics.isFunctionOfArity(2, tag2) ? (Function2) tag2 : null;
            if (function22 != null) {
                function22.invoke(Float.valueOf(fLerp), Float.valueOf(fLerp2));
            }
        }
    }
}

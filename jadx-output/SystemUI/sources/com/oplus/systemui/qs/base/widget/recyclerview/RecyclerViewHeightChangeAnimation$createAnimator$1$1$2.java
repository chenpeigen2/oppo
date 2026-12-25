package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.MathUtils;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RecyclerViewHeightChangeAnimation$createAnimator$1$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $view;
    public /* synthetic */ RecyclerViewHeightChangeAnimation this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        View view = this.$view;
        Boolean bool = Boolean.FALSE;
        view.setTag(R.id.tag_qsedit_item_showing, bool);
        this.$view.setTag(R.id.tag_qsedit_item_hiding, bool);
        if (z) {
            return;
        }
        float fLerp = MathUtils.lerp(0.0f, 1.0f, f);
        float fLerp2 = MathUtils.lerp(0.8f, 1.0f, f);
        Object tag = this.$view.getTag(R.id.tag_qsedit_end_animator);
        Function2 function2 = TypeIntrinsics.isFunctionOfArity(2, tag) ? (Function2) tag : null;
        if (function2 != null) {
            function2.invoke(Float.valueOf(fLerp), Float.valueOf(fLerp2));
        }
    }
}

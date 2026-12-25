package com.oplus.systemui.volume.anim;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.volume.utils.material.OplusVolumeAutoBlurAnimHelper;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Object $onUpdate;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusVolumePanelAccessoryAnimator$runFadeOutAnimation$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ((Function0) this.$onUpdate).invoke();
                break;
            default:
                Float f = (Float) valueAnimator.getAnimatedValue();
                float fFloatValue = f.floatValue();
                Drawable drawable = (Drawable) ((OplusVolumePanelAccessoryAnimator) this.$onUpdate).backgroundDrawableProvider.invoke();
                if (drawable instanceof AutoBlurDrawable) {
                    OplusVolumeAutoBlurAnimHelper.applyBlurAmount((AutoBlurDrawable) drawable, fFloatValue);
                }
                Function1 onPanelBackgroundProgress = ((OplusVolumePanelAccessoryAnimator) this.$onUpdate).getOnPanelBackgroundProgress();
                if (onPanelBackgroundProgress != null) {
                    onPanelBackgroundProgress.invoke(f);
                    break;
                }
                break;
        }
    }
}

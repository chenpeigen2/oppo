package com.android.systemui.media.controls.ui.drawable;

import android.animation.ValueAnimator;
import com.android.internal.graphics.ColorUtils;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IlluminationDrawable$animateBackground$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $finalHighlight;
    public /* synthetic */ int $initialBackground;
    public /* synthetic */ int $initialHighlight;
    public /* synthetic */ IlluminationDrawable this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.paint.setColor(ColorUtils.blendARGB(this.$initialBackground, this.this$0.backgroundColor, fFloatValue));
        this.this$0.highlightColor = ColorUtils.blendARGB(this.$initialHighlight, this.$finalHighlight, fFloatValue);
        ArrayList arrayList = this.this$0.lightSources;
        IlluminationDrawable illuminationDrawable = this.this$0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((LightSourceDrawable) obj).setHighlightColor(illuminationDrawable.highlightColor);
        }
        this.this$0.invalidateSelf();
    }
}

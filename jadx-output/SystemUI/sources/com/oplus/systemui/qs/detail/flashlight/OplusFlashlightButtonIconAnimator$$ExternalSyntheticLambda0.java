package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusFlashlightButtonIconAnimator$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ OplusFlashlightButtonIconAnimator f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusFlashlightButtonIconAnimator oplusFlashlightButtonIconAnimator = this.f$0;
        View view = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        float fFloatValue = ((Float) obj3).floatValue();
        if (!zBooleanValue && fFloatValue <= 0.0f && !oplusFlashlightButtonIconAnimator.isFlashlightOn) {
            view.setVisibility(4);
        }
        return Unit.INSTANCE;
    }
}

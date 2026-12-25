package com.oplus.systemui.qs.base.widget;

import android.graphics.drawable.Drawable;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class LightStyleStrokeDrawable$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ViewBlurProxy f$0;
    public /* synthetic */ Drawable f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ViewBlurProxy viewBlurProxy = this.f$0;
        Drawable drawable = this.f$1;
        int i = LightStyleStrokeDrawable.$r8$clinit;
        return viewBlurProxy.getBlurDrawable(drawable);
    }
}

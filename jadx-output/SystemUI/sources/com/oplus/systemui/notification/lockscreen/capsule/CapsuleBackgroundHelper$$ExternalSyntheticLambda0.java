package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplus.posteffect.BlurDrawable;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;
import com.oplus.systemui.notification.lockscreen.capsule.metaball.CapsuleEarShapeTool;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CapsuleBackgroundHelper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ViewBlurProxy f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewBlurProxy viewBlurProxy = this.f$0;
        BlurDrawable blurDrawable = (BlurDrawable) obj;
        if (blurDrawable instanceof MetaBallBlurDrawable) {
            CapsuleEarShapeTool.INSTANCE.initMetaBallParams((MetaBallBlurDrawable) blurDrawable, viewBlurProxy.getBlurConfig().getCornerRadius(), false);
        }
        return Unit.INSTANCE;
    }
}

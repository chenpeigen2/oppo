package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DreamingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ BlurConfig f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BlurConfig blurConfig = this.f$0;
        ((Float) obj).getClass();
        if (((Boolean) obj2).booleanValue()) {
            return Float.valueOf(blurConfig.getMaxBlurRadiusPx());
        }
        return null;
    }
}

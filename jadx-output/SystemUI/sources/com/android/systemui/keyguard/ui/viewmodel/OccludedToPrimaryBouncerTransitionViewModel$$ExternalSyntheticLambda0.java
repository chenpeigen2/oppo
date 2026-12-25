package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BlurConfig f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        BlurConfig blurConfig = this.f$0;
        ((Float) obj).floatValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        switch (i) {
            case 0:
                if (!zBooleanValue) {
                    break;
                } else {
                    break;
                }
            default:
                if (zBooleanValue) {
                    break;
                }
                break;
        }
        return Float.valueOf(blurConfig.getMaxBlurRadiusPx());
    }
}

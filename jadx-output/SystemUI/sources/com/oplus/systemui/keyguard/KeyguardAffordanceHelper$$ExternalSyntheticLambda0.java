package com.oplus.systemui.keyguard;

import com.oplus.keyguard.utils.KeyguardUtils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardAffordanceHelper$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardAffordanceHelper f$0;

    public /* synthetic */ KeyguardAffordanceHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iDp2px;
        int i = this.$r8$classId;
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.f$0;
        switch (i) {
            case 0:
                iDp2px = KeyguardUtils.Companion.dp2px(keyguardAffordanceHelper.context, 160.0f);
                break;
            case 1:
                iDp2px = KeyguardUtils.Companion.dp2px(keyguardAffordanceHelper.context, 200.0f);
                break;
            case 2:
                return KeyguardAffordanceHelper.m10229$r8$lambda$YITv1sMlevTO2hwgxwYEB68OLs(keyguardAffordanceHelper);
            default:
                return KeyguardAffordanceHelper.m10228$r8$lambda$n6A3wdvJ4VqRGNd6OgaBDYJkQ(keyguardAffordanceHelper);
        }
        return Integer.valueOf(iDp2px);
    }
}

package com.android.systemui.privacy;

import com.android.systemui.animation.Expandable;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AbstractOngoingPrivacyChip$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AbstractOngoingPrivacyChip f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbstractOngoingPrivacyChip abstractOngoingPrivacyChip = this.f$0;
        int i = AbstractOngoingPrivacyChip.$r8$clinit;
        return Expandable.Companion.fromView(abstractOngoingPrivacyChip.getLaunchableContentView());
    }
}

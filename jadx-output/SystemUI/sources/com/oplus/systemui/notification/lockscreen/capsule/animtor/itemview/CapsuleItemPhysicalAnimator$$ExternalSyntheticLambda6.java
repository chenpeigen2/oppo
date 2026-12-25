package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CapsuleItemPhysicalAnimator$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ CapsuleItemPhysicalAnimator f$0;
    public /* synthetic */ CapsuleItemView f$1;
    public /* synthetic */ CapsuleItemView f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CapsuleItemPhysicalAnimator capsuleItemPhysicalAnimator = this.f$0;
        CapsuleItemView capsuleItemView = this.f$1;
        CapsuleItemView capsuleItemView2 = this.f$2;
        capsuleItemPhysicalAnimator.beforeAppearAnim(capsuleItemView);
        capsuleItemPhysicalAnimator.beforeDisappearAnim(capsuleItemView2);
        return Unit.INSTANCE;
    }
}

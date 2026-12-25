package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CapsuleItemPhysicalAnimator$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CapsuleItemPhysicalAnimator f$0;
    public /* synthetic */ CapsuleItemView f$1;

    public /* synthetic */ CapsuleItemPhysicalAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.beforeDisappearAnim(this.f$1);
                break;
            case 1:
                this.f$0.afterDisappearAnim(this.f$1);
                break;
            case 2:
                this.f$0.afterAppearAnim(this.f$1);
                break;
            case 3:
                this.f$0.afterDisappearAnim(this.f$1);
                break;
            case 4:
                CapsuleItemPhysicalAnimator capsuleItemPhysicalAnimator = this.f$0;
                CapsuleItemView capsuleItemView = this.f$1;
                capsuleItemPhysicalAnimator.beforeAppearAnim(capsuleItemView);
                CapsuleItemView.Companion companion = CapsuleItemView.Companion;
                capsuleItemView.startStrokeAnimation(0.25f);
                break;
            default:
                this.f$0.afterAppearAnim(this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}

package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CapsuleItemPhysicalAnimator$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CapsuleItemPhysicalAnimator f$0;
    public /* synthetic */ CapsuleItemView f$1;

    public /* synthetic */ CapsuleItemPhysicalAnimator$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                CapsuleItemPhysicalAnimator capsuleItemPhysicalAnimator = this.f$0;
                CapsuleItemView capsuleItemView = this.f$1;
                UpdateData updateData = (UpdateData) obj;
                capsuleItemPhysicalAnimator.resetCenterPivotXY(capsuleItemView);
                capsuleItemView.getContentContainer().setAlpha(1.0f);
                capsuleItemView.getViewState().setAlpha(capsuleItemView.getAlpha(), "CapsuleItemAnimator.createSingleCardDisappearAnim");
                capsuleItemView.updateWidth(updateData.getWidth());
                capsuleItemView.updateHeight(updateData.getHeight());
                capsuleItemView.getViewState().mExpandableViewStateEx.setBlurRadio(updateData.getP1BlurRadius());
                capsuleItemView.getViewState().applyToView(capsuleItemView);
                CapsuleItemPhysicalAnimator.logUpdater(capsuleItemView, "SingleCardDisappearData:" + updateData);
                break;
            default:
                CapsuleItemView capsuleItemView2 = this.f$1;
                UpdateData updateData2 = (UpdateData) obj;
                capsuleItemView2.getContentContainer().setAlpha(1.0f);
                capsuleItemView2.getViewState().setAlpha(capsuleItemView2.getAlpha(), "CapsuleItemAnimator.createSingleCardAppearAnim");
                capsuleItemView2.updateWidth(updateData2.getWidth());
                capsuleItemView2.updateHeight(updateData2.getHeight());
                capsuleItemView2.getViewState().mExpandableViewStateEx.setBlurRadio(updateData2.getP1BlurRadius());
                capsuleItemView2.updateStrokeViewSize((int) updateData2.getWidth(), (int) updateData2.getHeight());
                capsuleItemView2.getViewState().applyToView(capsuleItemView2);
                CapsuleItemPhysicalAnimator.logUpdater(capsuleItemView2, "SingleCardAppearData:" + updateData2);
                break;
        }
        return Unit.INSTANCE;
    }
}

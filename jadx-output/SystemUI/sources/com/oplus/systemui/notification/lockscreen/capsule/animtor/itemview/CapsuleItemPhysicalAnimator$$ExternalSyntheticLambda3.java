package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import com.oplus.systemui.notification.lockscreen.capsule.CapsuleEarController;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.capsule.utils.ViewExpandKtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CapsuleItemPhysicalAnimator$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ CapsuleItemPhysicalAnimator f$0;
    public /* synthetic */ CapsuleItemView f$1;
    public /* synthetic */ CapsuleItemView f$2;
    public /* synthetic */ boolean f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CapsuleItemPhysicalAnimator capsuleItemPhysicalAnimator = this.f$0;
        CapsuleItemView capsuleItemView = this.f$1;
        CapsuleItemView capsuleItemView2 = this.f$2;
        boolean z = this.f$3;
        UpdateData updateData = (UpdateData) obj;
        capsuleItemPhysicalAnimator.resetCenterPivotXY(capsuleItemView);
        capsuleItemPhysicalAnimator.resetCenterPivotXY(capsuleItemView2);
        boolean z2 = updateData.isPhase1;
        CapsuleItemView capsuleItemView3 = z2 ? capsuleItemView2 : capsuleItemView;
        if (!z2) {
            capsuleItemView = capsuleItemView2;
        }
        float p1BlurRadius = z2 ? updateData.getP1BlurRadius() : updateData.getP2BlurRadius();
        if (!updateData.isPhase1) {
            ViewExpandKtKt.setScaleXY(capsuleItemView.getContentContainer(), 1.0f, 1.0f);
        }
        if (updateData.getEarTransX() == Float.MIN_VALUE) {
            CapsuleEarController earController = capsuleItemView3.getEarController();
            if (earController != null) {
                earController.setEarVisible(false);
            }
        } else {
            CapsuleEarController earController2 = capsuleItemView3.getEarController();
            if (earController2 != null) {
                earController2.setEarVisible(true);
            }
            CapsuleEarController earController3 = capsuleItemView3.getEarController();
            if (earController3 != null) {
                earController3.setTransitionX(updateData.getEarTransX());
            }
        }
        capsuleItemView.setAlpha(0.0f);
        capsuleItemView3.getContentContainer().setAlpha(1.0f);
        capsuleItemView3.getViewState().setAlpha(1.0f, "CapsuleItemAnimator.updateSwitchView");
        capsuleItemView3.updateWidth(updateData.getWidth());
        capsuleItemView3.updateHeight(updateData.getHeight());
        if (z) {
            capsuleItemView3.updateStrokeViewSize((int) updateData.getWidth(), (int) updateData.getHeight());
        }
        capsuleItemView3.getViewState().mExpandableViewStateEx.setBlurRadio(p1BlurRadius);
        capsuleItemView3.getViewState().applyToView(capsuleItemView3);
        CapsuleItemPhysicalAnimator.logUpdater(capsuleItemView3, "MultiWidthUpdater:" + updateData);
        return Unit.INSTANCE;
    }
}

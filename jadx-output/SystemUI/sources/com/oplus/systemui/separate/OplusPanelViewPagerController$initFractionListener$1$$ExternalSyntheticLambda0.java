package com.oplus.systemui.separate;

import android.view.View;
import com.android.systemui.shade.NotificationPanelView;
import com.oplus.systemui.separate.OplusPanelViewPagerController;
import com.oplus.systemui.separate.animation.OplusSlidSwitchAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPanelViewPagerController f$0;
    public /* synthetic */ OplusSlidSwitchAnimation.FractionChangeListener f$1;

    public /* synthetic */ OplusPanelViewPagerController$initFractionListener$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                OplusPanelViewPagerController oplusPanelViewPagerController = this.f$0;
                OplusPanelViewPagerController.AnonymousClass1 anonymousClass1 = (OplusPanelViewPagerController.AnonymousClass1) this.f$1;
                NotificationPanelView notificationPanelView = oplusPanelViewPagerController.notificationPanelView;
                if (notificationPanelView != null) {
                    notificationPanelView.bringToFront();
                }
                anonymousClass1.resetView();
                break;
            default:
                OplusPanelViewPagerController.AnonymousClass1 anonymousClass12 = (OplusPanelViewPagerController.AnonymousClass1) this.f$1;
                OplusPanelViewPagerController oplusPanelViewPagerController2 = this.f$0;
                OplusPanelViewPagerController oplusPanelViewPagerController3 = anonymousClass12.this$0;
                View view = oplusPanelViewPagerController3.qsPanelView;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                View view2 = oplusPanelViewPagerController3.qsPanelView;
                if (view2 != null) {
                    view2.setScaleX(1.0f);
                }
                View view3 = oplusPanelViewPagerController3.qsPanelView;
                if (view3 != null) {
                    view3.setScaleY(1.0f);
                }
                oplusPanelViewPagerController2.slidSwitchAnimation.getHorizontalTranslationValue().getProgressiveController().skipToEnd();
                break;
        }
        return Unit.INSTANCE;
    }
}

package com.oplus.systemui.notification.stackednotification;

import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.animation.ScaleState;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusStackedNotificationExImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OplusStackedNotificationExImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RowAnimationStateEx rowAnimationStateEx;
        ScaleState rowScale;
        RowAnimationStateEx rowAnimationStateEx2;
        ScaleState rowScale2;
        OplusStackedNotificationExImpl oplusStackedNotificationExImpl = this.f$0;
        ExpandableView expandableView = (ExpandableView) obj;
        OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableView.getViewState().mExpandableViewStateEx;
        float scaleX = (oplusExpandableViewStateEx == null || (rowAnimationStateEx2 = oplusExpandableViewStateEx.getRowAnimationStateEx()) == null || (rowScale2 = ((RowAnimationStateExImpl) rowAnimationStateEx2).getRowScale(null)) == null) ? 1.0f : rowScale2.getScaleX();
        OplusExpandableViewStateEx oplusExpandableViewStateEx2 = expandableView.getViewState().mExpandableViewStateEx;
        float scaleY = (oplusExpandableViewStateEx2 == null || (rowAnimationStateEx = oplusExpandableViewStateEx2.getRowAnimationStateEx()) == null || (rowScale = ((RowAnimationStateExImpl) rowAnimationStateEx).getRowScale(null)) == null) ? 1.0f : rowScale.getScaleY();
        if (scaleX != 1.0f || scaleY != 1.0f) {
            NotificationStackedRuler.Companion.requestStackedScale(expandableView.getViewState(), 1.0f);
        }
        expandableView.getViewState().mExpandableViewStateEx.setNotificationStackedProgress(0.0f);
        if (oplusStackedNotificationExImpl.isStackedNotification$1() && !expandableView.isChildInGroup()) {
            expandableView.getViewState().setAlpha(1.0f, "OplusStackedNotificationExImpl.clearNotificationStackedState");
        }
        return Unit.INSTANCE;
    }
}

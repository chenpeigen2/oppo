package com.oplus.systemui.panelanimation.notification;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerOverlayEx;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusNotificationRowShowAnimationExImpl$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ OplusNotificationRowShowAnimationExImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationChildrenContainer childrenContainer;
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx;
        boolean z = this.f$1;
        View view = (View) obj;
        ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
        if (expandableNotificationRow != null && (childrenContainer = expandableNotificationRow.getChildrenContainer()) != null && (notificationChildrenContainerOverlayEx = childrenContainer.mOverlayEx) != null) {
            notificationChildrenContainerOverlayEx.finishRunningGroupExpansionAnimationsForPanelTransition(z, expandableNotificationRow);
        }
        return Unit.INSTANCE;
    }
}

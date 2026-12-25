package com.oplus.systemui.notification.row.overlay;

import android.graphics.Rect;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayControllerImpl;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNotificationOverlayControllerImpl$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ OplusNotificationOverlayControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusNotificationOverlayControllerImpl oplusNotificationOverlayControllerImpl = this.f$0;
        Rect rect = (Rect) obj;
        OplusNotificationOverlayControllerImpl.Companion companion = OplusNotificationOverlayControllerImpl.Companion;
        ExpandableView authorView = oplusNotificationOverlayControllerImpl.getAuthorView();
        OplusCustomRow oplusCustomRow = authorView instanceof OplusCustomRow ? (OplusCustomRow) authorView : null;
        if (oplusCustomRow != null) {
            rect.set(oplusCustomRow.getClipRect());
            return Unit.INSTANCE;
        }
        ExpandableView authorView2 = oplusNotificationOverlayControllerImpl.getAuthorView();
        int clipTopAmount = authorView2 != null ? authorView2.getClipTopAmount() : 0;
        ExpandableView authorView3 = oplusNotificationOverlayControllerImpl.getAuthorView();
        int measuredWidth = authorView3 != null ? authorView3.getMeasuredWidth() : 0;
        ExpandableView authorView4 = oplusNotificationOverlayControllerImpl.getAuthorView();
        rect.set(0, clipTopAmount, measuredWidth, authorView4 != null ? authorView4.getIntrinsicHeight() : 0);
        return Unit.INSTANCE;
    }
}

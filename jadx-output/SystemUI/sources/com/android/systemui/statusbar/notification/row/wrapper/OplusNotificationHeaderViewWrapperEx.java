package com.android.systemui.statusbar.notification.row.wrapper;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusNotificationHeaderViewWrapperEx extends OplusNotificationViewWrapperEx {
    default void bindAltExpandTarget(View view) {
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    /* synthetic */ void bindContext(Context context);

    default void bindExpandButton(View view, boolean z, View.OnClickListener onClickListener) {
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    /* synthetic */ Context getBindContext();

    default TransformState getCurrentState(int i, ViewTransformationHelper viewTransformationHelper) {
        return null;
    }

    default void initBind(ExpandableNotificationRow expandableNotificationRow) {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.resolveHeaderViews();
        }
    }

    default boolean proxyOnContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    default boolean resetTransformedView(View view, TransformState.TransformInfo transformInfo) {
        return false;
    }

    void resolveHeaderViewsPlus();

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    default void setIsChildInGroup(boolean z) {
    }

    default void setUpdateExpandability(boolean z) {
    }

    void updateTextStyleForAlpha(TextView textView, float f, int i);

    void updateTextStyleForAlpha(TextView textView, int i);
}

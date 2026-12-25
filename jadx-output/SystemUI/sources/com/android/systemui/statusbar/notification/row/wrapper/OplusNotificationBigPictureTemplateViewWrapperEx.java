package com.android.systemui.statusbar.notification.row.wrapper;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusNotificationBigPictureTemplateViewWrapperEx extends OplusNotificationTemplateViewWrapperEx {
    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default void bindAltExpandTarget(View view) {
        super.bindAltExpandTarget(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    /* synthetic */ void bindContext(Context context);

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default void bindExpandButton(View view, boolean z, View.OnClickListener onClickListener) {
        super.bindExpandButton(view, z, onClickListener);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    /* synthetic */ Context getBindContext();

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default TransformState getCurrentState(int i, ViewTransformationHelper viewTransformationHelper) {
        return super.getCurrentState(i, viewTransformationHelper);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default void initBind(ExpandableNotificationRow expandableNotificationRow) {
        super.initBind(expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default boolean proxyOnContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        return super.proxyOnContentUpdated(expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default boolean resetTransformedView(View view, TransformState.TransformInfo transformInfo) {
        return super.resetTransformedView(view, transformInfo);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default void setIsChildInGroup(boolean z) {
        super.setIsChildInGroup(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* bridge */ /* synthetic */ default void setUpdateExpandability(boolean z) {
        super.setUpdateExpandability(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* synthetic */ void updateTextStyleForAlpha(TextView textView, float f, int i);

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /* synthetic */ void updateTextStyleForAlpha(TextView textView, int i);
}

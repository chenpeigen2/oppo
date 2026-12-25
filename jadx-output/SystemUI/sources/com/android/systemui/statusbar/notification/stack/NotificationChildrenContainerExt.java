package com.android.systemui.statusbar.notification.stack;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.oplus.systemui.notification.row.group.OplusNotificationGroupExt;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationChildrenContainerExt implements NotificationEx, OplusNotificationGroupExt {
    public NotificationChildrenContainer notificationChildrenContainer;
    public int stackedNotificationMaskColor;

    public void applyCollapsedGroupHeaderExpandButton(View view) {
        View viewFindViewById;
        if (view == null || (viewFindViewById = view.findViewById(R.id.handwriting)) == null) {
            return;
        }
        viewFindViewById.setVisibility(0);
    }

    public final void bind(NotificationChildrenContainer notificationChildrenContainer) {
        setNotificationChildrenContainer(notificationChildrenContainer);
    }

    public void childResetRoundness(List<ExpandableNotificationRow> list) {
    }

    public int fixChildClipBottomAmount(int i, ExpandableNotificationRow expandableNotificationRow, ExpandableNotificationRow expandableNotificationRow2) {
        return i;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void flushIcon(NotificationChildrenContainer notificationChildrenContainer) {
        super.flushIcon(notificationChildrenContainer);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ int getCollapsedBottomPadding(Resources resources, int i, boolean z) {
        return super.getCollapsedBottomPadding(resources, i, z);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ int getGroupTopMargin(boolean z, boolean z2, float f, int i, boolean z3, boolean z4, NotificationChildrenContainer notificationChildrenContainer) {
        return super.getGroupTopMargin(z, z2, f, i, z3, z4, notificationChildrenContainer);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ int getGroupTopPaddingWhenCollapsed(int i, boolean z, NotificationChildrenContainer notificationChildrenContainer) {
        return super.getGroupTopPaddingWhenCollapsed(i, z, notificationChildrenContainer);
    }

    public Drawable getHeaderBgDrawable(View view, boolean z, ExpandableNotificationRow expandableNotificationRow) {
        return new ColorDrawable(expandableNotificationRow.calculateBgColor(true, true));
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ int getMinExpandHeight(HybridNotificationView hybridNotificationView, int i) {
        return super.getMinExpandHeight(hybridNotificationView, i);
    }

    public final NotificationChildrenContainer getNotificationChildrenContainer() {
        NotificationChildrenContainer notificationChildrenContainer = this.notificationChildrenContainer;
        if (notificationChildrenContainer != null) {
            return notificationChildrenContainer;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ ViewGroup getOplusExpandGroupHeaderView() {
        return super.getOplusExpandGroupHeaderView();
    }

    public int getStackedNotificationMaskColor() {
        return this.stackedNotificationMaskColor;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void initDimens(Resources resources) {
        super.initDimens(resources);
    }

    public void initLabel(NotificationHeaderViewWrapper notificationHeaderViewWrapper) {
    }

    public boolean isStackState() {
        return false;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void layoutHeader(NotificationChildrenContainer notificationChildrenContainer) {
        super.layoutHeader(notificationChildrenContainer);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void measureOplusExpandHeader(NotificationChildrenContainer notificationChildrenContainer, int i, int i2) {
        super.measureOplusExpandHeader(notificationChildrenContainer, i, i2);
    }

    public boolean needShowDivider(Context context) {
        return true;
    }

    public boolean needSkipChildrenClipping(ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    public void onAddNotification(ExpandableNotificationRow expandableNotificationRow) {
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void onChildrenViewAdded(NotificationChildrenContainer notificationChildrenContainer, View view) {
        super.onChildrenViewAdded(notificationChildrenContainer, view);
    }

    public void onRemoveNotification(ExpandableNotificationRow expandableNotificationRow) {
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void onRemoveTransientView(View view) {
        super.onRemoveTransientView(view);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void reInflate(NotificationChildrenContainer notificationChildrenContainer, View.OnClickListener onClickListener) {
        super.reInflate(notificationChildrenContainer, onClickListener);
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void recreateOplusNotificationHeader(NotificationChildrenContainer notificationChildrenContainer, View.OnClickListener onClickListener, boolean z) {
        super.recreateOplusNotificationHeader(notificationChildrenContainer, onClickListener, z);
    }

    public void resetChildDefaultRoundness(boolean z, List<ExpandableNotificationRow> list) {
    }

    public void setExpandButtonDefaultState(boolean z) {
    }

    public void setExpandButtonLabelState(ExpandableNotificationRow expandableNotificationRow, boolean z) {
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void setExpandButtonNumber(int i) {
        super.setExpandButtonNumber(i);
    }

    public void setLabelKey(String str) {
    }

    public final void setNotificationChildrenContainer(NotificationChildrenContainer notificationChildrenContainer) {
        this.notificationChildrenContainer = notificationChildrenContainer;
    }

    public void setStackedNotificationMaskColor(int i) {
        this.stackedNotificationMaskColor = i;
    }

    public void updateChildrenContainerHeaderText() {
    }

    public int updateIntrinsicHeight(NotificationChildrenContainer notificationChildrenContainer, int i, int i2, int i3, int i4) {
        return i3;
    }

    @Override // com.oplus.systemui.notification.row.group.OplusNotificationGroupExt
    public /* bridge */ /* synthetic */ void updateSingleLinePadding(ExpandableNotificationRow expandableNotificationRow, int i) {
        super.updateSingleLinePadding(expandableNotificationRow, i);
    }
}

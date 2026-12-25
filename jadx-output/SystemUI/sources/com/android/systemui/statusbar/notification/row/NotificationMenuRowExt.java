package com.android.systemui.statusbar.notification.row;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationMenuRowExt {
    NotificationMenuRow.NotificationMenuItem createConversationItemExt(Context context);

    NotificationMenuRow.NotificationMenuItem createInfoItem(Context context);

    default void createMenuViewsExt(boolean z, NotificationMenuRowPlugin notificationMenuRowPlugin, ArrayList<NotificationMenuRowPlugin.MenuItem> arrayList, Context context, boolean z2, boolean z3) {
    }

    default float getDismissThreshold(View view, ViewGroup viewGroup, int i) {
        return (view != null ? view.getWidth() : 0) * 0.6f;
    }

    default Size getIconSize(int i) {
        return new Size(i, i);
    }

    default boolean getShowOnLeft(View view, float f) {
        return f > 0.0f;
    }

    default int getSpaceForMenu(ViewGroup viewGroup, int i) {
        return i * (viewGroup != null ? viewGroup.getChildCount() : 0);
    }

    default NotificationSnooze inflaterNotificationSnooze(Context context) {
        return (NotificationSnooze) LayoutInflater.from(context).inflate(R.layout.notification_snooze, (ViewGroup) null, false);
    }

    default boolean isHeadsUpAnimatingAway(ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    default boolean isParentSnapped(ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    default boolean isShowNotificationSnooze(NotificationMenuRow notificationMenuRow) {
        return false;
    }

    default boolean isSingleLineType(ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    default boolean isSwipeToEnd(float f, NotificationMenuRowPlugin notificationMenuRowPlugin) {
        return false;
    }

    default boolean isSysUIHighPriority(boolean z, NotificationMenuRow notificationMenuRow, NotificationEntry notificationEntry) {
        return false;
    }

    default void onParentHeightUpdate(ExpandableView expandableView, ViewGroup viewGroup) {
    }

    default void performHapticFeedback(View view) {
        view.performHapticFeedback(4);
    }

    default void resetState(FrameLayout frameLayout, Map<View, ? extends NotificationMenuRowPlugin.MenuItem> map) {
    }

    @SuppressLint({"LongParameterList"})
    default void setMenuChildrenTranslation(float f, float f2, ViewGroup viewGroup, View view, Map<View, ? extends NotificationMenuRowPlugin.MenuItem> map, int i) {
    }

    default void setMenuViewBackground(NotificationMenuRowPlugin.MenuItem menuItem) {
    }

    default void updateSizeIfNeeded(Resources resources, boolean z) {
    }
}

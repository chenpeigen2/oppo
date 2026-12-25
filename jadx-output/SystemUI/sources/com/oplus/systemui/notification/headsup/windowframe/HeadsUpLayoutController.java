package com.oplus.systemui.notification.headsup.windowframe;

import android.content.Context;
import com.android.systemui.shade.ShadeHeadsUpTracker;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HeadsUpLayoutController implements ShadeHeadsUpTracker, HeadsUpTouchHelper.HeadsUpNotificationViewController, HeadsUpTouchHelper.Callback {
    private final Context context;
    private HeadsUpAppearanceController headsUpAppearanceController;
    private final HeadsUpLayout headsUpLayout;
    private final Lazy interactor;
    private ExpandableNotificationRow trackedHeadsUpNotificationRow;
    private final ArrayList<BiConsumer<ExpandableNotificationRow, String>> trackingHeadsUpListeners = new ArrayList<>();

    public HeadsUpLayoutController(Context context, Lazy lazy, HeadsUpLayout headsUpLayout, GroupExpansionManager groupExpansionManager) {
        this.context = context;
        this.interactor = lazy;
        this.headsUpLayout = headsUpLayout;
        ((GroupExpansionManagerImpl) groupExpansionManager).mOnGroupChangeListeners.add(headsUpLayout);
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public void addTrackingHeadsUpListener(BiConsumer<ExpandableNotificationRow, String> biConsumer) {
        this.trackingHeadsUpListeners.add(biConsumer);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.Callback
    public ExpandableView getChildAtRawPosition(float f, float f2) {
        NotificationEntry notificationEntryHeadsUpEntry = ((OplusHeadsUpNotificationInteractor) this.interactor.get()).headsUpEntry();
        if (notificationEntryHeadsUpEntry != null) {
            return notificationEntryHeadsUpEntry.getRow();
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.Callback
    public Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
    public int getSplitStatusBarHeight() {
        return 0;
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public ExpandableNotificationRow getTrackedHeadsUpNotification() {
        return this.trackedHeadsUpNotificationRow;
    }

    public final boolean hasHeadsUpFocus() {
        return this.headsUpLayout.hasHeadsUpFocus();
    }

    public final HeadsUpLayout headsUpLayout() {
        return this.headsUpLayout;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.Callback
    public final boolean isExpanded() {
        return false;
    }

    public final boolean isTrackingHeadsUp() {
        return this.headsUpLayout.isTrackingHeadsUp();
    }

    public final void notifyGroupChildAdded(ExpandableView expandableView) {
        this.headsUpLayout.notifyGroupChildAdded(expandableView);
    }

    public final void notifyGroupChildRemoved(ExpandableNotificationRow expandableNotificationRow) {
        this.headsUpLayout.notifyGroupChildRemoved(expandableNotificationRow);
    }

    public final void notifyMaterialColorChanged(boolean z) {
        this.headsUpLayout.onMaterialColorChanged(z);
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public void removeTrackingHeadsUpListener(BiConsumer<ExpandableNotificationRow, String> biConsumer) {
        this.trackingHeadsUpListeners.remove(biConsumer);
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController) {
        this.headsUpAppearanceController = headsUpAppearanceController;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
    public void setHeadsUpDraggingStartingHeight(int i) {
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
    public void setNoticesClick(boolean z) {
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
    public void setTrackedHeadsUp(ExpandableNotificationRow expandableNotificationRow, String str) {
        this.trackedHeadsUpNotificationRow = expandableNotificationRow;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
    public void setTrackingHeadsUpGroupBehaviorChild(boolean z) {
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.HeadsUpNotificationViewController
    public final void startExpand(float f, float f2, float f3) {
    }

    public final void updateSensitiveness() {
        HeadsUpLayout headsUpLayout = this.headsUpLayout;
        if (headsUpLayout.needsAnimation) {
            headsUpLayout.hideSensitiveNeedsAnimation = true;
            headsUpLayout.requestChildrenUpdate();
        }
    }
}

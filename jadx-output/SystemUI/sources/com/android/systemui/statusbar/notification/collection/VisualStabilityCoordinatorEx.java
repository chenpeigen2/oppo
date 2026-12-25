package com.android.systemui.statusbar.notification.collection;

import android.view.View;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class VisualStabilityCoordinatorEx {
    public void addViewGroupChangeAllowedCallback(View view, Function0 function0) {
    }

    public boolean getStopUpdateUiWhenSleep() {
        return true;
    }

    public void hadViewGroupChangeAllowedCallback(View view) {
    }

    public boolean isCapsuleDisallowUpdate(boolean z) {
        return false;
    }

    public boolean isEntrySectionReorderAllowed(ListEntry listEntry) {
        return false;
    }

    public boolean isOplusViewGroupChangeAllow(boolean z, NotificationEntry notificationEntry, NotifStabilityManager notifStabilityManager) {
        return true;
    }

    public boolean isPanelExpanded(ShadeInteractor shadeInteractor, boolean z, boolean z2) {
        return false;
    }

    public boolean isPanoramicAodShowAllDay() {
        return false;
    }

    public void notifyViewGroupChangeAllowed(View view) {
    }

    public void removeViewGroupChangeAllowed(View view) {
    }

    public void setCapsuleAnimatingStateListener(CapsuleAnimatingStateListener capsuleAnimatingStateListener) {
    }

    public void temporarilyAllowReOrder(String str, long j) {
    }
}

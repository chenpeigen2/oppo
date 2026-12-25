package com.android.systemui.statusbar.notification;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.notifications.ui.composable.row.BundleHeader$Scenes;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BundleInteractionLogger {
    public final boolean bundleContentsShown(BundleEntry bundleEntry) {
        if (bundleEntry.getBundleRepository().getLastCollapseTime() > 0) {
            return true;
        }
        MutableSceneTransitionLayoutState state = bundleEntry.getBundleRepository().getState();
        return Intrinsics.areEqual(state != null ? state.getCurrentScene() : null, BundleHeader$Scenes.INSTANCE.getExpanded());
    }

    public final void logBundleDismissed(BundleEntry bundleEntry) {
        FrameworkStatsLog.write(1000, BundleInteractedEvent.NOTIF_BUNDLE_DISMISSED.getId(), bundleEntry.getBundleRepository().getBundleType(), bundleContentsShown(bundleEntry));
    }
}

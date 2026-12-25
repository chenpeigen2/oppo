package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.NotificationChannel;
import com.android.systemui.statusbar.notification.collection.BundleSpec;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BundleCoordinator$bundler$1 extends NotifBundler {
    public List bundleIds;
    public List bundleSpecs;
    public BundleCoordinator$bundler$1$invalidator$1 invalidator;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler
    public final String getBundleIdOrNull(ListEntry listEntry) {
        NotificationChannel channel;
        String id;
        NotificationEntry summary;
        NotificationEntry representativeEntry;
        NotificationChannel channel2;
        String id2;
        BundleCoordinator.Companion companion = BundleCoordinator.Companion;
        String debugBundleAppName = companion.getDebugBundleAppName();
        if (debugBundleAppName != null && debugBundleAppName.length() != 0 && StringsKt__StringsKt.contains((CharSequence) listEntry.getKey(), (CharSequence) companion.getDebugBundleAppName(), false)) {
            return BundleSpec.Companion.getRECOMMENDED().getKey();
        }
        if (!(listEntry instanceof GroupEntry)) {
            NotificationEntry representativeEntry2 = ((NotificationEntry) listEntry).getRepresentativeEntry();
            if (representativeEntry2 == null || (channel = representativeEntry2.getChannel()) == null || (id = channel.getId()) == null || !this.bundleIds.contains(id)) {
                return null;
            }
            return id;
        }
        GroupEntry groupEntry = (GroupEntry) listEntry;
        if (groupEntry.getChildren().isEmpty() || (summary = groupEntry.getSummary()) == null || (representativeEntry = summary.getRepresentativeEntry()) == null || (channel2 = representativeEntry.getChannel()) == null || (id2 = channel2.getId()) == null || !this.bundleIds.contains(id2)) {
            return null;
        }
        return id2;
    }

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler
    public List<BundleSpec> getBundleSpecs() {
        return this.bundleSpecs;
    }
}

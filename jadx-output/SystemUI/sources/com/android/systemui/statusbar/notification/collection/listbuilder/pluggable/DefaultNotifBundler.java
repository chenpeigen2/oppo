package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.BundleSpec;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DefaultNotifBundler extends NotifBundler {
    public static final DefaultNotifBundler INSTANCE = new DefaultNotifBundler("DefaultNotifBundler");

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler
    public String getBundleIdOrNull(ListEntry listEntry) {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifBundler
    public List<BundleSpec> getBundleSpecs() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}

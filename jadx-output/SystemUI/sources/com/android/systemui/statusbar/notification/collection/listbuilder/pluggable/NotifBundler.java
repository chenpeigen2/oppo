package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import com.android.systemui.statusbar.notification.collection.BundleSpec;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotifBundler extends Pluggable {
    public NotifBundler(String str) {
        super(str);
    }

    public abstract String getBundleIdOrNull(ListEntry listEntry);

    public abstract List<BundleSpec> getBundleSpecs();
}

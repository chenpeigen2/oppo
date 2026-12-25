package com.oplus.systemui.statusbar.notification.collection;

import android.content.Context;
import com.android.systemui.statusbar.notification.collection.CleanRowComponentBuilderEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent;
import com.oplus.systemui.notification.headsup.nssl.HeadsUpTempViewCreator;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CleanRowComponentBuilderExImpl extends CleanRowComponentBuilderEx {
    private final Lazy tempViewCreator;

    public CleanRowComponentBuilderExImpl(Context context, Lazy lazy) {
        super(context);
        this.tempViewCreator = lazy;
    }

    @Override // com.android.systemui.statusbar.notification.collection.CleanRowComponentBuilderEx
    public void releaseExpandableNotificationRowComponentBuilder(ExpandableNotificationRowComponent.Builder builder) {
        ExpandableNotificationRow row;
        NotificationEntry temp = ((HeadsUpTempViewCreator) this.tempViewCreator.get()).getTemp();
        if (temp == null || (row = temp.getRow()) == null) {
            return;
        }
        builder.expandableNotificationRow(row).pipelineEntry(temp);
    }
}

package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda13 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ExpandableView expandableView = (ExpandableView) obj;
        int i = NotificationStackScrollLayout.$r8$clinit;
        expandableView.setBottomOverlap(0);
        expandableView.setTopOverlap(0);
    }
}

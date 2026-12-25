package com.android.systemui.statusbar;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationShelf$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ NotificationShelf f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return Integer.valueOf(this.f$0.updateNotificationClipHeight((ExpandableView) obj, ((Float) obj2).floatValue(), ((Integer) obj3).intValue()));
    }
}

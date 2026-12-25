package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HighPriorityProvider$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ HighPriorityProvider f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.isHighPriority((NotificationEntry) obj, this.f$1);
    }
}

package com.android.systemui.media;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Objects;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationMediaManager$3$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Objects.equals(((NotificationEntry) obj).getKey(), this.f$0);
    }
}

package com.android.systemui.statusbar.notification.collection;

import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda17 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        GroupEntry groupEntry = (GroupEntry) obj;
        return groupEntry.getSummary() == null && groupEntry.getChildren().isEmpty();
    }
}

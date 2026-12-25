package com.android.systemui.statusbar;

import java.util.Objects;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda5 implements Predicate {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        String str = this.f$0;
        int i = NotificationListener.$r8$clinit;
        return Objects.equals((String) obj, str);
    }
}

package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RouterInfoMediaManager$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ List f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        List list = this.f$0;
        boolean z = RouterInfoMediaManager.DEBUG;
        return !list.contains(((MediaRoute2Info) obj).getId());
    }
}

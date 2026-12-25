package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class InfoMediaManager$$ExternalSyntheticLambda2 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((MediaDevice) obj).getId().equals((String) obj2);
            default:
                return ((MediaRoute2Info) obj).getId().equals(((MediaRoute2Info) obj2).getId());
        }
    }
}

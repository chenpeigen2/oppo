package com.android.systemui.people;

import android.content.pm.ShortcutInfo;
import android.os.UserManager;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceUtils$$ExternalSyntheticLambda4 implements Predicate {
    public /* synthetic */ UserManager f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return !this.f$0.isQuietModeEnabled(((ShortcutInfo) obj).getUserHandle());
    }
}

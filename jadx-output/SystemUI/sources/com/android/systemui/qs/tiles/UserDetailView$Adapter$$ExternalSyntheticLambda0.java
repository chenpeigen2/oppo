package com.android.systemui.qs.tiles;

import com.android.systemui.qs.tiles.UserDetailView;
import com.android.systemui.user.data.source.UserRecord;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UserDetailView$Adapter$$ExternalSyntheticLambda0 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = UserDetailView.Adapter.$r8$clinit;
        return !((UserRecord) obj).isManageUsers;
    }
}

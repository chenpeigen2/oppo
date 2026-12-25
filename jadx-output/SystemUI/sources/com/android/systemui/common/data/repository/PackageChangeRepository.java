package com.android.systemui.common.data.repository;

import android.os.UserHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PackageChangeRepository {
    Flow getPackageInstallSessionsForPrimaryUser();

    Flow packageChanged(UserHandle userHandle);
}

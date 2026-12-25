package com.android.systemui.security.data.repository;

import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SecurityRepositoryImpl implements SecurityRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SecurityRepositoryImpl";
    private final CoroutineDispatcher bgDispatcher;
    private final Flow security = FlowConflatedKt.conflatedCallbackFlow(new SecurityRepositoryImpl$security$1(this, null));
    private final SecurityController securityController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SecurityRepositoryImpl(SecurityController securityController, CoroutineDispatcher coroutineDispatcher) {
        this.securityController = securityController;
        this.bgDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.security.data.repository.SecurityRepository
    public Flow getSecurity() {
        return this.security;
    }
}

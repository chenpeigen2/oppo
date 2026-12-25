package com.android.systemui.process.domain.interactor;

import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ProcessInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final Flow processUserReady;
    private final ProcessWrapper processWrapper;

    public ProcessInteractor(UserRepository userRepository, ProcessWrapper processWrapper, CoroutineDispatcher coroutineDispatcher) {
        this.processWrapper = processWrapper;
        this.bgDispatcher = coroutineDispatcher;
        this.processUserReady = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(userRepository.getUserInfos(), new ProcessInteractor$processUserReady$1(this, null)), coroutineDispatcher);
    }

    public final CoroutineDispatcher getBgDispatcher() {
        return this.bgDispatcher;
    }

    public final Flow getProcessUserReady() {
        return this.processUserReady;
    }
}

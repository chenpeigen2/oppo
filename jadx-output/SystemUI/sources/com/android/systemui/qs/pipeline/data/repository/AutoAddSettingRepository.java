package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutoAddSettingRepository implements AutoAddRepository {
    private final ConcurrentHashMap<Integer, UserAutoAddRepository> userAutoAddRepositories = new ConcurrentHashMap<>();
    private final UserAutoAddRepository.Factory userAutoAddRepositoryFactory;

    public AutoAddSettingRepository(UserAutoAddRepository.Factory factory) {
        this.userAutoAddRepositoryFactory = factory;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.AutoAddRepository
    public Object autoAddedTiles(int i, Continuation continuation) {
        ConcurrentHashMap<Integer, UserAutoAddRepository> concurrentHashMap = this.userAutoAddRepositories;
        Integer numBoxInt = Boxing.boxInt(i);
        UserAutoAddRepository userAutoAddRepository = concurrentHashMap.get(numBoxInt);
        if (userAutoAddRepository == null) {
            UserAutoAddRepository userAutoAddRepositoryCreate = this.userAutoAddRepositoryFactory.create(i);
            UserAutoAddRepository userAutoAddRepositoryPutIfAbsent = concurrentHashMap.putIfAbsent(numBoxInt, userAutoAddRepositoryCreate);
            userAutoAddRepository = userAutoAddRepositoryPutIfAbsent == null ? userAutoAddRepositoryCreate : userAutoAddRepositoryPutIfAbsent;
        }
        return userAutoAddRepository.autoAdded(continuation);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.AutoAddRepository
    public Object markTileAdded(int i, TileSpec tileSpec, Continuation continuation) {
        Object objMarkTileAdded;
        UserAutoAddRepository userAutoAddRepository = this.userAutoAddRepositories.get(Boxing.boxInt(i));
        return (userAutoAddRepository == null || (objMarkTileAdded = userAutoAddRepository.markTileAdded(tileSpec, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objMarkTileAdded;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.AutoAddRepository
    public Object reconcileRestore(RestoreData restoreData, Continuation continuation) {
        Object objReconcileRestore;
        UserAutoAddRepository userAutoAddRepository = this.userAutoAddRepositories.get(Boxing.boxInt(restoreData.getUserId()));
        return (userAutoAddRepository == null || (objReconcileRestore = userAutoAddRepository.reconcileRestore(restoreData, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objReconcileRestore;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.AutoAddRepository
    public Object unmarkTileAdded(int i, TileSpec tileSpec, Continuation continuation) {
        Object objUnmarkTileAdded;
        UserAutoAddRepository userAutoAddRepository = this.userAutoAddRepositories.get(Boxing.boxInt(i));
        return (userAutoAddRepository == null || (objUnmarkTileAdded = userAutoAddRepository.unmarkTileAdded(tileSpec, continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objUnmarkTileAdded;
    }
}

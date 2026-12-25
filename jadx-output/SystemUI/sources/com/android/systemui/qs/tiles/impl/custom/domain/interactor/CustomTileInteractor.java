package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

import android.os.UserHandle;
import android.service.quicksettings.Tile;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileDefaultsRepository;
import com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileInteractor {
    private final CoroutineContext backgroundContext;
    private UserHandle currentUser;
    private final CustomTileRepository customTileRepository;
    private final CustomTileDefaultsRepository defaultsRepository;
    private final CoroutineScope tileScope;
    private final TileSpec.CustomTileSpec tileSpec;
    private Job updatesJob;
    private final Mutex userMutex = MutexKt.Mutex(false);
    private final MutableSharedFlow tileUpdates = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor$initForUser$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomTileInteractor.this.initForUser(null, this);
        }
    }

    public CustomTileInteractor(TileSpec.CustomTileSpec customTileSpec, CustomTileDefaultsRepository customTileDefaultsRepository, CustomTileRepository customTileRepository, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.tileSpec = customTileSpec;
        this.defaultsRepository = customTileDefaultsRepository;
        this.customTileRepository = customTileRepository;
        this.tileScope = coroutineScope;
        this.backgroundContext = coroutineContext;
    }

    public final Tile getTile(UserHandle userHandle) {
        Tile tile = this.customTileRepository.getTile(userHandle);
        if (tile != null) {
            return tile;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Attempt to get a tile for a wrong user");
        return null;
    }

    public final Flow getTiles(UserHandle userHandle) {
        return this.customTileRepository.getTiles(userHandle);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initForUser(android.os.UserHandle r21, kotlin.coroutines.Continuation r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.domain.interactor.CustomTileInteractor.initForUser(android.os.UserHandle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object isTileActive(Continuation continuation) {
        return this.customTileRepository.isTileActive(continuation);
    }

    public final Object isTileToggleable(Continuation continuation) {
        return this.customTileRepository.isTileToggleable(continuation);
    }

    public final void updateTile(Tile tile) {
        this.tileUpdates.tryEmit(tile);
    }
}

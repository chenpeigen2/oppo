package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.content.ComponentName;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.quicksettings.Tile;
import com.android.systemui.qs.external.CustomTileStatePersister;
import com.android.systemui.qs.external.PackageManagerAdapter;
import com.android.systemui.qs.external.TileServiceKey;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileRepositoryImpl implements CustomTileRepository {
    private static final Companion Companion = new Companion();
    private final CoroutineContext backgroundContext;
    private final CustomTileStatePersister customTileStatePersister;
    private final PackageManagerAdapter packageManagerAdapter;
    private final TileSpec.CustomTileSpec tileSpec;
    private final Mutex tileUpdateMutex = MutexKt.Mutex(false);
    private final MutableSharedFlow tileWithUserState = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileWithUser {
        private final Tile tile;
        private final UserHandle user;

        public TileWithUser(UserHandle userHandle, Tile tile) {
            this.user = userHandle;
            this.tile = tile;
        }

        public final UserHandle component1() {
            return this.user;
        }

        public final Tile component2() {
            return this.tile;
        }

        public final TileWithUser copy(UserHandle userHandle, Tile tile) {
            return new TileWithUser(userHandle, tile);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TileWithUser)) {
                return false;
            }
            TileWithUser tileWithUser = (TileWithUser) obj;
            return Intrinsics.areEqual(this.user, tileWithUser.user) && Intrinsics.areEqual(this.tile, tileWithUser.tile);
        }

        public final Tile getTile() {
            return this.tile;
        }

        public final UserHandle getUser() {
            return this.user;
        }

        public final int hashCode() {
            return this.tile.hashCode() + (this.user.hashCode() * 31);
        }

        public String toString() {
            return "TileWithUser(user=" + this.user + ", tile=" + this.tile + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepositoryImpl$isTileActive$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomTileRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bundle bundle;
            UserHandle user;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            try {
                PackageManagerAdapter packageManagerAdapter = CustomTileRepositoryImpl.this.packageManagerAdapter;
                ComponentName componentName = CustomTileRepositoryImpl.this.tileSpec.getComponentName();
                TileWithUser currentTileWithUser = CustomTileRepositoryImpl.this.getCurrentTileWithUser();
                ServiceInfo serviceInfo = packageManagerAdapter.getServiceInfo(componentName, 794752, (currentTileWithUser == null || (user = currentTileWithUser.getUser()) == null) ? -2 : user.getIdentifier());
                if (serviceInfo != null && (bundle = serviceInfo.metaData) != null) {
                    if (bundle.getBoolean("android.service.quicksettings.ACTIVE_TILE", false)) {
                        z = true;
                    }
                }
            } catch (RemoteException unused) {
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepositoryImpl$isTileToggleable$2, reason: invalid class name and case insensitive filesystem */
    final class C15172 extends SuspendLambda implements Function2 {
        int label;

        public C15172(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomTileRepositoryImpl.this.new C15172(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15172) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bundle bundle;
            UserHandle user;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            try {
                PackageManagerAdapter packageManagerAdapter = CustomTileRepositoryImpl.this.packageManagerAdapter;
                ComponentName componentName = CustomTileRepositoryImpl.this.tileSpec.getComponentName();
                TileWithUser currentTileWithUser = CustomTileRepositoryImpl.this.getCurrentTileWithUser();
                ServiceInfo serviceInfo = packageManagerAdapter.getServiceInfo(componentName, 794752, (currentTileWithUser == null || (user = currentTileWithUser.getUser()) == null) ? -2 : user.getIdentifier());
                if (serviceInfo != null && (bundle = serviceInfo.metaData) != null) {
                    if (bundle.getBoolean("android.service.quicksettings.TOGGLEABLE_TILE", false)) {
                        z = true;
                    }
                }
            } catch (RemoteException unused) {
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepositoryImpl$restoreForTheUserIfNeeded$2, reason: invalid class name and case insensitive filesystem */
    final class C15182 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15182(UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomTileRepositoryImpl.this.new C15182(this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15182) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Tile state = CustomTileRepositoryImpl.this.customTileStatePersister.readState(CustomTileRepositoryImpl.access$getKey(CustomTileRepositoryImpl.this, this.$user));
                if (state == null) {
                    return null;
                }
                CustomTileRepositoryImpl customTileRepositoryImpl = CustomTileRepositoryImpl.this;
                UserHandle userHandle = this.$user;
                this.L$0 = SpillingKt.nullOutSpilledVariable(state);
                this.I$0 = 0;
                this.label = 1;
                if (customTileRepositoryImpl.updateWithTile(userHandle, state, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepositoryImpl$updateTile$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomTileRepositoryImpl.this.updateTile(null, false, null, this);
        }
    }

    public CustomTileRepositoryImpl(TileSpec.CustomTileSpec customTileSpec, CustomTileStatePersister customTileStatePersister, PackageManagerAdapter packageManagerAdapter, CoroutineContext coroutineContext) {
        this.tileSpec = customTileSpec;
        this.customTileStatePersister = customTileStatePersister;
        this.packageManagerAdapter = packageManagerAdapter;
        this.backgroundContext = coroutineContext;
    }

    public static final TileServiceKey access$getKey(CustomTileRepositoryImpl customTileRepositoryImpl, UserHandle userHandle) {
        return new TileServiceKey(customTileRepositoryImpl.tileSpec.getComponentName(), userHandle.getIdentifier());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TileWithUser getCurrentTileWithUser() {
        return (TileWithUser) CollectionsKt___CollectionsKt.lastOrNull(this.tileWithUserState.getReplayCache());
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository
    public Tile getTile(UserHandle userHandle) {
        TileWithUser currentTileWithUser = getCurrentTileWithUser();
        if (currentTileWithUser == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Tile is not set");
            return null;
        }
        if (Intrinsics.areEqual(currentTileWithUser.getUser(), userHandle)) {
            return currentTileWithUser.getTile();
        }
        return null;
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository
    public Flow getTiles(UserHandle userHandle) {
        MutableSharedFlow mutableSharedFlow = this.tileWithUserState;
        CustomTileRepositoryImpl$getTiles$$inlined$filter$1 customTileRepositoryImpl$getTiles$$inlined$filter$1 = new CustomTileRepositoryImpl$getTiles$$inlined$filter$1();
        customTileRepositoryImpl$getTiles$$inlined$filter$1.$this_unsafeTransform$inlined = mutableSharedFlow;
        customTileRepositoryImpl$getTiles$$inlined$filter$1.$user$inlined = userHandle;
        VarHandle.storeStoreFence();
        CustomTileRepositoryImpl$getTiles$$inlined$map$1 customTileRepositoryImpl$getTiles$$inlined$map$1 = new CustomTileRepositoryImpl$getTiles$$inlined$map$1();
        customTileRepositoryImpl$getTiles$$inlined$map$1.$this_unsafeTransform$inlined = customTileRepositoryImpl$getTiles$$inlined$filter$1;
        VarHandle.storeStoreFence();
        return customTileRepositoryImpl$getTiles$$inlined$map$1;
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository
    public Object isTileActive(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(null), continuation);
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository
    public Object isTileToggleable(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C15172(null), continuation);
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository
    public Object restoreForTheUserIfNeeded(UserHandle userHandle, boolean z, Continuation continuation) {
        if (z) {
            TileWithUser currentTileWithUser = getCurrentTileWithUser();
            if (!Intrinsics.areEqual(currentTileWithUser != null ? currentTileWithUser.getUser() : null, userHandle)) {
                return BuildersKt.withContext(this.backgroundContext, new C15182(userHandle, null), continuation);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateTile(android.os.UserHandle r11, boolean r12, kotlin.jvm.functions.Function1 r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepositoryImpl.updateTile(android.os.UserHandle, boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository
    public Object updateWithDefaults(UserHandle userHandle, CustomTileDefaults customTileDefaults, boolean z, Continuation continuation) throws Throwable {
        if (!(customTileDefaults instanceof CustomTileDefaults.Result)) {
            return Unit.INSTANCE;
        }
        CustomTileRepositoryImpl$$ExternalSyntheticLambda0 customTileRepositoryImpl$$ExternalSyntheticLambda0 = new CustomTileRepositoryImpl$$ExternalSyntheticLambda0();
        customTileRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        customTileRepositoryImpl$$ExternalSyntheticLambda0.f$1 = (CustomTileDefaults.Result) customTileDefaults;
        VarHandle.storeStoreFence();
        Object objUpdateTile = updateTile(userHandle, z, customTileRepositoryImpl$$ExternalSyntheticLambda0, continuation);
        return objUpdateTile == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateTile : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileRepository
    public Object updateWithTile(UserHandle userHandle, Tile tile, boolean z, Continuation continuation) throws Throwable {
        CustomTileRepositoryImpl$$ExternalSyntheticLambda1 customTileRepositoryImpl$$ExternalSyntheticLambda1 = new CustomTileRepositoryImpl$$ExternalSyntheticLambda1();
        customTileRepositoryImpl$$ExternalSyntheticLambda1.f$0 = tile;
        VarHandle.storeStoreFence();
        Object objUpdateTile = updateTile(userHandle, z, customTileRepositoryImpl$$ExternalSyntheticLambda1, continuation);
        return objUpdateTile == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateTile : Unit.INSTANCE;
    }
}

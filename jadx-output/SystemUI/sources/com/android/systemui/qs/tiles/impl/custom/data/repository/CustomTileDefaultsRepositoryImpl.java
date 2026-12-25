package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.content.ComponentName;
import android.content.Context;
import android.os.UserHandle;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileDefaultsRepositoryImpl implements CustomTileDefaultsRepository {
    private static final Companion Companion = new Companion();
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final SharedFlow defaults;
    private final MutableSharedFlow defaultsRequests;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultsRequest {
        private final ComponentName componentName;
        public final boolean force;
        private final UserHandle user;

        public DefaultsRequest(UserHandle userHandle, ComponentName componentName, boolean z) {
            this.user = userHandle;
            this.componentName = componentName;
            this.force = z;
        }

        public final UserHandle component1() {
            return this.user;
        }

        public final ComponentName component2() {
            return this.componentName;
        }

        public final DefaultsRequest copy(UserHandle userHandle, ComponentName componentName, boolean z) {
            return new DefaultsRequest(userHandle, componentName, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DefaultsRequest)) {
                return false;
            }
            DefaultsRequest defaultsRequest = (DefaultsRequest) obj;
            return Intrinsics.areEqual(this.user, defaultsRequest.user) && Intrinsics.areEqual(this.componentName, defaultsRequest.componentName) && this.force == defaultsRequest.force;
        }

        public final ComponentName getComponentName() {
            return this.componentName;
        }

        public final boolean getForce() {
            return this.force;
        }

        public final UserHandle getUser() {
            return this.user;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.force) + ((this.componentName.hashCode() + (this.user.hashCode() * 31)) * 31);
        }

        public String toString() {
            UserHandle userHandle = this.user;
            ComponentName componentName = this.componentName;
            StringBuilder sb = new StringBuilder("DefaultsRequest(user=");
            sb.append(userHandle);
            sb.append(", componentName=");
            sb.append(componentName);
            sb.append(", force=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.force);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultsResult {
        private final CustomTileDefaults data;
        private final UserHandle user;

        public DefaultsResult(UserHandle userHandle, CustomTileDefaults customTileDefaults) {
            this.user = userHandle;
            this.data = customTileDefaults;
        }

        public final UserHandle component1() {
            return this.user;
        }

        public final CustomTileDefaults component2() {
            return this.data;
        }

        public final DefaultsResult copy(UserHandle userHandle, CustomTileDefaults customTileDefaults) {
            return new DefaultsResult(userHandle, customTileDefaults);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DefaultsResult)) {
                return false;
            }
            DefaultsResult defaultsResult = (DefaultsResult) obj;
            return Intrinsics.areEqual(this.user, defaultsResult.user) && Intrinsics.areEqual(this.data, defaultsResult.data);
        }

        public final CustomTileDefaults getData() {
            return this.data;
        }

        public final UserHandle getUser() {
            return this.user;
        }

        public final int hashCode() {
            return this.data.hashCode() + (this.user.hashCode() * 31);
        }

        public String toString() {
            return "DefaultsResult(user=" + this.user + ", data=" + this.data + ")";
        }
    }

    public CustomTileDefaultsRepositoryImpl(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.backgroundDispatcher = coroutineDispatcher;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2);
        this.defaultsRequests = mutableSharedFlowMutableSharedFlow$default;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(mutableSharedFlowMutableSharedFlow$default, new CustomTileDefaultsRepositoryImpl$$ExternalSyntheticLambda0());
        CustomTileDefaultsRepositoryImpl$special$$inlined$map$1 customTileDefaultsRepositoryImpl$special$$inlined$map$1 = new CustomTileDefaultsRepositoryImpl$special$$inlined$map$1(0);
        customTileDefaultsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        customTileDefaultsRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaults = FlowKt.shareIn(customTileDefaultsRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 1);
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileDefaultsRepository
    public Flow defaults(UserHandle userHandle) {
        SharedFlow sharedFlow = this.defaults;
        CustomTileDefaultsRepositoryImpl$special$$inlined$map$1 customTileDefaultsRepositoryImpl$special$$inlined$map$1 = new CustomTileDefaultsRepositoryImpl$special$$inlined$map$1(1);
        customTileDefaultsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlow;
        customTileDefaultsRepositoryImpl$special$$inlined$map$1.this$0 = userHandle;
        VarHandle.storeStoreFence();
        CustomTileDefaultsRepositoryImpl$defaults$$inlined$map$1 customTileDefaultsRepositoryImpl$defaults$$inlined$map$1 = new CustomTileDefaultsRepositoryImpl$defaults$$inlined$map$1();
        customTileDefaultsRepositoryImpl$defaults$$inlined$map$1.$this_unsafeTransform$inlined = customTileDefaultsRepositoryImpl$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        return customTileDefaultsRepositoryImpl$defaults$$inlined$map$1;
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTileDefaultsRepository
    public void requestNewDefaults(UserHandle userHandle, ComponentName componentName, boolean z) {
        this.defaultsRequests.tryEmit(new DefaultsRequest(userHandle, componentName, z));
    }
}

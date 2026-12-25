package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.UserHandle;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTilePackageUpdatesRepositoryImpl implements CustomTilePackageUpdatesRepository {
    private static final Companion Companion = new Companion();
    private static final IntentFilter INTENT_FILTER;
    private final CoroutineContext backgroundCoroutineContext;
    private final Handler bgHandler;
    private final Context context;
    private final Map<UserHandle, Flow> perUserCache = new LinkedHashMap();
    private final CoroutineScope tileScope;
    private final TileSpec.CustomTileSpec tileSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final IntentFilter getINTENT_FILTER() {
            return CustomTilePackageUpdatesRepositoryImpl.INTENT_FILTER;
        }
    }

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addDataScheme("package");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        INTENT_FILTER = intentFilter;
    }

    public CustomTilePackageUpdatesRepositoryImpl(TileSpec.CustomTileSpec customTileSpec, Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext, Handler handler) {
        this.tileSpec = customTileSpec;
        this.context = context;
        this.tileScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        this.bgHandler = handler;
    }

    @Override // com.android.systemui.qs.tiles.impl.custom.data.repository.CustomTilePackageUpdatesRepository
    public Flow getPackageChangesForUser(UserHandle userHandle) {
        Flow flow;
        synchronized (this.perUserCache) {
            try {
                Map<UserHandle, Flow> map = this.perUserCache;
                Flow flowShareIn = map.get(userHandle);
                if (flowShareIn == null) {
                    Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$1(this, userHandle, null));
                    CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$filter$1 customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$filter$1 = new CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$filter$1();
                    customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$filter$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
                    customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$filter$1.this$0 = this;
                    VarHandle.storeStoreFence();
                    CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$map$1 customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$map$1 = new CustomTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$map$1();
                    customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$map$1.$this_unsafeTransform$inlined = customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$filter$1;
                    VarHandle.storeStoreFence();
                    flowShareIn = FlowKt.shareIn(FlowKt.flowOn(FlowKt.onCompletion(FlowKt.flowOn(customTilePackageUpdatesRepositoryImpl$createPackageChangesFlowForUser$$inlined$map$1, this.backgroundCoroutineContext), new CustomTilePackageUpdatesRepositoryImpl$getPackageChangesForUser$1$1$1(this, userHandle, null)), this.backgroundCoroutineContext), this.tileScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 0);
                    map.put(userHandle, flowShareIn);
                }
                flow = flowShareIn;
            } catch (Throwable th) {
                throw th;
            }
        }
        return flow;
    }
}

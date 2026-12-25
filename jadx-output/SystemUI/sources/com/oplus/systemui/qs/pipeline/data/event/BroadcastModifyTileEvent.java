package com.oplus.systemui.qs.pipeline.data.event;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.qs.pipeline.data.model.TileModifyEvent;
import com.oplus.systemui.qs.pipeline.data.model.TileModifySignal;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BroadcastModifyTileEvent implements TileModifyEvent {
    public static final Companion Companion = new Companion();
    private static final String HIDE_EXTRA = "hide";
    private static final String HIDE_TILES_SETTING = "op_sysui_qs_tiles_hide";
    private static final String INTENT_HIDE_TILE = "com.oplus.systemui.qs.hide_tile";
    private static final String POS_EXTRA = "position";
    private static final String TAG = "BroadcastModifyTileEvent";
    private static final String TITLE_EXTRA = "tile";
    private final CoroutineContext bgCoroutineContext;
    private final BroadcastDispatcher broadcastDispatcher;
    private final CopyOnWriteArrayList<TileSpec> hideTilesList = new CopyOnWriteArrayList<>();
    private final SecureSettings secureSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.event.BroadcastModifyTileEvent$modifyTilesSignal$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = BroadcastModifyTileEvent.this.new AnonymousClass2(this.$userId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((TileModifySignal) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TileModifySignal tileModifySignal = (TileModifySignal) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (tileModifySignal instanceof TileModifySignal.Remove) {
                BroadcastModifyTileEvent.this.hideTilesList.addAll(((TileModifySignal.Remove) tileModifySignal).getSpecs());
            } else {
                if (!(tileModifySignal instanceof TileModifySignal.Add)) {
                    return Unit.INSTANCE;
                }
                BroadcastModifyTileEvent.this.hideTilesList.remove(((TileModifySignal.Add) tileModifySignal).getSpec());
            }
            BroadcastModifyTileEvent broadcastModifyTileEvent = BroadcastModifyTileEvent.this;
            BroadcastModifyTileEvent.access$storeHideTiles(broadcastModifyTileEvent, this.$userId, broadcastModifyTileEvent.hideTilesList);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.event.BroadcastModifyTileEvent$modifyTilesSignal$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = BroadcastModifyTileEvent.this.new AnonymousClass3(this.$userId, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List listAccess$loadHideTiles = BroadcastModifyTileEvent.access$loadHideTiles(BroadcastModifyTileEvent.this, this.$userId);
                BroadcastModifyTileEvent.this.hideTilesList.clear();
                List list = listAccess$loadHideTiles;
                BroadcastModifyTileEvent.this.hideTilesList.addAll(list);
                TileModifySignal.Remove remove = new TileModifySignal.Remove(list);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(listAccess$loadHideTiles);
                this.label = 1;
                if (flowCollector.emit(remove, this) == coroutine_suspended) {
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

    public BroadcastModifyTileEvent(CoroutineContext coroutineContext, SecureSettings secureSettings, BroadcastDispatcher broadcastDispatcher) {
        this.bgCoroutineContext = coroutineContext;
        this.secureSettings = secureSettings;
        this.broadcastDispatcher = broadcastDispatcher;
    }

    public static final List access$loadHideTiles(BroadcastModifyTileEvent broadcastModifyTileEvent, int i) {
        TilesSettingConverter tilesSettingConverter = TilesSettingConverter.INSTANCE;
        String stringForUser = broadcastModifyTileEvent.secureSettings.getStringForUser(HIDE_TILES_SETTING, i);
        if (stringForUser == null) {
            stringForUser = "";
        }
        return tilesSettingConverter.toTilesList(stringForUser);
    }

    public static final void access$storeHideTiles(BroadcastModifyTileEvent broadcastModifyTileEvent, int i, List list) {
        broadcastModifyTileEvent.secureSettings.putStringForUser(HIDE_TILES_SETTING, CollectionsKt___CollectionsKt.joinToString$default(list, ",", null, null, new BroadcastModifyTileEvent$$ExternalSyntheticLambda1(), 30), i);
    }

    @Override // com.oplus.systemui.qs.pipeline.data.model.TileModifyEvent
    public Flow modifyTilesSignal(int i) {
        return (CustomizeFeatureOption.sIsTmoSignalViewLayout || CustomizeFeatureOption.sIsSprintSignalViewLayout) ? FlowKt.flowOn(FlowKt.onStart(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(this.broadcastDispatcher, new IntentFilter(INTENT_HIDE_TILE), UserHandle.of(i), 0, new BroadcastModifyTileEvent$$ExternalSyntheticLambda0(), 12), new AnonymousClass2(i, null)), new AnonymousClass3(i, null)), this.bgCoroutineContext) : FlowKt.emptyFlow();
    }
}

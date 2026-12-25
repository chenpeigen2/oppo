package com.android.systemui.qs.pipeline.data.repository;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.InternetTileMigration;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSSettingsRestoredBroadcastRepository implements QSSettingsRestoredRepository {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String AUTO_ADD_SETTING = "qs_auto_tiles";
    private static final String TAG = "QSSettingsRestoredBroadcastRepository";
    private static final String TILES_SETTING = "sysui_qs_tiles";
    private final CoroutineDispatcher backgroundDispatcher;
    private final DeviceProvisionedController deviceProvisionedController;
    private final QSPipelineLogger logger;
    private final Flow onUserSetupChangedForSomeUser;
    private final Flow restoreData;
    private final CoroutineScope scope;
    private static final Companion Companion = new Companion();
    private static final IntentFilter INTENT_FILTER = new IntentFilter("android.os.action.SETTING_RESTORED");
    private static final List<String> requiredExtras = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"setting_name", "previous_value", "new_value"});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final void access$validateIntent(Companion companion, Intent intent) {
            companion.getClass();
            for (String str : QSSettingsRestoredBroadcastRepository.requiredExtras) {
                if (!intent.hasExtra(str)) {
                    throw new IllegalStateException(intent + " doesn't have " + str);
                }
            }
        }
    }

    public QSSettingsRestoredBroadcastRepository(BroadcastDispatcher broadcastDispatcher, DeviceProvisionedController deviceProvisionedController, QSPipelineLogger qSPipelineLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.deviceProvisionedController = deviceProvisionedController;
        this.logger = qSPipelineLogger;
        this.scope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        Flow flowOnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new QSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1(this, null)), new QSSettingsRestoredBroadcastRepository$special$$inlined$emitOnStart$1(2, null));
        this.onUserSetupChangedForSomeUser = flowOnStart;
        Mutex Mutex = MutexKt.Mutex(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, INTENT_FILTER, UserHandle.ALL, 0, new QSSettingsRestoredBroadcastRepository$$ExternalSyntheticLambda0(), 12);
        QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1();
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        VarHandle.storeStoreFence();
        QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1(1);
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$this_unsafeTransform$inlined = qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$filter$1;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$mutex$inlined = Mutex;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$firstIntent$inlined = linkedHashMap;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1.$this_run$inlined = this;
        VarHandle.storeStoreFence();
        Flow flowM11148catch = FlowKt.m11148catch(qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1, new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4(3, null));
        QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1 qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12 = new QSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$1(0);
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$this_unsafeTransform$inlined = flowOnStart;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$mutex$inlined = Mutex;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$firstIntent$inlined = linkedHashMap;
        qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12.$this_run$inlined = this;
        VarHandle.storeStoreFence();
        this.restoreData = FlowKt.onEach(FlowKt.shareIn(FlowKt.buffer$default(10, 2, FlowKt.flowOn(FlowKt.merge(flowM11148catch, FlowKt.onEach(FlowKt.m11148catch(FlowKt.flattenConcat(qSSettingsRestoredBroadcastRepository$restoreData$lambda$9$$inlined$map$12), new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$2(3, null)), new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3(this, null))), coroutineDispatcher)), coroutineScope, SharingStarted.Companion.getEagerly(), 0), new QSSettingsRestoredBroadcastRepository$restoreData$2(2, qSPipelineLogger, QSPipelineLogger.class, "logSettingsRestored", "logSettingsRestored(Lcom/android/systemui/qs/pipeline/data/model/RestoreData;)V", 4));
    }

    public static final RestoreData access$processIntents(QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository, int i, Intent intent, Intent intent2) {
        Pair pair;
        Companion companion = Companion;
        Companion.access$validateIntent(companion, intent);
        Companion.access$validateIntent(companion, intent2);
        String stringExtra = intent.getStringExtra("setting_name");
        String stringExtra2 = intent2.getStringExtra("setting_name");
        if (Intrinsics.areEqual(stringExtra, "sysui_qs_tiles") && Intrinsics.areEqual(stringExtra2, AUTO_ADD_SETTING)) {
            pair = TuplesKt.to(intent, intent2);
        } else {
            if (!Intrinsics.areEqual(stringExtra, AUTO_ADD_SETTING) || !Intrinsics.areEqual(stringExtra2, "sysui_qs_tiles")) {
                throw new IllegalStateException("Wrong intents (" + intent + ", " + intent2 + ")");
            }
            pair = TuplesKt.to(intent2, intent);
        }
        Intent intent3 = (Intent) pair.component1();
        Intent intent4 = (Intent) pair.component2();
        String stringExtra3 = intent3.getStringExtra("new_value");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        TilesSettingConverter tilesSettingConverter = TilesSettingConverter.INSTANCE;
        List<TileSpec> tilesList = tilesSettingConverter.toTilesList(stringExtra3);
        List<TileSpec> listMigrateInternetTile = InternetTileMigration.migrateInternetTile(tilesList);
        if (!Intrinsics.areEqual(listMigrateInternetTile, tilesList)) {
            qSSettingsRestoredBroadcastRepository.logger.logInternetTileMigrationOnRestore(i);
        }
        String stringExtra4 = intent4.getStringExtra("new_value");
        return new RestoreData(listMigrateInternetTile, tilesSettingConverter.toTilesSet(stringExtra4 != null ? stringExtra4 : ""), i, null);
    }

    public static final RestoreData access$processSingleIntent(QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository, int i, Intent intent) {
        Companion.access$validateIntent(Companion, intent);
        if (Intrinsics.areEqual(intent.getStringExtra("setting_name"), "sysui_qs_tiles")) {
            String stringExtra = intent.getStringExtra("new_value");
            if (stringExtra == null) {
                stringExtra = "";
            }
            return new RestoreData(TilesSettingConverter.INSTANCE.toTilesList(stringExtra), SetsKt__SetsKt.emptySet(), i, null);
        }
        throw new IllegalStateException("Single intent restored for user " + i + " is not tiles: " + intent);
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredRepository
    public Flow getRestoreData() {
        return this.restoreData;
    }
}

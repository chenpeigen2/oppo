package com.android.systemui.qs.panels.data.repository;

import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.backup.BackupHelper;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TilesUpgradePath;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.user.data.repository.UserRepository;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSPreferencesRepository {
    public static final Companion Companion = new Companion();
    private static final String EDIT_TOOLTIP_SHOWN_KEY = "edit_tooltip_shown";
    public static final String FILE_NAME = "quick_settings_prefs";
    private static final String LARGE_TILES_DEFAULT_KEY = "large_tiles_default";
    private static final String LARGE_TILES_SPECS_KEY = "large_tiles_specs";
    private static final String TAG = "QSPreferencesRepository";
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow backupRestorationEvents;
    private final DefaultLargeTilesRepository defaultLargeTilesRepository;
    private final Flow editTooltipShown;
    private final Flow largeTilesSpecs;
    private final LogBuffer logBuffer;
    private final Lazy logger$delegate;
    private final UserFileManager userFileManager;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.data.repository.QSPreferencesRepository$deleteLargeTileDataJob$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ QSPreferencesRepository this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.this$0.getSharedPrefs(((UserInfo) obj).id).edit().remove(QSPreferencesRepository.LARGE_TILES_SPECS_KEY).remove(QSPreferencesRepository.LARGE_TILES_DEFAULT_KEY).apply();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$8-RB_bCkIj3S_keA_wUdOAOITDw, reason: not valid java name */
    public static Logger m6432$r8$lambda$8RB_bCkIj3S_keA_wUdOAOITDw(QSPreferencesRepository qSPreferencesRepository) {
        return new Logger(qSPreferencesRepository.logBuffer, TAG);
    }

    public QSPreferencesRepository(UserFileManager userFileManager, UserRepository userRepository, DefaultLargeTilesRepository defaultLargeTilesRepository, CoroutineDispatcher coroutineDispatcher, LogBuffer logBuffer, BroadcastDispatcher broadcastDispatcher) {
        this.userFileManager = userFileManager;
        this.userRepository = userRepository;
        this.defaultLargeTilesRepository = defaultLargeTilesRepository;
        this.backgroundDispatcher = coroutineDispatcher;
        this.logBuffer = logBuffer;
        QSPreferencesRepository$$ExternalSyntheticLambda0 qSPreferencesRepository$$ExternalSyntheticLambda0 = new QSPreferencesRepository$$ExternalSyntheticLambda0();
        qSPreferencesRepository$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.logger$delegate = LazyKt__LazyJVMKt.lazy(qSPreferencesRepository$$ExternalSyntheticLambda0);
        Flow flowOnStart = FlowKt.onStart(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter(BackupHelper.ACTION_RESTORE_FINISHED), (UserHandle) null, 4, "com.android.systemui.permission.SELF", 2), new QSPreferencesRepository$backupRestorationEvents$1(this, null)), new QSPreferencesRepository$special$$inlined$emitOnStart$1(2, null));
        this.backupRestorationEvents = flowOnStart;
        this.largeTilesSpecs = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.combine(flowOnStart, userRepository.selectedUserInfo(), QSPreferencesRepository$largeTilesSpecs$3.INSTANCE), new QSPreferencesRepository$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        this.editTooltipShown = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.combine(flowOnStart, userRepository.selectedUserInfo(), QSPreferencesRepository$editTooltipShown$3.INSTANCE), new QSPreferencesRepository$special$$inlined$flatMapLatest$2(this, null)), coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Logger getLogger() {
        return (Logger) this.logger$delegate.getValue();
    }

    public static void setLargeTilesDefault(SharedPreferences sharedPreferences, boolean z) {
        sharedPreferences.edit().putBoolean(LARGE_TILES_DEFAULT_KEY, z).apply();
    }

    public static void writeLargeTileSpecs(SharedPreferences sharedPreferences, Set set) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Set set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        editorEdit.putStringSet(LARGE_TILES_SPECS_KEY, CollectionsKt___CollectionsKt.toSet(arrayList)).apply();
    }

    public final Object deleteLargeTileDataJob(Continuation continuation) {
        Flow flowSelectedUserInfo = this.userRepository.selectedUserInfo();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowSelectedUserInfo.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Flow getEditTooltipShown() {
        return this.editTooltipShown;
    }

    public final Set<TileSpec> getLargeTilesForUser(int i) {
        return getLargeTilesSpecs(getSharedPrefs(i));
    }

    public final Set getLargeTilesSpecs(SharedPreferences sharedPreferences) {
        Set<TileSpec> defaultLargeTiles = this.defaultLargeTilesRepository.getDefaultLargeTiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(defaultLargeTiles, 10));
        Iterator<T> it = defaultLargeTiles.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        Set<String> stringSet = sharedPreferences.getStringSet(LARGE_TILES_SPECS_KEY, CollectionsKt___CollectionsKt.toSet(arrayList));
        if (stringSet != null) {
            Set<String> set = stringSet;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            for (String str : set) {
                TileSpec.Companion companion = TileSpec.Companion;
                str.getClass();
                arrayList2.add(companion.create(str));
            }
            Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList2);
            if (set2 != null) {
                return set2;
            }
        }
        return this.defaultLargeTilesRepository.getDefaultLargeTiles();
    }

    public final SharedPreferences getSharedPrefs(int i) {
        return this.userFileManager.getSharedPreferences(FILE_NAME, 0, i);
    }

    public final void removeLargeTileSpecs(Set<? extends TileSpec> set) {
        SharedPreferences sharedPrefs = getSharedPrefs(this.userRepository.getSelectedUserInfo().id);
        writeLargeTileSpecs(sharedPrefs, SetsKt___SetsKt.minus(getLargeTilesSpecs(sharedPrefs), (Iterable) set));
        setLargeTilesDefault(sharedPrefs, false);
    }

    public final void setInitialOrUpgradeLargeTiles(TilesUpgradePath tilesUpgradePath, int i) {
        SharedPreferences sharedPrefs = getSharedPrefs(i);
        if (tilesUpgradePath instanceof TilesUpgradePath.DefaultSet) {
            writeLargeTileSpecs(sharedPrefs, this.defaultLargeTilesRepository.getDefaultLargeTiles());
            Logger.i$default(getLogger(), "Large tiles set to default on init", null, 2, null);
            setLargeTilesDefault(sharedPrefs, true);
            return;
        }
        if (tilesUpgradePath instanceof TilesUpgradePath.RestoreFromBackup) {
            if (sharedPrefs.getBoolean(LARGE_TILES_DEFAULT_KEY, false) || !sharedPrefs.contains(LARGE_TILES_SPECS_KEY)) {
                TilesUpgradePath.RestoreFromBackup restoreFromBackup = (TilesUpgradePath.RestoreFromBackup) tilesUpgradePath;
                writeLargeTileSpecs(sharedPrefs, restoreFromBackup.m6517unboximpl());
                Logger.i$default(getLogger(), "Tiles restored from backup set to large: " + restoreFromBackup.m6517unboximpl(), null, 2, null);
                setLargeTilesDefault(sharedPrefs, false);
                return;
            }
            return;
        }
        if (!(tilesUpgradePath instanceof TilesUpgradePath.ReadFromSettings)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        if (sharedPrefs.contains(LARGE_TILES_SPECS_KEY)) {
            return;
        }
        TilesUpgradePath.ReadFromSettings readFromSettings = (TilesUpgradePath.ReadFromSettings) tilesUpgradePath;
        writeLargeTileSpecs(sharedPrefs, readFromSettings.m6515unboximpl());
        Logger.i$default(getLogger(), "Tiles read from settings set to large: " + readFromSettings.m6515unboximpl(), null, 2, null);
        setLargeTilesDefault(sharedPrefs, false);
    }

    public final void setLargeTilesForUser(int i, Set<? extends TileSpec> set) {
        writeLargeTileSpecs(getSharedPrefs(i), set);
    }

    public final void writeEditTooltipShown(boolean z) {
        SharedPreferences.Editor editorEdit = getSharedPrefs(this.userRepository.getSelectedUserInfo().id).edit();
        editorEdit.putBoolean(EDIT_TOOLTIP_SHOWN_KEY, z);
        editorEdit.apply();
    }

    public final void writeLargeTileSpecs(Set<? extends TileSpec> set, boolean z) {
        SharedPreferences sharedPrefs = getSharedPrefs(this.userRepository.getSelectedUserInfo().id);
        writeLargeTileSpecs(sharedPrefs, set);
        if (z) {
            setLargeTilesDefault(sharedPrefs, false);
        }
    }

    public final Flow getLargeTilesSpecs() {
        return this.largeTilesSpecs;
    }
}

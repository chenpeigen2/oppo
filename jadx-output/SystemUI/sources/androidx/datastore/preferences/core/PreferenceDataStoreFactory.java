package androidx.datastore.preferences.core;

import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.FileStorage;
import androidx.datastore.core.Storage;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PreferenceDataStoreFactory {
    public static final PreferenceDataStoreFactory INSTANCE = new PreferenceDataStoreFactory();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataStore create$default(PreferenceDataStoreFactory preferenceDataStoreFactory, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, CoroutineScope coroutineScope, Function0 function0, int i) {
        if ((i & 1) != 0) {
            replaceFileCorruptionHandler = null;
        }
        if ((i & 2) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob(null)));
        }
        return preferenceDataStoreFactory.create(replaceFileCorruptionHandler, (List<? extends DataMigration>) list, coroutineScope, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataStore createWithPath$default(PreferenceDataStoreFactory preferenceDataStoreFactory, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, Function0 function0, int i) {
        if ((i & 1) != 0) {
            replaceFileCorruptionHandler = null;
        }
        if ((i & 2) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return preferenceDataStoreFactory.createWithPath(replaceFileCorruptionHandler, list, CoroutineScopeKt.CoroutineScope(Actual_jvmAndroidKt.ioDispatcher().plus(SupervisorKt.SupervisorJob(null))), function0);
    }

    public final DataStore create(Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, CoroutineScope coroutineScope) {
        DataStore.Builder builder = new DataStore.Builder(storage, coroutineScope.getCoroutineContext().get(Job.Key) == null ? coroutineScope.getCoroutineContext().plus(JobKt.Job(null)) : coroutineScope.getCoroutineContext());
        if (replaceFileCorruptionHandler != null) {
            builder.setCorruptionHandler(replaceFileCorruptionHandler);
        }
        return new PreferenceDataStore(builder.addMigrations(list).build());
    }

    public final DataStore createWithPath(ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, CoroutineScope coroutineScope, Function0 function0) {
        PreferenceDataStoreFactory$$ExternalSyntheticLambda0 preferenceDataStoreFactory$$ExternalSyntheticLambda0 = new PreferenceDataStoreFactory$$ExternalSyntheticLambda0(1);
        preferenceDataStoreFactory$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        return create(replaceFileCorruptionHandler, list, coroutineScope, preferenceDataStoreFactory$$ExternalSyntheticLambda0);
    }

    public final DataStore createWithPath(ReplaceFileCorruptionHandler replaceFileCorruptionHandler, Function0 function0) {
        return createWithPath$default(this, replaceFileCorruptionHandler, null, function0, 6);
    }

    public final DataStore createWithPath(Function0 function0) {
        return createWithPath$default(this, null, null, function0, 7);
    }

    public final DataStore createWithPath(ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, Function0 function0) {
        return createWithPath$default(this, replaceFileCorruptionHandler, list, function0, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataStore create$default(PreferenceDataStoreFactory preferenceDataStoreFactory, Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List list, int i) {
        if ((i & 2) != 0) {
            replaceFileCorruptionHandler = null;
        }
        if ((i & 4) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return preferenceDataStoreFactory.create(storage, replaceFileCorruptionHandler, (List<? extends DataMigration>) list, CoroutineScopeKt.CoroutineScope(Actual_jvmAndroidKt.ioDispatcher().plus(SupervisorKt.SupervisorJob(null))));
    }

    public final DataStore create(Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler) {
        return create$default(this, storage, replaceFileCorruptionHandler, null, 12);
    }

    public final DataStore create(Storage storage, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list) {
        return create$default(this, storage, replaceFileCorruptionHandler, list, 8);
    }

    public final DataStore create(ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, Function0 function0) {
        return create$default(this, replaceFileCorruptionHandler, list, null, function0, 4);
    }

    public final DataStore create(ReplaceFileCorruptionHandler replaceFileCorruptionHandler, Function0 function0) {
        return create$default(this, replaceFileCorruptionHandler, null, null, function0, 6);
    }

    public final DataStore create(Function0 function0) {
        return create$default(this, null, null, null, function0, 7);
    }

    public final DataStore create(ReplaceFileCorruptionHandler replaceFileCorruptionHandler, List<? extends DataMigration> list, CoroutineScope coroutineScope, Function0 function0) {
        PreferencesFileSerializer preferencesFileSerializer = PreferencesFileSerializer.INSTANCE;
        PreferenceDataStoreFactory$$ExternalSyntheticLambda0 preferenceDataStoreFactory$$ExternalSyntheticLambda0 = new PreferenceDataStoreFactory$$ExternalSyntheticLambda0(0);
        preferenceDataStoreFactory$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        return new PreferenceDataStore(create(new FileStorage(preferencesFileSerializer, preferenceDataStoreFactory$$ExternalSyntheticLambda0), replaceFileCorruptionHandler, list, coroutineScope));
    }

    public final DataStore create(Storage storage) {
        return create$default(this, storage, null, null, 14);
    }
}

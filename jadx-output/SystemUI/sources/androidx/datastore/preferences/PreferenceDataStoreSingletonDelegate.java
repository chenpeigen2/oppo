package androidx.datastore.preferences;

import android.content.Context;
import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PreferenceDataStoreSingletonDelegate implements ReadOnlyProperty {
    private volatile DataStore INSTANCE;
    private final ReplaceFileCorruptionHandler corruptionHandler;
    private final Object lock = new Object();
    private final String name;
    private final Function1 produceMigrations;
    private final CoroutineScope scope;

    public static File $r8$lambda$n_JROCQhFBE9lHuSpefRs1uNEcA(Context context, PreferenceDataStoreSingletonDelegate preferenceDataStoreSingletonDelegate) {
        context.getClass();
        return PreferenceDataStoreFile.preferencesDataStoreFile(context, preferenceDataStoreSingletonDelegate.name);
    }

    public PreferenceDataStoreSingletonDelegate(String str, ReplaceFileCorruptionHandler replaceFileCorruptionHandler, Function1 function1, CoroutineScope coroutineScope) {
        this.name = str;
        this.corruptionHandler = replaceFileCorruptionHandler;
        this.produceMigrations = function1;
        this.scope = coroutineScope;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public DataStore getValue(Context context, KProperty kProperty) {
        DataStore dataStore;
        DataStore dataStore2 = this.INSTANCE;
        if (dataStore2 != null) {
            return dataStore2;
        }
        synchronized (this.lock) {
            try {
                if (this.INSTANCE == null) {
                    Context applicationContext = context.getApplicationContext();
                    PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.INSTANCE;
                    ReplaceFileCorruptionHandler replaceFileCorruptionHandler = this.corruptionHandler;
                    Function1 function1 = this.produceMigrations;
                    applicationContext.getClass();
                    List<? extends DataMigration> list = (List) function1.invoke(applicationContext);
                    CoroutineScope coroutineScope = this.scope;
                    PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 = new PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0();
                    preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$0 = applicationContext;
                    preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0.f$1 = this;
                    VarHandle.storeStoreFence();
                    this.INSTANCE = preferenceDataStoreFactory.create(replaceFileCorruptionHandler, list, coroutineScope, preferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0);
                }
                dataStore = this.INSTANCE;
                dataStore.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return dataStore;
    }
}

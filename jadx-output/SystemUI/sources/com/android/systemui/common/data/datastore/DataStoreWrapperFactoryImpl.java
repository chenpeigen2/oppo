package com.android.systemui.common.data.datastore;

import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import com.android.systemui.settings.UserFileManager;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DataStoreWrapperFactoryImpl implements DataStoreWrapperFactory {
    private final UserFileManager userFileManager;

    public DataStoreWrapperFactoryImpl(UserFileManager userFileManager) {
        this.userFileManager = userFileManager;
    }

    @Override // com.android.systemui.common.data.datastore.DataStoreWrapperFactory
    public DataStoreWrapper create(String str, int i, CoroutineScope coroutineScope) {
        PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda0());
        DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1 dataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1 = new DataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1();
        dataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1.f$0 = this;
        dataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1.f$1 = str;
        dataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1.f$2 = i;
        VarHandle.storeStoreFence();
        return new DataStoreWrapperImpl(PreferenceDataStoreFactory.create$default(preferenceDataStoreFactory, replaceFileCorruptionHandler, null, coroutineScope, dataStoreWrapperFactoryImpl$$ExternalSyntheticLambda1, 2));
    }
}

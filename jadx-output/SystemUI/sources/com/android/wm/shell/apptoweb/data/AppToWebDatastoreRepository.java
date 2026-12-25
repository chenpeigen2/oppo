package com.android.wm.shell.apptoweb.data;

import android.content.Context;
import androidx.datastore.DataStoreFile;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.android.framework.protobuf.InvalidProtocolBufferException;
import com.android.wm.shell.apptoweb.data.AppToWebProto;
import com.android.wm.shell.apptoweb.data.AppToWebUserRepository;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppToWebDatastoreRepository {
    private static final String APP_TO_WEB_DATASTORE_FILEPATH = "APP_TO_WEB.pb";
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AppToWebDatastoreRepository";
    private final DataStore dataStore;
    private final Flow dataStoreFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.data.AppToWebDatastoreRepository$updateFirstRunPromptAckedPackages$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<Integer, Set<String>> $firstRunPromptAckedPackagesByUserId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<Integer, Set<String>> map, Continuation continuation) {
            super(2, continuation);
            this.$firstRunPromptAckedPackagesByUserId = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$firstRunPromptAckedPackagesByUserId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AppToWebProto appToWebProto, Continuation continuation) {
            return ((AnonymousClass2) create(appToWebProto, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AppToWebProto appToWebProto = (AppToWebProto) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AppToWebProto.Builder builder = appToWebProto.toBuilder();
            for (Map.Entry<Integer, Set<String>> entry : this.$firstRunPromptAckedPackagesByUserId.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                Set<String> value = entry.getValue();
                AppToWebUserRepository.Builder builder2 = builder.getAppToWebRepoByUserOrDefault(iIntValue, AppToWebUserRepository.newBuilder().build()).toBuilder();
                builder2.clearFirstRunPromptAckedPackages().addAllFirstRunPromptAckedPackages(CollectionsKt___CollectionsKt.toList(value));
                builder.putAppToWebRepoByUser(iIntValue, builder2.build());
            }
            return builder.build();
        }
    }

    public AppToWebDatastoreRepository(Context context, @ShellBackgroundThread CoroutineScope coroutineScope) {
        DataStoreFactory dataStoreFactory = DataStoreFactory.INSTANCE;
        Companion.AppToWebProtoSerializer appToWebProtoSerializer = Companion.AppToWebProtoSerializer.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new AppToWebDatastoreRepository$$ExternalSyntheticLambda0());
        AppToWebDatastoreRepository$$ExternalSyntheticLambda1 appToWebDatastoreRepository$$ExternalSyntheticLambda1 = new AppToWebDatastoreRepository$$ExternalSyntheticLambda1();
        appToWebDatastoreRepository$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        this(DataStoreFactory.create$default(dataStoreFactory, appToWebProtoSerializer, replaceFileCorruptionHandler, null, coroutineScope, appToWebDatastoreRepository$$ExternalSyntheticLambda1, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppToWebProto _init_$lambda$0(CorruptionException corruptionException) {
        return AppToWebProto.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File _init_$lambda$1(Context context) {
        return DataStoreFile.dataStoreFile(context, APP_TO_WEB_DATASTORE_FILEPATH);
    }

    public final Object getAppToWebProto(Continuation continuation) {
        return FlowKt.first(this.dataStoreFlow, continuation);
    }

    public final Flow getDataStoreFlow() {
        return this.dataStoreFlow;
    }

    public final Object updateFirstRunPromptAckedPackages(Map<Integer, Set<String>> map, Continuation continuation) {
        Object objUpdateData = this.dataStore.updateData(new AnonymousClass2(map, null), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AppToWebProtoSerializer implements Serializer {
            public static final AppToWebProtoSerializer INSTANCE = new AppToWebProtoSerializer();
            private static final AppToWebProto defaultValue = AppToWebProto.getDefaultInstance();

            private AppToWebProtoSerializer() {
            }

            @Override // androidx.datastore.core.Serializer
            public Object readFrom(InputStream inputStream, Continuation continuation) throws CorruptionException {
                try {
                    AppToWebProto from = AppToWebProto.parseFrom(inputStream);
                    from.getClass();
                    return from;
                } catch (InvalidProtocolBufferException e) {
                    throw new CorruptionException("Cannot read proto.", e);
                }
            }

            @Override // androidx.datastore.core.Serializer
            public AppToWebProto getDefaultValue() {
                return defaultValue;
            }

            @Override // androidx.datastore.core.Serializer
            public Object writeTo(AppToWebProto appToWebProto, OutputStream outputStream, Continuation continuation) {
                appToWebProto.writeTo(outputStream);
                return Unit.INSTANCE;
            }
        }

        private Companion() {
        }
    }

    public AppToWebDatastoreRepository(DataStore dataStore) {
        this.dataStore = dataStore;
        this.dataStoreFlow = FlowKt.m11148catch(dataStore.getData(), new AppToWebDatastoreRepository$dataStoreFlow$1(null));
    }
}

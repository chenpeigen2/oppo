package com.android.wm.shell.desktopmode.education.data;

import android.content.Context;
import androidx.datastore.DataStoreFile;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.android.framework.protobuf.InvalidProtocolBufferException;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.desktopmode.education.data.WindowingEducationProto;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppToWebEducationDatastoreRepository {
    private static final String APP_TO_WEB_EDUCATION_DATASTORE_FILEPATH = "app_to_web_education.pb";
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AppToWebEducationDatastoreRepository";
    private final DataStore dataStore;
    private final Flow dataStoreFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppToWebEducationDatastoreRepository.this.updateEducationShownCount(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowingEducationProto.AppToWebEducation.Builder $currentAppHandleProto;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(WindowingEducationProto.AppToWebEducation.Builder builder, Continuation continuation) {
            super(2, continuation);
            this.$currentAppHandleProto = builder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$currentAppHandleProto, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WindowingEducationProto windowingEducationProto, Continuation continuation) {
            return ((AnonymousClass2) create(windowingEducationProto, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WindowingEducationProto windowingEducationProto = (WindowingEducationProto) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return windowingEducationProto.toBuilder().setAppToWebEducation(this.$currentAppHandleProto).build();
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateFeatureUsedTimestampMillis$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18812 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isViewed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18812(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isViewed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18812 c18812 = new C18812(this.$isViewed, continuation);
            c18812.L$0 = obj;
            return c18812;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WindowingEducationProto windowingEducationProto, Continuation continuation) {
            return ((C18812) create(windowingEducationProto, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WindowingEducationProto windowingEducationProto = (WindowingEducationProto) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$isViewed) {
                WindowingEducationProto windowingEducationProtoBuild = windowingEducationProto.toBuilder().setFeatureUsedTimestampMillis(System.currentTimeMillis()).build();
                windowingEducationProtoBuild.getClass();
                return windowingEducationProtoBuild;
            }
            WindowingEducationProto windowingEducationProtoBuild2 = windowingEducationProto.toBuilder().clearFeatureUsedTimestampMillis().build();
            windowingEducationProtoBuild2.getClass();
            return windowingEducationProtoBuild2;
        }
    }

    public AppToWebEducationDatastoreRepository(Context context) {
        DataStoreFactory dataStoreFactory = DataStoreFactory.INSTANCE;
        Companion.WindowingEducationProtoSerializer windowingEducationProtoSerializer = Companion.WindowingEducationProtoSerializer.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda0());
        AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda1 appToWebEducationDatastoreRepository$$ExternalSyntheticLambda1 = new AppToWebEducationDatastoreRepository$$ExternalSyntheticLambda1();
        appToWebEducationDatastoreRepository$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        this(DataStoreFactory.create$default(dataStoreFactory, windowingEducationProtoSerializer, replaceFileCorruptionHandler, null, null, appToWebEducationDatastoreRepository$$ExternalSyntheticLambda1, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowingEducationProto _init_$lambda$0(CorruptionException corruptionException) {
        return WindowingEducationProto.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File _init_$lambda$1(Context context) {
        return DataStoreFile.dataStoreFile(context, APP_TO_WEB_EDUCATION_DATASTORE_FILEPATH);
    }

    public final Flow getDataStoreFlow() {
        return this.dataStoreFlow;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r9.updateData(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateEducationShownCount(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1 r0 = (com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1 r0 = new com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r9 = r0.L$0
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation$Builder r9 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducation.Builder) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L73
        L31:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r3
        L37:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L47
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.label = r5
            java.lang.Object r10 = r9.windowingEducationProto(r0)
            if (r10 != r1) goto L47
            goto L72
        L47:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r10 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r10
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation r10 = r10.getAppToWebEducation()
            com.google.protobuf.GeneratedMessageLite$Builder r10 = r10.toBuilder()
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppToWebEducation$Builder r10 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducation.Builder) r10
            long r5 = r10.getEducationShownCount()
            r7 = 1
            long r5 = r5 + r7
            r10.setEducationShownCount(r5)
            androidx.datastore.core.DataStore r9 = r9.dataStore
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$2 r2 = new com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository$updateEducationShownCount$2
            r2.<init>(r10, r3)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r9 = r9.updateData(r2, r0)
            if (r9 != r1) goto L73
        L72:
            return r1
        L73:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository.updateEducationShownCount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object updateFeatureUsedTimestampMillis(boolean z, Continuation continuation) {
        Object objUpdateData = this.dataStore.updateData(new C18812(z, null), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    public final Object windowingEducationProto(Continuation continuation) {
        return FlowKt.first(this.dataStoreFlow, continuation);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class WindowingEducationProtoSerializer implements Serializer {
            public static final WindowingEducationProtoSerializer INSTANCE = new WindowingEducationProtoSerializer();
            private static final WindowingEducationProto defaultValue = WindowingEducationProto.getDefaultInstance();

            private WindowingEducationProtoSerializer() {
            }

            @Override // androidx.datastore.core.Serializer
            public Object readFrom(InputStream inputStream, Continuation continuation) throws CorruptionException {
                try {
                    WindowingEducationProto from = WindowingEducationProto.parseFrom(inputStream);
                    from.getClass();
                    return from;
                } catch (InvalidProtocolBufferException e) {
                    throw new CorruptionException("Cannot read proto.", e);
                }
            }

            @Override // androidx.datastore.core.Serializer
            public WindowingEducationProto getDefaultValue() {
                return defaultValue;
            }

            @Override // androidx.datastore.core.Serializer
            public Object writeTo(WindowingEducationProto windowingEducationProto, OutputStream outputStream, Continuation continuation) {
                windowingEducationProto.writeTo(outputStream);
                return Unit.INSTANCE;
            }
        }

        private Companion() {
        }
    }

    @VisibleForTesting
    public AppToWebEducationDatastoreRepository(DataStore dataStore) {
        this.dataStore = dataStore;
        this.dataStoreFlow = FlowKt.m11148catch(dataStore.getData(), new AppToWebEducationDatastoreRepository$dataStoreFlow$1(null));
    }
}

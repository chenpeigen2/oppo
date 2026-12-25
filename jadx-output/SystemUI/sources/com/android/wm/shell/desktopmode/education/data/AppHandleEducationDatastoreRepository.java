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
public final class AppHandleEducationDatastoreRepository {
    private static final String APP_HANDLE_EDUCATION_DATASTORE_FILEPATH = "app_handle_education.pb";
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AppHandleEducationDatastoreRepository";
    private final DataStore dataStore;
    private final Flow dataStoreFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppHandleHintUsedTimestampMillis$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isViewed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isViewed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$isViewed, continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$isViewed) {
                WindowingEducationProto windowingEducationProtoBuild = windowingEducationProto.toBuilder().setAppHandleHintUsedTimestampMillis(System.currentTimeMillis()).build();
                windowingEducationProtoBuild.getClass();
                return windowingEducationProtoBuild;
            }
            WindowingEducationProto windowingEducationProtoBuild2 = windowingEducationProto.toBuilder().clearAppHandleHintUsedTimestampMillis().build();
            windowingEducationProtoBuild2.getClass();
            return windowingEducationProtoBuild2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppHandleHintViewedTimestampMillis$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18772 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isViewed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18772(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isViewed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18772 c18772 = new C18772(this.$isViewed, continuation);
            c18772.L$0 = obj;
            return c18772;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WindowingEducationProto windowingEducationProto, Continuation continuation) {
            return ((C18772) create(windowingEducationProto, continuation)).invokeSuspend(Unit.INSTANCE);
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
                WindowingEducationProto windowingEducationProtoBuild = windowingEducationProto.toBuilder().setAppHandleHintViewedTimestampMillis(System.currentTimeMillis()).build();
                windowingEducationProtoBuild.getClass();
                return windowingEducationProtoBuild;
            }
            WindowingEducationProto windowingEducationProtoBuild2 = windowingEducationProto.toBuilder().clearAppHandleHintViewedTimestampMillis().build();
            windowingEducationProtoBuild2.getClass();
            return windowingEducationProtoBuild2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppUsageStats$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppHandleEducationDatastoreRepository.this.updateAppUsageStats(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppUsageStats$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18782 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowingEducationProto.AppHandleEducation.Builder $currentAppHandleProto;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18782(WindowingEducationProto.AppHandleEducation.Builder builder, Continuation continuation) {
            super(2, continuation);
            this.$currentAppHandleProto = builder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18782 c18782 = new C18782(this.$currentAppHandleProto, continuation);
            c18782.L$0 = obj;
            return c18782;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WindowingEducationProto windowingEducationProto, Continuation continuation) {
            return ((C18782) create(windowingEducationProto, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WindowingEducationProto windowingEducationProto = (WindowingEducationProto) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return windowingEducationProto.toBuilder().setAppHandleEducation(this.$currentAppHandleProto).build();
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateEnterDesktopModeHintViewedTimestampMillis$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18792 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isViewed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18792(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isViewed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18792 c18792 = new C18792(this.$isViewed, continuation);
            c18792.L$0 = obj;
            return c18792;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WindowingEducationProto windowingEducationProto, Continuation continuation) {
            return ((C18792) create(windowingEducationProto, continuation)).invokeSuspend(Unit.INSTANCE);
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
                WindowingEducationProto windowingEducationProtoBuild = windowingEducationProto.toBuilder().setEnterDesktopModeHintViewedTimestampMillis(System.currentTimeMillis()).build();
                windowingEducationProtoBuild.getClass();
                return windowingEducationProtoBuild;
            }
            WindowingEducationProto windowingEducationProtoBuild2 = windowingEducationProto.toBuilder().clearEnterDesktopModeHintViewedTimestampMillis().build();
            windowingEducationProtoBuild2.getClass();
            return windowingEducationProtoBuild2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateExitDesktopModeHintViewedTimestampMillis$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18802 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isViewed;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18802(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isViewed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18802 c18802 = new C18802(this.$isViewed, continuation);
            c18802.L$0 = obj;
            return c18802;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WindowingEducationProto windowingEducationProto, Continuation continuation) {
            return ((C18802) create(windowingEducationProto, continuation)).invokeSuspend(Unit.INSTANCE);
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
                WindowingEducationProto windowingEducationProtoBuild = windowingEducationProto.toBuilder().setExitDesktopModeHintViewedTimestampMillis(System.currentTimeMillis()).build();
                windowingEducationProtoBuild.getClass();
                return windowingEducationProtoBuild;
            }
            WindowingEducationProto windowingEducationProtoBuild2 = windowingEducationProto.toBuilder().clearExitDesktopModeHintViewedTimestampMillis().build();
            windowingEducationProtoBuild2.getClass();
            return windowingEducationProtoBuild2;
        }
    }

    public AppHandleEducationDatastoreRepository(Context context) {
        DataStoreFactory dataStoreFactory = DataStoreFactory.INSTANCE;
        Companion.WindowingEducationProtoSerializer windowingEducationProtoSerializer = Companion.WindowingEducationProtoSerializer.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda0());
        AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda1 appHandleEducationDatastoreRepository$$ExternalSyntheticLambda1 = new AppHandleEducationDatastoreRepository$$ExternalSyntheticLambda1();
        appHandleEducationDatastoreRepository$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        this(DataStoreFactory.create$default(dataStoreFactory, windowingEducationProtoSerializer, replaceFileCorruptionHandler, null, null, appHandleEducationDatastoreRepository$$ExternalSyntheticLambda1, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowingEducationProto _init_$lambda$0(CorruptionException corruptionException) {
        return WindowingEducationProto.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File _init_$lambda$1(Context context) {
        return DataStoreFile.dataStoreFile(context, APP_HANDLE_EDUCATION_DATASTORE_FILEPATH);
    }

    public final Flow getDataStoreFlow() {
        return this.dataStoreFlow;
    }

    public final Object updateAppHandleHintUsedTimestampMillis(boolean z, Continuation continuation) {
        Object objUpdateData = this.dataStore.updateData(new AnonymousClass2(z, null), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    public final Object updateAppHandleHintViewedTimestampMillis(boolean z, Continuation continuation) {
        Object objUpdateData = this.dataStore.updateData(new C18772(z, null), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0092, code lost:
    
        if (r7.updateData(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateAppUsageStats(java.util.Map<java.lang.String, java.lang.Integer> r8, java.time.Duration r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppUsageStats$1 r0 = (com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppUsageStats$1 r0 = new com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppUsageStats$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L39
            java.lang.Object r7 = r0.L$2
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppHandleEducation$Builder r7 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducation.Builder) r7
            java.lang.Object r7 = r0.L$1
            java.time.Duration r7 = (java.time.Duration) r7
            java.lang.Object r7 = r0.L$0
            java.util.Map r7 = (java.util.Map) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L95
        L39:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3f:
            java.lang.Object r8 = r0.L$1
            r9 = r8
            java.time.Duration r9 = (java.time.Duration) r9
            java.lang.Object r8 = r0.L$0
            java.util.Map r8 = (java.util.Map) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5c
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r10 = r7.windowingEducationProto(r0)
            if (r10 != r1) goto L5c
            goto L94
        L5c:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r10 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r10
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppHandleEducation r10 = r10.getAppHandleEducation()
            com.google.protobuf.GeneratedMessageLite$Builder r10 = r10.toBuilder()
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppHandleEducation$Builder r10 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducation.Builder) r10
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$AppHandleEducation$Builder r2 = r10.putAllAppUsageStats(r8)
            long r5 = r9.toMillis()
            r2.setAppUsageStatsLastUpdateTimestampMillis(r5)
            androidx.datastore.core.DataStore r7 = r7.dataStore
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppUsageStats$2 r2 = new com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository$updateAppUsageStats$2
            r2.<init>(r10, r3)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r7 = r7.updateData(r2, r0)
            if (r7 != r1) goto L95
        L94:
            return r1
        L95:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository.updateAppUsageStats(java.util.Map, java.time.Duration, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object updateEnterDesktopModeHintViewedTimestampMillis(boolean z, Continuation continuation) {
        Object objUpdateData = this.dataStore.updateData(new C18792(z, null), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    public final Object updateExitDesktopModeHintViewedTimestampMillis(boolean z, Continuation continuation) {
        Object objUpdateData = this.dataStore.updateData(new C18802(z, null), continuation);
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
    public AppHandleEducationDatastoreRepository(DataStore dataStore) {
        this.dataStore = dataStore;
        this.dataStoreFlow = FlowKt.m11148catch(dataStore.getData(), new AppHandleEducationDatastoreRepository$dataStoreFlow$1(null));
    }
}

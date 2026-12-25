package com.android.systemui.inputdevice.tutorial.data.repository;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt$$ExternalSyntheticLambda0;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TutorialSchedulerRepository {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final String CONNECTED_TIME_SUFFIX = "_CONNECTED_TIME";
    public static final Companion Companion;
    public static final String DATASTORE_NAME = "TutorialScheduler";
    public static final String LAUNCHED_TIME_SUFFIX = "_LAUNCHED_TIME";
    public static final String NOTIFIED_TIME_SUFFIX = "_NOTIFIED_TIME";
    private final Context applicationContext;
    private final ReadOnlyProperty dataStore$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$clear$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.clear();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1, reason: invalid class name */
    /* loaded from: classes6.dex */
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
            return TutorialSchedulerRepository.this.getFirstConnectionTime(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13381(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TutorialSchedulerRepository.this.getNotifiedTime(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13391 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13391(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TutorialSchedulerRepository.this.getScheduledTutorialLaunchTime(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1, reason: invalid class name and case insensitive filesystem */
    final class C13401 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13401(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TutorialSchedulerRepository.this.isNotified(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isScheduledTutorialLaunched$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13411 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13411(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TutorialSchedulerRepository.this.isScheduledTutorialLaunched(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$updateData$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13422 extends SuspendLambda implements Function2 {
        final /* synthetic */ Preferences.Key $key;
        final /* synthetic */ Object $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13422(Preferences.Key key, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$key = key;
            this.$value = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13422 c13422 = new C13422(this.$key, this.$value, continuation);
            c13422.L$0 = obj;
            return c13422;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13422) create((MutablePreferences) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(this.$key, this.$value);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1, reason: invalid class name and case insensitive filesystem */
    final class C13431 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C13431(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TutorialSchedulerRepository.this.wasEverConnected(null, this);
        }
    }

    static {
        PropertyReference2Impl propertyReference2Impl = new PropertyReference2Impl(CallableReference.NO_RECEIVER, TutorialSchedulerRepository.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference2Impl};
        Companion = new Companion();
    }

    public TutorialSchedulerRepository(Context context, CoroutineScope coroutineScope, String str) {
        this.applicationContext = context;
        this.dataStore$delegate = PreferenceDataStoreDelegateKt.preferencesDataStore(str, new ReplaceFileCorruptionHandler(new TutorialSchedulerRepository$$ExternalSyntheticLambda0()), new PreferenceDataStoreDelegateKt$$ExternalSyntheticLambda0(), coroutineScope);
    }

    public static DeviceSchedulerInfo getDeviceSchedulerInfo(Preferences preferences, DeviceType deviceType) {
        return new DeviceSchedulerInfo((Long) preferences.get(PreferencesKeys.longKey(deviceType.name() + LAUNCHED_TIME_SUFFIX)), (Long) preferences.get(PreferencesKeys.longKey(deviceType.name() + CONNECTED_TIME_SUFFIX)), (Long) preferences.get(PreferencesKeys.longKey(deviceType.name() + NOTIFIED_TIME_SUFFIX)));
    }

    public final Object clear(Continuation continuation) {
        Object objEdit = PreferencesKt.edit((DataStore) this.dataStore$delegate.getValue(this.applicationContext, $$delegatedProperties[0]), new AnonymousClass2(2, null), continuation);
        return objEdit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getFirstConnectionTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getFirstConnectionTime$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.getFirstConnectionTime()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getFirstConnectionTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getNotifiedTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13381
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13381) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getNotifiedTime$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.getNotifiedTime()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getNotifiedTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getScheduledTutorialLaunchTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13391
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13391) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$getScheduledTutorialLaunchTime$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            java.time.Instant r4 = r4.getLaunchedTime()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.getScheduledTutorialLaunchTime(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isNotified(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13401
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13401) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isNotified$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            boolean r4 = r4.isNotified()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.isNotified(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isScheduledTutorialLaunched(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13411
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isScheduledTutorialLaunched$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13411) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isScheduledTutorialLaunched$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$isScheduledTutorialLaunched$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            boolean r4 = r4.isLaunched()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.isScheduledTutorialLaunched(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object loadData(ContinuationImpl continuationImpl) {
        Flow data = ((DataStore) this.dataStore$delegate.getValue(this.applicationContext, $$delegatedProperties[0])).getData();
        TutorialSchedulerRepository$loadData$$inlined$map$1 tutorialSchedulerRepository$loadData$$inlined$map$1 = new TutorialSchedulerRepository$loadData$$inlined$map$1();
        tutorialSchedulerRepository$loadData$$inlined$map$1.$this_unsafeTransform$inlined = data;
        tutorialSchedulerRepository$loadData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.first(tutorialSchedulerRepository$loadData$$inlined$map$1, continuationImpl);
    }

    public final Object setFirstConnectionTime(DeviceType deviceType, Instant instant, Continuation continuation) {
        Object objUpdateData = updateData(PreferencesKeys.longKey(deviceType.name() + CONNECTED_TIME_SUFFIX), Boxing.boxLong(instant.getEpochSecond()), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    public final Object setNotifiedTime(DeviceType deviceType, Instant instant, Continuation continuation) {
        Object objUpdateData = updateData(PreferencesKeys.longKey(deviceType.name() + NOTIFIED_TIME_SUFFIX), Boxing.boxLong(instant.getEpochSecond()), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    public final Object setScheduledTutorialLaunchTime(DeviceType deviceType, Instant instant, Continuation continuation) {
        Object objUpdateData = updateData(PreferencesKeys.longKey(deviceType.name() + LAUNCHED_TIME_SUFFIX), Boxing.boxLong(instant.getEpochSecond()), continuation);
        return objUpdateData == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    public final Object updateData(Preferences.Key key, Object obj, Continuation continuation) {
        Object objEdit = PreferencesKt.edit((DataStore) this.dataStore$delegate.getValue(this.applicationContext, $$delegatedProperties[0]), new C13422(key, obj, null), continuation);
        return objEdit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEdit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object wasEverConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13431
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1 r0 = (com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.C13431) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1 r0 = new com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository$wasEverConnected$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r5 = (com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.loadData(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r4 = r6.get(r5)
            r4.getClass()
            com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo r4 = (com.android.systemui.inputdevice.tutorial.data.model.DeviceSchedulerInfo) r4
            boolean r4 = r4.getWasEverConnected()
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository.wasEverConnected(com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public TutorialSchedulerRepository(Context context, CoroutineScope coroutineScope) {
        this(context, coroutineScope, DATASTORE_NAME);
    }
}

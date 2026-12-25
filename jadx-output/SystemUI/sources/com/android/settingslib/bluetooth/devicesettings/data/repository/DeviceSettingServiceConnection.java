package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingServiceConnection {
    public static final String CONFIG_SERVICE_CLASS_NAME = "DEVICE_SETTINGS_CONFIG_CLASS";
    public static final String CONFIG_SERVICE_INTENT_ACTION = "DEVICE_SETTINGS_CONFIG_ACTION";
    public static final String CONFIG_SERVICE_PACKAGE_NAME = "DEVICE_SETTINGS_CONFIG_PACKAGE_NAME";
    public static final Companion Companion = new Companion();
    public static final String TAG = "DeviceSettingSrvConn";
    private final CoroutineContext backgroundCoroutineContext;
    private final CachedBluetoothDevice cachedDevice;
    private Deferred config;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private Deferred isServiceEnabled;
    private final ConcurrentHashMap<IDeviceSettingsProviderService, Flow> serviceDeviceSettingsMapping;
    private final ConcurrentHashMap<EndPoint, StateFlow> services;
    private final SharedFlow settingIdToItemMapping;
    private Deferred settingsProviderServices;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EndPoint {
        private final String className;
        private final String intentAction;
        public final boolean isOptional;
        private final String packageName;

        public EndPoint(String str, String str2, String str3, boolean z) {
            this.packageName = str;
            this.className = str2;
            this.intentAction = str3;
            this.isOptional = z;
        }

        public final EndPoint copy(String str, String str2, String str3, boolean z) {
            return new EndPoint(str, str2, str3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EndPoint)) {
                return false;
            }
            EndPoint endPoint = (EndPoint) obj;
            return Intrinsics.areEqual(this.packageName, endPoint.packageName) && Intrinsics.areEqual(this.className, endPoint.className) && Intrinsics.areEqual(this.intentAction, endPoint.intentAction) && this.isOptional == endPoint.isOptional;
        }

        public final int hashCode() {
            String str = this.packageName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.className;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.intentAction;
            return Boolean.hashCode(this.isOptional) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
        }

        public final Intent toIntent() {
            if (TextUtils.isEmpty(this.packageName) || TextUtils.isEmpty(this.intentAction)) {
                return null;
            }
            Intent intent = new Intent();
            String str = this.className;
            if (str == null || StringsKt__StringsKt.isBlank(str)) {
                intent.setPackage(this.packageName);
            } else {
                String str2 = this.packageName;
                str2.getClass();
                intent.setClassName(str2, this.className);
            }
            intent.setAction(this.intentAction);
            return intent;
        }

        public String toString() {
            String str = this.packageName;
            String str2 = this.className;
            String str3 = this.intentAction;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("EndPoint(packageName=", str, ", className=", str2, ", intentAction=");
            sbM.append(str3);
            sbM.append(", isOptional=");
            sbM.append(this.isOptional);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getDeviceSettingsConfig$1, reason: invalid class name */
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
            return DeviceSettingServiceConnection.this.getDeviceSettingsConfig(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsProviderServices$1, reason: invalid class name and case insensitive filesystem */
    final class C11611 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C11611(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceSettingServiceConnection.this.getSettingsProviderServices(false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$updateDeviceSettings$1, reason: invalid class name and case insensitive filesystem */
    final class C11621 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C11621(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceSettingServiceConnection.this.updateDeviceSettings(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$waitUntilNonOptionalProviderReady$1, reason: invalid class name and case insensitive filesystem */
    final class C11631 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11631(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceSettingServiceConnection.this.waitUntilNonOptionalProviderReady(this);
        }
    }

    public DeviceSettingServiceConnection(CachedBluetoothDevice cachedBluetoothDevice, Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.cachedDevice = cachedBluetoothDevice;
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        CoroutineStart coroutineStart = CoroutineStart.LAZY;
        this.isServiceEnabled = BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, new DeviceSettingServiceConnection$isServiceEnabled$1(this, null));
        this.config = BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, new DeviceSettingServiceConnection$config$1(this, null));
        this.services = new ConcurrentHashMap<>();
        this.serviceDeviceSettingsMapping = new ConcurrentHashMap<>();
        this.settingIdToItemMapping = FlowKt.shareIn(FlowKt.flow(new DeviceSettingServiceConnection$settingIdToItemMapping$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 1);
        this.settingsProviderServices = BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, new DeviceSettingServiceConnection$settingsProviderServices$1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$distinctEndPoints(com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$distinctEndPoints$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$distinctEndPoints$1 r0 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$distinctEndPoints$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$distinctEndPoints$1 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$distinctEndPoints$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.label = r4
            kotlinx.coroutines.Deferred r7 = r7.config
            java.lang.Object r8 = r7.await(r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            com.android.settingslib.bluetooth.devicesettings.DeviceSettingsConfig r8 = (com.android.settingslib.bluetooth.devicesettings.DeviceSettingsConfig) r8
            if (r8 == 0) goto L89
            java.util.List r7 = r8.getMainContentItems()
            java.util.Collection r7 = (java.util.Collection) r7
            java.util.List r8 = r8.getMoreSettingsItems()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r7, r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r7, r0)
            r8.<init>(r0)
            java.util.Iterator r7 = r7.iterator()
        L66:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r7.next()
            com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem r0 = (com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem) r0
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$EndPoint r1 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$EndPoint
            java.lang.String r2 = r0.getPackageName()
            java.lang.String r5 = r0.getClassName()
            java.lang.String r6 = r0.getIntentAction()
            boolean r0 = r0.isOptional
            r1.<init>(r2, r5, r6, r0)
            r8.add(r1)
            goto L66
        L89:
            r8 = r3
        L8a:
            if (r8 != 0) goto L8d
            return r3
        L8d:
            java.util.stream.Stream r7 = r8.stream()
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda2 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda2
            r1 = 0
            r0.<init>(r1)
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda3 r2 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda3
            r2.<init>()
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.stream.Stream r7 = r7.filter(r2)
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda2 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda2
            r0.<init>(r4)
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda1 r2 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$$ExternalSyntheticLambda1
            r2.<init>(r4)
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.stream.Stream r7 = r7.map(r2)
            java.util.List r7 = r7.toList()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Set r7 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r7)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r2 = r8.size()
        Lcb:
            if (r1 >= r2) goto Le8
            java.lang.Object r3 = r8.get(r1)
            int r1 = r1 + 1
            r4 = r3
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$EndPoint r4 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.EndPoint) r4
            boolean r5 = r4.isOptional
            if (r5 == 0) goto Le4
            android.content.Intent r4 = r4.toIntent()
            boolean r4 = r7.contains(r4)
            if (r4 != 0) goto Lcb
        Le4:
            r0.add(r3)
            goto Lcb
        Le8:
            java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.distinct(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.access$distinctEndPoints(com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Flow access$getDeviceSettingsFromService(DeviceSettingServiceConnection deviceSettingServiceConnection, IDeviceSettingsProviderService iDeviceSettingsProviderService) {
        ConcurrentHashMap<IDeviceSettingsProviderService, Flow> concurrentHashMap = deviceSettingServiceConnection.serviceDeviceSettingsMapping;
        int i = 0;
        DeviceSettingServiceConnection$$ExternalSyntheticLambda0 deviceSettingServiceConnection$$ExternalSyntheticLambda0 = new DeviceSettingServiceConnection$$ExternalSyntheticLambda0(i);
        deviceSettingServiceConnection$$ExternalSyntheticLambda0.f$0 = deviceSettingServiceConnection;
        deviceSettingServiceConnection$$ExternalSyntheticLambda0.f$1 = iDeviceSettingsProviderService;
        VarHandle.storeStoreFence();
        DeviceSettingServiceConnection$$ExternalSyntheticLambda1 deviceSettingServiceConnection$$ExternalSyntheticLambda1 = new DeviceSettingServiceConnection$$ExternalSyntheticLambda1(i);
        deviceSettingServiceConnection$$ExternalSyntheticLambda1.f$0 = deviceSettingServiceConnection$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return concurrentHashMap.computeIfAbsent(iDeviceSettingsProviderService, deviceSettingServiceConnection$$ExternalSyntheticLambda1);
    }

    public static final Flow access$getService(DeviceSettingServiceConnection deviceSettingServiceConnection, Intent intent, Function1 function1) {
        deviceSettingServiceConnection.getClass();
        return FlowKt.flowOn(FlowKt.callbackFlow(new DeviceSettingServiceConnection$getService$1(intent, deviceSettingServiceConnection, function1, null)), deviceSettingServiceConnection.backgroundCoroutineContext);
    }

    public final Flow getDeviceSetting(int i) {
        SharedFlow sharedFlow = this.settingIdToItemMapping;
        DeviceSettingServiceConnection$getDeviceSetting$$inlined$map$1 deviceSettingServiceConnection$getDeviceSetting$$inlined$map$1 = new DeviceSettingServiceConnection$getDeviceSetting$$inlined$map$1();
        deviceSettingServiceConnection$getDeviceSetting$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlow;
        deviceSettingServiceConnection$getDeviceSetting$$inlined$map$1.$deviceSettingId$inlined = i;
        VarHandle.storeStoreFence();
        return deviceSettingServiceConnection$getDeviceSetting$$inlined$map$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getDeviceSettingsConfig(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getDeviceSettingsConfig$1 r0 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getDeviceSettingsConfig$1 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getDeviceSettingsConfig$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L36:
            java.lang.Object r7 = r0.L$0
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection r7 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L3e:
            java.lang.Object r7 = r0.L$0
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection r7 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L56
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.Deferred r8 = r7.isServiceEnabled
            r0.L$0 = r7
            r0.label = r6
            java.lang.Object r8 = r8.await(r0)
            if (r8 != r1) goto L56
            goto L7d
        L56:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L66
            java.lang.String r7 = "DeviceSettingSrvConn"
            java.lang.String r8 = "Service is disabled"
            android.util.Log.w(r7, r8)
            return r3
        L66:
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r7.waitUntilNonOptionalProviderReady(r0)
            if (r8 != r1) goto L71
            goto L7d
        L71:
            r0.L$0 = r3
            r0.label = r4
            kotlinx.coroutines.Deferred r7 = r7.config
            java.lang.Object r7 = r7.await(r0)
            if (r7 != r1) goto L7e
        L7d:
            return r1
        L7e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.getDeviceSettingsConfig(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSettingsProviderServices(boolean r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.C11611
            if (r0 == 0) goto L13
            r0 = r7
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsProviderServices$1 r0 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.C11611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsProviderServices$1 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$getSettingsProviderServices$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            boolean r6 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L42
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.Deferred r5 = r5.settingsProviderServices
            r0.Z$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.await(r0)
            if (r7 != r1) goto L42
            return r1
        L42:
            java.util.Map r7 = (java.util.Map) r7
            if (r7 == 0) goto L78
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L53:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r6 != 0) goto L6b
            java.lang.Object r1 = r0.getKey()
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$EndPoint r1 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.EndPoint) r1
            boolean r1 = r1.isOptional
            if (r1 != 0) goto L53
        L6b:
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r5.put(r1, r0)
            goto L53
        L77:
            return r5
        L78:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.getSettingsProviderServices(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateDeviceSettings(int r12, com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreferenceState r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.updateDeviceSettings(int, com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreferenceState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e0, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.first(r10, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object waitUntilNonOptionalProviderReady(kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection.waitUntilNonOptionalProviderReady(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

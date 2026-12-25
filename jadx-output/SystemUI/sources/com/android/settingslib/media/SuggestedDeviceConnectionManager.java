package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import android.media.RoutingChangeInfo;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SuggestedDeviceConnectionManager {
    public static final long CONNECTION_TIMEOUT;
    public static final Companion Companion = new Companion();
    public static final long SCAN_TIMEOUT;
    private static final String TAG = "SuggestedDeviceConnectionManager";
    private Job activeJob;
    private final CoroutineScope coroutineScope;
    private final AtomicBoolean isConnectInProgress = new AtomicBoolean(false);
    private final LocalMediaManager localMediaManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.SuggestedDeviceConnectionManager$connect$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $callback;
        final /* synthetic */ RoutingChangeInfo $routingChangeInfo;
        final /* synthetic */ SuggestedDeviceState $suggestedDeviceState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SuggestedDeviceState suggestedDeviceState, RoutingChangeInfo routingChangeInfo, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$suggestedDeviceState = suggestedDeviceState;
            this.$routingChangeInfo = routingChangeInfo;
            this.$callback = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SuggestedDeviceConnectionManager.this.new AnonymousClass1(this.$suggestedDeviceState, this.$routingChangeInfo, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = SuggestedDeviceConnectionManager.this;
                    SuggestedDeviceState suggestedDeviceState = this.$suggestedDeviceState;
                    RoutingChangeInfo routingChangeInfo = this.$routingChangeInfo;
                    this.label = 1;
                    Companion companion = SuggestedDeviceConnectionManager.Companion;
                    suggestedDeviceConnectionManager.getClass();
                    obj = CoroutineScopeKt.coroutineScope(new SuggestedDeviceConnectionManager$awaitConnect$2(suggestedDeviceState, suggestedDeviceConnectionManager, routingChangeInfo, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$callback.invoke(this.$suggestedDeviceState, Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                SuggestedDeviceConnectionManager.this.isConnectInProgress.set(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                SuggestedDeviceConnectionManager.this.isConnectInProgress.set(false);
                throw th;
            }
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        SCAN_TIMEOUT = DurationKt.toDuration(10, durationUnit);
        CONNECTION_TIMEOUT = DurationKt.toDuration(20, durationUnit);
    }

    public SuggestedDeviceConnectionManager(LocalMediaManager localMediaManager, CoroutineScope coroutineScope) {
        this.localMediaManager = localMediaManager;
        this.coroutineScope = coroutineScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077 A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:24:0x0073, B:26:0x0077, B:30:0x0090, B:29:0x007e), top: B:39:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:24:0x0073, B:26:0x0077, B:30:0x0090, B:29:0x007e), top: B:39:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$awaitConnectToDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager r14, com.android.settingslib.media.MediaDevice r15, android.media.RoutingChangeInfo r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) throws java.lang.Throwable {
        /*
            r0 = r17
            r14.getClass()
            java.lang.String r7 = "Connection timed out. id = "
            boolean r1 = r0 instanceof com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1
            if (r1 == 0) goto L1b
            r1 = r0
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1 r1 = (com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r1.label = r3
        L19:
            r8 = r1
            goto L21
        L1b:
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1 r1 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$1
            r1.<init>(r14, r0)
            goto L19
        L21:
            java.lang.Object r0 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r10 = 1
            if (r1 == 0) goto L4d
            if (r1 != r10) goto L46
            java.lang.Object r1 = r8.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.L$1
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            java.lang.Object r3 = r8.L$0
            com.android.settingslib.media.SuggestedDeviceConnectionManager r3 = (com.android.settingslib.media.SuggestedDeviceConnectionManager) r3
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L41
            r13 = r3
            r3 = r2
            r2 = r13
            goto L73
        L41:
            r0 = move-exception
            r13 = r3
            r3 = r2
            r2 = r13
            goto La1
        L46:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L4d:
            kotlin.jvm.internal.Ref$ObjectRef r1 = androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(r0)
            java.lang.String r5 = r15.getId()
            long r11 = com.android.settingslib.media.SuggestedDeviceConnectionManager.CONNECTION_TIMEOUT     // Catch: java.lang.Throwable -> L9e
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$2 r0 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$2     // Catch: java.lang.Throwable -> L9e
            r6 = 0
            r2 = r14
            r3 = r15
            r4 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L9e
            r8.L$0 = r14     // Catch: java.lang.Throwable -> L9e
            r8.L$1 = r1     // Catch: java.lang.Throwable -> L9e
            r8.L$2 = r5     // Catch: java.lang.Throwable -> L9e
            r8.label = r10     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r0 = kotlinx.coroutines.TimeoutKt.m11128withTimeoutOrNullKLykuaI(r11, r0, r8)     // Catch: java.lang.Throwable -> L9e
            if (r0 != r9) goto L70
            return r9
        L70:
            r2 = r14
            r3 = r1
            r1 = r5
        L73:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L7e
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L7c
            goto L90
        L7c:
            r0 = move-exception
            goto La1
        L7e:
            java.lang.String r0 = "SuggestedDeviceConnectionManager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L7c
            r4.append(r1)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L7c
            android.util.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L7c
            r0 = 0
        L90:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Throwable -> L7c
            com.android.settingslib.media.LocalMediaManager r1 = r2.localMediaManager
            T r2 = r3.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r2 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r2
            r1.unregisterCallback(r2)
            return r0
        L9e:
            r0 = move-exception
            r2 = r14
            r3 = r1
        La1:
            com.android.settingslib.media.LocalMediaManager r1 = r2.localMediaManager
            T r2 = r3.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r2 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r2
            r1.unregisterCallback(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.SuggestedDeviceConnectionManager.access$awaitConnectToDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager, com.android.settingslib.media.MediaDevice, android.media.RoutingChangeInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$awaitForDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager r10, java.lang.String r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            r10.getClass()
            java.lang.String r0 = "Scan timed out. routeId = "
            boolean r1 = r12 instanceof com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1
            if (r1 == 0) goto L18
            r1 = r12
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1 r1 = (com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.label = r2
            goto L1d
        L18:
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1 r1 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$1
            r1.<init>(r10, r12)
        L1d:
            java.lang.Object r12 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r5 = 1
            java.lang.String r6 = "SuggestedDeviceConnectionManager"
            if (r3 == 0) goto L4b
            if (r3 != r5) goto L45
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r11 = r1.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r1 = r1.L$0
            com.android.settingslib.media.SuggestedDeviceConnectionManager r1 = (com.android.settingslib.media.SuggestedDeviceConnectionManager) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L41
            r9 = r12
            r12 = r10
            r10 = r1
            r1 = r9
            goto L80
        L41:
            r11 = move-exception
            r12 = r10
            r10 = r1
            goto La1
        L45:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r4
        L4b:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.settingslib.media.LocalMediaManager r12 = r10.localMediaManager
            java.util.List r12 = r12.getMediaDevices()
            com.android.settingslib.media.MediaDevice r12 = getDeviceByRouteId(r11, r12)
            if (r12 == 0) goto L60
            java.lang.String r10 = "Device from cache found."
            android.util.Log.i(r6, r10)
            return r12
        L60:
            java.lang.String r12 = "Scanning for device."
            android.util.Log.i(r6, r12)
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            long r7 = com.android.settingslib.media.SuggestedDeviceConnectionManager.SCAN_TIMEOUT     // Catch: java.lang.Throwable -> L94
            com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$3 r3 = new com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$3     // Catch: java.lang.Throwable -> L94
            r3.<init>(r12, r10, r11, r4)     // Catch: java.lang.Throwable -> L94
            r1.L$0 = r10     // Catch: java.lang.Throwable -> L94
            r1.L$1 = r11     // Catch: java.lang.Throwable -> L94
            r1.L$2 = r12     // Catch: java.lang.Throwable -> L94
            r1.label = r5     // Catch: java.lang.Throwable -> L94
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.m11128withTimeoutOrNullKLykuaI(r7, r3, r1)     // Catch: java.lang.Throwable -> L94
            if (r1 != r2) goto L80
            return r2
        L80:
            com.android.settingslib.media.MediaDevice r1 = (com.android.settingslib.media.MediaDevice) r1     // Catch: java.lang.Throwable -> L94
            if (r1 != 0) goto L96
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L94
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L94
            r1.append(r11)     // Catch: java.lang.Throwable -> L94
            java.lang.String r11 = r1.toString()     // Catch: java.lang.Throwable -> L94
            android.util.Log.w(r6, r11)     // Catch: java.lang.Throwable -> L94
            goto L97
        L94:
            r11 = move-exception
            goto La1
        L96:
            r4 = r1
        L97:
            com.android.settingslib.media.LocalMediaManager r10 = r10.localMediaManager
            T r11 = r12.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r11 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r11
            r10.unregisterCallback(r11)
            return r4
        La1:
            com.android.settingslib.media.LocalMediaManager r10 = r10.localMediaManager
            T r12 = r12.element
            com.android.settingslib.media.LocalMediaManager$DeviceCallback r12 = (com.android.settingslib.media.LocalMediaManager.DeviceCallback) r12
            r10.unregisterCallback(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.SuggestedDeviceConnectionManager.access$awaitForDevice(com.android.settingslib.media.SuggestedDeviceConnectionManager, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static MediaDevice getDeviceByRouteId(String str, List list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MediaRoute2Info routeInfo = ((MediaDevice) next).getRouteInfo();
            if (Intrinsics.areEqual(routeInfo != null ? routeInfo.getId() : null, str)) {
                obj = next;
                break;
            }
        }
        return (MediaDevice) obj;
    }

    public final void cancel() {
        Job job = this.activeJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
    }

    public void connect(SuggestedDeviceState suggestedDeviceState, RoutingChangeInfo routingChangeInfo, Function2 function2) {
        if (this.isConnectInProgress.compareAndSet(false, true)) {
            this.activeJob = BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(suggestedDeviceState, routingChangeInfo, function2, null), 3);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Connection already in progress");
        }
    }
}

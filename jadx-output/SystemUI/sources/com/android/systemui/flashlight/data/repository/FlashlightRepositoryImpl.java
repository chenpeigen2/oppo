package com.android.systemui.flashlight.data.repository;

import android.content.pm.PackageManager;
import android.hardware.camera2.CameraManager;
import android.util.IndentingPrintWriter;
import com.android.systemui.CoreStartable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flashlight.shared.logger.FlashlightLogger;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlashlightRepositoryImpl implements FlashlightRepository, CoreStartable {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    public static final long RECONNECT_COOLDOWN;
    public static final long RECONNECT_TIMEOUT;
    public boolean _deviceSupportsFlashlight;
    private final Flow _state;
    private final CoroutineDispatcher bgDispatcher;
    private final CoroutineScope bgScope;
    private final CameraManager cameraManager;
    private AtomicBoolean canAttemptReconnect;
    private final ConcurrentHashMap<Integer, Integer> defaultEnabledLevelForUser;
    private final DumpManager dumpManager;
    private final MutableStateFlow flashlightInfo;
    private final FlashlightLogger logger;
    private final PackageManager packageManager;
    private final Flow reconnectFlow;
    private final SecureSettingsRepository secureSettings;
    private final StateFlow state;
    private final UserRepository userRepo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FlashlightInfo {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NotSupported implements FlashlightInfo {
            public static final NotSupported INSTANCE = new NotSupported();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof NotSupported);
            }

            public final int hashCode() {
                return -226745216;
            }

            public String toString() {
                return "NotSupported";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$loadFlashlightInfo$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            FlashlightRepositoryImpl flashlightRepositoryImpl = FlashlightRepositoryImpl.this;
            int i = FlashlightRepositoryImpl.$r8$clinit;
            return flashlightRepositoryImpl.loadFlashlightInfo(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$setEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13281 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13281(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlashlightRepositoryImpl.this.new C13281(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
        
            if (r6 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws android.hardware.camera2.CameraAccessException {
            /*
                Method dump skipped, instructions count: 252
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.C13281.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$setLevel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13291 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $level;
        final /* synthetic */ boolean $persist;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13291(int i, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$level = i;
            this.$persist = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlashlightRepositoryImpl.this.new C13291(this.$level, this.$persist, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13291) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
        
            if (r5 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws android.hardware.camera2.CameraAccessException {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L4a
            L12:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L19:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2b
            L1d:
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                r4.label = r3
                java.lang.Object r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$connectToCameraLoadFlashlightInfo(r5, r4)
                if (r5 != r0) goto L2b
                goto L49
            L2b:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r1 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                if (r5 != 0) goto L41
                com.android.systemui.flashlight.shared.logger.FlashlightLogger r4 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getLogger$p(r1)
                java.lang.String r5 = "Could not connect to a flashlight"
                r4.w(r5)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L41:
                r4.label = r2
                java.lang.Object r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$waitForStateToBecomeAvailableOrPermanentLyUnavailable(r1, r4)
                if (r5 != r0) goto L4a
            L49:
                return r0
            L4a:
                com.android.systemui.flashlight.shared.model.FlashlightModel r5 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r5
                boolean r0 = r5 instanceof com.android.systemui.flashlight.shared.model.FlashlightModel.Available.Level
                if (r0 != 0) goto L53
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L53:
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                kotlinx.coroutines.flow.MutableStateFlow r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getFlashlightInfo$p(r0)
                java.lang.Object r0 = r0.getValue()
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo r0 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.FlashlightInfo) r0
                boolean r1 = r0 instanceof com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully
                if (r1 != 0) goto L66
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L66:
                int r1 = r4.$level     // Catch: android.hardware.camera2.CameraAccessException -> L82
                com.android.systemui.flashlight.shared.model.FlashlightModel$Available$Level r5 = (com.android.systemui.flashlight.shared.model.FlashlightModel.Available.Level) r5     // Catch: android.hardware.camera2.CameraAccessException -> L82
                int r5 = r5.getLevel()     // Catch: android.hardware.camera2.CameraAccessException -> L82
                if (r1 == r5) goto L84
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this     // Catch: android.hardware.camera2.CameraAccessException -> L82
                android.hardware.camera2.CameraManager r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getCameraManager$p(r5)     // Catch: android.hardware.camera2.CameraAccessException -> L82
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully r0 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) r0     // Catch: android.hardware.camera2.CameraAccessException -> L82
                java.lang.String r0 = r0.getCameraId()     // Catch: android.hardware.camera2.CameraAccessException -> L82
                int r1 = r4.$level     // Catch: android.hardware.camera2.CameraAccessException -> L82
                r5.turnOnTorchWithStrengthLevel(r0, r1)     // Catch: android.hardware.camera2.CameraAccessException -> L82
                goto L84
            L82:
                r5 = move-exception
                goto La2
            L84:
                boolean r5 = r4.$persist     // Catch: android.hardware.camera2.CameraAccessException -> L82
                if (r5 == 0) goto Lca
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this     // Catch: android.hardware.camera2.CameraAccessException -> L82
                java.util.concurrent.ConcurrentHashMap r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getDefaultEnabledLevelForUser$p(r5)     // Catch: android.hardware.camera2.CameraAccessException -> L82
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this     // Catch: android.hardware.camera2.CameraAccessException -> L82
                int r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getCurrentUserId(r0)     // Catch: android.hardware.camera2.CameraAccessException -> L82
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: android.hardware.camera2.CameraAccessException -> L82
                int r1 = r4.$level     // Catch: android.hardware.camera2.CameraAccessException -> L82
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)     // Catch: android.hardware.camera2.CameraAccessException -> L82
                r5.put(r0, r1)     // Catch: android.hardware.camera2.CameraAccessException -> L82
                goto Lca
            La2:
                r5.printStackTrace()
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                com.android.systemui.flashlight.shared.logger.FlashlightLogger r0 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getLogger$p(r0)
                int r4 = r4.$level
                java.lang.String r5 = r5.getMessage()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Error trying to setLevel to "
                r1.<init>(r2)
                r1.append(r4)
                java.lang.String r4 = ": "
                r1.append(r4)
                r1.append(r5)
                java.lang.String r4 = r1.toString()
                r0.w(r4)
            Lca:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.C13291.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$start$1, reason: invalid class name and case insensitive filesystem */
    final class C13301 extends SuspendLambda implements Function2 {
        int label;

        public C13301(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlashlightRepositoryImpl.this.new C13301(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13301) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        
            if (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$connectToCameraLoadFlashlightInfo(r6, r5) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5b
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L50
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                android.content.pm.PackageManager r1 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getPackageManager$p(r6)
                java.lang.String r4 = "android.hardware.camera.flash"
                boolean r1 = r1.hasSystemFeature(r4)
                r6._deviceSupportsFlashlight = r1
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                boolean r1 = r6._deviceSupportsFlashlight
                if (r1 != 0) goto L41
                com.android.systemui.flashlight.shared.logger.FlashlightLogger r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getLogger$p(r6)
                java.lang.String r6 = "start: device does not have camera flash system feature. Will not attempt to read flashlight info."
                r5.d(r6)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L41:
                kotlinx.coroutines.flow.MutableStateFlow r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$getFlashlightInfo$p(r6)
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$Initial r1 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$FlashlightInfo$Supported$Initial.INSTANCE
                r5.label = r3
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L50
                goto L5a
            L50:
                com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r6 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.this
                r5.label = r2
                java.lang.Object r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$connectToCameraLoadFlashlightInfo(r6, r5)
                if (r5 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.C13301.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        RECONNECT_COOLDOWN = DurationKt.toDuration(30, durationUnit);
        RECONNECT_TIMEOUT = DurationKt.toDuration(2, durationUnit);
    }

    public FlashlightRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SecureSettingsRepository secureSettingsRepository, CameraManager cameraManager, DumpManager dumpManager, PackageManager packageManager, FlashlightLogger flashlightLogger, UserRepository userRepository) {
        this.bgScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.secureSettings = secureSettingsRepository;
        this.cameraManager = cameraManager;
        this.dumpManager = dumpManager;
        this.packageManager = packageManager;
        this.logger = flashlightLogger;
        this.userRepo = userRepository;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(FlashlightInfo.NotSupported.INSTANCE);
        this.flashlightInfo = MutableStateFlow;
        this.canAttemptReconnect = new AtomicBoolean(true);
        this.defaultEnabledLevelForUser = new ConcurrentHashMap<>();
        this._state = FlowConflatedKt.conflatedCallbackFlow(new FlashlightRepositoryImpl$_state$1(this, null));
        this.reconnectFlow = FlowConflatedKt.conflatedCallbackFlow(new FlashlightRepositoryImpl$reconnectFlow$1(this, null));
        this.state = FlowKt.stateIn(FlowKt.onEach(FlowKt.transformLatest(MutableStateFlow, new FlashlightRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), new FlashlightRepositoryImpl$state$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), FlashlightModel.Unavailable.Temporarily.Loading.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$connectToCameraLoadFlashlightInfo(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$connectToCameraLoadFlashlightInfo(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r7.setInt("flashlight_available", 0, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (r7.setInt("flashlight_enabled", r9 ? 1 : 0, r0) != r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$updateSecureSettings(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r7, com.android.systemui.flashlight.shared.model.FlashlightModel r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1 r0 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1 r0 = new com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$updateSecureSettings$1
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4d
            if (r2 == r6) goto L45
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L37
            java.lang.Object r7 = r0.L$0
            com.android.systemui.flashlight.shared.model.FlashlightModel r7 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L96
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3d:
            java.lang.Object r8 = r0.L$0
            com.android.systemui.flashlight.shared.model.FlashlightModel r8 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L45:
            java.lang.Object r7 = r0.L$0
            com.android.systemui.flashlight.shared.model.FlashlightModel r7 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L68
        L4d:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r8 instanceof com.android.systemui.flashlight.shared.model.FlashlightModel.Unavailable
            java.lang.String r2 = "flashlight_available"
            if (r9 == 0) goto L6b
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r7 = r7.secureSettings
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            r0.label = r6
            r8 = 0
            java.lang.Object r7 = r7.setInt(r2, r8, r0)
            if (r7 != r1) goto L68
            goto L95
        L68:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L6b:
            boolean r9 = r8 instanceof com.android.systemui.flashlight.shared.model.FlashlightModel.Available
            if (r9 == 0) goto L99
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r9 = r7.secureSettings
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.setInt(r2, r6, r0)
            if (r9 != r1) goto L7c
            goto L95
        L7c:
            com.android.systemui.shared.settings.data.repository.SecureSettingsRepository r7 = r7.secureSettings
            r9 = r8
            com.android.systemui.flashlight.shared.model.FlashlightModel$Available r9 = (com.android.systemui.flashlight.shared.model.FlashlightModel.Available) r9
            boolean r9 = r9.getEnabled()
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            r0.label = r4
            java.lang.String r8 = "flashlight_enabled"
            java.lang.Object r7 = r7.setInt(r8, r9, r0)
            if (r7 != r1) goto L96
        L95:
            return r1
        L96:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L99:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$updateSecureSettings(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl, com.android.systemui.flashlight.shared.model.FlashlightModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$waitForStateToBecomeAvailableOrPermanentLyUnavailable(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1 r0 = (com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1 r0 = new com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$1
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
            goto L4a
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            long r5 = com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.RECONNECT_TIMEOUT
            long r5 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r5)
            com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$2 r8 = new com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$waitForStateToBecomeAvailableOrPermanentLyUnavailable$2
            r8.<init>(r7, r3)
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r5, r8, r0)
            if (r8 != r1) goto L4a
            return r1
        L4a:
            com.android.systemui.flashlight.shared.model.FlashlightModel r8 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r8
            if (r8 != 0) goto L59
            kotlinx.coroutines.flow.StateFlow r7 = r7.getState()
            java.lang.Object r7 = r7.getValue()
            com.android.systemui.flashlight.shared.model.FlashlightModel r7 = (com.android.systemui.flashlight.shared.model.FlashlightModel) r7
            return r7
        L59:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.access$waitForStateToBecomeAvailableOrPermanentLyUnavailable(com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentUserId() {
        return ((SelectedUserModel) this.userRepo.getSelectedUser().getValue()).getUserInfo().id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getInitialDefaultLevel() {
        Integer defaultLevel;
        Object value = this.flashlightInfo.getValue();
        FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully = value instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully ? (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) value : null;
        if (flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully == null || (defaultLevel = flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.getDefaultLevel()) == null) {
            return 1;
        }
        return defaultLevel.intValue();
    }

    public static /* synthetic */ void getState$annotations() {
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.append("FlashlightRepository").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "flashlightInfo", this.flashlightInfo.getValue());
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "state", getState().getValue());
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    @Override // com.android.systemui.flashlight.data.repository.FlashlightRepository
    public boolean getDeviceSupportsFlashlight() {
        return this._deviceSupportsFlashlight;
    }

    @Override // com.android.systemui.flashlight.data.repository.FlashlightRepository
    public StateFlow getState() {
        return this.state;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0113 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x010c -> B:35:0x010d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x010f -> B:37:0x0111). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadFlashlightInfo(kotlin.coroutines.jvm.internal.ContinuationImpl r19) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl.loadFlashlightInfo(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.flashlight.data.repository.FlashlightRepository
    public void setEnabled(boolean z) {
        BuildersKt.launch$default(this.bgScope, null, null, new C13281(z, null), 3);
    }

    @Override // com.android.systemui.flashlight.data.repository.FlashlightRepository
    public void setLevel(int i) {
        BuildersKt.launch$default(this.bgScope, null, null, new C13291(i, true, null), 3);
    }

    @Override // com.android.systemui.flashlight.data.repository.FlashlightRepository
    public void setTemporaryLevel(int i) {
        BuildersKt.launch$default(this.bgScope, null, null, new C13291(i, false, null), 3);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.dumpManager.registerNormalDumpable("FlashlightRepositoryImpl", this);
        BuildersKt.launch$default(this.bgScope, null, null, new C13301(null), 3);
    }
}

package com.android.systemui.brightness.data.repository;

import android.hardware.display.DisplayManager;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.brightness.data.model.LinearBrightness;
import com.android.systemui.brightness.data.model.LinearBrightnessExtKt;
import com.android.systemui.brightness.data.model.LinearBrightnessKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenBrightnessDisplayManagerRepository implements ScreenBrightnessRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String LOG_BUFFER_BRIGHTNESS_CHANGE_TAG = "BrightnessChange";

    @Deprecated
    public static final String TABLE_COLUMN_BRIGHTNESS = "brightness";

    @Deprecated
    public static final String TABLE_COLUMN_MAX = "max";

    @Deprecated
    public static final String TABLE_COLUMN_MIN = "min";

    @Deprecated
    public static final String TABLE_PREFIX_LINEAR = "linear";
    private final Channel apiQueue = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
    private final CoroutineScope applicationScope;
    private final CoroutineContext backgroundContext;
    private final StateFlow brightnessInfo;
    public final int displayId;
    private final DisplayManager displayManager;
    private final StateFlow isBrightnessOverriddenByWindow;
    private final Flow linearBrightness;
    private final LogBuffer logBuffer;
    private final SharedFlow maxLinearBrightness;
    private final SharedFlow minLinearBrightness;
    private final TableLogBuffer tableBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenBrightnessDisplayManagerRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
        
            if (r10 == r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[PHI: r1 r10
  0x0046: PHI (r1v1 kotlinx.coroutines.channels.ChannelIterator) = (r1v5 kotlinx.coroutines.channels.ChannelIterator), (r1v9 kotlinx.coroutines.channels.ChannelIterator) binds: [B:12:0x0043, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0046: PHI (r10v4 java.lang.Object) = (r10v11 java.lang.Object), (r10v0 java.lang.Object) binds: [B:12:0x0043, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0064 -> B:19:0x0067). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L29
                if (r1 == r4) goto L21
                if (r1 != r3) goto L1b
                java.lang.Object r1 = r9.L$1
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$SetBrightnessMethod r1 = (com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod) r1
                java.lang.Object r5 = r9.L$0
                kotlinx.coroutines.channels.ChannelIterator r5 = (kotlinx.coroutines.channels.ChannelIterator) r5
                kotlin.ResultKt.throwOnFailure(r10)
                goto L67
            L1b:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r2
            L21:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r10)
                goto L46
            L29:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.this
                kotlinx.coroutines.channels.Channel r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.access$getApiQueue$p(r10)
                kotlinx.coroutines.channels.ChannelIterator r10 = r10.iterator()
            L36:
                r9.L$0 = r10
                r9.L$1 = r2
                r9.label = r4
                r1 = r10
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
                java.lang.Object r10 = r1.hasNext(r9)
                if (r10 != r0) goto L46
                goto L66
            L46:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto Lb8
                r5 = r1
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r5 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r5
                java.lang.Object r10 = r5.next()
                r1 = r10
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$SetBrightnessMethod r1 = (com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod) r1
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.this
                r9.L$0 = r5
                r9.L$1 = r1
                r9.label = r3
                java.lang.Object r10 = r10.getMinMaxLinearBrightness(r9)
                if (r10 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Pair r10 = (kotlin.Pair) r10
                float r6 = r1.mo5530getValuewPPfN6g()
                java.lang.Object r7 = r10.getFirst()
                com.android.systemui.brightness.data.model.LinearBrightness r7 = (com.android.systemui.brightness.data.model.LinearBrightness) r7
                float r7 = r7.floatValue
                java.lang.Object r10 = r10.getSecond()
                com.android.systemui.brightness.data.model.LinearBrightness r10 = (com.android.systemui.brightness.data.model.LinearBrightness) r10
                float r10 = r10.floatValue
                int r8 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                if (r8 >= 0) goto L83
                r6 = r7
                goto L88
            L83:
                int r7 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                if (r7 <= 0) goto L88
                r6 = r10
            L88:
                boolean r10 = r1 instanceof com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod.Temporary
                if (r10 == 0) goto L9a
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.this
                android.hardware.display.DisplayManager r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.access$getDisplayManager$p(r10)
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r7 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.this
                int r7 = r7.displayId
                r10.setTemporaryBrightness(r7, r6)
                goto Lab
            L9a:
                boolean r10 = r1 instanceof com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod.Permanent
                if (r10 == 0) goto Lb4
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.this
                android.hardware.display.DisplayManager r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.access$getDisplayManager$p(r10)
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r7 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.this
                int r7 = r7.displayId
                r10.setBrightness(r7, r6)
            Lab:
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository r10 = com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.this
                boolean r1 = r1 instanceof com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod.Permanent
                com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.access$logBrightnessChange(r10, r1, r6)
                r10 = r5
                goto L36
            Lb4:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r2
            Lb8:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SetBrightnessMethod {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Permanent implements SetBrightnessMethod {
            public float value;

            public final boolean equals(Object obj) {
                return (obj instanceof Permanent) && Float.compare(this.value, ((Permanent) obj).value) == 0;
            }

            @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod
            /* renamed from: getValue-wPPfN6g */
            public float mo5530getValuewPPfN6g() {
                return this.value;
            }

            public final int hashCode() {
                return Float.hashCode(this.value);
            }

            public final String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("Permanent(value=", LinearBrightness.m5526toStringimpl(this.value), ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Temporary implements SetBrightnessMethod {
            public float value;

            public final boolean equals(Object obj) {
                return (obj instanceof Temporary) && Float.compare(this.value, ((Temporary) obj).value) == 0;
            }

            @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.SetBrightnessMethod
            /* renamed from: getValue-wPPfN6g */
            public float mo5530getValuewPPfN6g() {
                return this.value;
            }

            public final int hashCode() {
                return Float.hashCode(this.value);
            }

            public final String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("Temporary(value=", LinearBrightness.m5526toStringimpl(this.value), ")");
            }
        }

        /* renamed from: getValue-wPPfN6g, reason: not valid java name */
        float mo5530getValuewPPfN6g();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$brightnessInfoValue$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenBrightnessDisplayManagerRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return ScreenBrightnessDisplayManagerRepository.this.displayManager.getDisplay(ScreenBrightnessDisplayManagerRepository.this.displayId).getBrightnessInfo();
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1, reason: invalid class name and case insensitive filesystem */
    final class C12551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C12551(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenBrightnessDisplayManagerRepository.this.getMinMaxLinearBrightness(this);
        }
    }

    public ScreenBrightnessDisplayManagerRepository(int i, DisplayManager displayManager, LogBuffer logBuffer, TableLogBuffer tableLogBuffer, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.displayId = i;
        this.displayManager = displayManager;
        this.logBuffer = logBuffer;
        this.tableBuffer = tableLogBuffer;
        this.applicationScope = coroutineScope;
        this.backgroundContext = coroutineContext;
        BuildersKt.launch$default(coroutineScope, coroutineContext, null, new AnonymousClass1(null), 2);
        Flow flowOnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new ScreenBrightnessDisplayManagerRepository$brightnessInfo$1(this, null)), new ScreenBrightnessDisplayManagerRepository$brightnessInfo$2(2, null));
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$1 screenBrightnessDisplayManagerRepository$special$$inlined$map$1 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$1();
        screenBrightnessDisplayManagerRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        screenBrightnessDisplayManagerRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(screenBrightnessDisplayManagerRepository$special$$inlined$map$1, coroutineContext);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 1), null);
        this.brightnessInfo = stateFlowStateIn;
        Flow flowFilterNotNull = FlowKt.filterNotNull(stateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$2 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(0);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$2.$this_unsafeTransform$inlined = flowFilterNotNull;
        VarHandle.storeStoreFence();
        this.minLinearBrightness = FlowKt.stateIn(LinearBrightnessExtKt.m5527logDiffForTablerC3HZHE(screenBrightnessDisplayManagerRepository$special$$inlined$map$2, tableLogBuffer, TABLE_PREFIX_LINEAR, TABLE_COLUMN_MIN, null), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), LinearBrightness.m5524boximpl(0.0f));
        Flow flowFilterNotNull2 = FlowKt.filterNotNull(stateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$22 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(1);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$22.$this_unsafeTransform$inlined = flowFilterNotNull2;
        VarHandle.storeStoreFence();
        this.maxLinearBrightness = FlowKt.stateIn(LinearBrightnessExtKt.m5527logDiffForTablerC3HZHE(screenBrightnessDisplayManagerRepository$special$$inlined$map$22, tableLogBuffer, TABLE_PREFIX_LINEAR, TABLE_COLUMN_MAX, null), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), LinearBrightness.m5524boximpl(1.0f));
        Flow flowFilterNotNull3 = FlowKt.filterNotNull(stateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$23 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(2);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$23.$this_unsafeTransform$inlined = flowFilterNotNull3;
        VarHandle.storeStoreFence();
        this.linearBrightness = FlowKt.stateIn(LinearBrightnessExtKt.m5527logDiffForTablerC3HZHE(screenBrightnessDisplayManagerRepository$special$$inlined$map$23, tableLogBuffer, TABLE_PREFIX_LINEAR, "brightness", null), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), LinearBrightness.m5524boximpl(0.0f));
        Flow flowFilterNotNull4 = FlowKt.filterNotNull(stateFlowStateIn);
        ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2 screenBrightnessDisplayManagerRepository$special$$inlined$map$24 = new ScreenBrightnessDisplayManagerRepository$special$$inlined$map$2(3);
        screenBrightnessDisplayManagerRepository$special$$inlined$map$24.$this_unsafeTransform$inlined = flowFilterNotNull4;
        VarHandle.storeStoreFence();
        this.isBrightnessOverriddenByWindow = FlowKt.stateIn(screenBrightnessDisplayManagerRepository$special$$inlined$map$24, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.FALSE);
    }

    public static final void access$logBrightnessChange(ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository, boolean z, float f) {
        LogBuffer logBuffer = screenBrightnessDisplayManagerRepository.logBuffer;
        LogLevel logLevel = z ? LogLevel.DEBUG : LogLevel.VERBOSE;
        ScreenBrightnessDisplayManagerRepository$$ExternalSyntheticLambda0 screenBrightnessDisplayManagerRepository$$ExternalSyntheticLambda0 = new ScreenBrightnessDisplayManagerRepository$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(LOG_BUFFER_BRIGHTNESS_CHANGE_TAG, logLevel, screenBrightnessDisplayManagerRepository$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(LinearBrightnessKt.formatBrightness(f));
        logBuffer.commit(logMessageObtain);
    }

    private static /* synthetic */ void getApplicationScope$annotations() {
    }

    private static /* synthetic */ void getBackgroundContext$annotations() {
    }

    private static /* synthetic */ void getDisplayId$annotations() {
    }

    private static /* synthetic */ void getLogBuffer$annotations() {
    }

    private static /* synthetic */ void getTableBuffer$annotations() {
    }

    public final Object brightnessInfoValue(ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(null), continuationImpl);
    }

    @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessRepository
    public Flow getLinearBrightness() {
        return this.linearBrightness;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getMinMaxLinearBrightness(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.C12551
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1 r0 = (com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.C12551) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1 r0 = new com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository$getMinMaxLinearBrightness$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L46
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.StateFlow r5 = r4.brightnessInfo
            java.lang.Object r5 = r5.getValue()
            android.hardware.display.BrightnessInfo r5 = (android.hardware.display.BrightnessInfo) r5
            if (r5 != 0) goto L48
            r0.label = r3
            java.lang.Object r5 = r4.brightnessInfoValue(r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            android.hardware.display.BrightnessInfo r5 = (android.hardware.display.BrightnessInfo) r5
        L48:
            if (r5 == 0) goto L4d
            float r4 = r5.brightnessMinimum
            goto L4e
        L4d:
            r4 = 0
        L4e:
            if (r5 == 0) goto L53
            float r5 = r5.brightnessMaximum
            goto L55
        L53:
            r5 = 1065353216(0x3f800000, float:1.0)
        L55:
            com.android.systemui.brightness.data.model.LinearBrightness r4 = com.android.systemui.brightness.data.model.LinearBrightness.m5524boximpl(r4)
            com.android.systemui.brightness.data.model.LinearBrightness r5 = com.android.systemui.brightness.data.model.LinearBrightness.m5524boximpl(r5)
            kotlin.Pair r4 = kotlin.TuplesKt.to(r4, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository.getMinMaxLinearBrightness(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessRepository
    public StateFlow isBrightnessOverriddenByWindow() {
        return this.isBrightnessOverriddenByWindow;
    }

    @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessRepository
    /* renamed from: setBrightness-Zb0n0tE, reason: not valid java name */
    public void mo5528setBrightnessZb0n0tE(float f) {
        Channel channel = this.apiQueue;
        SetBrightnessMethod.Permanent permanent = new SetBrightnessMethod.Permanent();
        permanent.value = f;
        VarHandle.storeStoreFence();
        channel.mo11133trySendJP2dKIU(permanent);
    }

    @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessRepository
    /* renamed from: setTemporaryBrightness-Zb0n0tE, reason: not valid java name */
    public void mo5529setTemporaryBrightnessZb0n0tE(float f) {
        Channel channel = this.apiQueue;
        SetBrightnessMethod.Temporary temporary = new SetBrightnessMethod.Temporary();
        temporary.value = f;
        VarHandle.storeStoreFence();
        channel.mo11133trySendJP2dKIU(temporary);
    }

    @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessRepository
    public SharedFlow getMaxLinearBrightness() {
        return this.maxLinearBrightness;
    }

    @Override // com.android.systemui.brightness.data.repository.ScreenBrightnessRepository
    public SharedFlow getMinLinearBrightness() {
        return this.minLinearBrightness;
    }
}

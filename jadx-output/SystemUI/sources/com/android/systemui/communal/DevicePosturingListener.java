package com.android.systemui.communal;

import android.app.DreamManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.dreams.domain.interactor.DreamSettingsInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DevicePosturingListener implements CoreStartable {

    @Deprecated
    public static final String COMMAND_ROOT = "device-postured";
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DevicePosturingListener";
    private final BatteryInteractor batteryInteractor;
    private final CoroutineScope bgScope;
    private final DevicePosturingCommand command;
    private final CommandRegistry commandRegistry;
    private final DreamManager dreamManager;
    private final Flow isDevicePluggedIn;
    private final Flow mayBePosturedSoon;
    private final Flow postured;
    private final PosturingInteractor posturingInteractor;
    private final PowerInteractor powerInteractor;
    private final Flow preconditions;
    private final TableLogBuffer tableLogBuffer;
    private final UiEventLogger uiEventLogger;
    private final Lazy wakeLock$delegate;
    private final WakeLock.Builder wakeLockBuilder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DevicePosturingCommand implements Command {
        public /* synthetic */ DevicePosturingListener this$0;

        /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
        @Override // com.android.systemui.statusbar.commandline.Command
        @android.annotation.SuppressLint({"MissingPermission"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void execute(java.io.PrintWriter r5, java.util.List<java.lang.String> r6) {
            /*
                r4 = this;
                r0 = 0
                java.lang.Object r6 = kotlin.collections.CollectionsKt___CollectionsKt.getOrNull(r6, r0)
                java.lang.String r6 = (java.lang.String) r6
                if (r6 == 0) goto L6c
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r2 = r6.toLowerCase(r1)
                java.lang.String r3 = "help"
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 == 0) goto L18
                goto L6c
            L18:
                java.lang.String r6 = r6.toLowerCase(r1)
                int r1 = r6.hashCode()
                r2 = 3569038(0x36758e, float:5.001287E-39)
                if (r1 == r2) goto L4b
                r2 = 94746189(0x5a5b64d, float:1.5583492E-35)
                if (r1 == r2) goto L3f
                r2 = 97196323(0x5cb1923, float:1.9099262E-35)
                if (r1 == r2) goto L30
                goto L54
            L30:
                java.lang.String r1 = "false"
                boolean r6 = r6.equals(r1)
                if (r6 != 0) goto L39
                goto L54
            L39:
                com.android.systemui.communal.posturing.shared.model.PosturedState$NotPostured r5 = new com.android.systemui.communal.posturing.shared.model.PosturedState$NotPostured
                r5.<init>(r0, r0)
                goto L60
            L3f:
                java.lang.String r0 = "clear"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L48
                goto L54
            L48:
                com.android.systemui.communal.posturing.shared.model.PosturedState$Unknown r5 = com.android.systemui.communal.posturing.shared.model.PosturedState.Unknown.INSTANCE
                goto L60
            L4b:
                java.lang.String r0 = "true"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L5e
            L54:
                java.lang.String r6 = "Invalid argument!"
                r5.println(r6)
                r4.help(r5)
                r5 = 0
                goto L60
            L5e:
                com.android.systemui.communal.posturing.shared.model.PosturedState$Postured r5 = com.android.systemui.communal.posturing.shared.model.PosturedState.Postured.INSTANCE
            L60:
                if (r5 == 0) goto L6b
                com.android.systemui.communal.DevicePosturingListener r4 = r4.this$0
                com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor r4 = com.android.systemui.communal.DevicePosturingListener.access$getPosturingInteractor$p(r4)
                r4.setValueForDebug(r5)
            L6b:
                return
            L6c:
                r4.help(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.DevicePosturingListener.DevicePosturingCommand.execute(java.io.PrintWriter, java.util.List):void");
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            printWriter.println("Usage: $ adb shell cmd statusbar device-postured <true|false|clear>");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.DevicePosturingListener$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DevicePosturingListener.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DevicePosturingListener.this.dreamManager.setDevicePostured(z);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.DevicePosturingListener$start$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.DevicePosturingListener$start$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = DevicePosturingListener.this.new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DevicePosturingListener.this.uiEventLogger.log(z ? CommunalUiEvent.COMMUNAL_DEVICE_POSTURED : CommunalUiEvent.COMMUNAL_DEVICE_UNPOSTURED);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.DevicePosturingListener$start$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.DevicePosturingListener$start$4$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
                anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(!z);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.DevicePosturingListener$start$4$3, reason: invalid class name */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ DevicePosturingListener this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                DevicePosturingListener devicePosturingListener = this.this$0;
                if (zBooleanValue) {
                    devicePosturingListener.getWakeLock().acquire(DevicePosturingListener.TAG);
                } else {
                    devicePosturingListener.getWakeLock().release(DevicePosturingListener.TAG);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DevicePosturingListener.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.dropWhile(FlowKt.debounceDuration(DevicePosturingListener.this.mayBePosturedSoon, new DevicePosturingListener$start$4$$ExternalSyntheticLambda0()), new AnonymousClass2(2, null)));
                DevicePosturingListener devicePosturingListener = DevicePosturingListener.this;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = devicePosturingListener;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public DevicePosturingListener(CommandRegistry commandRegistry, DreamManager dreamManager, PosturingInteractor posturingInteractor, DreamSettingsInteractor dreamSettingsInteractor, BatteryInteractor batteryInteractor, CoroutineScope coroutineScope, TableLogBuffer tableLogBuffer, WakeLock.Builder builder, PowerInteractor powerInteractor, UiEventLogger uiEventLogger) {
        this.commandRegistry = commandRegistry;
        this.dreamManager = dreamManager;
        this.posturingInteractor = posturingInteractor;
        this.batteryInteractor = batteryInteractor;
        this.bgScope = coroutineScope;
        this.tableLogBuffer = tableLogBuffer;
        this.wakeLockBuilder = builder;
        this.powerInteractor = powerInteractor;
        this.uiEventLogger = uiEventLogger;
        DevicePosturingCommand devicePosturingCommand = new DevicePosturingCommand();
        devicePosturingCommand.this$0 = this;
        VarHandle.storeStoreFence();
        this.command = devicePosturingCommand;
        DevicePosturingListener$$ExternalSyntheticLambda0 devicePosturingListener$$ExternalSyntheticLambda0 = new DevicePosturingListener$$ExternalSyntheticLambda0(0);
        devicePosturingListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.wakeLock$delegate = LazyKt__LazyJVMKt.lazy(devicePosturingListener$$ExternalSyntheticLambda0);
        Flow flowIsPluggedIn = batteryInteractor.isPluggedIn();
        this.isDevicePluggedIn = flowIsPluggedIn;
        Flow whenToDream = dreamSettingsInteractor.getWhenToDream();
        DevicePosturingListener$special$$inlined$map$1 devicePosturingListener$special$$inlined$map$1 = new DevicePosturingListener$special$$inlined$map$1();
        devicePosturingListener$special$$inlined$map$1.$this_unsafeTransform$inlined = whenToDream;
        VarHandle.storeStoreFence();
        Flow flowAllOf = BooleanFlowOperators.allOf(flowIsPluggedIn, devicePosturingListener$special$$inlined$map$1);
        this.preconditions = flowAllOf;
        this.postured = LatestConflatedKt.flatMapLatestConflated(flowAllOf, new DevicePosturingListener$postured$1(this, null));
        this.mayBePosturedSoon = LatestConflatedKt.flatMapLatestConflated(flowAllOf, new DevicePosturingListener$mayBePosturedSoon$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WakeLock getWakeLock() {
        return (WakeLock) this.wakeLock$delegate.getValue();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchInTraced(DiffableExtensionsKt.logDiffsForTable(this.isDevicePluggedIn, this.tableLogBuffer, "", "isDevicePluggedIn", false), "DevicePosturingListener#collectIsDevicePluggedIn", this.bgScope);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(FlowKt.dropWhile(FlowKt.onEach(FlowKt.distinctUntilChanged(this.postured), new AnonymousClass1(null)), new AnonymousClass2(2, null)), new AnonymousClass3(null)), "DevicePosturingListener#collectPostured", this.bgScope);
        CoroutineTracingKt.launchTraced$default(this.bgScope, "DevicePosturingListener#collectMayBePosturedSoon", null, null, new AnonymousClass4(null), 6);
        CommandRegistry commandRegistry = this.commandRegistry;
        DevicePosturingListener$$ExternalSyntheticLambda0 devicePosturingListener$$ExternalSyntheticLambda0 = new DevicePosturingListener$$ExternalSyntheticLambda0(1);
        devicePosturingListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(COMMAND_ROOT, devicePosturingListener$$ExternalSyntheticLambda0);
    }
}

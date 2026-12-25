package com.android.systemui.inputdevice.tutorial.domain.interactor;

import android.os.SystemProperties;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.data.repository.DeviceType;
import com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import com.android.systemui.keyboard.data.repository.KeyboardRepository;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.touchpad.data.repository.TouchpadRepository;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TutorialSchedulerInteractor {
    public static final String COMMAND = "peripheral_tutorial";
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_LAUNCH_DELAY_SEC;
    public static final String TAG = "TutorialSchedulerInteractor";
    private final CoroutineScope backgroundScope;
    private final MutableStateFlow commandTutorials;
    private final Map<DeviceType, Flow> isAnyDeviceConnected;
    private final Flow keyboardScheduleFlow;
    private final InputDeviceTutorialLogger logger;
    private final TutorialSchedulerRepository repo;
    private final Flow touchpadScheduleFlow;
    private final Flow tutorialTypeUpdates;
    private final Flow tutorials;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final Duration getLAUNCH_DELAY() {
            return Duration.ofSeconds(SystemProperties.getLong("persist.peripheral_tutorial_delay_sec", TutorialSchedulerInteractor.DEFAULT_LAUNCH_DELAY_SEC));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TutorialCommand implements Command {
        public /* synthetic */ TutorialSchedulerInteractor this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            TutorialSchedulerInteractor tutorialSchedulerInteractor = this.this$0;
            if (list.isEmpty()) {
                help(printWriter);
                return;
            }
            String str = list.get(0);
            int iHashCode = str.hashCode();
            if (iHashCode != -1039689911) {
                if (iHashCode != 3237038) {
                    if (iHashCode == 94746189 && str.equals("clear")) {
                        return;
                    }
                } else if (str.equals("info")) {
                    return;
                }
            } else if (str.equals(SeparateQSStatisicUtil.VALUE_PANEL_NOTIFY)) {
                if (list.size() != 2) {
                    help(printWriter);
                }
                String str2 = list.get(1);
                int iHashCode2 = str2.hashCode();
                if (iHashCode2 != -819522316) {
                    if (iHashCode2 != 3029889) {
                        if (iHashCode2 == 503739367 && str2.equals(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_KEYBOARD)) {
                            tutorialSchedulerInteractor.getCommandTutorials().setValue(TutorialType.KEYBOARD);
                            return;
                        }
                    } else if (str2.equals("both")) {
                        tutorialSchedulerInteractor.getCommandTutorials().setValue(TutorialType.BOTH);
                        return;
                    }
                } else if (str2.equals(KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_TOUCHPAD)) {
                    tutorialSchedulerInteractor.getCommandTutorials().setValue(TutorialType.TOUCHPAD);
                    return;
                }
                help(printWriter);
                return;
            }
            help(printWriter);
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar peripheral_tutorial <command>", "Available commands:", "  clear", "  info");
            printWriter.println("  notify [keyboard|touchpad|both]");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TutorialType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TutorialType[] $VALUES;
        public static final TutorialType BOTH;
        public static final TutorialType KEYBOARD;
        public static final TutorialType NONE;
        public static final TutorialType TOUCHPAD;

        static {
            TutorialType tutorialType = new TutorialType("KEYBOARD", 0);
            KEYBOARD = tutorialType;
            TutorialType tutorialType2 = new TutorialType("TOUCHPAD", 1);
            TOUCHPAD = tutorialType2;
            TutorialType tutorialType3 = new TutorialType("BOTH", 2);
            BOTH = tutorialType3;
            TutorialType tutorialType4 = new TutorialType("NONE", 3);
            NONE = tutorialType4;
            TutorialType[] tutorialTypeArr = {tutorialType, tutorialType2, tutorialType3, tutorialType4};
            $VALUES = tutorialTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tutorialTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TutorialType valueOf(String str) {
            return (TutorialType) Enum.valueOf(TutorialType.class, str);
        }

        public static TutorialType[] values() {
            return (TutorialType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$updateLaunchInfo$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ TutorialType $tutorialType;
        int label;
        final /* synthetic */ TutorialSchedulerInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TutorialType tutorialType, TutorialSchedulerInteractor tutorialSchedulerInteractor, Continuation continuation) {
            super(2, continuation);
            this.$tutorialType = tutorialType;
            this.this$0 = tutorialSchedulerInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$tutorialType, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        
            if (r6.setScheduledTutorialLaunchTime(r1, r3, r5) == r0) goto L23;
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
                goto L5e
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3f
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r6 = r5.$tutorialType
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r1 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.KEYBOARD
                if (r6 == r1) goto L2a
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r1 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.BOTH
                if (r6 != r1) goto L3f
            L2a:
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r6 = r5.this$0
                com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r6 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$getRepo$p(r6)
                com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r1 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.KEYBOARD
                java.time.Instant r4 = java.time.Instant.now()
                r5.label = r3
                java.lang.Object r6 = r6.setScheduledTutorialLaunchTime(r1, r4, r5)
                if (r6 != r0) goto L3f
                goto L5d
            L3f:
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r6 = r5.$tutorialType
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r1 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.TOUCHPAD
                if (r6 == r1) goto L49
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType r1 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.TutorialType.BOTH
                if (r6 != r1) goto L5e
            L49:
                com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r6 = r5.this$0
                com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r6 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$getRepo$p(r6)
                com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r1 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
                java.time.Instant r3 = java.time.Instant.now()
                r5.label = r2
                java.lang.Object r5 = r6.setScheduledTutorialLaunchTime(r1, r3, r5)
                if (r5 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        Duration.Companion companion = kotlin.time.Duration.Companion;
        DEFAULT_LAUNCH_DELAY_SEC = kotlin.time.Duration.m11104toLongimpl(DurationKt.toDuration(72, DurationUnit.HOURS), DurationUnit.SECONDS);
    }

    public TutorialSchedulerInteractor(KeyboardRepository keyboardRepository, TouchpadRepository touchpadRepository, TutorialSchedulerRepository tutorialSchedulerRepository, InputDeviceTutorialLogger inputDeviceTutorialLogger, CommandRegistry commandRegistry, CoroutineScope coroutineScope) {
        this.repo = tutorialSchedulerRepository;
        this.logger = inputDeviceTutorialLogger;
        this.backgroundScope = coroutineScope;
        TutorialSchedulerInteractor$$ExternalSyntheticLambda0 tutorialSchedulerInteractor$$ExternalSyntheticLambda0 = new TutorialSchedulerInteractor$$ExternalSyntheticLambda0();
        tutorialSchedulerInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand(COMMAND, tutorialSchedulerInteractor$$ExternalSyntheticLambda0);
        this.isAnyDeviceConnected = MapsKt__MapsKt.mapOf(TuplesKt.to(DeviceType.KEYBOARD, keyboardRepository.isAnyKeyboardConnected()), TuplesKt.to(DeviceType.TOUCHPAD, touchpadRepository.isAnyTouchpadConnected()));
        Flow flow = FlowKt.flow(new TutorialSchedulerInteractor$touchpadScheduleFlow$1(this, null));
        this.touchpadScheduleFlow = flow;
        Flow flow2 = FlowKt.flow(new TutorialSchedulerInteractor$keyboardScheduleFlow$1(this, null));
        this.keyboardScheduleFlow = flow2;
        Flow flowFlowCombine = FlowKt.flowCombine(keyboardRepository.isAnyKeyboardConnected(), touchpadRepository.isAnyTouchpadConnected(), TutorialSchedulerInteractor$tutorialTypeUpdates$3.INSTANCE);
        TutorialSchedulerInteractor$special$$inlined$map$1 tutorialSchedulerInteractor$special$$inlined$map$1 = new TutorialSchedulerInteractor$special$$inlined$map$1(0);
        tutorialSchedulerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowCombine;
        VarHandle.storeStoreFence();
        this.tutorialTypeUpdates = FlowKt.drop(tutorialSchedulerInteractor$special$$inlined$map$1, 1);
        this.commandTutorials = StateFlowKt.MutableStateFlow(TutorialType.NONE);
        Flow flowMerge = FlowKt.merge(flow, flow2);
        TutorialSchedulerInteractor$special$$inlined$map$2 tutorialSchedulerInteractor$special$$inlined$map$2 = new TutorialSchedulerInteractor$special$$inlined$map$2();
        tutorialSchedulerInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowMerge;
        tutorialSchedulerInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.tutorials = tutorialSchedulerInteractor$special$$inlined$map$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$resolveTutorialType(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r7, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$resolveTutorialType(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x016a, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.first(r11, r0) != r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d3 A[PHI: r11
  0x00d3: PHI (r11v7 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType) = 
  (r11v1 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType)
  (r11v4 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType)
  (r11v10 com.android.systemui.inputdevice.tutorial.data.repository.DeviceType)
 binds: [B:22:0x007f, B:27:0x00cf, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$schedule(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r10, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$schedule(com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor, com.android.systemui.inputdevice.tutorial.data.repository.DeviceType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final MutableStateFlow getCommandTutorials() {
        return this.commandTutorials;
    }

    public final Flow getTutorialTypeUpdates() {
        return this.tutorialTypeUpdates;
    }

    public final Flow getTutorials() {
        return this.tutorials;
    }

    public final void updateLaunchInfo(TutorialType tutorialType) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(tutorialType, this, null), 3);
    }
}

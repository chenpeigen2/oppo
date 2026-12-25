package com.android.systemui.haptics.msdl.qs;

import com.android.systemui.animation.Expandable;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileHapticsViewModel extends ExclusiveActivatable {
    private final Flow hapticsState;
    private final Flow interactionHapticsState;
    private final MSDLPlayer msdlPlayer;
    private final MutableStateFlow tileAnimationState;
    private final MutableStateFlow tileInteractionState;
    private final TileViewModel tileViewModel;
    private final Flow toggleHapticsState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        TileHapticsViewModel create(TileViewModel tileViewModel);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileAnimationState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TileAnimationState[] $VALUES;
        public static final TileAnimationState ACTIVITY_LAUNCH;
        public static final TileAnimationState DIALOG_LAUNCH;
        public static final TileAnimationState IDLE;

        static {
            TileAnimationState tileAnimationState = new TileAnimationState("IDLE", 0);
            IDLE = tileAnimationState;
            TileAnimationState tileAnimationState2 = new TileAnimationState("DIALOG_LAUNCH", 1);
            DIALOG_LAUNCH = tileAnimationState2;
            TileAnimationState tileAnimationState3 = new TileAnimationState("ACTIVITY_LAUNCH", 2);
            ACTIVITY_LAUNCH = tileAnimationState3;
            TileAnimationState[] tileAnimationStateArr = {tileAnimationState, tileAnimationState2, tileAnimationState3};
            $VALUES = tileAnimationStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tileAnimationStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TileAnimationState valueOf(String str) {
            return (TileAnimationState) Enum.valueOf(TileAnimationState.class, str);
        }

        public static TileAnimationState[] values() {
            return (TileAnimationState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileHapticsState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TileHapticsState[] $VALUES;
        public static final TileHapticsState LONG_PRESS;
        public static final TileHapticsState NO_HAPTICS;
        public static final TileHapticsState TOGGLE_OFF;
        public static final TileHapticsState TOGGLE_ON;

        static {
            TileHapticsState tileHapticsState = new TileHapticsState("TOGGLE_ON", 0);
            TOGGLE_ON = tileHapticsState;
            TileHapticsState tileHapticsState2 = new TileHapticsState("TOGGLE_OFF", 1);
            TOGGLE_OFF = tileHapticsState2;
            TileHapticsState tileHapticsState3 = new TileHapticsState("LONG_PRESS", 2);
            LONG_PRESS = tileHapticsState3;
            TileHapticsState tileHapticsState4 = new TileHapticsState("NO_HAPTICS", 3);
            NO_HAPTICS = tileHapticsState4;
            TileHapticsState[] tileHapticsStateArr = {tileHapticsState, tileHapticsState2, tileHapticsState3, tileHapticsState4};
            $VALUES = tileHapticsStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tileHapticsStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TileHapticsState valueOf(String str) {
            return (TileHapticsState) Enum.valueOf(TileHapticsState.class, str);
        }

        public static TileHapticsState[] values() {
            return (TileHapticsState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileInteractionState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TileInteractionState[] $VALUES;
        public static final TileInteractionState CLICKED;
        public static final TileInteractionState IDLE;
        public static final TileInteractionState LONG_CLICKED;

        static {
            TileInteractionState tileInteractionState = new TileInteractionState("IDLE", 0);
            IDLE = tileInteractionState;
            TileInteractionState tileInteractionState2 = new TileInteractionState("CLICKED", 1);
            CLICKED = tileInteractionState2;
            TileInteractionState tileInteractionState3 = new TileInteractionState("LONG_CLICKED", 2);
            LONG_CLICKED = tileInteractionState3;
            TileInteractionState[] tileInteractionStateArr = {tileInteractionState, tileInteractionState2, tileInteractionState3};
            $VALUES = tileInteractionStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tileInteractionStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TileInteractionState valueOf(String str) {
            return (TileInteractionState) Enum.valueOf(TileInteractionState.class, str);
        }

        public static TileInteractionState[] values() {
            return (TileInteractionState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((TileHapticsViewModel) this.receiver).onDialogDrawingStart();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$2, reason: invalid class name */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((TileHapticsViewModel) this.receiver).onDialogDrawingEnd();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$3, reason: invalid class name */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((TileHapticsViewModel) this.receiver).onActivityLaunchTransitionStart();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$4, reason: invalid class name */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((TileHapticsViewModel) this.receiver).onActivityLaunchTransitionEnd();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$2, reason: invalid class name and case insensitive filesystem */
    public final class C13362 implements FlowCollector {
        public /* synthetic */ TileHapticsViewModel this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            MSDLToken mSDLToken;
            int iOrdinal = ((TileHapticsState) obj).ordinal();
            if (iOrdinal == 0) {
                mSDLToken = MSDLToken.SWITCH_ON;
            } else if (iOrdinal == 1) {
                mSDLToken = MSDLToken.SWITCH_OFF;
            } else if (iOrdinal == 2) {
                mSDLToken = MSDLToken.LONG_PRESS;
            } else {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                mSDLToken = null;
            }
            if (mSDLToken != null) {
                TileHapticsViewModel tileHapticsViewModel = this.this$0;
                MSDLPlayer mSDLPlayer = tileHapticsViewModel.msdlPlayer;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
                tileHapticsViewModel.resetStates$1();
            }
            return Unit.INSTANCE;
        }
    }

    public TileHapticsViewModel(MSDLPlayer mSDLPlayer, TileViewModel tileViewModel) {
        this.msdlPlayer = mSDLPlayer;
        this.tileViewModel = tileViewModel;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(TileInteractionState.IDLE);
        this.tileInteractionState = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(TileAnimationState.IDLE);
        this.tileAnimationState = MutableStateFlow2;
        Flow state = tileViewModel.getState();
        TileHapticsViewModel$$ExternalSyntheticLambda0 tileHapticsViewModel$$ExternalSyntheticLambda0 = new TileHapticsViewModel$$ExternalSyntheticLambda0();
        Flow flowConflate = FlowKt.conflate(state);
        TileHapticsViewModel$special$$inlined$mapDirect$1 tileHapticsViewModel$special$$inlined$mapDirect$1 = new TileHapticsViewModel$special$$inlined$mapDirect$1();
        tileHapticsViewModel$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        tileHapticsViewModel$special$$inlined$mapDirect$1.$callee$inlined = tileHapticsViewModel$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flow(new TileHapticsViewModel$special$$inlined$transform$1(com.android.systemui.util.kotlin.FlowKt.pairwise(tileHapticsViewModel$special$$inlined$mapDirect$1), null, this)));
        this.toggleHapticsState = flowDistinctUntilChanged;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(MutableStateFlow, MutableStateFlow2, new TileHapticsViewModel$interactionHapticsState$1(3, null)));
        this.interactionHapticsState = flowDistinctUntilChanged2;
        this.hapticsState = FlowKt.merge(flowDistinctUntilChanged, flowDistinctUntilChanged2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getCanPlayToggleHaptics() {
        return this.tileAnimationState.getValue() == TileAnimationState.IDLE && this.tileInteractionState.getValue() == TileInteractionState.CLICKED;
    }

    public final Expandable createStateAwareExpandable(Expandable expandable) {
        return StateAwareExpandableKt.withStateAwareness(expandable, new AnonymousClass1(0, this, TileHapticsViewModel.class, "onDialogDrawingStart", "onDialogDrawingStart()V", 0), new AnonymousClass2(0, this, TileHapticsViewModel.class, "onDialogDrawingEnd", "onDialogDrawingEnd()V", 0), new AnonymousClass3(0, this, TileHapticsViewModel.class, "onActivityLaunchTransitionStart", "onActivityLaunchTransitionStart()V", 0), new AnonymousClass4(0, this, TileHapticsViewModel.class, "onActivityLaunchTransitionEnd", "onActivityLaunchTransitionEnd()V", 0));
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Flow flow = this.hapticsState;
        C13362 c13362 = new C13362();
        c13362.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(c13362, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void onActivityLaunchTransitionEnd() {
        this.tileAnimationState.setValue(TileAnimationState.IDLE);
    }

    public final void onActivityLaunchTransitionStart() {
        this.tileAnimationState.setValue(TileAnimationState.ACTIVITY_LAUNCH);
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onDeactivated(Continuation continuation) {
        resetStates$1();
        return Unit.INSTANCE;
    }

    public final void onDialogDrawingEnd() {
        this.tileAnimationState.setValue(TileAnimationState.IDLE);
    }

    public final void onDialogDrawingStart() {
        this.tileAnimationState.setValue(TileAnimationState.DIALOG_LAUNCH);
    }

    public final void resetStates$1() {
        this.tileInteractionState.setValue(TileInteractionState.IDLE);
        this.tileAnimationState.setValue(TileAnimationState.IDLE);
    }

    public final void setTileInteractionState(TileInteractionState tileInteractionState) {
        this.tileInteractionState.setValue(tileInteractionState);
    }
}

package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.gestures.IndirectPointerInputDragCycleDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetector_androidKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CombinedClickableNode extends AbstractClickableNode {
    private final MutableLongObjectMap doubleKeyClickStates;
    private PointerInputChange downEvent;
    public long firstTapUpTime;
    public boolean hapticFeedbackEnabled;
    public boolean ignoreNextUp;
    private IndirectPointerInputChange indirectDownEvent;
    public long indirectFirstTapUpTime;
    public boolean indirectIgnoreNextUp;
    public boolean indirectIsSecondTap;
    private Job indirectLongPressJob;
    public boolean indirectLongPressTriggered;
    private Job indirectTapJob;
    public boolean isSecondTap;
    private final MutableLongObjectMap longKeyPressJobs;
    private Job longPressJob;
    public boolean longPressTriggered;
    private Function0 onDoubleClick;
    private Function0 onLongClick;
    private String onLongClickLabel;
    private Job tapJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DoubleKeyClickState {
        public boolean doubleTapMinTimeMillisElapsed;
        private final Job job;

        public DoubleKeyClickState(Job job) {
            this.job = job;
        }

        public final boolean getDoubleTapMinTimeMillisElapsed() {
            return this.doubleTapMinTimeMillisElapsed;
        }

        public final Job getJob() {
            return this.job;
        }

        public final void setDoubleTapMinTimeMillisElapsed(boolean z) {
            this.doubleTapMinTimeMillisElapsed = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.CombinedClickableNode$handleUpEvent$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CombinedClickableNode.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long doubleTapTimeoutMillis = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(CombinedClickableNode.this, CompositionLocalsKt.getLocalViewConfiguration())).getDoubleTapTimeoutMillis();
                this.label = 1;
                if (DelayKt.delay(doubleTapTimeoutMillis, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            CombinedClickableNode.this.getOnClick().invoke();
            CombinedClickableNode.this.tapJob = null;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.CombinedClickableNode$handleUpEvent$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CombinedClickableNode.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long doubleTapTimeoutMillis = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(CombinedClickableNode.this, CompositionLocalsKt.getLocalViewConfiguration())).getDoubleTapTimeoutMillis();
                this.label = 1;
                if (DelayKt.delay(doubleTapTimeoutMillis, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            CombinedClickableNode.this.getOnClick().invoke();
            CombinedClickableNode.this.indirectTapJob = null;
            return Unit.INSTANCE;
        }
    }

    public static void $r8$lambda$3uTYsYGu0rmPOCuNDXPE7Q1yFSU(CombinedClickableNode combinedClickableNode) {
        Function0 function0 = combinedClickableNode.onLongClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public CombinedClickableNode(IndicationNodeFactory indicationNodeFactory, MutableInteractionSource mutableInteractionSource, Role role, String str, String str2, Function0 function0, Function0 function02, Function0 function03, boolean z, boolean z2, boolean z3) {
        super(mutableInteractionSource, indicationNodeFactory, z2, z3, str2, role, function0);
        this.onLongClickLabel = str;
        this.onLongClick = function02;
        this.onDoubleClick = function03;
        this.hapticFeedbackEnabled = z;
        this.longKeyPressJobs = LongObjectMapKt.mutableLongObjectMapOf();
        this.doubleKeyClickStates = LongObjectMapKt.mutableLongObjectMapOf();
        this.firstTapUpTime = -1L;
        this.indirectFirstTapUpTime = -1L;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        if (this.onLongClick != null) {
            String str = this.onLongClickLabel;
            CombinedClickableNode$$ExternalSyntheticLambda0 combinedClickableNode$$ExternalSyntheticLambda0 = new CombinedClickableNode$$ExternalSyntheticLambda0();
            combinedClickableNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.onLongClick(semanticsPropertyReceiver, str, combinedClickableNode$$ExternalSyntheticLambda0);
        }
    }

    public final void cancelInput$1(boolean z) {
        if (z) {
            this.indirectDownEvent = null;
            Job job = this.indirectLongPressJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.indirectLongPressJob = null;
            Job job2 = this.indirectTapJob;
            if (job2 != null) {
                Job.Key key2 = Job.Key;
                job2.cancel(null);
            }
            this.indirectTapJob = null;
            this.indirectIsSecondTap = false;
            this.indirectLongPressTriggered = false;
            this.indirectFirstTapUpTime = -1L;
            this.indirectIgnoreNextUp = false;
        } else {
            this.downEvent = null;
            Job job3 = this.longPressJob;
            if (job3 != null) {
                Job.Key key3 = Job.Key;
                job3.cancel(null);
            }
            this.longPressJob = null;
            Job job4 = this.tapJob;
            if (job4 != null) {
                Job.Key key4 = Job.Key;
                job4.cancel(null);
            }
            this.tapJob = null;
            this.isSecondTap = false;
            this.longPressTriggered = false;
            this.firstTapUpTime = -1L;
            this.ignoreNextUp = false;
        }
        handlePressInteractionCancel(z);
    }

    public final boolean getHapticFeedbackEnabled() {
        return this.hapticFeedbackEnabled;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    public final void handleUpEvent(long j, IndirectPointerInputChange indirectPointerInputChange) {
        if (getEnabled() && !this.indirectIgnoreNextUp) {
            m115handlePressInteractionRelease3MmeM6k(indirectPointerInputChange.m3397getPositionF1C5BW0(), true);
            this.indirectFirstTapUpTime = j;
            if (!this.indirectLongPressTriggered) {
                boolean z = this.indirectIsSecondTap;
                Function0 function0 = this.onDoubleClick;
                if (z) {
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else if (function0 != null) {
                    this.indirectTapJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass2(null), 3);
                } else {
                    getOnClick().invoke();
                }
            }
        }
        this.indirectDownEvent = null;
        this.indirectIgnoreNextUp = false;
        this.indirectIsSecondTap = false;
        Job job = this.indirectLongPressJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.indirectLongPressJob = null;
        this.indirectLongPressTriggered = false;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(IndirectPointerInputChange indirectPointerInputChange) {
        return super.isInterested(indirectPointerInputChange);
    }

    @Override // androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public final void onCancelIndirectPointerInput() {
        cancelInput$1(true);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public final void onCancelKeyInput() {
        resetKeyPressState();
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        super.onCancelPointerInput();
        cancelInput$1(false);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* renamed from: onClickKeyDownEvent-ZmokQxo */
    public boolean mo116onClickKeyDownEventZmokQxo(KeyEvent keyEvent) {
        boolean z;
        long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
        if (this.onLongClick == null || this.longKeyPressJobs.get(jM3709getKeyZmokQxo) != null) {
            z = false;
        } else {
            this.longKeyPressJobs.set(jM3709getKeyZmokQxo, BuildersKt.launch$default(getCoroutineScope(), null, null, new CombinedClickableNode$onClickKeyDownEvent$1(this, null), 3));
            z = true;
        }
        DoubleKeyClickState doubleKeyClickState = (DoubleKeyClickState) this.doubleKeyClickStates.get(jM3709getKeyZmokQxo);
        if (doubleKeyClickState != null) {
            if (doubleKeyClickState.getJob().isActive()) {
                doubleKeyClickState.getJob().cancel(null);
                if (!doubleKeyClickState.getDoubleTapMinTimeMillisElapsed()) {
                    getOnClick().invoke();
                    this.doubleKeyClickStates.remove(jM3709getKeyZmokQxo);
                    return z;
                }
            } else {
                this.doubleKeyClickStates.remove(jM3709getKeyZmokQxo);
            }
        }
        return z;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* renamed from: onClickKeyUpEvent-ZmokQxo */
    public boolean mo117onClickKeyUpEventZmokQxo(KeyEvent keyEvent) {
        Function0 function0;
        long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
        boolean z = false;
        if (this.longKeyPressJobs.get(jM3709getKeyZmokQxo) != null) {
            Job job = (Job) this.longKeyPressJobs.get(jM3709getKeyZmokQxo);
            if (job != null) {
                if (job.isActive()) {
                    job.cancel(null);
                } else {
                    z = true;
                }
            }
            this.longKeyPressJobs.remove(jM3709getKeyZmokQxo);
        }
        if (this.onDoubleClick != null) {
            if (this.doubleKeyClickStates.get(jM3709getKeyZmokQxo) != null) {
                if (!z && (function0 = this.onDoubleClick) != null) {
                    function0.invoke();
                }
                this.doubleKeyClickStates.remove(jM3709getKeyZmokQxo);
                return true;
            }
            if (!z) {
                this.doubleKeyClickStates.set(jM3709getKeyZmokQxo, new DoubleKeyClickState(BuildersKt.launch$default(getCoroutineScope(), null, null, new CombinedClickableNode$onClickKeyUpEvent$2(this, jM3709getKeyZmokQxo, null), 3)));
                return true;
            }
        } else if (!z) {
            getOnClick().invoke();
        }
        return true;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public void onIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent, PointerEventPass pointerEventPass) {
        super.onIndirectPointerEvent(indirectPointerEvent, pointerEventPass);
        int i = 0;
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.indirectDownEvent == null || this.indirectLongPressTriggered) {
                return;
            }
            List<IndirectPointerInputChange> changes = ((AndroidIndirectPointerEvent) indirectPointerEvent).getChanges();
            int size = changes.size();
            while (i < size) {
                IndirectPointerInputChange indirectPointerInputChange = changes.get(i);
                if (indirectPointerInputChange.isConsumed && indirectPointerInputChange != this.indirectDownEvent) {
                    cancelInput$1(true);
                    return;
                }
                i++;
            }
            return;
        }
        if (this.indirectDownEvent == null) {
            AndroidIndirectPointerEvent androidIndirectPointerEvent = (AndroidIndirectPointerEvent) indirectPointerEvent;
            List<IndirectPointerInputChange> changes2 = androidIndirectPointerEvent.getChanges();
            int size2 = changes2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (IndirectPointerInputDragCycleDetectorKt.changedToDownIgnoreConsumed(changes2.get(i2))) {
                    IndirectPointerInputChange indirectPointerInputChange2 = androidIndirectPointerEvent.getChanges().get(0);
                    indirectPointerInputChange2.isConsumed = true;
                    this.indirectDownEvent = indirectPointerInputChange2;
                    if (getEnabled()) {
                        Job job = this.indirectTapJob;
                        if (job != null && job.isActive()) {
                            if (indirectPointerInputChange2.getUptimeMillis() - this.indirectFirstTapUpTime < ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).getDoubleTapMinTimeMillis()) {
                                this.indirectIgnoreNextUp = true;
                                return;
                            }
                            this.indirectIsSecondTap = true;
                            Job job2 = this.indirectTapJob;
                            if (job2 != null) {
                                job2.cancel(null);
                            }
                            this.indirectTapJob = null;
                        }
                        this.indirectLongPressTriggered = false;
                        handlePressInteractionStart(indirectPointerInputChange2);
                        if (this.onLongClick != null) {
                            this.indirectLongPressJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new CombinedClickableNode$handleDownEvent$2(this, null), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.indirectLongPressTriggered) {
            AndroidIndirectPointerEvent androidIndirectPointerEvent2 = (AndroidIndirectPointerEvent) indirectPointerEvent;
            List<IndirectPointerInputChange> changes3 = androidIndirectPointerEvent2.getChanges();
            int size3 = changes3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                IndirectPointerInputChange indirectPointerInputChange3 = changes3.get(i3);
                if (!indirectPointerInputChange3.getPreviousPressed() || indirectPointerInputChange3.getPressed()) {
                    List<IndirectPointerInputChange> changes4 = androidIndirectPointerEvent2.getChanges();
                    int size4 = changes4.size();
                    while (i < size4) {
                        changes4.get(i).isConsumed = true;
                        i++;
                    }
                    return;
                }
            }
            IndirectPointerInputChange indirectPointerInputChange4 = androidIndirectPointerEvent2.getChanges().get(0);
            indirectPointerInputChange4.isConsumed = true;
            long uptimeMillis = indirectPointerInputChange4.getUptimeMillis();
            IndirectPointerInputChange indirectPointerInputChange5 = this.indirectDownEvent;
            indirectPointerInputChange5.getClass();
            handleUpEvent(uptimeMillis, indirectPointerInputChange5);
            return;
        }
        AndroidIndirectPointerEvent androidIndirectPointerEvent3 = (AndroidIndirectPointerEvent) indirectPointerEvent;
        List<IndirectPointerInputChange> changes5 = androidIndirectPointerEvent3.getChanges();
        int size5 = changes5.size();
        for (int i4 = 0; i4 < size5; i4++) {
            IndirectPointerInputChange indirectPointerInputChange6 = changes5.get(i4);
            if (indirectPointerInputChange6.isConsumed || !indirectPointerInputChange6.getPreviousPressed() || indirectPointerInputChange6.getPressed()) {
                float touchSlop = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).getTouchSlop();
                List<IndirectPointerInputChange> changes6 = androidIndirectPointerEvent3.getChanges();
                int size6 = changes6.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    IndirectPointerInputChange indirectPointerInputChange7 = changes6.get(i5);
                    long jM3397getPositionF1C5BW0 = indirectPointerInputChange7.m3397getPositionF1C5BW0();
                    IndirectPointerInputChange indirectPointerInputChange8 = this.indirectDownEvent;
                    indirectPointerInputChange8.getClass();
                    boolean z = Math.abs(Offset.m2832getDistanceimpl(Offset.m2834minusMKHz9U(jM3397getPositionF1C5BW0, indirectPointerInputChange8.m3397getPositionF1C5BW0()))) > touchSlop;
                    if (indirectPointerInputChange7.isConsumed || z) {
                        cancelInput$1(true);
                        return;
                    }
                }
                return;
            }
        }
        IndirectPointerInputChange indirectPointerInputChange9 = androidIndirectPointerEvent3.getChanges().get(0);
        indirectPointerInputChange9.isConsumed = true;
        long uptimeMillis2 = indirectPointerInputChange9.getUptimeMillis();
        IndirectPointerInputChange indirectPointerInputChange10 = this.indirectDownEvent;
        indirectPointerInputChange10.getClass();
        handleUpEvent(uptimeMillis2, indirectPointerInputChange10);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        super.mo119onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.downEvent == null || this.longPressTriggered) {
                return;
            }
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            for (int i = 0; i < size; i++) {
                PointerInputChange pointerInputChange = changes.get(i);
                if (pointerInputChange.isConsumed() && pointerInputChange != this.downEvent) {
                    cancelInput$1(false);
                    return;
                }
            }
            return;
        }
        if (this.downEvent == null) {
            if (TapGestureDetectorKt.isChangedToDown(pointerEvent, true, false)) {
                PointerInputChange pointerInputChange2 = pointerEvent.getChanges().get(0);
                pointerInputChange2.consume();
                this.downEvent = pointerInputChange2;
                if (getEnabled()) {
                    Job job = this.tapJob;
                    if (job != null && job.isActive()) {
                        if (pointerInputChange2.getUptimeMillis() - this.firstTapUpTime < ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).getDoubleTapMinTimeMillis()) {
                            this.ignoreNextUp = true;
                            return;
                        }
                        this.isSecondTap = true;
                        Job job2 = this.tapJob;
                        if (job2 != null) {
                            job2.cancel(null);
                        }
                        this.tapJob = null;
                    }
                    this.longPressTriggered = false;
                    handlePressInteractionStart(pointerInputChange2);
                    if (this.onLongClick != null) {
                        this.longPressJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new CombinedClickableNode$handleDownEvent$1(this, null), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (TapGestureDetector_androidKt.isDeepPress(pointerEvent) && !this.longPressTriggered && getEnabled() && this.onLongClick != null) {
            Job job3 = this.longPressJob;
            if (job3 != null) {
                Job.Key key = Job.Key;
                job3.cancel(null);
            }
            this.longPressJob = null;
            Function0 function0 = this.onLongClick;
            if (function0 != null) {
                function0.invoke();
            }
            if (this.hapticFeedbackEnabled) {
                ((PlatformHapticFeedback) ((HapticFeedback) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalHapticFeedback()))).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3357getLongPress5zf0vsI());
            }
            this.longPressTriggered = true;
        }
        if (this.longPressTriggered) {
            List<PointerInputChange> changes2 = pointerEvent.getChanges();
            int size2 = changes2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!PointerEventKt.changedToUpIgnoreConsumed(changes2.get(i2))) {
                    List<PointerInputChange> changes3 = pointerEvent.getChanges();
                    int size3 = changes3.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        changes3.get(i3).consume();
                    }
                    return;
                }
            }
            PointerInputChange pointerInputChange3 = pointerEvent.getChanges().get(0);
            pointerInputChange3.consume();
            long uptimeMillis = pointerInputChange3.getUptimeMillis();
            PointerInputChange pointerInputChange4 = this.downEvent;
            pointerInputChange4.getClass();
            handleUpEvent(pointerInputChange4, uptimeMillis);
            return;
        }
        List<PointerInputChange> changes4 = pointerEvent.getChanges();
        int size4 = changes4.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (!PointerEventKt.changedToUp(changes4.get(i4))) {
                long jM113getExtendedTouchPaddinghWWAJMo = m113getExtendedTouchPaddinghWWAJMo(j);
                List<PointerInputChange> changes5 = pointerEvent.getChanges();
                int size5 = changes5.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    PointerInputChange pointerInputChange5 = changes5.get(i5);
                    if (pointerInputChange5.isConsumed() || PointerEventKt.m3748isOutOfBoundsjwHxaWs(pointerInputChange5, j, jM113getExtendedTouchPaddinghWWAJMo)) {
                        cancelInput$1(false);
                        return;
                    }
                }
                return;
            }
        }
        PointerInputChange pointerInputChange6 = pointerEvent.getChanges().get(0);
        pointerInputChange6.consume();
        long uptimeMillis2 = pointerInputChange6.getUptimeMillis();
        PointerInputChange pointerInputChange7 = this.downEvent;
        pointerInputChange7.getClass();
        handleUpEvent(pointerInputChange7, uptimeMillis2);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        resetKeyPressState();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resetKeyPressState() {
        /*
            r24 = this;
            r0 = r24
            androidx.collection.MutableLongObjectMap r1 = r0.longKeyPressJobs
            java.lang.Object[] r2 = r1.values
            long[] r3 = r1.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            r10 = 7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r13 = 8
            r14 = 0
            if (r4 < 0) goto L5e
            r15 = r14
            r16 = 128(0x80, double:6.3E-322)
        L1a:
            r6 = r3[r15]
            r18 = 255(0xff, double:1.26E-321)
            long r8 = ~r6
            long r8 = r8 << r10
            long r8 = r8 & r6
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L55
            int r8 = r15 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r9 = r14
        L2e:
            if (r9 >= r8) goto L50
            long r20 = r6 & r18
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 >= 0) goto L48
            int r20 = r15 << 3
            int r20 = r20 + r9
            r20 = r2[r20]
            r21 = r10
            r10 = r20
            kotlinx.coroutines.Job r10 = (kotlinx.coroutines.Job) r10
            kotlinx.coroutines.Job$Key r20 = kotlinx.coroutines.Job.Key
            r10.cancel(r5)
            goto L4a
        L48:
            r21 = r10
        L4a:
            long r6 = r6 >> r13
            int r9 = r9 + 1
            r10 = r21
            goto L2e
        L50:
            r21 = r10
            if (r8 != r13) goto L64
            goto L57
        L55:
            r21 = r10
        L57:
            if (r15 == r4) goto L64
            int r15 = r15 + 1
            r10 = r21
            goto L1a
        L5e:
            r21 = r10
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        L64:
            r1.clear()
            androidx.collection.MutableLongObjectMap r0 = r0.doubleKeyClickStates
            java.lang.Object[] r1 = r0.values
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto La9
            r4 = r14
        L73:
            r6 = r2[r4]
            long r8 = ~r6
            long r8 = r8 << r21
            long r8 = r8 & r6
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto La4
            int r8 = r4 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r9 = r14
        L86:
            if (r9 >= r8) goto La2
            long r22 = r6 & r18
            int r10 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r10 >= 0) goto L9e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.foundation.CombinedClickableNode$DoubleKeyClickState r10 = (androidx.compose.foundation.CombinedClickableNode.DoubleKeyClickState) r10
            kotlinx.coroutines.Job r10 = r10.getJob()
            kotlinx.coroutines.Job$Key r15 = kotlinx.coroutines.Job.Key
            r10.cancel(r5)
        L9e:
            long r6 = r6 >> r13
            int r9 = r9 + 1
            goto L86
        La2:
            if (r8 != r13) goto La9
        La4:
            if (r4 == r3) goto La9
            int r4 = r4 + 1
            goto L73
        La9:
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.CombinedClickableNode.resetKeyPressState():void");
    }

    public final void setHapticFeedbackEnabled(boolean z) {
        this.hapticFeedbackEnabled = z;
    }

    /* renamed from: update-2tQrsxU, reason: not valid java name */
    public final void m168update2tQrsxU(Function0 function0, String str, Function0 function02, Function0 function03, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, boolean z2, String str2, Role role) {
        boolean z3;
        if (!Intrinsics.areEqual(this.onLongClickLabel, str)) {
            this.onLongClickLabel = str;
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        if ((this.onLongClick == null) != (function02 == null)) {
            disposeInteractions();
            SemanticsModifierNodeKt.invalidateSemantics(this);
            z3 = true;
        } else {
            z3 = false;
        }
        this.onLongClick = function02;
        if ((this.onDoubleClick == null) != (function03 == null)) {
            z3 = true;
        }
        this.onDoubleClick = function03;
        if (getEnabled() != z2) {
            z3 = true;
        }
        m121updateCommonO2vRcR0(mutableInteractionSource, indicationNodeFactory, z, z2, str2, role, function0);
        if (z3) {
            cancelInput$1(false);
            cancelInput$1(true);
        }
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(PointerInputChange pointerInputChange) {
        return super.isInterested(pointerInputChange);
    }

    public final void handleUpEvent(PointerInputChange pointerInputChange, long j) {
        if (getEnabled() && !this.ignoreNextUp) {
            m115handlePressInteractionRelease3MmeM6k(pointerInputChange.m3776getPositionF1C5BW0(), false);
            this.firstTapUpTime = j;
            if (!this.longPressTriggered) {
                boolean z = this.isSecondTap;
                Function0 function0 = this.onDoubleClick;
                if (z) {
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else if (function0 != null) {
                    this.tapJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
                } else {
                    getOnClick().invoke();
                }
            }
        }
        this.downEvent = null;
        this.ignoreNextUp = false;
        this.isSecondTap = false;
        Job job = this.longPressJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.longPressJob = null;
        this.longPressTriggered = false;
    }
}

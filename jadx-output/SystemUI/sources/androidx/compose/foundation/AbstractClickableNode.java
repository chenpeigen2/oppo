package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.focus.Focusability;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AbstractClickableNode extends DelegatingNode implements PointerInputModifierNode, KeyInputModifierNode, SemanticsModifierNode, TraversableNode, CompositionLocalConsumerModifierNode, ObserverModifierNode, IndirectPointerInputModifierNode, GestureConnection {
    public static final TraverseKey TraverseKey = new TraverseKey();
    private Job delayJob;
    public boolean enabled;
    private final FocusableNode focusableNode;
    private DelegatableNode gestureNode;
    private HoverInteraction$Enter hoverInteraction;
    private DelegatableNode indicationNode;
    private IndicationNodeFactory indicationNodeFactory;
    private Offset indirectPointerEventPressPosition;
    private PressInteraction.Press indirectPointerPressInteraction;
    private MutableInteractionSource interactionSource;
    public boolean lazilyCreateIndication;
    private IndicationNodeFactory localIndicationNodeFactory;
    private Function0 onClick;
    private String onClickLabel;
    private PressInteraction.Press pressInteraction;
    private Role role;
    private final Object traverseKey;
    public boolean useLocalIndication;
    private MutableInteractionSource userProvidedInteractionSource;
    private final MutableLongObjectMap currentKeyPressInteractions = LongObjectMapKt.mutableLongObjectMapOf();
    public long centerOffset = Offset.Companion.m2843getZeroF1C5BW0();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TraverseKey {
    }

    public static Unit $r8$lambda$0NYE0E6SUj_qhL0H2zRlte2VELs(AbstractClickableNode abstractClickableNode) {
        DelegatableNode delegatableNode;
        Indication indication = (Indication) CompositionLocalConsumerModifierNodeKt.currentValueOf(abstractClickableNode, IndicationKt.getLocalIndication());
        if (!(indication instanceof IndicationNodeFactory)) {
            InlineClassHelperKt.throwIllegalArgumentException("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + indication);
        }
        IndicationNodeFactory indicationNodeFactory = abstractClickableNode.localIndicationNodeFactory;
        IndicationNodeFactory indicationNodeFactory2 = (IndicationNodeFactory) indication;
        abstractClickableNode.localIndicationNodeFactory = indicationNodeFactory2;
        if (indicationNodeFactory != null && !Intrinsics.areEqual(indicationNodeFactory2, indicationNodeFactory) && ((delegatableNode = abstractClickableNode.indicationNode) != null || !abstractClickableNode.lazilyCreateIndication)) {
            if (delegatableNode != null) {
                abstractClickableNode.undelegate(delegatableNode);
            }
            abstractClickableNode.indicationNode = null;
            abstractClickableNode.initializeIndicationAndInteractionSourceIfNeeded();
        }
        return Unit.INSTANCE;
    }

    public AbstractClickableNode(MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, boolean z2, String str, Role role, Function0 function0) {
        this.interactionSource = mutableInteractionSource;
        this.indicationNodeFactory = indicationNodeFactory;
        this.useLocalIndication = z;
        this.onClickLabel = str;
        this.role = role;
        this.enabled = z2;
        this.onClick = function0;
        this.focusableNode = new FocusableNode(mutableInteractionSource, Focusability.Companion.m2797getSystemDefinedLCbbffg(), new AbstractClickableNode$focusableNode$1(1, this, AbstractClickableNode.class, "onFocusChange", "onFocusChange(Z)V", 0));
        MutableInteractionSource mutableInteractionSource2 = this.interactionSource;
        this.userProvidedInteractionSource = mutableInteractionSource2;
        this.lazilyCreateIndication = mutableInteractionSource2 == null;
        this.traverseKey = TraverseKey;
    }

    public static final void access$emitHoverEnter(AbstractClickableNode abstractClickableNode) {
        if (abstractClickableNode.hoverInteraction == null) {
            HoverInteraction$Enter hoverInteraction$Enter = new HoverInteraction$Enter();
            MutableInteractionSource mutableInteractionSource = abstractClickableNode.interactionSource;
            if (mutableInteractionSource != null) {
                BuildersKt.launch$default(abstractClickableNode.getCoroutineScope(), null, null, new AbstractClickableNode$emitHoverEnter$1$1(mutableInteractionSource, hoverInteraction$Enter, null), 3);
            }
            abstractClickableNode.hoverInteraction = hoverInteraction$Enter;
        }
    }

    public static final void access$emitHoverExit(AbstractClickableNode abstractClickableNode) {
        HoverInteraction$Enter hoverInteraction$Enter = abstractClickableNode.hoverInteraction;
        if (hoverInteraction$Enter != null) {
            HoverInteraction$Exit hoverInteraction$Exit = new HoverInteraction$Exit(hoverInteraction$Enter);
            MutableInteractionSource mutableInteractionSource = abstractClickableNode.interactionSource;
            if (mutableInteractionSource != null) {
                BuildersKt.launch$default(abstractClickableNode.getCoroutineScope(), null, null, new AbstractClickableNode$emitHoverExit$1$1$1(mutableInteractionSource, hoverInteraction$Exit, null), 3);
            }
            abstractClickableNode.hoverInteraction = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$onFocusChange(androidx.compose.foundation.AbstractClickableNode r17, boolean r18) {
        /*
            r0 = r17
            if (r18 == 0) goto L8
            r0.initializeIndicationAndInteractionSourceIfNeeded()
            return
        L8:
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r0.interactionSource
            r2 = 0
            if (r1 == 0) goto L6e
            androidx.collection.MutableLongObjectMap r1 = r0.currentKeyPressInteractions
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            r5 = 3
            if (r4 < 0) goto L5e
            r6 = 0
            r7 = r6
        L1b:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L35:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            androidx.compose.foundation.interaction.PressInteraction$Press r13 = (androidx.compose.foundation.interaction.PressInteraction.Press) r13
            kotlinx.coroutines.CoroutineScope r14 = r0.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1 r15 = new androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1
            r15.<init>(r0, r13, r2)
            kotlinx.coroutines.BuildersKt.launch$default(r14, r2, r2, r15, r5)
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L35
        L57:
            if (r10 != r11) goto L5e
        L59:
            if (r7 == r4) goto L5e
            int r7 = r7 + 1
            goto L1b
        L5e:
            androidx.compose.foundation.interaction.PressInteraction$Press r1 = r0.indirectPointerPressInteraction
            if (r1 == 0) goto L6e
            kotlinx.coroutines.CoroutineScope r3 = r0.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1 r4 = new androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1
            r4.<init>(r0, r1, r2)
            kotlinx.coroutines.BuildersKt.launch$default(r3, r2, r2, r4, r5)
        L6e:
            androidx.collection.MutableLongObjectMap r1 = r0.currentKeyPressInteractions
            r1.clear()
            r0.indirectPointerPressInteraction = r2
            r0.onCancelKeyInput()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.access$onFocusChange(androidx.compose.foundation.AbstractClickableNode, boolean):void");
    }

    public void applyAdditionalSemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Role role = this.role;
        if (role != null) {
            role.getClass();
            SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, role.value);
        }
        String str = this.onClickLabel;
        AbstractClickableNode$$ExternalSyntheticLambda0 abstractClickableNode$$ExternalSyntheticLambda0 = new AbstractClickableNode$$ExternalSyntheticLambda0(1);
        abstractClickableNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, str, abstractClickableNode$$ExternalSyntheticLambda0);
        if (this.enabled) {
            this.focusableNode.applySemantics(semanticsPropertyReceiver);
        } else {
            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
        }
        applyAdditionalSemantics(semanticsPropertyReceiver);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void disposeInteractions() {
        /*
            r15 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r15.interactionSource
            if (r0 == 0) goto L80
            androidx.compose.foundation.interaction.PressInteraction$Press r1 = r15.pressInteraction
            if (r1 == 0) goto L13
            androidx.compose.foundation.interaction.PressInteraction$Cancel r2 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r2.<init>(r1)
            r1 = r0
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r1 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r1
            r1.tryEmit(r2)
        L13:
            androidx.compose.foundation.interaction.PressInteraction$Press r1 = r15.indirectPointerPressInteraction
            if (r1 == 0) goto L22
            androidx.compose.foundation.interaction.PressInteraction$Cancel r2 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r2.<init>(r1)
            r1 = r0
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r1 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r1
            r1.tryEmit(r2)
        L22:
            androidx.compose.foundation.interaction.HoverInteraction$Enter r1 = r15.hoverInteraction
            if (r1 == 0) goto L31
            androidx.compose.foundation.interaction.HoverInteraction$Exit r2 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r2.<init>(r1)
            r1 = r0
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r1 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r1
            r1.tryEmit(r2)
        L31:
            androidx.collection.MutableLongObjectMap r1 = r15.currentKeyPressInteractions
            java.lang.Object[] r2 = r1.values
            long[] r1 = r1.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L80
            r4 = 0
            r5 = r4
        L3e:
            r6 = r1[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L7b
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L58:
            if (r10 >= r8) goto L79
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L75
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r2[r11]
            androidx.compose.foundation.interaction.PressInteraction$Press r11 = (androidx.compose.foundation.interaction.PressInteraction.Press) r11
            androidx.compose.foundation.interaction.PressInteraction$Cancel r12 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r12.<init>(r11)
            r11 = r0
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r11 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r11
            r11.tryEmit(r12)
        L75:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L58
        L79:
            if (r8 != r9) goto L80
        L7b:
            if (r5 == r3) goto L80
            int r5 = r5 + 1
            goto L3e
        L80:
            r0 = 0
            r15.pressInteraction = r0
            r15.indirectPointerPressInteraction = r0
            r15.indirectPointerEventPressPosition = r0
            r15.hoverInteraction = r0
            androidx.collection.MutableLongObjectMap r15 = r15.currentKeyPressInteractions
            r15.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.disposeInteractions():void");
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: getExtendedTouchPadding-hWWAJMo, reason: not valid java name */
    public final long m113getExtendedTouchPaddinghWWAJMo(long j) {
        long jMo240toSizeXkaWNTQ = DelegatableNodeKt.requireDensity(this).mo240toSizeXkaWNTQ(((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).mo3929getMinimumTouchTargetSizeMYxV2XQ());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jMo240toSizeXkaWNTQ >> 32)) - ((int) (j >> 32))) / 2.0f;
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (jMo240toSizeXkaWNTQ & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(fMax2) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk, reason: not valid java name */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    public final void handlePressInteractionCancel(boolean z) {
        DisposableHandle disposableHandleInvokeOnCompletion;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null) {
            Job job = this.delayJob;
            if (job == null || !job.isActive()) {
                PressInteraction.Press press = z ? this.indirectPointerPressInteraction : this.pressInteraction;
                if (press != null) {
                    PressInteraction.Cancel cancel = new PressInteraction.Cancel(press);
                    Job job2 = (Job) getCoroutineScope().getCoroutineContext().get(Job.Key);
                    if (job2 != null) {
                        AbstractClickableNode$$ExternalSyntheticLambda1 abstractClickableNode$$ExternalSyntheticLambda1 = new AbstractClickableNode$$ExternalSyntheticLambda1();
                        abstractClickableNode$$ExternalSyntheticLambda1.f$0 = mutableInteractionSource;
                        abstractClickableNode$$ExternalSyntheticLambda1.f$1 = cancel;
                        VarHandle.storeStoreFence();
                        disposableHandleInvokeOnCompletion = job2.invokeOnCompletion(abstractClickableNode$$ExternalSyntheticLambda1);
                    } else {
                        disposableHandleInvokeOnCompletion = null;
                    }
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionCancel$1$1$1(mutableInteractionSource, cancel, disposableHandleInvokeOnCompletion, null), 3);
                }
            } else {
                Job job3 = this.delayJob;
                if (job3 != null) {
                    job3.cancel(null);
                }
            }
            if (z) {
                this.indirectPointerPressInteraction = null;
            } else {
                this.pressInteraction = null;
            }
        }
    }

    /* renamed from: handlePressInteractionRelease-3MmeM6k, reason: not valid java name */
    public final void m115handlePressInteractionRelease3MmeM6k(long j, boolean z) {
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null) {
            Job job = this.delayJob;
            if (job == null || !job.isActive()) {
                PressInteraction.Press press = z ? this.indirectPointerPressInteraction : this.pressInteraction;
                if (press != null) {
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionRelease$1$2$1(mutableInteractionSource, press, null), 3);
                }
            } else {
                job.cancel(null);
                BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionRelease$1$1(job, j, mutableInteractionSource, null), 3);
            }
            if (z) {
                this.indirectPointerPressInteraction = null;
            } else {
                this.pressInteraction = null;
            }
        }
    }

    public final void handlePressInteractionStart(IndirectPointerInputChange indirectPointerInputChange) {
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null) {
            PressInteraction.Press press = new PressInteraction.Press(indirectPointerInputChange.m3397getPositionF1C5BW0());
            if (ClickableKt.hasInterestedParent(this, indirectPointerInputChange) || Clickable_androidKt.isComposeRootInScrollableContainer(this)) {
                this.delayJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionStart$1$1(mutableInteractionSource, press, this, null), 3);
            } else {
                this.indirectPointerPressInteraction = press;
                BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionStart$1$2(mutableInteractionSource, press, null), 3);
            }
        }
    }

    public final void initializeIndicationAndInteractionSourceIfNeeded() {
        if (this.indicationNode != null) {
            return;
        }
        IndicationNodeFactory indicationNodeFactory = this.useLocalIndication ? this.localIndicationNodeFactory : this.indicationNodeFactory;
        if (indicationNodeFactory != null) {
            if (this.interactionSource == null) {
                this.interactionSource = InteractionSourceKt.MutableInteractionSource();
            }
            this.focusableNode.update(this.interactionSource);
            MutableInteractionSource mutableInteractionSource = this.interactionSource;
            mutableInteractionSource.getClass();
            DelegatableNode delegatableNodeCreate = indicationNodeFactory.create(mutableInteractionSource);
            delegate(delegatableNodeCreate);
            this.indicationNode = delegatableNodeCreate;
        }
    }

    @Override // androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(IndirectPointerInputChange indirectPointerInputChange) {
        return super.isInterested(indirectPointerInputChange);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
        if (!this.lazilyCreateIndication) {
            initializeIndicationAndInteractionSourceIfNeeded();
        }
        if (this.enabled) {
            delegate(this.focusableNode);
        }
    }

    public void onCancelKeyInput() {
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
        HoverInteraction$Enter hoverInteraction$Enter;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null && (hoverInteraction$Enter = this.hoverInteraction) != null) {
            ((MutableInteractionSourceImpl) mutableInteractionSource).tryEmit(new HoverInteraction$Exit(hoverInteraction$Enter));
        }
        this.hoverInteraction = null;
    }

    /* renamed from: onClickKeyDownEvent-ZmokQxo, reason: not valid java name */
    public abstract boolean mo116onClickKeyDownEventZmokQxo(KeyEvent keyEvent);

    /* renamed from: onClickKeyUpEvent-ZmokQxo, reason: not valid java name */
    public abstract boolean mo117onClickKeyUpEventZmokQxo(KeyEvent keyEvent);

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        disposeInteractions();
        if (this.userProvidedInteractionSource == null) {
            this.interactionSource = null;
        }
        DelegatableNode delegatableNode = this.indicationNode;
        if (delegatableNode != null) {
            undelegate(delegatableNode);
        }
        this.indicationNode = null;
        DelegatableNode delegatableNode2 = this.gestureNode;
        if (delegatableNode2 != null) {
            undelegate(delegatableNode2);
        }
        this.gestureNode = null;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public void onIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent, PointerEventPass pointerEventPass) {
        initializeIndicationAndInteractionSourceIfNeeded();
        if (this.enabled && this.gestureNode == null) {
            this.gestureNode = delegate(GestureNodeKt.gestureNode(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0086 A[RETURN] */
    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onKeyEvent-ZmokQxo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo118onKeyEventZmokQxo(android.view.KeyEvent r10) {
        /*
            r9 = this;
            r9.initializeIndicationAndInteractionSourceIfNeeded()
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3709getKeyZmokQxo(r10)
            boolean r2 = r9.enabled
            r3 = 3
            r4 = 1
            r5 = 0
            r6 = 0
            if (r2 == 0) goto L51
            int r2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3710getTypeZmokQxo(r10)
            androidx.compose.ui.input.key.KeyEventType$Companion r7 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r7 = r7.m3706getKeyDownCS__XNY()
            if (r2 != r7) goto L51
            boolean r2 = androidx.compose.foundation.ClickableKt.m166isEnterZmokQxo(r10)
            if (r2 == 0) goto L51
            androidx.collection.MutableLongObjectMap r2 = r9.currentKeyPressInteractions
            boolean r2 = r2.containsKey(r0)
            if (r2 != 0) goto L47
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r7 = r9.centerOffset
            r2.<init>(r7)
            androidx.collection.MutableLongObjectMap r7 = r9.currentKeyPressInteractions
            r7.set(r0, r2)
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r9.interactionSource
            if (r0 == 0) goto L45
            kotlinx.coroutines.CoroutineScope r0 = r9.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1 r1 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1
            r1.<init>(r9, r2, r5)
            kotlinx.coroutines.BuildersKt.launch$default(r0, r5, r5, r1, r3)
        L45:
            r0 = r4
            goto L48
        L47:
            r0 = r6
        L48:
            boolean r9 = r9.mo116onClickKeyDownEventZmokQxo(r10)
            if (r9 != 0) goto L86
            if (r0 == 0) goto L87
            goto L86
        L51:
            boolean r2 = r9.enabled
            if (r2 == 0) goto L87
            int r2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3710getTypeZmokQxo(r10)
            androidx.compose.ui.input.key.KeyEventType$Companion r7 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r7 = r7.m3707getKeyUpCS__XNY()
            if (r2 != r7) goto L87
            boolean r2 = androidx.compose.foundation.ClickableKt.m166isEnterZmokQxo(r10)
            if (r2 == 0) goto L87
            androidx.collection.MutableLongObjectMap r2 = r9.currentKeyPressInteractions
            java.lang.Object r0 = r2.remove(r0)
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = (androidx.compose.foundation.interaction.PressInteraction.Press) r0
            if (r0 == 0) goto L84
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r9.interactionSource
            if (r1 == 0) goto L81
            kotlinx.coroutines.CoroutineScope r1 = r9.getCoroutineScope()
            androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2 r2 = new androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2
            r2.<init>(r9, r0, r5)
            kotlinx.coroutines.BuildersKt.launch$default(r1, r5, r5, r2, r3)
        L81:
            r9.mo117onClickKeyUpEventZmokQxo(r10)
        L84:
            if (r0 == 0) goto L87
        L86:
            return r4
        L87:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.mo118onKeyEventZmokQxo(android.view.KeyEvent):boolean");
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        if (this.useLocalIndication) {
            AbstractClickableNode$$ExternalSyntheticLambda0 abstractClickableNode$$ExternalSyntheticLambda0 = new AbstractClickableNode$$ExternalSyntheticLambda0(0);
            abstractClickableNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ObserverModifierNodeKt.observeReads(this, abstractClickableNode$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        long j2 = (((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32);
        this.centerOffset = (Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
        initializeIndicationAndInteractionSourceIfNeeded();
        if (this.enabled) {
            if (this.gestureNode == null) {
                this.gestureNode = delegate(GestureNodeKt.gestureNode(this));
            }
            if (pointerEventPass == PointerEventPass.Main) {
                int iM3745getType7fucELk = pointerEvent.m3745getType7fucELk();
                PointerEventType.Companion companion = PointerEventType.Companion;
                if (iM3745getType7fucELk == companion.m3750getEnter7fucELk()) {
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$onPointerEvent$1(this, null), 3);
                } else if (iM3745getType7fucELk == companion.m3751getExit7fucELk()) {
                    BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$onPointerEvent$2(this, null), 3);
                }
            }
        }
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onPreKeyEvent-ZmokQxo, reason: not valid java name */
    public final boolean mo120onPreKeyEventZmokQxo(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* renamed from: updateCommon-O2vRcR0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m121updateCommonO2vRcR0(androidx.compose.foundation.interaction.MutableInteractionSource r4, androidx.compose.foundation.IndicationNodeFactory r5, boolean r6, boolean r7, java.lang.String r8, androidx.compose.ui.semantics.Role r9, kotlin.jvm.functions.Function0 r10) {
        /*
            r3 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r3.userProvidedInteractionSource
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            r3.disposeInteractions()
            r3.userProvidedInteractionSource = r4
            r3.interactionSource = r4
            r4 = r1
            goto L14
        L13:
            r4 = r2
        L14:
            androidx.compose.foundation.IndicationNodeFactory r0 = r3.indicationNodeFactory
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L1f
            r3.indicationNodeFactory = r5
            r4 = r1
        L1f:
            boolean r5 = r3.useLocalIndication
            if (r5 == r6) goto L2b
            r3.useLocalIndication = r6
            if (r6 == 0) goto L2a
            r3.onObservedReadsChanged()
        L2a:
            r4 = r1
        L2b:
            boolean r5 = r3.enabled
            if (r5 == r7) goto L42
            androidx.compose.foundation.FocusableNode r5 = r3.focusableNode
            if (r7 == 0) goto L37
            r3.delegate(r5)
            goto L3d
        L37:
            r3.undelegate(r5)
            r3.disposeInteractions()
        L3d:
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r3)
            r3.enabled = r7
        L42:
            java.lang.String r5 = r3.onClickLabel
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L4f
            r3.onClickLabel = r8
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r3)
        L4f:
            androidx.compose.ui.semantics.Role r5 = r3.role
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r9)
            if (r5 != 0) goto L5c
            r3.role = r9
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r3)
        L5c:
            r3.onClick = r10
            boolean r5 = r3.lazilyCreateIndication
            androidx.compose.foundation.interaction.MutableInteractionSource r6 = r3.userProvidedInteractionSource
            if (r6 != 0) goto L66
            r7 = r1
            goto L67
        L66:
            r7 = r2
        L67:
            if (r5 == r7) goto L75
            if (r6 != 0) goto L6c
            r2 = r1
        L6c:
            r3.lazilyCreateIndication = r2
            if (r2 != 0) goto L75
            androidx.compose.ui.node.DelegatableNode r5 = r3.indicationNode
            if (r5 != 0) goto L75
            goto L76
        L75:
            r1 = r4
        L76:
            if (r1 == 0) goto L8b
            androidx.compose.ui.node.DelegatableNode r4 = r3.indicationNode
            if (r4 != 0) goto L80
            boolean r5 = r3.lazilyCreateIndication
            if (r5 != 0) goto L8b
        L80:
            if (r4 == 0) goto L85
            r3.undelegate(r4)
        L85:
            r4 = 0
            r3.indicationNode = r4
            r3.initializeIndicationAndInteractionSourceIfNeeded()
        L8b:
            androidx.compose.foundation.FocusableNode r4 = r3.focusableNode
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r3.interactionSource
            r4.update(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode.m121updateCommonO2vRcR0(androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.foundation.IndicationNodeFactory, boolean, boolean, java.lang.String, androidx.compose.ui.semantics.Role, kotlin.jvm.functions.Function0):void");
    }

    @Override // androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(PointerInputChange pointerInputChange) {
        return super.isInterested(pointerInputChange);
    }

    public final void handlePressInteractionStart(PointerInputChange pointerInputChange) {
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        if (mutableInteractionSource != null) {
            PressInteraction.Press press = new PressInteraction.Press(pointerInputChange.m3776getPositionF1C5BW0());
            if (!ClickableKt.hasInterestedParent(this, pointerInputChange) && !Clickable_androidKt.isComposeRootInScrollableContainer(this)) {
                this.pressInteraction = press;
                BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionStart$2$2(mutableInteractionSource, press, null), 3);
            } else {
                this.delayJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AbstractClickableNode$handlePressInteractionStart$2$1(mutableInteractionSource, press, this, null), 3);
            }
        }
    }
}

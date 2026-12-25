package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Dp;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutHelperInteractionsNode extends Modifier.Node implements DrawModifierNode {
    private final InteractionSource interactionSource;
    private final InteractionsConfig interactionsConfig;
    private MutableState isFocused;
    private MutableState isHovered;
    private MutableState isPressed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperInteractionsNode$onAttach$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperInteractionsNode$onAttach$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02051 implements FlowCollector {
            public /* synthetic */ List $focusInteractions;
            public /* synthetic */ List $hoverInteractions;
            public /* synthetic */ List $pressInteractions;
            public /* synthetic */ ShortcutHelperInteractionsNode this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Interaction interaction = (Interaction) obj;
                ShortcutHelperInteractionsNode shortcutHelperInteractionsNode = this.this$0;
                if (interaction instanceof FocusInteraction$Focus) {
                    this.$focusInteractions.add(interaction);
                } else if (interaction instanceof FocusInteraction$Unfocus) {
                    this.$focusInteractions.remove(((FocusInteraction$Unfocus) interaction).getFocus());
                } else if (interaction instanceof HoverInteraction$Enter) {
                    this.$hoverInteractions.add(interaction);
                } else if (interaction instanceof HoverInteraction$Exit) {
                    this.$hoverInteractions.remove(((HoverInteraction$Exit) interaction).getEnter());
                } else if (interaction instanceof PressInteraction.Press) {
                    this.$pressInteractions.add(interaction);
                } else if (interaction instanceof PressInteraction.Release) {
                    this.$pressInteractions.remove(((PressInteraction.Release) interaction).getPress());
                } else if (interaction instanceof PressInteraction.Cancel) {
                    this.$pressInteractions.remove(((PressInteraction.Cancel) interaction).getPress());
                }
                shortcutHelperInteractionsNode.isHovered().setValue(Boxing.boxBoolean(!this.$hoverInteractions.isEmpty()));
                shortcutHelperInteractionsNode.isPressed().setValue(Boxing.boxBoolean(!this.$pressInteractions.isEmpty()));
                shortcutHelperInteractionsNode.isFocused().setValue(Boxing.boxBoolean(!this.$focusInteractions.isEmpty()));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShortcutHelperInteractionsNode.this.new AnonymousClass1(continuation);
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
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Flow interactions = ((MutableInteractionSourceImpl) ShortcutHelperInteractionsNode.this.interactionSource).getInteractions();
                ShortcutHelperInteractionsNode shortcutHelperInteractionsNode = ShortcutHelperInteractionsNode.this;
                C02051 c02051 = new C02051();
                c02051.$focusInteractions = arrayList2;
                c02051.$hoverInteractions = arrayList;
                c02051.$pressInteractions = arrayList3;
                c02051.this$0 = shortcutHelperInteractionsNode;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(arrayList3);
                this.label = 1;
                if (interactions.collect(c02051, this) == coroutine_suspended) {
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

    public ShortcutHelperInteractionsNode(InteractionSource interactionSource, InteractionsConfig interactionsConfig) {
        this.interactionSource = interactionSource;
        this.interactionsConfig = interactionsConfig;
        Boolean bool = Boolean.FALSE;
        this.isFocused = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isHovered = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isPressed = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
    }

    public static final Rect draw$getRectangleWithPadding(ShortcutHelperInteractionsNode shortcutHelperInteractionsNode, LayoutNodeDrawScope layoutNodeDrawScope, float f, long j) {
        Rect rectM2861Recttz77jQw = RectKt.m2861Recttz77jQw(Offset.Companion.m2843getZeroF1C5BW0(), j);
        return Dp.m4513compareTo0680j_4(shortcutHelperInteractionsNode.interactionsConfig.m5910getFocusOutlinePaddingD9Ej5fM(), Dp.m4514constructorimpl(0.0f)) > 0 ? rectM2861Recttz77jQw.inflate(layoutNodeDrawScope.mo239toPx0680j_4(f)) : rectM2861Recttz77jQw.deflate(layoutNodeDrawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(-f)));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        if (((Boolean) this.isHovered.getValue()).booleanValue()) {
            Rect rectDraw$getRectangleWithPadding = draw$getRectangleWithPadding(this, layoutNodeDrawScope, this.interactionsConfig.m5915getPressedPaddingD9Ej5fM(), layoutNodeDrawScope.mo3230getSizeNHjbRc());
            long jM5912getHoverOverlayColor0d7_KjU = this.interactionsConfig.m5912getHoverOverlayColor0d7_KjU();
            float hoverOverlayAlpha = this.interactionsConfig.getHoverOverlayAlpha();
            float fMo239toPx0680j_4 = layoutNodeDrawScope.mo239toPx0680j_4(this.interactionsConfig.m5916getSurfaceCornerRadiusD9Ej5fM());
            DrawScope.m3255drawRoundRectuAw5IA$default(layoutNodeDrawScope, jM5912getHoverOverlayColor0d7_KjU, rectDraw$getRectangleWithPadding.m2856getTopLeftF1C5BW0(), rectDraw$getRectangleWithPadding.m2854getSizeNHjbRc(), (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_4) & 4294967295L), null, hoverOverlayAlpha, 0, 208);
        }
        if (((Boolean) this.isPressed.getValue()).booleanValue()) {
            Rect rectDraw$getRectangleWithPadding2 = draw$getRectangleWithPadding(this, layoutNodeDrawScope, this.interactionsConfig.m5915getPressedPaddingD9Ej5fM(), layoutNodeDrawScope.mo3230getSizeNHjbRc());
            long jM5914getPressedOverlayColor0d7_KjU = this.interactionsConfig.m5914getPressedOverlayColor0d7_KjU();
            float pressedOverlayAlpha = this.interactionsConfig.getPressedOverlayAlpha();
            float fMo239toPx0680j_42 = layoutNodeDrawScope.mo239toPx0680j_4(this.interactionsConfig.m5916getSurfaceCornerRadiusD9Ej5fM());
            DrawScope.m3255drawRoundRectuAw5IA$default(layoutNodeDrawScope, jM5914getPressedOverlayColor0d7_KjU, rectDraw$getRectangleWithPadding2.m2856getTopLeftF1C5BW0(), rectDraw$getRectangleWithPadding2.m2854getSizeNHjbRc(), (Float.floatToRawIntBits(fMo239toPx0680j_42) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_42) & 4294967295L), null, pressedOverlayAlpha, 0, 208);
        }
        if (((Boolean) this.isFocused.getValue()).booleanValue()) {
            Rect rectDraw$getRectangleWithPadding3 = draw$getRectangleWithPadding(this, layoutNodeDrawScope, this.interactionsConfig.m5910getFocusOutlinePaddingD9Ej5fM(), layoutNodeDrawScope.mo3230getSizeNHjbRc());
            long jM5908getFocusOutlineColor0d7_KjU = this.interactionsConfig.m5908getFocusOutlineColor0d7_KjU();
            Stroke stroke = new Stroke(layoutNodeDrawScope.mo239toPx0680j_4(this.interactionsConfig.m5911getFocusOutlineStrokeWidthD9Ej5fM()), 0.0f, 0, 0, null, 30);
            long jM2856getTopLeftF1C5BW0 = rectDraw$getRectangleWithPadding3.m2856getTopLeftF1C5BW0();
            long jM2854getSizeNHjbRc = rectDraw$getRectangleWithPadding3.m2854getSizeNHjbRc();
            float fMo239toPx0680j_43 = layoutNodeDrawScope.mo239toPx0680j_4(this.interactionsConfig.m5909getFocusOutlineCornerRadiusD9Ej5fM());
            DrawScope.m3255drawRoundRectuAw5IA$default(layoutNodeDrawScope, jM5908getFocusOutlineColor0d7_KjU, jM2856getTopLeftF1C5BW0, jM2854getSizeNHjbRc, (Float.floatToRawIntBits(fMo239toPx0680j_43) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_43) & 4294967295L), stroke, 0.0f, 0, 224);
        }
    }

    public final MutableState isFocused() {
        return this.isFocused;
    }

    public final MutableState isHovered() {
        return this.isHovered;
    }

    public final MutableState isPressed() {
        return this.isPressed;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        CoroutineTracingKt.launchTraced$default(getCoroutineScope(), null, null, null, new AnonymousClass1(null), 7);
    }

    public final void setFocused(MutableState mutableState) {
        this.isFocused = mutableState;
    }

    public final void setHovered(MutableState mutableState) {
        this.isHovered = mutableState;
    }

    public final void setPressed(MutableState mutableState) {
        this.isPressed = mutableState;
    }
}

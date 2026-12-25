package androidx.compose.material3;

import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.ui.draw.CacheDrawModifierNode;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IndicatorLineNode extends DelegatingNode implements CompositionLocalConsumerModifierNode {
    private TextFieldColors _colors;
    private Shape _shape;
    private Animatable colorAnimatable;
    private final CacheDrawModifierNode drawWithCacheModifierNode;
    public boolean enabled;
    public boolean focused;
    public float focusedIndicatorWidth;
    private InteractionSource interactionSource;
    public boolean isError;
    private Job trackFocusStateJob;
    public float unfocusedIndicatorWidth;
    private final Animatable widthAnimatable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IndicatorLineNode.this.new AnonymousClass1(continuation);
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
                Animatable animatable = IndicatorLineNode.this.colorAnimatable;
                if (animatable != null) {
                    TextFieldColors colors = IndicatorLineNode.this.getColors();
                    IndicatorLineNode indicatorLineNode = IndicatorLineNode.this;
                    Color colorM2994boximpl = Color.m2994boximpl(colors.m1710indicatorColorXeAY9LY(indicatorLineNode.enabled, indicatorLineNode.isError, indicatorLineNode.focused));
                    IndicatorLineNode indicatorLineNode2 = IndicatorLineNode.this;
                    AnimationSpec animationSpecFromToken = indicatorLineNode2.enabled ? MotionSchemeKt.fromToken(((MaterialTheme.Values) CompositionLocalConsumerModifierNodeKt.currentValueOf(indicatorLineNode2, MaterialTheme.INSTANCE.getLocalMaterialTheme())).getMotionScheme(), MotionSchemeKeyTokens.FastEffects) : AnimationSpecKt.snap(0);
                    this.label = 1;
                    obj = Animatable.animateTo$default(animatable, colorM2994boximpl, animationSpecFromToken, null, null, this, 12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.IndicatorLineNode$invalidateIndicator$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IndicatorLineNode.this.new AnonymousClass2(continuation);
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
                Animatable animatable = IndicatorLineNode.this.widthAnimatable;
                IndicatorLineNode indicatorLineNode = IndicatorLineNode.this;
                Dp dpM4512boximpl = Dp.m4512boximpl((indicatorLineNode.focused && indicatorLineNode.enabled) ? indicatorLineNode.focusedIndicatorWidth : indicatorLineNode.unfocusedIndicatorWidth);
                IndicatorLineNode indicatorLineNode2 = IndicatorLineNode.this;
                AnimationSpec animationSpecFromToken = indicatorLineNode2.enabled ? MotionSchemeKt.fromToken(((MaterialTheme.Values) CompositionLocalConsumerModifierNodeKt.currentValueOf(indicatorLineNode2, MaterialTheme.INSTANCE.getLocalMaterialTheme())).getMotionScheme(), MotionSchemeKeyTokens.FastSpatial) : AnimationSpecKt.snap(0);
                this.label = 1;
                if (Animatable.animateTo$default(animatable, dpM4512boximpl, animationSpecFromToken, null, null, this, 12) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.IndicatorLineNode$onAttach$1, reason: invalid class name and case insensitive filesystem */
    final class C10871 extends SuspendLambda implements Function2 {
        int label;

        public C10871(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IndicatorLineNode.this.new C10871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C10871) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IndicatorLineNode indicatorLineNode = IndicatorLineNode.this;
                this.label = 1;
                if (IndicatorLineNode.access$trackFocusState(indicatorLineNode, this) == coroutine_suspended) {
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

    public static Unit $r8$lambda$Y3Xw9oQjd1keaqJKj4zxYs9KT84(Path path, IndicatorLineNode indicatorLineNode, ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        Animatable animatable = indicatorLineNode.colorAnimatable;
        animatable.getClass();
        DrawScope.m3250drawPathGBMwjPU$default(layoutNodeDrawScope, path, new SolidColor(((Color) animatable.getValue()).value), 0.0f, null, null, 0, 60);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$s49tqAwcF8TgqREu-Xk76XVyKSc, reason: not valid java name */
    public static DrawResult m1386$r8$lambda$s49tqAwcF8TgqREuXk76XVyKSc(IndicatorLineNode indicatorLineNode, CacheDrawScope cacheDrawScope) {
        float density = cacheDrawScope.getDensity() * ((Dp) indicatorLineNode.widthAnimatable.getValue()).value;
        Path Path = AndroidPath_androidKt.Path();
        OutlineKt.addOutline(Path, indicatorLineNode.getShape().mo170createOutlinePq9zytI(cacheDrawScope.m2744getSizeNHjbRc(), cacheDrawScope.getLayoutDirection(), cacheDrawScope));
        Path Path2 = AndroidPath_androidKt.Path();
        Path2.addRect(new Rect(0.0f, Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() & 4294967295L)) - density, Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() & 4294967295L))), Path.Direction.CounterClockwise);
        Path pathAnd = Path2.and(Path);
        IndicatorLineNode$$ExternalSyntheticLambda1 indicatorLineNode$$ExternalSyntheticLambda1 = new IndicatorLineNode$$ExternalSyntheticLambda1();
        indicatorLineNode$$ExternalSyntheticLambda1.f$0 = pathAnd;
        indicatorLineNode$$ExternalSyntheticLambda1.f$1 = indicatorLineNode;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(indicatorLineNode$$ExternalSyntheticLambda1);
    }

    public IndicatorLineNode(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2) {
        this.enabled = z;
        this.isError = z2;
        this.interactionSource = interactionSource;
        this.focusedIndicatorWidth = f;
        this.unfocusedIndicatorWidth = f2;
        this._colors = textFieldColors;
        this._shape = shape;
        this.widthAnimatable = new Animatable(Dp.m4512boximpl((this.focused && z) ? f : f2), VectorConvertersKt.getVectorConverter(Dp.Companion), null, null, 12);
        IndicatorLineNode$$ExternalSyntheticLambda0 indicatorLineNode$$ExternalSyntheticLambda0 = new IndicatorLineNode$$ExternalSyntheticLambda0();
        indicatorLineNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.drawWithCacheModifierNode = (CacheDrawModifierNode) delegate(DrawModifierKt.CacheDrawModifierNode(indicatorLineNode$$ExternalSyntheticLambda0));
    }

    public static final Object access$trackFocusState(IndicatorLineNode indicatorLineNode, SuspendLambda suspendLambda) {
        indicatorLineNode.focused = false;
        ArrayList arrayList = new ArrayList();
        Flow interactions = ((MutableInteractionSourceImpl) indicatorLineNode.interactionSource).getInteractions();
        IndicatorLineNode$trackFocusState$2 indicatorLineNode$trackFocusState$2 = new IndicatorLineNode$trackFocusState$2();
        indicatorLineNode$trackFocusState$2.$focusInteractions = arrayList;
        indicatorLineNode$trackFocusState$2.this$0 = indicatorLineNode;
        VarHandle.storeStoreFence();
        Object objCollect = interactions.collect(indicatorLineNode$trackFocusState$2, suspendLambda);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextFieldColors getColors() {
        TextFieldColors textFieldColors = this._colors;
        return textFieldColors == null ? TextFieldDefaults.INSTANCE.defaultTextFieldColors$material3(((MaterialTheme.Values) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, MaterialTheme.INSTANCE.getLocalMaterialTheme())).getColorScheme(), (TextSelectionColors) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, TextSelectionColorsKt.getLocalTextSelectionColors())) : textFieldColors;
    }

    private final Shape getShape() {
        Shape shape = this._shape;
        return shape == null ? ShapesKt.fromToken(((MaterialTheme.Values) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, MaterialTheme.INSTANCE.getLocalMaterialTheme())).getShapes(), FilledTextFieldTokens.INSTANCE.getContainerShape()) : shape;
    }

    private final void set_shape(Shape shape) {
        if (Intrinsics.areEqual(this._shape, shape)) {
            return;
        }
        this._shape = shape;
        ((CacheDrawModifierNodeImpl) this.drawWithCacheModifierNode).invalidateDrawCache();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void invalidateIndicator() {
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass2(null), 3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.trackFocusStateJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new C10871(null), 3);
        if (this.colorAnimatable == null) {
            long jM1710indicatorColorXeAY9LY = getColors().m1710indicatorColorXeAY9LY(this.enabled, this.isError, this.focused);
            this.colorAnimatable = new Animatable(Color.m2994boximpl(jM1710indicatorColorXeAY9LY), (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(Color.m3000getColorSpaceimpl(jM1710indicatorColorXeAY9LY)), null, null, 12);
        }
    }

    /* renamed from: update-gv0btCI, reason: not valid java name */
    public final void m1387updategv0btCI(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2) {
        boolean z3;
        boolean z4 = true;
        if (this.enabled != z) {
            this.enabled = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.isError != z2) {
            this.isError = z2;
            z3 = true;
        }
        if (this.interactionSource != interactionSource) {
            this.interactionSource = interactionSource;
            Job job = this.trackFocusStateJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.trackFocusStateJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new IndicatorLineNode$update$1(this, null), 3);
        }
        if (!Intrinsics.areEqual(this._colors, textFieldColors)) {
            this._colors = textFieldColors;
            z3 = true;
        }
        if (!Intrinsics.areEqual(this._shape, shape)) {
            set_shape(shape);
            z3 = true;
        }
        if (!Dp.m4515equalsimpl0(this.focusedIndicatorWidth, f)) {
            this.focusedIndicatorWidth = f;
            z3 = true;
        }
        if (Dp.m4515equalsimpl0(this.unfocusedIndicatorWidth, f2)) {
            z4 = z3;
        } else {
            this.unfocusedIndicatorWidth = f2;
        }
        if (z4) {
            invalidateIndicator();
        }
    }
}

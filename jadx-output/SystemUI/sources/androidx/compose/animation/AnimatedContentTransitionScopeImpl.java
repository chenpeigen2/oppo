package androidx.compose.animation;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimatedContentTransitionScopeImpl implements AnimatedContentTransitionScope {
    private State animatedSize;
    private Alignment contentAlignment;
    private LayoutDirection layoutDirection;
    private final MutableState measuredSize$delegate = SnapshotStateKt.mutableStateOf(IntSize.m4573boximpl(IntSize.Companion.m4577getZeroYbymL2g()), SnapshotStateKt.structuralEqualityPolicy());
    private final MutableScatterMap targetSizeMap = ScatterMapKt.mutableScatterMapOf();
    private final Transition transition;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChildData implements ParentDataModifier {
        private final MutableState isTarget$delegate;

        public ChildData(boolean z) {
            this.isTarget$delegate = SnapshotStateKt.mutableStateOf(Boolean.valueOf(z), SnapshotStateKt.structuralEqualityPolicy());
        }

        @Override // androidx.compose.ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
            return super.all(function1);
        }

        @Override // androidx.compose.ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
            return super.any(function1);
        }

        @Override // androidx.compose.ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
            return super.foldIn(obj, function2);
        }

        @Override // androidx.compose.ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
            return super.foldOut(obj, function2);
        }

        public final boolean isTarget() {
            return ((Boolean) this.isTarget$delegate.getValue()).booleanValue();
        }

        @Override // androidx.compose.ui.layout.ParentDataModifier
        public Object modifyParentData(Density density, Object obj) {
            return this;
        }

        public final void setTarget(boolean z) {
            this.isTarget$delegate.setValue(Boolean.valueOf(z));
        }

        @Override // androidx.compose.ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
            return super.then(modifier);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SizeModifierElement<S> extends ModifierNodeElement {
        private final AnimatedContentTransitionScopeImpl scope;
        private final Transition.DeferredAnimation sizeAnimation;
        private final State sizeTransform;

        public SizeModifierElement(Transition.DeferredAnimation deferredAnimation, State state, AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
            this.sizeAnimation = deferredAnimation;
            this.sizeTransform = state;
            this.scope = animatedContentTransitionScopeImpl;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
            return super.all(function1);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
            return super.any(function1);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public SizeModifierNode create() {
            return new SizeModifierNode(this.sizeAnimation, this.sizeTransform, this.scope);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(Object obj) {
            if (!(obj instanceof SizeModifierElement)) {
                return false;
            }
            SizeModifierElement sizeModifierElement = (SizeModifierElement) obj;
            return Intrinsics.areEqual(sizeModifierElement.sizeAnimation, this.sizeAnimation) && Intrinsics.areEqual(sizeModifierElement.sizeTransform, this.sizeTransform);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
            return super.foldIn(obj, function2);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
            return super.foldOut(obj, function2);
        }

        public final AnimatedContentTransitionScopeImpl getScope() {
            return this.scope;
        }

        public final Transition.DeferredAnimation getSizeAnimation() {
            return this.sizeAnimation;
        }

        public final State getSizeTransform() {
            return this.sizeTransform;
        }

        public final int hashCode() {
            int iHashCode = this.scope.hashCode() * 31;
            Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
            return this.sizeTransform.hashCode() + ((iHashCode + (deferredAnimation != null ? deferredAnimation.hashCode() : 0)) * 31);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("sizeTransform");
            inspectorInfo.getProperties().set("sizeAnimation", this.sizeAnimation);
            inspectorInfo.getProperties().set("sizeTransform", this.sizeTransform);
            inspectorInfo.getProperties().set("scope", this.scope);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
            return super.then(modifier);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void update(SizeModifierNode sizeModifierNode) {
            sizeModifierNode.setSizeAnimation(this.sizeAnimation);
            sizeModifierNode.setSizeTransform(this.sizeTransform);
            sizeModifierNode.setScope(this.scope);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SizeModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
        public long lastSize = -9223372034707292160L;
        private AnimatedContentTransitionScopeImpl scope;
        private Transition.DeferredAnimation sizeAnimation;
        private State sizeTransform;

        public SizeModifierNode(Transition.DeferredAnimation deferredAnimation, State state, AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
            this.sizeAnimation = deferredAnimation;
            this.sizeTransform = state;
            this.scope = animatedContentTransitionScopeImpl;
        }

        public final AnimatedContentTransitionScopeImpl getScope() {
            return this.scope;
        }

        public final Transition.DeferredAnimation getSizeAnimation() {
            return this.sizeAnimation;
        }

        public final State getSizeTransform() {
            return this.sizeTransform;
        }

        @Override // androidx.compose.animation.LayoutModifierNodeWithPassThroughIntrinsics, androidx.compose.ui.node.LayoutModifierNode
        /* renamed from: measure-3p2s80s, reason: not valid java name */
        public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
            final long width;
            final Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
            if (measureScope.isLookingAhead()) {
                width = (placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L);
            } else if (this.sizeAnimation == null) {
                width = (placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L);
                this.lastSize = (placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L);
            } else {
                final long width2 = (placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L);
                Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
                deferredAnimation.getClass();
                State stateAnimate = deferredAnimation.animate(new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$size$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long jM4577getZeroYbymL2g;
                        FiniteAnimationSpec finiteAnimationSpecMo79createAnimationSpecTemP2vQ;
                        Transition.Segment segment = (Transition.Segment) obj;
                        boolean zAreEqual = Intrinsics.areEqual(segment.getInitialState(), this.this$0.getScope().getInitialState());
                        AnimatedContentTransitionScopeImpl.SizeModifierNode sizeModifierNode = this.this$0;
                        if (zAreEqual) {
                            jM4577getZeroYbymL2g = width2;
                            if (!IntSize.m4575equalsimpl0(sizeModifierNode.lastSize, -9223372034707292160L)) {
                                jM4577getZeroYbymL2g = sizeModifierNode.lastSize;
                            }
                        } else {
                            State state = (State) sizeModifierNode.getScope().getTargetSizeMap$animation().get(segment.getInitialState());
                            jM4577getZeroYbymL2g = state != null ? ((IntSize) state.getValue()).packedValue : IntSize.Companion.m4577getZeroYbymL2g();
                        }
                        State state2 = (State) this.this$0.getScope().getTargetSizeMap$animation().get(segment.getTargetState());
                        long jM4577getZeroYbymL2g2 = state2 != null ? ((IntSize) state2.getValue()).packedValue : IntSize.Companion.m4577getZeroYbymL2g();
                        SizeTransform sizeTransform = (SizeTransform) this.this$0.getSizeTransform().getValue();
                        return (sizeTransform == null || (finiteAnimationSpecMo79createAnimationSpecTemP2vQ = sizeTransform.mo79createAnimationSpecTemP2vQ(jM4577getZeroYbymL2g, jM4577getZeroYbymL2g2)) == null) ? AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5) : finiteAnimationSpecMo79createAnimationSpecTemP2vQ;
                    }
                }, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$size$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long jM4577getZeroYbymL2g;
                        boolean zAreEqual = Intrinsics.areEqual(obj, this.this$0.getScope().getInitialState());
                        AnimatedContentTransitionScopeImpl.SizeModifierNode sizeModifierNode = this.this$0;
                        if (zAreEqual) {
                            jM4577getZeroYbymL2g = width2;
                            if (!IntSize.m4575equalsimpl0(sizeModifierNode.lastSize, -9223372034707292160L)) {
                                jM4577getZeroYbymL2g = sizeModifierNode.lastSize;
                            }
                        } else {
                            State state = (State) sizeModifierNode.getScope().getTargetSizeMap$animation().get(obj);
                            jM4577getZeroYbymL2g = state != null ? ((IntSize) state.getValue()).packedValue : IntSize.Companion.m4577getZeroYbymL2g();
                        }
                        return IntSize.m4573boximpl(jM4577getZeroYbymL2g);
                    }
                });
                this.scope.setAnimatedSize$animation(stateAnimate);
                width = ((IntSize) stateAnimate.getValue()).packedValue;
                this.lastSize = ((IntSize) stateAnimate.getValue()).packedValue;
            }
            return MeasureScope.layout$default(measureScope, (int) (width >> 32), (int) (width & 4294967295L), null, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((Placeable.PlacementScope) obj).m3854place70tqf50(placeableMo3825measureBRTryo0, this.this$0.getScope().getContentAlignment().mo2714alignKFBX0sM((placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L), width, LayoutDirection.Ltr), 0.0f);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onReset() {
            this.lastSize = -9223372034707292160L;
        }

        public final void setScope(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl) {
            this.scope = animatedContentTransitionScopeImpl;
        }

        public final void setSizeAnimation(Transition.DeferredAnimation deferredAnimation) {
            this.sizeAnimation = deferredAnimation;
        }

        public final void setSizeTransform(State state) {
            this.sizeTransform = state;
        }
    }

    public AnimatedContentTransitionScopeImpl(Transition transition, Alignment alignment, LayoutDirection layoutDirection) {
        this.transition = transition;
        this.contentAlignment = alignment;
        this.layoutDirection = layoutDirection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getCurrentSize-YbymL2g, reason: not valid java name */
    public final long m45getCurrentSizeYbymL2g() {
        State state = this.animatedSize;
        return state != null ? ((IntSize) state.getValue()).packedValue : m46getMeasuredSizeYbymL2g$animation();
    }

    public final Modifier createSizeAnimationModifier$animation(ContentTransform contentTransform, Composer composer, int i) {
        Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation;
        Modifier modifier;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(93755870, i, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:557)");
        }
        boolean zChanged = composer.changed(this);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(contentTransform.getSizeTransform(), composer, 0);
        if (Intrinsics.areEqual(this.transition.getCurrentState(), this.transition.getTargetState())) {
            mutableState.setValue(Boolean.FALSE);
        } else if (stateRememberUpdatedState.getValue() != null) {
            mutableState.setValue(Boolean.TRUE);
        }
        if (((Boolean) mutableState.getValue()).booleanValue()) {
            composer.startReplaceGroup(1353077497);
            deferredAnimationCreateDeferredAnimation = TransitionKt.createDeferredAnimation(this.transition, VectorConvertersKt.getVectorConverter(IntSize.Companion), null, composer, 0, 2);
            boolean zChanged2 = composer.changed(deferredAnimationCreateDeferredAnimation);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                SizeTransform sizeTransform = (SizeTransform) stateRememberUpdatedState.getValue();
                objRememberedValue2 = (sizeTransform == null || sizeTransform.getClip()) ? ClipKt.clipToBounds(Modifier.Companion) : Modifier.Companion;
                composer.updateRememberedValue(objRememberedValue2);
            }
            modifier = (Modifier) objRememberedValue2;
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1353343539);
            composer.endReplaceGroup();
            deferredAnimationCreateDeferredAnimation = null;
            this.animatedSize = null;
            modifier = Modifier.Companion;
        }
        Modifier modifierThen = modifier.then(new SizeModifierElement(deferredAnimationCreateDeferredAnimation, stateRememberUpdatedState, this));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierThen;
    }

    public final State getAnimatedSize$animation() {
        return this.animatedSize;
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    public Alignment getContentAlignment() {
        return this.contentAlignment;
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope, androidx.compose.animation.core.Transition.Segment
    public Object getInitialState() {
        return this.transition.getSegment().getInitialState();
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    public /* bridge */ /* synthetic */ ExitTransition getKeepUntilTransitionsFinished(ExitTransition.Companion companion) {
        return super.getKeepUntilTransitionsFinished(companion);
    }

    public final LayoutDirection getLayoutDirection$animation() {
        return this.layoutDirection;
    }

    /* renamed from: getMeasuredSize-YbymL2g$animation, reason: not valid java name */
    public final long m46getMeasuredSizeYbymL2g$animation() {
        return ((IntSize) this.measuredSize$delegate.getValue()).packedValue;
    }

    public final MutableScatterMap getTargetSizeMap$animation() {
        return this.targetSizeMap;
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope, androidx.compose.animation.core.Transition.Segment
    public Object getTargetState() {
        return this.transition.getSegment().getTargetState();
    }

    public final Transition getTransition$animation() {
        return this.transition;
    }

    /* renamed from: isLeft-gWo6LJ4, reason: not valid java name */
    public final boolean m47isLeftgWo6LJ4(int i) {
        AnimatedContentTransitionScope.SlideDirection.Companion companion = AnimatedContentTransitionScope.SlideDirection.Companion;
        if (i == companion.m39getLeftDKzdypw()) {
            return true;
        }
        if (i == companion.m41getStartDKzdypw() && this.layoutDirection == LayoutDirection.Ltr) {
            return true;
        }
        return i == companion.m38getEndDKzdypw() && this.layoutDirection == LayoutDirection.Rtl;
    }

    /* renamed from: isRight-gWo6LJ4, reason: not valid java name */
    public final boolean m48isRightgWo6LJ4(int i) {
        AnimatedContentTransitionScope.SlideDirection.Companion companion = AnimatedContentTransitionScope.SlideDirection.Companion;
        if (i == companion.m40getRightDKzdypw()) {
            return true;
        }
        if (i == companion.m41getStartDKzdypw() && this.layoutDirection == LayoutDirection.Rtl) {
            return true;
        }
        return i == companion.m38getEndDKzdypw() && this.layoutDirection == LayoutDirection.Ltr;
    }

    public final void setAnimatedSize$animation(State state) {
        this.animatedSize = state;
    }

    public void setContentAlignment(Alignment alignment) {
        this.contentAlignment = alignment;
    }

    public final void setLayoutDirection$animation(LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
    }

    /* renamed from: setMeasuredSize-ozmzZPI$animation, reason: not valid java name */
    public final void m49setMeasuredSizeozmzZPI$animation(long j) {
        this.measuredSize$delegate.setValue(IntSize.m4573boximpl(j));
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    /* renamed from: slideIntoContainer-mOhB8PU */
    public EnterTransition mo34slideIntoContainermOhB8PU(int i, FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        if (m47isLeftgWo6LJ4(i)) {
            return EnterExitTransitionKt.slideInHorizontally(finiteAnimationSpec, new Function1(this) { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$1
                final /* synthetic */ AnimatedContentTransitionScopeImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    Function1 function12 = function1;
                    int iM45getCurrentSizeYbymL2g = (int) (this.this$0.m45getCurrentSizeYbymL2g() >> 32);
                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = this.this$0;
                    long j = iIntValue;
                    return (Integer) function12.invoke(Integer.valueOf(iM45getCurrentSizeYbymL2g - ((int) (animatedContentTransitionScopeImpl.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), animatedContentTransitionScopeImpl.m45getCurrentSizeYbymL2g(), LayoutDirection.Ltr) >> 32))));
                }
            });
        }
        if (m48isRightgWo6LJ4(i)) {
            return EnterExitTransitionKt.slideInHorizontally(finiteAnimationSpec, new Function1(this) { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$2
                final /* synthetic */ AnimatedContentTransitionScopeImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    Function1 function12 = function1;
                    AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = this.this$0;
                    long j = iIntValue;
                    return (Integer) function12.invoke(Integer.valueOf((-((int) (animatedContentTransitionScopeImpl.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), animatedContentTransitionScopeImpl.m45getCurrentSizeYbymL2g(), LayoutDirection.Ltr) >> 32))) - iIntValue));
                }
            });
        }
        AnimatedContentTransitionScope.SlideDirection.Companion companion = AnimatedContentTransitionScope.SlideDirection.Companion;
        return i == companion.m42getUpDKzdypw() ? EnterExitTransitionKt.slideInVertically(finiteAnimationSpec, new Function1(this) { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$3
            final /* synthetic */ AnimatedContentTransitionScopeImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                Function1 function12 = function1;
                int iM45getCurrentSizeYbymL2g = (int) (this.this$0.m45getCurrentSizeYbymL2g() & 4294967295L);
                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = this.this$0;
                long j = iIntValue;
                return (Integer) function12.invoke(Integer.valueOf(iM45getCurrentSizeYbymL2g - ((int) (animatedContentTransitionScopeImpl.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), animatedContentTransitionScopeImpl.m45getCurrentSizeYbymL2g(), LayoutDirection.Ltr) & 4294967295L))));
            }
        }) : i == companion.m37getDownDKzdypw() ? EnterExitTransitionKt.slideInVertically(finiteAnimationSpec, new Function1(this) { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$4
            final /* synthetic */ AnimatedContentTransitionScopeImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                Function1 function12 = function1;
                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = this.this$0;
                long j = iIntValue;
                return (Integer) function12.invoke(Integer.valueOf((-((int) (animatedContentTransitionScopeImpl.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), animatedContentTransitionScopeImpl.m45getCurrentSizeYbymL2g(), LayoutDirection.Ltr) & 4294967295L))) - iIntValue));
            }
        }) : EnterTransition.Companion.getNone();
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    /* renamed from: slideOutOfContainer-mOhB8PU */
    public ExitTransition mo35slideOutOfContainermOhB8PU(int i, FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        if (m47isLeftgWo6LJ4(i)) {
            return EnterExitTransitionKt.slideOutHorizontally(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    State state = (State) this.this$0.getTargetSizeMap$animation().get(this.this$0.getTransition$animation().getTargetState());
                    long j = iIntValue;
                    return (Integer) function1.invoke(Integer.valueOf((-((int) (this.this$0.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), state != null ? ((IntSize) state.getValue()).packedValue : IntSize.Companion.m4577getZeroYbymL2g(), LayoutDirection.Ltr) >> 32))) - iIntValue));
                }
            });
        }
        if (m48isRightgWo6LJ4(i)) {
            return EnterExitTransitionKt.slideOutHorizontally(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    State state = (State) this.this$0.getTargetSizeMap$animation().get(this.this$0.getTransition$animation().getTargetState());
                    long jM4577getZeroYbymL2g = state != null ? ((IntSize) state.getValue()).packedValue : IntSize.Companion.m4577getZeroYbymL2g();
                    long j = iIntValue;
                    return (Integer) function1.invoke(Integer.valueOf((-((int) (this.this$0.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), jM4577getZeroYbymL2g, LayoutDirection.Ltr) >> 32))) + ((int) (jM4577getZeroYbymL2g >> 32))));
                }
            });
        }
        AnimatedContentTransitionScope.SlideDirection.Companion companion = AnimatedContentTransitionScope.SlideDirection.Companion;
        return i == companion.m42getUpDKzdypw() ? EnterExitTransitionKt.slideOutVertically(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                State state = (State) this.this$0.getTargetSizeMap$animation().get(this.this$0.getTransition$animation().getTargetState());
                long j = iIntValue;
                return (Integer) function1.invoke(Integer.valueOf((-((int) (this.this$0.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), state != null ? ((IntSize) state.getValue()).packedValue : IntSize.Companion.m4577getZeroYbymL2g(), LayoutDirection.Ltr) & 4294967295L))) - iIntValue));
            }
        }) : i == companion.m37getDownDKzdypw() ? EnterExitTransitionKt.slideOutVertically(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                State state = (State) this.this$0.getTargetSizeMap$animation().get(this.this$0.getTransition$animation().getTargetState());
                long jM4577getZeroYbymL2g = state != null ? ((IntSize) state.getValue()).packedValue : IntSize.Companion.m4577getZeroYbymL2g();
                long j = iIntValue;
                return (Integer) function1.invoke(Integer.valueOf((-((int) (this.this$0.getContentAlignment().mo2714alignKFBX0sM((j & 4294967295L) | (j << 32), jM4577getZeroYbymL2g, LayoutDirection.Ltr) & 4294967295L))) + ((int) (jM4577getZeroYbymL2g & 4294967295L))));
            }
        }) : ExitTransition.Companion.getNone();
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    public ContentTransform using(ContentTransform contentTransform, SizeTransform sizeTransform) {
        contentTransform.setSizeTransform$animation(sizeTransform);
        return contentTransform;
    }
}

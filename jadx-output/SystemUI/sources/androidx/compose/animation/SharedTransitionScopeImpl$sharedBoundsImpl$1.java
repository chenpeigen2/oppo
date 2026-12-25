package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SharedTransitionScopeImpl$sharedBoundsImpl$1 extends Lambda implements Function3 {
    final /* synthetic */ BoundsTransform $boundsTransform;
    final /* synthetic */ SharedTransitionScope.OverlayClip $clipInOverlayDuringTransition;
    final /* synthetic */ Transition $parentTransition;
    final /* synthetic */ SharedTransitionScope.PlaceholderSize $placeholderSize;
    final /* synthetic */ boolean $renderInOverlayDuringTransition;
    final /* synthetic */ boolean $renderOnlyWhenVisible;
    final /* synthetic */ SharedTransitionScope.SharedContentState $sharedContentState;
    final /* synthetic */ Function1 $visible;
    final /* synthetic */ float $zIndexInOverlay;
    final /* synthetic */ SharedTransitionScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedTransitionScopeImpl$sharedBoundsImpl$1(SharedTransitionScope.SharedContentState sharedContentState, Transition transition, Function1 function1, SharedTransitionScopeImpl sharedTransitionScopeImpl, SharedTransitionScope.PlaceholderSize placeholderSize, boolean z, SharedTransitionScope.OverlayClip overlayClip, float f, boolean z2, BoundsTransform boundsTransform) {
        super(3);
        this.$sharedContentState = sharedContentState;
        this.$parentTransition = transition;
        this.$visible = function1;
        this.this$0 = sharedTransitionScopeImpl;
        this.$placeholderSize = placeholderSize;
        this.$renderOnlyWhenVisible = z;
        this.$clipInOverlayDuringTransition = overlayClip;
        this.$zIndexInOverlay = f;
        this.$renderInOverlayDuringTransition = z2;
        this.$boundsTransform = boundsTransform;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Composer composer;
        Transition transitionRememberTransition;
        boolean z;
        SharedTransitionScope.SharedContentState sharedContentState;
        float f;
        Modifier modifier = (Modifier) obj;
        Composer composer2 = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        composer2.startReplaceGroup(-1539505585);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1539505585, iIntValue, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous> (SharedTransitionScope.kt:1284)");
        }
        Object key = this.$sharedContentState.getKey();
        composer2.startMovableGroup(-1996110647, key);
        SharedTransitionScopeImpl sharedTransitionScopeImpl = this.this$0;
        Object objRememberedValue = composer2.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = SharedTransitionScopeImpl.access$sharedElementsFor(key, sharedTransitionScopeImpl);
            composer2.updateRememberedValue(objRememberedValue);
        }
        SharedElement sharedElement = (SharedElement) objRememberedValue;
        composer2.startMovableGroup(-1996106866, this.$parentTransition);
        if (this.$parentTransition != null) {
            composer2.startReplaceGroup(-1749734647);
            Transition transition = this.$parentTransition;
            String string = key.toString();
            Function1 function1 = this.$visible;
            boolean zChanged = composer2.changed(transition);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = transition.getCurrentState();
                composer2.updateRememberedValue(objRememberedValue2);
            }
            if (transition.isSeeking()) {
                objRememberedValue2 = transition.getCurrentState();
            }
            composer2.startReplaceGroup(1498260051);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1498260051, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:1293)");
            }
            Boolean bool = (Boolean) function1.invoke(objRememberedValue2);
            bool.getClass();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2.endReplaceGroup();
            Object targetState = transition.getTargetState();
            composer2.startReplaceGroup(1498260051);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1498260051, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:1293)");
            }
            Boolean bool2 = (Boolean) function1.invoke(targetState);
            bool2.getClass();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2.endReplaceGroup();
            composer = composer2;
            transitionRememberTransition = TransitionKt.createChildTransitionInternal(transition, bool, bool2, string, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer = composer2;
            composer.startReplaceGroup(-1749482679);
            Function1 function12 = this.$visible;
            boolean z2 = true;
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, function12);
            Boolean bool3 = (Boolean) function12.invoke(Unit.INSTANCE);
            boolean zBooleanValue = bool3.booleanValue();
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                if (sharedElement.getEnabledEntries().isEmpty()) {
                    z2 = zBooleanValue;
                } else if (zBooleanValue) {
                    z2 = false;
                }
                objRememberedValue3 = new MutableTransitionState(Boolean.valueOf(z2));
                composer.updateRememberedValue(objRememberedValue3);
            }
            MutableTransitionState mutableTransitionState = (MutableTransitionState) objRememberedValue3;
            mutableTransitionState.setTargetState$animation_core(bool3);
            transitionRememberTransition = TransitionKt.rememberTransition(mutableTransitionState, null, composer, 0, 2);
            composer.endReplaceGroup();
        }
        Transition transition2 = transitionRememberTransition;
        composer.startMovableGroup(-1996043323, Boolean.valueOf(this.this$0.isTransitionActive()));
        Composer composer3 = composer;
        Transition.DeferredAnimation deferredAnimationCreateDeferredAnimation = TransitionKt.createDeferredAnimation(transition2, VectorConvertersKt.getVectorConverter(Rect.Companion), null, composer3, 0, 2);
        composer3.endMovableGroup();
        boolean zChanged2 = composer3.changed(transition2);
        SharedTransitionScopeImpl sharedTransitionScopeImpl2 = this.this$0;
        BoundsTransform boundsTransform = this.$boundsTransform;
        Object objRememberedValue4 = composer3.rememberedValue();
        if (zChanged2 || objRememberedValue4 == companion.getEmpty()) {
            BoundsAnimation boundsAnimation = new BoundsAnimation(sharedTransitionScopeImpl2, transition2, deferredAnimationCreateDeferredAnimation, boundsTransform, sharedElement.getMomentumAnimationOffset());
            composer3.updateRememberedValue(boundsAnimation);
            objRememberedValue4 = boundsAnimation;
        }
        BoundsAnimation boundsAnimation2 = (BoundsAnimation) objRememberedValue4;
        boundsAnimation2.updateAnimation(deferredAnimationCreateDeferredAnimation, this.$boundsTransform);
        composer3.endMovableGroup();
        SharedTransitionScopeImpl sharedTransitionScopeImpl3 = this.this$0;
        SharedTransitionScope.PlaceholderSize placeholderSize = this.$placeholderSize;
        boolean z3 = this.$renderOnlyWhenVisible;
        SharedTransitionScope.SharedContentState sharedContentState2 = this.$sharedContentState;
        SharedTransitionScope.OverlayClip overlayClip = this.$clipInOverlayDuringTransition;
        float f2 = this.$zIndexInOverlay;
        boolean z4 = this.$renderInOverlayDuringTransition;
        sharedTransitionScopeImpl3.getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(864401334, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1368)");
        }
        Object objRememberedValue5 = composer3.rememberedValue();
        if (objRememberedValue5 == companion.getEmpty()) {
            SharedElementEntry sharedElementEntry = new SharedElementEntry(sharedElement, boundsAnimation2, placeholderSize, z3, overlayClip, z4, sharedContentState2, f2);
            z = z4;
            sharedContentState = sharedContentState2;
            f = f2;
            composer3.updateRememberedValue(sharedElementEntry);
            objRememberedValue5 = sharedElementEntry;
        } else {
            z = z4;
            sharedContentState = sharedContentState2;
            f = f2;
        }
        SharedElementEntry sharedElementEntry2 = (SharedElementEntry) objRememberedValue5;
        sharedContentState.setInternalState$animation(sharedElementEntry2);
        sharedElementEntry2.setSharedElement(sharedElement);
        sharedElementEntry2.setRenderOnlyWhenVisible(z3);
        sharedElementEntry2.setBoundsAnimation(boundsAnimation2);
        sharedElementEntry2.setPlaceholderSize(placeholderSize);
        sharedElementEntry2.setOverlayClip(overlayClip);
        sharedElementEntry2.setZIndex(f);
        sharedElementEntry2.setRenderInOverlayDuringTransition(z);
        sharedElementEntry2.setUserState(sharedContentState);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer3.endMovableGroup();
        Modifier modifierThen = modifier.then(new SharedBoundsNodeElement(sharedElementEntry2));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer3.endReplaceGroup();
        return modifierThen;
    }
}

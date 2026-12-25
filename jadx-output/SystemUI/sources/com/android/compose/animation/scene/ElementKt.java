package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Element;
import com.android.compose.animation.scene.Scale;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.debug.StlDebugConfig;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.ui.graphics.ContainerState;
import com.android.compose.ui.graphics.DrawInContainerKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ElementKt {
    public static final ContentKey access$getTransformationContentKey(boolean z, ContentKey contentKey, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState.Transition transition, Element element, Element.State state) {
        if (!z) {
            if (isAncestorTransition(sceneTransitionLayoutImpl, transition)) {
                if (element.getStateByContent().get(transition.getFromContent()) != null && transition.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().hasTransformation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(element.getKey(), transition.getFromContent())) {
                    return transition.getFromContent();
                }
                if (element.getStateByContent().get(transition.getToContent()) != null && transition.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().hasTransformation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(element.getKey(), transition.getToContent())) {
                    return transition.getToContent();
                }
                ElementKt$$ExternalSyntheticBUOutline0.m$1("Ancestor transition ", transition, " is active but no transformation for element ", element.getKey(), " spec was found. The ancestor transition should have only been selected when a transformation for that element and content was defined.");
                return null;
            }
            if (state == null || !Intrinsics.areEqual(contentKey, transition.getCurrentScene())) {
                return element.getStateByContent().get(transition.getFromContent()) != null ? transition.getFromContent() : transition.getToContent();
            }
        }
        return contentKey;
    }

    public static final boolean access$isEnteringAncestorTransition(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState.Transition transition) {
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i).getInContent(), transition.getToContent())) {
                return true;
            }
        }
        return false;
    }

    public static final void clearInterruptionDeltas(Element.State state) {
        state.m4887setOffsetInterruptionDeltak4lQ0M(Offset.Companion.m2843getZeroF1C5BW0());
        state.m4889setSizeInterruptionDeltaozmzZPI(IntSize.Companion.m4577getZeroYbymL2g());
        state.setScaleInterruptionDelta(Scale.Companion.getZero());
        state.setAlphaInterruptionDelta(0.0f);
    }

    public static final Modifier element(Modifier modifier, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Content content, ElementKey elementKey) {
        List<List<TransitionState>> allNestedTransitionStates = getAllNestedTransitionStates(sceneTransitionLayoutImpl);
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        Modifier modifierThen = modifier.then(new ElementModifier(sceneTransitionLayoutImpl, allNestedTransitionStates, content, elementKey));
        if (sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().isElevationPossible$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(content.getKey(), elementKey)) {
            Modifier.Companion companion = Modifier.Companion;
            ContainerState containerState = content.getContainerState();
            ElementKt$$ExternalSyntheticLambda2 elementKt$$ExternalSyntheticLambda2 = new ElementKt$$ExternalSyntheticLambda2();
            elementKt$$ExternalSyntheticLambda2.f$0 = sceneTransitionLayoutImpl;
            elementKt$$ExternalSyntheticLambda2.f$1 = elementKey;
            elementKt$$ExternalSyntheticLambda2.f$2 = allNestedTransitionStates;
            elementKt$$ExternalSyntheticLambda2.f$3 = content;
            VarHandle.storeStoreFence();
            modifierThen = modifierThen.then(DrawInContainerKt.drawInContainer(companion, containerState, elementKt$$ExternalSyntheticLambda2, 0.0f, DrawInContainerKt.AnonymousClass2.INSTANCE));
        }
        return sceneTransitionLayoutImpl.getImplicitTestTags$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() ? modifierThen.then(TestTagKt.testTag(Modifier.Companion, elementKey.getTestTag())) : modifierThen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[PHI: r3 r5
  0x000d: PHI (r3v38 com.android.compose.animation.scene.content.state.TransitionState$Transition) = 
  (r3v0 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r3v34 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r3v36 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r3v0 com.android.compose.animation.scene.content.state.TransitionState$Transition)
  (r3v0 com.android.compose.animation.scene.content.state.TransitionState$Transition)
 binds: [B:3:0x000b, B:56:0x0128, B:35:0x00b2, B:32:0x009a, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x000d: PHI (r5v25 java.lang.Object) = 
  (r5v26 java.lang.Object)
  (r5v27 java.lang.Object)
  (r5v22 java.lang.Object)
  (r5v28 java.lang.Object)
  (r5v29 java.lang.Object)
 binds: [B:3:0x000b, B:56:0x0128, B:35:0x00b2, B:32:0x009a, B:7:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v55, types: [com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r0v61, types: [com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r0v84, types: [com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r0v90, types: [com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r1v59, types: [com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r1v74, types: [com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Float, java.lang.Number, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float elementAlpha(com.android.compose.animation.scene.SceneTransitionLayoutImpl r19, com.android.compose.animation.scene.Element r20, com.android.compose.animation.scene.content.state.TransitionState.Transition r21, com.android.compose.animation.scene.Element.State r22) {
        /*
            Method dump skipped, instructions count: 1374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementKt.elementAlpha(com.android.compose.animation.scene.SceneTransitionLayoutImpl, com.android.compose.animation.scene.Element, com.android.compose.animation.scene.content.state.TransitionState$Transition, com.android.compose.animation.scene.Element$State):float");
    }

    public static final ContentKey elementContentWhenIdle(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState transitionState, Function1 function1) {
        SceneKey currentScene = transitionState.getCurrentScene();
        Set<OverlayKey> currentOverlays = transitionState.getCurrentOverlays();
        if (!currentOverlays.isEmpty()) {
            OverlayKey overlayKey = null;
            for (OverlayKey overlayKey2 : currentOverlays) {
                if (((Boolean) function1.invoke(overlayKey2)).booleanValue() && (overlayKey == null || sceneTransitionLayoutImpl.overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey2).getZIndex() > sceneTransitionLayoutImpl.overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey).getZIndex())) {
                    overlayKey = overlayKey2;
                }
            }
            if (overlayKey != null) {
                return overlayKey;
            }
        }
        return currentScene;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x010a, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1 A[EDGE_INSN: B:30:0x00b1->B:88:0x00b7 BREAK  A[LOOP:1: B:9:0x0028->B:32:0x00b4]] */
    /* JADX WARN: Type inference failed for: r12v12, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r12v20, types: [com.android.compose.animation.scene.content.state.TransitionState$Transition] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.compose.animation.scene.content.state.TransitionState elementState(com.android.compose.animation.scene.SceneTransitionLayoutImpl r10, com.android.compose.animation.scene.Element r11, java.util.List<? extends java.util.List<? extends com.android.compose.animation.scene.content.state.TransitionState>> r12) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementKt.elementState(com.android.compose.animation.scene.SceneTransitionLayoutImpl, com.android.compose.animation.scene.Element, java.util.List):com.android.compose.animation.scene.content.state.TransitionState");
    }

    public static final List<List<TransitionState>> getAllNestedTransitionStates(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            listCreateListBuilder.add(ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i).getLayoutImpl().getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        }
        listCreateListBuilder.add(sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ca  */
    /* JADX WARN: Type inference failed for: r0v41, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.android.compose.animation.scene.Scale, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.compose.animation.scene.Scale getScale(com.android.compose.animation.scene.SceneTransitionLayoutImpl r16, com.android.compose.animation.scene.Element r17, com.android.compose.animation.scene.content.state.TransitionState.Transition r18, com.android.compose.animation.scene.Element.State r19) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementKt.getScale(com.android.compose.animation.scene.SceneTransitionLayoutImpl, com.android.compose.animation.scene.Element, com.android.compose.animation.scene.content.state.TransitionState$Transition, com.android.compose.animation.scene.Element$State):com.android.compose.animation.scene.Scale");
    }

    public static final float interruptedAlpha(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Element element, TransitionState.Transition transition, Element.State state, float f) {
        Float fValueOf = Float.valueOf(Element.Companion.getAlphaUnspecified());
        Float fValueOf2 = Float.valueOf(0.0f);
        Float fValueOf3 = Float.valueOf(state.getAlphaBeforeInterruption());
        if (!fValueOf3.equals(fValueOf)) {
            float fFloatValue = fValueOf3.floatValue() - f;
            state.setAlphaInterruptionDelta(fFloatValue);
            if (transition != null) {
                Element.State state2 = (Element.State) element.getStateByContent().get(Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) state.getContents()), transition.getFromContent()) ? transition.getToContent() : transition.getFromContent());
                if (state2 != null && SharedElementKt.isSharedElementEnabled(element.getKey(), transition)) {
                    state2.setAlphaInterruptionDelta(fFloatValue);
                }
            }
            state.setAlphaBeforeInterruption(fValueOf.floatValue());
        }
        Float fValueOf4 = Float.valueOf(state.getAlphaInterruptionDelta());
        if (fValueOf4.equals(fValueOf2) || transition == null) {
            return f;
        }
        float fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = transition.interruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneTransitionLayoutImpl);
        return fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout == 0.0f ? f : (fValueOf4.floatValue() * fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout) + f;
    }

    public static final Scale interruptedScale(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Element element, TransitionState.Transition transition, Element.State state, Scale scale) {
        Scale.Companion companion = Scale.Companion;
        Scale unspecified = companion.getUnspecified();
        Scale zero = companion.getZero();
        Scale scaleBeforeInterruption = state.getScaleBeforeInterruption();
        if (!Intrinsics.areEqual(scaleBeforeInterruption, unspecified)) {
            Scale scale2 = new Scale(scaleBeforeInterruption.getScaleX() - scale.getScaleX(), scaleBeforeInterruption.getScaleY() - scale.getScaleY(), ((scaleBeforeInterruption.m4902getPivotF1C5BW0() & 9223372034707292159L) == 9205357640488583168L && (scale.m4902getPivotF1C5BW0() & 9223372034707292159L) == 9205357640488583168L) ? Offset.Companion.m2842getUnspecifiedF1C5BW0() : Offset.m2834minusMKHz9U(m4892specifiedOrCenterk4lQ0M(scaleBeforeInterruption.m4902getPivotF1C5BW0()), m4892specifiedOrCenterk4lQ0M(scale.m4902getPivotF1C5BW0())));
            state.setScaleInterruptionDelta(scale2);
            if (transition != null) {
                Element.State state2 = (Element.State) element.getStateByContent().get(Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) state.getContents()), transition.getFromContent()) ? transition.getToContent() : transition.getFromContent());
                if (state2 != null && SharedElementKt.isSharedElementEnabled(element.getKey(), transition)) {
                    state2.setScaleInterruptionDelta(scale2);
                }
            }
            state.setScaleBeforeInterruption(unspecified);
        }
        Scale scaleInterruptionDelta = state.getScaleInterruptionDelta();
        if (!Intrinsics.areEqual(scaleInterruptionDelta, zero) && transition != null) {
            float fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = transition.interruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneTransitionLayoutImpl);
            if (fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout != 0.0f) {
                return new Scale((scaleInterruptionDelta.getScaleX() * fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout) + scale.getScaleX(), (scaleInterruptionDelta.getScaleY() * fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout) + scale.getScaleY(), ((scale.m4902getPivotF1C5BW0() & 9223372034707292159L) == 9205357640488583168L && (9223372034707292159L & scaleInterruptionDelta.m4902getPivotF1C5BW0()) == 9205357640488583168L) ? Offset.Companion.m2842getUnspecifiedF1C5BW0() : Offset.m2835plusMKHz9U(m4892specifiedOrCenterk4lQ0M(scale.m4902getPivotF1C5BW0()), Offset.m2836timestuRUvjQ(fInterruptionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, m4892specifiedOrCenterk4lQ0M(scaleInterruptionDelta.m4902getPivotF1C5BW0()))));
            }
        }
        return scale;
    }

    public static final boolean isAncestorTransition(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState.Transition transition) {
        List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            Ancestor ancestor = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
            if (Intrinsics.areEqual(ancestor.getInContent(), transition.getFromContent()) || Intrinsics.areEqual(ancestor.getInContent(), transition.getToContent())) {
                return true;
            }
        }
        return false;
    }

    public static final void log(ElementKey elementKey, ContentKey contentKey, Function0 function0) {
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
    }

    public static final void prepareInterruption$cleanInterruptionValues(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Element element, TransitionState.Transition transition, Element.State state) {
        state.m4889setSizeInterruptionDeltaozmzZPI(IntSize.Companion.m4577getZeroYbymL2g());
        Offset.Companion companion = Offset.Companion;
        state.m4887setOffsetInterruptionDeltak4lQ0M(companion.m2843getZeroF1C5BW0());
        state.setAlphaInterruptionDelta(0.0f);
        Scale.Companion companion2 = Scale.Companion;
        state.setScaleInterruptionDelta(companion2.getZero());
        if (shouldPlaceElement(sceneTransitionLayoutImpl, (ContentKey) CollectionsKt___CollectionsKt.last((List) state.getContents()), element, transition)) {
            return;
        }
        state.m4886setOffsetBeforeInterruptionk4lQ0M(companion.m2842getUnspecifiedF1C5BW0());
        state.setAlphaBeforeInterruption(Element.Companion.getAlphaUnspecified());
        state.setScaleBeforeInterruption(companion2.getUnspecified());
    }

    public static final Element.State prepareInterruption$updateStateInContent(SnapshotStateMap snapshotStateMap, ContentKey contentKey) {
        Element.State state = (Element.State) snapshotStateMap.get(contentKey);
        if (state == null) {
            return null;
        }
        state.m4888setSizeBeforeInterruptionozmzZPI(state.m4877getLastSizeYbymL2g());
        if (state.getLastAlpha() > 0.0f) {
            state.m4886setOffsetBeforeInterruptionk4lQ0M(state.m4876getLastOffsetF1C5BW0());
            state.setScaleBeforeInterruption(state.getLastScale());
            state.setAlphaBeforeInterruption(state.getLastAlpha());
            return state;
        }
        state.m4886setOffsetBeforeInterruptionk4lQ0M(Offset.Companion.m2842getUnspecifiedF1C5BW0());
        state.setScaleBeforeInterruption(Scale.Companion.getUnspecified());
        state.setAlphaBeforeInterruption(Element.Companion.getAlphaUnspecified());
        return state;
    }

    public static final Element.State reconcileStates(Element element, TransitionState.Transition transition, Element.State state) {
        Element.State state2 = (Element.State) element.getStateByContent().get(transition.getFromContent());
        Element.State state3 = (Element.State) element.getStateByContent().get(transition.getToContent());
        if (state2 == null || state3 == null) {
            if (state2 == null) {
                state2 = state3;
            }
            if (state2 == null) {
                return null;
            }
            if (state != null && Offset.m2831equalsimpl0(state2.m4878getOffsetBeforeInterruptionF1C5BW0(), Offset.Companion.m2842getUnspecifiedF1C5BW0())) {
                updateValuesBeforeInterruption(state2, state);
            }
            if (Offset.m2831equalsimpl0(state2.m4878getOffsetBeforeInterruptionF1C5BW0(), Offset.Companion.m2842getUnspecifiedF1C5BW0())) {
                return null;
            }
            return state2;
        }
        if (!SharedElementKt.isSharedElementEnabled(element.getKey(), transition)) {
            return null;
        }
        long jM4878getOffsetBeforeInterruptionF1C5BW0 = state2.m4878getOffsetBeforeInterruptionF1C5BW0();
        Offset.Companion companion = Offset.Companion;
        if (!Offset.m2831equalsimpl0(jM4878getOffsetBeforeInterruptionF1C5BW0, companion.m2842getUnspecifiedF1C5BW0()) && Offset.m2831equalsimpl0(state3.m4878getOffsetBeforeInterruptionF1C5BW0(), companion.m2842getUnspecifiedF1C5BW0())) {
            updateValuesBeforeInterruption(state3, state2);
            return state2;
        }
        if (Offset.m2831equalsimpl0(state3.m4878getOffsetBeforeInterruptionF1C5BW0(), companion.m2842getUnspecifiedF1C5BW0()) || !Offset.m2831equalsimpl0(state2.m4878getOffsetBeforeInterruptionF1C5BW0(), companion.m2842getUnspecifiedF1C5BW0())) {
            return null;
        }
        updateValuesBeforeInterruption(state2, state3);
        return state3;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public static final boolean shouldPlaceElement(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ContentKey contentKey, Element element, TransitionState transitionState) {
        if (element.getKey().getPlaceAllCopies()) {
            element.getKey();
            StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
            return true;
        }
        if (transitionState instanceof TransitionState.Idle) {
            Object currentScene = transitionState.getCurrentScene();
            Set<OverlayKey> currentOverlays = transitionState.getCurrentOverlays();
            if (!currentOverlays.isEmpty()) {
                OverlayKey overlayKey = null;
                for (OverlayKey overlayKey2 : currentOverlays) {
                    if (element.getStateByContent().containsKey(overlayKey2) && (overlayKey == null || sceneTransitionLayoutImpl.overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey2).getZIndex() > sceneTransitionLayoutImpl.overlay$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(overlayKey).getZIndex())) {
                        overlayKey = overlayKey2;
                    }
                }
                if (overlayKey != null) {
                    currentScene = overlayKey;
                }
            }
            return Intrinsics.areEqual(contentKey, currentScene);
        }
        if (!(transitionState instanceof TransitionState.Transition)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return false;
        }
        TransitionState.Transition transition = (TransitionState.Transition) transitionState;
        boolean z = transition instanceof TransitionState.Transition.ReplaceOverlay;
        if (!Intrinsics.areEqual(contentKey, transition.getFromContent()) && !Intrinsics.areEqual(contentKey, transition.getToContent()) && (!z || !Intrinsics.areEqual(contentKey, ((TransitionState.Transition.ReplaceOverlay) transition).getCurrentScene()))) {
            List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
            int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
            for (int i = 0; i < size; i++) {
                Ancestor ancestor = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
                if (!Intrinsics.areEqual(ancestor.getInContent(), transition.getFromContent()) && !Intrinsics.areEqual(ancestor.getInContent(), transition.getToContent())) {
                }
            }
            element.getKey();
            StlDebugConfig stlDebugConfig2 = StlDebugConfig.INSTANCE;
            return false;
        }
        ?? ContainsKey = element.getStateByContent().containsKey(transition.getFromContent());
        int i2 = ContainsKey;
        if (element.getStateByContent().containsKey(transition.getToContent())) {
            i2 = ContainsKey + 1;
        }
        if (z && element.getStateByContent().containsKey(((TransitionState.Transition.ReplaceOverlay) transition).getCurrentScene())) {
            i2++;
        }
        if (i2 <= 1) {
            element.getKey();
            StlDebugConfig stlDebugConfig3 = StlDebugConfig.INSTANCE;
            return true;
        }
        SharedElementTransformation sharedElementTransformation = SharedElementKt.sharedElementTransformation(element.getKey(), transition);
        if (sharedElementTransformation == null || sharedElementTransformation.getEnabled$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) {
            return SharedElementKt.shouldPlaceSharedElement(sceneTransitionLayoutImpl, contentKey, element.getKey(), transition);
        }
        element.getKey();
        StlDebugConfig stlDebugConfig4 = StlDebugConfig.INSTANCE;
        return true;
    }

    public static final long size(Placeable placeable) {
        return (placeable.getWidth() << 32) | (placeable.getHeight() & 4294967295L);
    }

    /* renamed from: specifiedOrCenter-k-4lQ0M, reason: not valid java name */
    public static final long m4892specifiedOrCenterk4lQ0M(long j) {
        Offset offsetM2828boximpl = Offset.m2828boximpl(j);
        if ((j & 9223372034707292159L) == 9205357640488583168L) {
            offsetM2828boximpl = null;
        }
        if (offsetM2828boximpl != null) {
            return offsetM2828boximpl.packedValue;
        }
        return (Float.floatToRawIntBits(0.5f) & 4294967295L) | (Float.floatToRawIntBits(0.5f) << 32);
    }

    public static final void updateValuesBeforeInterruption(Element.State state, Element.State state2) {
        state.m4886setOffsetBeforeInterruptionk4lQ0M(state2.m4878getOffsetBeforeInterruptionF1C5BW0());
        state.m4888setSizeBeforeInterruptionozmzZPI(state2.m4880getSizeBeforeInterruptionYbymL2g());
        state.setScaleBeforeInterruption(state2.getScaleBeforeInterruption());
        state.setAlphaBeforeInterruption(state2.getAlphaBeforeInterruption());
        clearInterruptionDeltas(state);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0114, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7 A[EDGE_INSN: B:30:0x00b7->B:61:0x00bd BREAK  A[LOOP:1: B:9:0x0024->B:32:0x00ba]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.compose.animation.scene.content.state.TransitionState elementState(java.util.List<? extends java.util.List<? extends com.android.compose.animation.scene.content.state.TransitionState>> r8, com.android.compose.animation.scene.ElementKey r9, kotlin.jvm.functions.Function1 r10) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.ElementKt.elementState(java.util.List, com.android.compose.animation.scene.ElementKey, kotlin.jvm.functions.Function1):com.android.compose.animation.scene.content.state.TransitionState");
    }
}

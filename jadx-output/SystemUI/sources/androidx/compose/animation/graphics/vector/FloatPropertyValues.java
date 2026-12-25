package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FloatPropertyValues extends PropertyValues {
    @Override // androidx.compose.animation.graphics.vector.PropertyValues
    public State createState(Transition transition, String str, int i, Composer composer, int i2) {
        Object objM;
        composer.startReplaceGroup(2006928772);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2006928772, i2, -1, "androidx.compose.animation.graphics.vector.FloatPropertyValues.createState (Animator.kt:172)");
        }
        Function3 function3CreateAnimationSpec = createAnimationSpec(i);
        int i3 = ((i2 << 3) & 896) | (i2 & 14);
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        int i4 = ((i3 << 3) & 7168) | (i3 & 14);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i4 & 14) ^ 6) > 4 && composer.changed(transition)) || (i4 & 6) == 4;
            objM = composer.rememberedValue();
            if (z || objM == Composer.Companion.getEmpty()) {
                Snapshot.Companion companion = Snapshot.Companion;
                Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                try {
                    Object currentState = transition.getCurrentState();
                    companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    composer.updateRememberedValue(currentState);
                    objM = currentState;
                } catch (Throwable th) {
                    companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            composer.endReplaceGroup();
        }
        boolean zBooleanValue = ((Boolean) objM).booleanValue();
        composer.startReplaceGroup(-1743438372);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1743438372, 0, -1, "androidx.compose.animation.graphics.vector.FloatPropertyValues.createState.<anonymous> (Animator.kt:177)");
        }
        float fFloatValue = zBooleanValue ? ((Number) ((Keyframe) CollectionsKt___CollectionsKt.last((List) ((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt___CollectionsKt.last((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).floatValue() : ((Number) ((Keyframe) CollectionsKt___CollectionsKt.first((List) ((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt___CollectionsKt.first((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).floatValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf = Float.valueOf(fFloatValue);
        int i5 = i4 & 14;
        int i6 = i5 ^ 6;
        boolean z2 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            FloatPropertyValues$createState$$inlined$animateFloat$1 floatPropertyValues$createState$$inlined$animateFloat$1 = new FloatPropertyValues$createState$$inlined$animateFloat$1(0);
            floatPropertyValues$createState$$inlined$animateFloat$1.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue = SnapshotStateKt.derivedStateOf(floatPropertyValues$createState$$inlined$animateFloat$1);
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue2 = ((Boolean) ((State) objRememberedValue).getValue()).booleanValue();
        composer.startReplaceGroup(-1743438372);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1743438372, 0, -1, "androidx.compose.animation.graphics.vector.FloatPropertyValues.createState.<anonymous> (Animator.kt:177)");
        }
        float fFloatValue2 = zBooleanValue2 ? ((Number) ((Keyframe) CollectionsKt___CollectionsKt.last((List) ((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt___CollectionsKt.last((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).floatValue() : ((Number) ((Keyframe) CollectionsKt___CollectionsKt.first((List) ((PropertyValuesHolderFloat) ((Timestamp) CollectionsKt___CollectionsKt.first((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).floatValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Float fValueOf2 = Float.valueOf(fFloatValue2);
        boolean z3 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            FloatPropertyValues$createState$$inlined$animateFloat$1 floatPropertyValues$createState$$inlined$animateFloat$12 = new FloatPropertyValues$createState$$inlined$animateFloat$1(1);
            floatPropertyValues$createState$$inlined$animateFloat$12.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(floatPropertyValues$createState$$inlined$animateFloat$12);
            composer.updateRememberedValue(objRememberedValue2);
        }
        State stateCreateTransitionAnimation = TransitionKt.createTransitionAnimation(transition, fValueOf, fValueOf2, (FiniteAnimationSpec) function3CreateAnimationSpec.invoke(((State) objRememberedValue2).getValue(), composer, 0), vectorConverter, str, composer, ((i4 << 6) & 458752) | i5);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return stateCreateTransitionAnimation;
    }
}

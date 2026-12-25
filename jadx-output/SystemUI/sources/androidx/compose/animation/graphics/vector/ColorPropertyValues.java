package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ColorPropertyValues extends PropertyValues {
    @Override // androidx.compose.animation.graphics.vector.PropertyValues
    public State createState(Transition transition, String str, int i, Composer composer, int i2) {
        Object objM;
        composer.startReplaceGroup(-2133734837);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2133734837, i2, -1, "androidx.compose.animation.graphics.vector.ColorPropertyValues.createState (Animator.kt:200)");
        }
        Function3 function3CreateAnimationSpec = createAnimationSpec(i);
        int i3 = ((i2 << 3) & 896) | (i2 & 14);
        boolean zBooleanValue = ((Boolean) transition.getTargetState()).booleanValue();
        composer.startReplaceGroup(1880460593);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1880460593, 0, -1, "androidx.compose.animation.graphics.vector.ColorPropertyValues.createState.<anonymous> (Animator.kt:205)");
        }
        long j = zBooleanValue ? ((Color) ((Keyframe) CollectionsKt___CollectionsKt.last((List) ((PropertyValuesHolderColor) ((Timestamp) CollectionsKt___CollectionsKt.last((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).value : ((Color) ((Keyframe) CollectionsKt___CollectionsKt.first((List) ((PropertyValuesHolderColor) ((Timestamp) CollectionsKt___CollectionsKt.first((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).value;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        ColorSpace colorSpaceM3000getColorSpaceimpl = Color.m3000getColorSpaceimpl(j);
        boolean zChanged = composer.changed(colorSpaceM3000getColorSpaceimpl);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl);
            composer.updateRememberedValue(objRememberedValue);
        }
        TwoWayConverter twoWayConverter = (TwoWayConverter) objRememberedValue;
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
        boolean zBooleanValue2 = ((Boolean) objM).booleanValue();
        composer.startReplaceGroup(1880460593);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1880460593, 0, -1, "androidx.compose.animation.graphics.vector.ColorPropertyValues.createState.<anonymous> (Animator.kt:205)");
        }
        long j2 = zBooleanValue2 ? ((Color) ((Keyframe) CollectionsKt___CollectionsKt.last((List) ((PropertyValuesHolderColor) ((Timestamp) CollectionsKt___CollectionsKt.last((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).value : ((Color) ((Keyframe) CollectionsKt___CollectionsKt.first((List) ((PropertyValuesHolderColor) ((Timestamp) CollectionsKt___CollectionsKt.first((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).value;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Color colorM2994boximpl = Color.m2994boximpl(j2);
        int i5 = i4 & 14;
        int i6 = i5 ^ 6;
        boolean z2 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            ColorPropertyValues$createState$$inlined$animateColor$1 colorPropertyValues$createState$$inlined$animateColor$1 = new ColorPropertyValues$createState$$inlined$animateColor$1(0);
            colorPropertyValues$createState$$inlined$animateColor$1.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(colorPropertyValues$createState$$inlined$animateColor$1);
            composer.updateRememberedValue(objRememberedValue2);
        }
        boolean zBooleanValue3 = ((Boolean) ((State) objRememberedValue2).getValue()).booleanValue();
        composer.startReplaceGroup(1880460593);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1880460593, 0, -1, "androidx.compose.animation.graphics.vector.ColorPropertyValues.createState.<anonymous> (Animator.kt:205)");
        }
        long j3 = zBooleanValue3 ? ((Color) ((Keyframe) CollectionsKt___CollectionsKt.last((List) ((PropertyValuesHolderColor) ((Timestamp) CollectionsKt___CollectionsKt.last((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).value : ((Color) ((Keyframe) CollectionsKt___CollectionsKt.first((List) ((PropertyValuesHolderColor) ((Timestamp) CollectionsKt___CollectionsKt.first((List) getTimestamps())).getHolder()).getAnimatorKeyframes())).getValue()).value;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        Color colorM2994boximpl2 = Color.m2994boximpl(j3);
        boolean z3 = (i6 > 4 && composer.changed(transition)) || (i4 & 6) == 4;
        Object objRememberedValue3 = composer.rememberedValue();
        if (z3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
            ColorPropertyValues$createState$$inlined$animateColor$1 colorPropertyValues$createState$$inlined$animateColor$12 = new ColorPropertyValues$createState$$inlined$animateColor$1(1);
            colorPropertyValues$createState$$inlined$animateColor$12.$this_animateValue = transition;
            VarHandle.storeStoreFence();
            objRememberedValue3 = SnapshotStateKt.derivedStateOf(colorPropertyValues$createState$$inlined$animateColor$12);
            composer.updateRememberedValue(objRememberedValue3);
        }
        State stateCreateTransitionAnimation = TransitionKt.createTransitionAnimation(transition, colorM2994boximpl, colorM2994boximpl2, (FiniteAnimationSpec) function3CreateAnimationSpec.invoke(((State) objRememberedValue3).getValue(), composer, 0), twoWayConverter, str, composer, i5 | ((i4 << 6) & 458752));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return stateCreateTransitionAnimation;
    }
}

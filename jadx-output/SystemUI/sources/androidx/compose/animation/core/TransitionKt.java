package androidx.compose.animation.core;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TransitionKt {
    private static final Function1 SeekableTransitionStateTotalDurationChanged = new TransitionKt$$ExternalSyntheticLambda3();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.animation.core.TransitionKt$animateDp$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
        public static final AnonymousClass1 INSTANCE$2 = new AnonymousClass1(2);
        public static final AnonymousClass1 INSTANCE$3 = new AnonymousClass1(3);
        public static final AnonymousClass1 INSTANCE$4 = new AnonymousClass1(4);
        public static final AnonymousClass1 INSTANCE$5 = new AnonymousClass1(5);
        public static final AnonymousClass1 INSTANCE$6 = new AnonymousClass1(6);
        public static final AnonymousClass1 INSTANCE$7 = new AnonymousClass1(7);
        public static final AnonymousClass1 INSTANCE$8 = new AnonymousClass1(8);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            switch (this.$r8$classId) {
                case 0:
                    Composer composer = (Composer) obj2;
                    int iIntValue = ((Number) obj3).intValue();
                    composer.startReplaceGroup(-1953972046);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1953972046, iIntValue, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1997)");
                    }
                    SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, Dp.m4512boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Dp.Companion)), 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return springSpecSpring$default;
                case 1:
                    Composer composer2 = (Composer) obj2;
                    int iIntValue2 = ((Number) obj3).intValue();
                    composer2.startReplaceGroup(-985243360);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-985243360, iIntValue2, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:1967)");
                    }
                    SpringSpec springSpecSpring$default2 = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceGroup();
                    return springSpecSpring$default2;
                case 2:
                    Composer composer3 = (Composer) obj2;
                    int iIntValue3 = ((Number) obj3).intValue();
                    composer3.startReplaceGroup(2109424115);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2109424115, iIntValue3, -1, "androidx.compose.animation.core.animateInt.<anonymous> (Transition.kt:2121)");
                    }
                    SpringSpec springSpecSpring$default3 = AnimationSpecKt.spring$default(0.0f, 0.0f, 1, 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer3.endReplaceGroup();
                    return springSpecSpring$default3;
                case 3:
                    Composer composer4 = (Composer) obj2;
                    int iIntValue4 = ((Number) obj3).intValue();
                    composer4.startReplaceGroup(-428458074);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-428458074, iIntValue4, -1, "androidx.compose.animation.core.animateIntOffset.<anonymous> (Transition.kt:2090)");
                    }
                    SpringSpec springSpecSpring$default4 = AnimationSpecKt.spring$default(0.0f, 0.0f, IntOffset.m4547boximpl(4294967297L), 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer4.endReplaceGroup();
                    return springSpecSpring$default4;
                case 4:
                    Composer composer5 = (Composer) obj2;
                    int iIntValue5 = ((Number) obj3).intValue();
                    composer5.startReplaceGroup(811932052);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(811932052, iIntValue5, -1, "androidx.compose.animation.core.animateIntSize.<anonymous> (Transition.kt:2152)");
                    }
                    SpringSpec springSpecSpring$default5 = AnimationSpecKt.spring$default(0.0f, 0.0f, IntSize.m4573boximpl(4294967297L), 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer5.endReplaceGroup();
                    return springSpecSpring$default5;
                case 5:
                    Composer composer6 = (Composer) obj2;
                    int iIntValue6 = ((Number) obj3).intValue();
                    composer6.startReplaceGroup(-1662821959);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1662821959, iIntValue6, -1, "androidx.compose.animation.core.animateOffset.<anonymous> (Transition.kt:2027)");
                    }
                    SpringSpec springSpecSpring$default6 = AnimationSpecKt.spring$default(0.0f, 0.0f, Offset.m2828boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Offset.Companion)), 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer6.endReplaceGroup();
                    return springSpecSpring$default6;
                case 6:
                    Composer composer7 = (Composer) obj2;
                    int iIntValue7 = ((Number) obj3).intValue();
                    composer7.startReplaceGroup(946173386);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(946173386, iIntValue7, -1, "androidx.compose.animation.core.animateRect.<anonymous> (Transition.kt:2182)");
                    }
                    SpringSpec springSpecSpring$default7 = AnimationSpecKt.spring$default(0.0f, 0.0f, VisibilityThresholdsKt.getVisibilityThreshold(Rect.Companion), 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer7.endReplaceGroup();
                    return springSpecSpring$default7;
                case 7:
                    Composer composer8 = (Composer) obj2;
                    int iIntValue8 = ((Number) obj3).intValue();
                    composer8.startReplaceGroup(493329511);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(493329511, iIntValue8, -1, "androidx.compose.animation.core.animateSize.<anonymous> (Transition.kt:2057)");
                    }
                    SpringSpec springSpecSpring$default8 = AnimationSpecKt.spring$default(0.0f, 0.0f, Size.m2871boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Size.Companion)), 3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer8.endReplaceGroup();
                    return springSpecSpring$default8;
                default:
                    Composer composer9 = (Composer) obj2;
                    int iIntValue9 = ((Number) obj3).intValue();
                    composer9.startReplaceGroup(-2137771706);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2137771706, iIntValue9, -1, "androidx.compose.animation.core.animateValue.<anonymous> (Transition.kt:1854)");
                    }
                    SpringSpec springSpecSpring$default9 = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer9.endReplaceGroup();
                    return springSpecSpring$default9;
            }
        }
    }

    public static final void UpdateInitialAndTargetValues(Transition transition, Transition.TransitionAnimationState transitionAnimationState, Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(867041821);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(transition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(transitionAnimationState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(obj) : composerStartRestartGroup.changedInstance(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(obj2) : composerStartRestartGroup.changedInstance(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? composerStartRestartGroup.changed(finiteAnimationSpec) : composerStartRestartGroup.changedInstance(finiteAnimationSpec) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(867041821, i2, -1, "androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1927)");
            }
            if (transition.isSeeking()) {
                transitionAnimationState.updateInitialAndTargetValue$animation_core(obj, obj2, finiteAnimationSpec);
            } else {
                transitionAnimationState.updateTargetValue$animation_core(obj2, finiteAnimationSpec);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TransitionKt$$ExternalSyntheticLambda6 transitionKt$$ExternalSyntheticLambda6 = new TransitionKt$$ExternalSyntheticLambda6();
            transitionKt$$ExternalSyntheticLambda6.f$0 = transition;
            transitionKt$$ExternalSyntheticLambda6.f$1 = transitionAnimationState;
            transitionKt$$ExternalSyntheticLambda6.f$2 = obj;
            transitionKt$$ExternalSyntheticLambda6.f$3 = obj2;
            transitionKt$$ExternalSyntheticLambda6.f$4 = finiteAnimationSpec;
            transitionKt$$ExternalSyntheticLambda6.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(transitionKt$$ExternalSyntheticLambda6);
        }
    }

    public static final <S> State animateDp(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(Dp.Companion);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S> State animateFloat(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE$1;
        }
        if ((i2 & 2) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S> State animateInt(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE$2;
        }
        if ((i2 & 2) != 0) {
            str = "IntAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(IntCompanionObject.INSTANCE);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S> State animateIntOffset(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE$3;
        }
        if ((i2 & 2) != 0) {
            str = "IntOffsetAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(IntOffset.Companion);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S> State animateIntSize(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE$4;
        }
        if ((i2 & 2) != 0) {
            str = "IntSizeAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(IntSize.Companion);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S> State animateOffset(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE$5;
        }
        if ((i2 & 2) != 0) {
            str = "OffsetAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(Offset.Companion);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S> State animateRect(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE$6;
        }
        if ((i2 & 2) != 0) {
            str = "RectAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(Rect.Companion);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S> State animateSize(Transition transition, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        if ((i2 & 1) != 0) {
            function3 = AnonymousClass1.INSTANCE$7;
        }
        if ((i2 & 2) != 0) {
            str = "SizeAnimation";
        }
        String str2 = str;
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(Size.Companion);
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & 896) | (i4 & 7168) | (i4 & 57344);
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i5 & 14) ^ 6) > 4 && composer.changed(transition)) || (i5 & 6) == 4;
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
        int i6 = (i5 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i6));
        int i7 = i5 & 14;
        int i8 = i7 ^ 6;
        boolean z2 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i6));
        boolean z3 = (i8 > 4 && composer.changed(transition)) || (i5 & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function3.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), vectorConverter, str2, composer, i7 | ((i5 << 6) & 458752));
    }

    public static final <S, T, V extends AnimationVector> State animateValue(Transition transition, TwoWayConverter twoWayConverter, Function3 function3, String str, Function3 function32, Composer composer, int i, int i2) {
        Object objM;
        Function3 function33 = (i2 & 2) != 0 ? AnonymousClass1.INSTANCE$8 : function3;
        String str2 = (i2 & 4) != 0 ? "ValueAnimation" : str;
        if (transition.isSeeking()) {
            objM = ChangeSize$$ExternalSyntheticOutline0.m(composer, 1666827533, transition);
        } else {
            composer.startReplaceGroup(1666573488);
            boolean z = (((i & 14) ^ 6) > 4 && composer.changed(transition)) || (i & 6) == 4;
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
        int i3 = (i >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        Object objInvoke = function32.invoke(objM, composer, Integer.valueOf(i3));
        int i4 = i & 14;
        int i5 = i4 ^ 6;
        boolean z2 = (i5 > 4 && composer.changed(transition)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 0));
            composer.updateRememberedValue(objRememberedValue);
        }
        Object objInvoke2 = function32.invoke(((State) objRememberedValue).getValue(), composer, Integer.valueOf(i3));
        boolean z3 = (i5 > 4 && composer.changed(transition)) || (i & 6) == 4;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.derivedStateOf(new TransitionKt$animateValue$targetValue$1$1(transition, 1));
            composer.updateRememberedValue(objRememberedValue2);
        }
        return createTransitionAnimation(transition, objInvoke, objInvoke2, (FiniteAnimationSpec) function33.invoke(((State) objRememberedValue2).getValue(), composer, Integer.valueOf((i >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT)), twoWayConverter, str2, composer, (57344 & (i << 9)) | i4 | (458752 & (i << 6)));
    }

    public static final <S, T> Transition createChildTransition(Transition transition, String str, Function3 function3, Composer composer, int i, int i2) {
        boolean z = true;
        if ((i2 & 1) != 0) {
            str = "ChildTransition";
        }
        String str2 = str;
        int i3 = i & 14;
        if (((i3 ^ 6) <= 4 || !composer.changed(transition)) && (i & 6) != 4) {
            z = false;
        }
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = transition.getCurrentState();
            composer.updateRememberedValue(objRememberedValue);
        }
        if (transition.isSeeking()) {
            objRememberedValue = transition.getCurrentState();
        }
        int i4 = (i >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        return createChildTransitionInternal(transition, function3.invoke(objRememberedValue, composer, Integer.valueOf(i4)), function3.invoke(transition.getTargetState(), composer, Integer.valueOf(i4)), str2, composer, i3 | ((i << 6) & 7168));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S, T> androidx.compose.animation.core.Transition createChildTransitionInternal(androidx.compose.animation.core.Transition r8, T r9, T r10, java.lang.String r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1800)"
            r2 = -198307638(0xfffffffff42e10ca, float:-5.5163585E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r13, r0, r1)
        Lf:
            r0 = r13 & 14
            r0 = r0 ^ 6
            r1 = 1
            r2 = 0
            r3 = 4
            if (r0 <= r3) goto L1e
            boolean r4 = r12.changed(r8)
            if (r4 != 0) goto L22
        L1e:
            r4 = r13 & 6
            if (r4 != r3) goto L24
        L22:
            r4 = r1
            goto L25
        L24:
            r4 = r2
        L25:
            java.lang.Object r5 = r12.rememberedValue()
            if (r4 != 0) goto L33
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L58
        L33:
            androidx.compose.animation.core.Transition r5 = new androidx.compose.animation.core.Transition
            androidx.compose.animation.core.MutableTransitionState r4 = new androidx.compose.animation.core.MutableTransitionState
            r4.<init>(r9)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r8.getLabel()
            r6.append(r7)
            java.lang.String r7 = " > "
            r6.append(r7)
            r6.append(r11)
            java.lang.String r11 = r6.toString()
            r5.<init>(r4, r8, r11)
            r12.updateRememberedValue(r5)
        L58:
            androidx.compose.animation.core.Transition r5 = (androidx.compose.animation.core.Transition) r5
            if (r0 <= r3) goto L62
            boolean r11 = r12.changed(r8)
            if (r11 != 0) goto L68
        L62:
            r11 = r13 & 6
            if (r11 != r3) goto L67
            goto L68
        L67:
            r1 = r2
        L68:
            boolean r11 = r12.changed(r5)
            r11 = r11 | r1
            java.lang.Object r13 = r12.rememberedValue()
            if (r11 != 0) goto L7b
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r13 != r11) goto L8a
        L7b:
            androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1 r13 = new androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1
            r13.<init>(r2)
            r13.f$0 = r8
            r13.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r13)
        L8a:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r13, r12, r2)
            boolean r11 = r8.isSeeking()
            if (r11 == 0) goto L9d
            long r11 = r8.getLastSeekedTimeNanos$animation_core()
            r5.seek(r9, r11, r10)
            goto La3
        L9d:
            r5.updateTarget$animation_core(r10)
            r5.setSeeking$animation_core(r2)
        La3:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lac
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lac:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.createChildTransitionInternal(androidx.compose.animation.core.Transition, java.lang.Object, java.lang.Object, java.lang.String, androidx.compose.runtime.Composer, int):androidx.compose.animation.core.Transition");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S, T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.Transition.DeferredAnimation createDeferredAnimation(androidx.compose.animation.core.Transition r5, androidx.compose.animation.core.TwoWayConverter r6, java.lang.String r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r10 = r10 & 2
            if (r10 == 0) goto L6
            java.lang.String r7 = "DeferredAnimation"
        L6:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L15
            r10 = -1
            java.lang.String r0 = "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1758)"
            r1 = -1714122528(0xffffffff99d490e0, float:-2.19788E-23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r10, r0)
        L15:
            r10 = r9 & 14
            r10 = r10 ^ 6
            r0 = 1
            r1 = 0
            r2 = 4
            if (r10 <= r2) goto L24
            boolean r3 = r8.changed(r5)
            if (r3 != 0) goto L28
        L24:
            r3 = r9 & 6
            if (r3 != r2) goto L2a
        L28:
            r3 = r0
            goto L2b
        L2a:
            r3 = r1
        L2b:
            java.lang.Object r4 = r8.rememberedValue()
            if (r3 != 0) goto L39
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L41
        L39:
            androidx.compose.animation.core.Transition$DeferredAnimation r4 = new androidx.compose.animation.core.Transition$DeferredAnimation
            r4.<init>(r6, r7)
            r8.updateRememberedValue(r4)
        L41:
            androidx.compose.animation.core.Transition$DeferredAnimation r4 = (androidx.compose.animation.core.Transition.DeferredAnimation) r4
            if (r10 <= r2) goto L4b
            boolean r6 = r8.changed(r5)
            if (r6 != 0) goto L4f
        L4b:
            r6 = r9 & 6
            if (r6 != r2) goto L51
        L4f:
            r6 = r0
            goto L52
        L51:
            r6 = r1
        L52:
            boolean r7 = r8.changedInstance(r4)
            r6 = r6 | r7
            java.lang.Object r7 = r8.rememberedValue()
            if (r6 != 0) goto L65
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L74
        L65:
            androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1 r7 = new androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda1
            r7.<init>(r0)
            r7.f$0 = r5
            r7.f$1 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r7)
        L74:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.EffectsKt.DisposableEffect(r4, r7, r8, r1)
            boolean r5 = r5.isSeeking()
            if (r5 == 0) goto Lbc
            androidx.compose.animation.core.Transition$DeferredAnimation$DeferredAnimationData r5 = r4.getData$animation_core()
            if (r5 == 0) goto Lbc
            androidx.compose.animation.core.Transition r6 = androidx.compose.animation.core.Transition.this
            androidx.compose.animation.core.Transition$TransitionAnimationState r7 = r5.getAnimation()
            kotlin.jvm.functions.Function1 r8 = r5.getTargetValueByState()
            androidx.compose.animation.core.Transition$Segment r9 = r6.getSegment()
            java.lang.Object r9 = r9.getInitialState()
            java.lang.Object r8 = r8.invoke(r9)
            kotlin.jvm.functions.Function1 r9 = r5.getTargetValueByState()
            androidx.compose.animation.core.Transition$Segment r10 = r6.getSegment()
            java.lang.Object r10 = r10.getTargetState()
            java.lang.Object r9 = r9.invoke(r10)
            kotlin.jvm.functions.Function1 r5 = r5.getTransitionSpec()
            androidx.compose.animation.core.Transition$Segment r6 = r6.getSegment()
            java.lang.Object r5 = r5.invoke(r6)
            androidx.compose.animation.core.FiniteAnimationSpec r5 = (androidx.compose.animation.core.FiniteAnimationSpec) r5
            r7.updateInitialAndTargetValue$animation_core(r8, r9, r5)
        Lbc:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Lc5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.createDeferredAnimation(androidx.compose.animation.core.Transition, androidx.compose.animation.core.TwoWayConverter, java.lang.String, androidx.compose.runtime.Composer, int, int):androidx.compose.animation.core.Transition$DeferredAnimation");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S, T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.runtime.State createTransitionAnimation(androidx.compose.animation.core.Transition r16, T r17, T r18, androidx.compose.animation.core.FiniteAnimationSpec r19, androidx.compose.animation.core.TwoWayConverter r20, java.lang.String r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.createTransitionAnimation(androidx.compose.animation.core.Transition, java.lang.Object, java.lang.Object, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.TwoWayConverter, java.lang.String, androidx.compose.runtime.Composer, int):androidx.compose.runtime.State");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> androidx.compose.animation.core.Transition rememberTransition(androidx.compose.animation.core.TransitionState r4, java.lang.String r5, androidx.compose.runtime.Composer r6, int r7, int r8) {
        /*
            r8 = r8 & 2
            r0 = 0
            if (r8 == 0) goto L6
            r5 = r0
        L6:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L15
            r8 = -1
            java.lang.String r1 = "androidx.compose.animation.core.rememberTransition (Transition.kt:811)"
            r2 = 1643203617(0x61f14c21, float:5.5639387E20)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r7, r8, r1)
        L15:
            r8 = r7 & 14
            r8 = r8 ^ 6
            r1 = 4
            r2 = 0
            if (r8 <= r1) goto L23
            boolean r8 = r6.changed(r4)
            if (r8 != 0) goto L27
        L23:
            r7 = r7 & 6
            if (r7 != r1) goto L29
        L27:
            r7 = 1
            goto L2a
        L29:
            r7 = r2
        L2a:
            java.lang.Object r8 = r6.rememberedValue()
            if (r7 != 0) goto L38
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L54
        L38:
            androidx.compose.runtime.snapshots.Snapshot$Companion r7 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r8 = r7.getCurrentThreadSnapshot()
            if (r8 == 0) goto L44
            kotlin.jvm.functions.Function1 r0 = r8.getReadObserver()
        L44:
            androidx.compose.runtime.snapshots.Snapshot r1 = r7.makeCurrentNonObservable(r8)
            androidx.compose.animation.core.Transition r3 = new androidx.compose.animation.core.Transition     // Catch: java.lang.Throwable -> L94
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L94
            r7.restoreNonObservable(r8, r1, r0)
            r6.updateRememberedValue(r3)
            r8 = r3
        L54:
            androidx.compose.animation.core.Transition r8 = (androidx.compose.animation.core.Transition) r8
            r5 = -1356604288(0xffffffffaf23dc80, float:-1.4903101E-10)
            r6.startReplaceGroup(r5)
            java.lang.Object r4 = r4.getTargetState()
            r8.animateTo$animation_core(r4, r6, r2)
            r6.endReplaceGroup()
            boolean r4 = r6.changed(r8)
            java.lang.Object r5 = r6.rememberedValue()
            if (r4 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L85
        L78:
            androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda0 r5 = new androidx.compose.animation.core.TransitionKt$$ExternalSyntheticLambda0
            r5.<init>(r2)
            r5.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r5)
        L85:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.EffectsKt.DisposableEffect(r8, r5, r6, r2)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L93
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L93:
            return r8
        L94:
            r4 = move-exception
            r7.restoreNonObservable(r8, r1, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.TransitionKt.rememberTransition(androidx.compose.animation.core.TransitionState, java.lang.String, androidx.compose.runtime.Composer, int, int):androidx.compose.animation.core.Transition");
    }

    public static final <T> Transition updateTransition(T t, String str, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2029166765, i, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:87)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new Transition(t, str);
            composer.updateRememberedValue(objRememberedValue);
        }
        Transition transition = (Transition) objRememberedValue;
        transition.animateTo$animation_core(t, composer, (i & 8) | 48 | (i & 14));
        Object objRememberedValue2 = composer.rememberedValue();
        Object obj = objRememberedValue2;
        if (objRememberedValue2 == companion.getEmpty()) {
            TransitionKt$$ExternalSyntheticLambda0 transitionKt$$ExternalSyntheticLambda0 = new TransitionKt$$ExternalSyntheticLambda0(1);
            transitionKt$$ExternalSyntheticLambda0.f$0 = transition;
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(transitionKt$$ExternalSyntheticLambda0);
            obj = transitionKt$$ExternalSyntheticLambda0;
        }
        EffectsKt.DisposableEffect(transition, (Function1) obj, composer, 54);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transition;
    }

    @Deprecated
    public static final <T> Transition updateTransition(MutableTransitionState mutableTransitionState, String str, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(882913843, i, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:883)");
        }
        Transition transitionRememberTransition = rememberTransition(mutableTransitionState, str, composer, i & 126, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transitionRememberTransition;
    }
}

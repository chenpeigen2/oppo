package androidx.compose.material3.internal;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MotionSchemeKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldLabelPosition;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.material3.tokens.SmallIconButtonTokens;
import androidx.compose.material3.tokens.TypeScaleTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.wm.shell.transition.Transitions;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldImplKt {
    public static final String ContainerId = "Container";
    public static final String LabelId = "Label";
    public static final String LeadingId = "Leading";
    public static final String PlaceholderId = "Hint";
    public static final String PrefixId = "Prefix";
    public static final String SuffixId = "Suffix";
    public static final String SupportingId = "Supporting";
    public static final String TextFieldId = "TextField";
    public static final String TrailingId = "Trailing";
    public static final float TextFieldPadding = Dp.m4514constructorimpl(16.0f);
    public static final float AboveLabelHorizontalPadding = Dp.m4514constructorimpl(4.0f);
    public static final float AboveLabelBottomPadding = Dp.m4514constructorimpl(4.0f);
    public static final float SupportingTopPadding = Dp.m4514constructorimpl(4.0f);
    public static final float PrefixSuffixTextPadding = Dp.m4514constructorimpl(2.0f);
    public static final float MinTextLineHeight = Dp.m4514constructorimpl(24.0f);
    public static final float MinFocusedLabelLineHeight = Dp.m4514constructorimpl(16.0f);
    public static final float MinSupportingTextLineHeight = Dp.m4514constructorimpl(16.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TextFieldType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                TextFieldType textFieldType = TextFieldType.Filled;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[InputPhase.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                InputPhase inputPhase = InputPhase.Focused;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                InputPhase inputPhase2 = InputPhase.Focused;
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x099c  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0a70  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CommonDecorationBox(androidx.compose.material3.internal.TextFieldType r36, java.lang.CharSequence r37, kotlin.jvm.functions.Function2 r38, androidx.compose.material3.TextFieldLabelPosition r39, kotlin.jvm.functions.Function3 r40, kotlin.jvm.functions.Function2 r41, kotlin.jvm.functions.Function2 r42, kotlin.jvm.functions.Function2 r43, kotlin.jvm.functions.Function2 r44, kotlin.jvm.functions.Function2 r45, kotlin.jvm.functions.Function2 r46, boolean r47, boolean r48, boolean r49, androidx.compose.foundation.interaction.InteractionSource r50, androidx.compose.foundation.layout.PaddingValues r51, androidx.compose.material3.TextFieldColors r52, kotlin.jvm.functions.Function2 r53, androidx.compose.runtime.Composer r54, int r55, int r56) {
        /*
            Method dump skipped, instructions count: 2998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.TextFieldImplKt.CommonDecorationBox(androidx.compose.material3.internal.TextFieldType, java.lang.CharSequence, kotlin.jvm.functions.Function2, androidx.compose.material3.TextFieldLabelPosition, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.foundation.layout.PaddingValues, androidx.compose.material3.TextFieldColors, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void DecoratedLabel(State state, TextFieldColors textFieldColors, boolean z, boolean z2, boolean z3, boolean z4, Transition transition, TextStyle textStyle, TextStyle textStyle2, Function3 function3, Composer composer, int i) {
        Function3 function32;
        int i2;
        TextFieldImplKt$DecoratedLabel$labelScope$1$1 textFieldImplKt$DecoratedLabel$labelScope$1$1;
        int i3;
        int i4;
        State state2;
        int i5;
        FiniteAnimationSpec finiteAnimationSpec;
        Object objM;
        TextFieldImplKt$DecoratedLabel$labelScope$1$1 textFieldImplKt$DecoratedLabel$labelScope$1$12;
        TwoWayConverter twoWayConverter;
        int[] iArr;
        int i6;
        Object objM2;
        Color color;
        int i7;
        int i8;
        Function1 readObserver;
        TextStyle textStyle3 = textStyle;
        Composer composerStartRestartGroup = composer.startRestartGroup(376119213);
        int i9 = i | (composerStartRestartGroup.changed(state) ? 4 : 2) | (composerStartRestartGroup.changed(textFieldColors) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changed(z2) ? 2048 : 1024) | (composerStartRestartGroup.changed(z3) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changed(z4) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) | (composerStartRestartGroup.changed(transition) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) | (composerStartRestartGroup.changed(textStyle3) ? 8388608 : 4194304) | (composerStartRestartGroup.changed(textStyle2) ? 67108864 : 33554432) | (composerStartRestartGroup.changedInstance(function3) ? 536870912 : 268435456);
        if (composerStartRestartGroup.shouldExecute((306783379 & i9) != 306783378, i9 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(376119213, i9, -1, "androidx.compose.material3.internal.DecoratedLabel (TextFieldImpl.kt:304)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                TextFieldImplKt$DecoratedLabel$labelScope$1$1 textFieldImplKt$DecoratedLabel$labelScope$1$13 = new TextFieldImplKt$DecoratedLabel$labelScope$1$1();
                textFieldImplKt$DecoratedLabel$labelScope$1$13.$labelProgress = state;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(textFieldImplKt$DecoratedLabel$labelScope$1$13);
                obj = textFieldImplKt$DecoratedLabel$labelScope$1$13;
            }
            TextFieldImplKt$DecoratedLabel$labelScope$1$1 textFieldImplKt$DecoratedLabel$labelScope$1$14 = (TextFieldImplKt$DecoratedLabel$labelScope$1$1) obj;
            long j = !z ? textFieldColors.disabledLabelColor : z2 ? textFieldColors.errorLabelColor : z3 ? textFieldColors.focusedLabelColor : textFieldColors.unfocusedLabelColor;
            if (z4) {
                composerStartRestartGroup.startReplaceGroup(-601510006);
                long jM4235getColor0d7_KjU = textStyle.m4235getColor0d7_KjU();
                if (z4 && jM4235getColor0d7_KjU == 16) {
                    jM4235getColor0d7_KjU = j;
                }
                long jM4235getColor0d7_KjU2 = textStyle2.m4235getColor0d7_KjU();
                if (z4 && jM4235getColor0d7_KjU2 == 16) {
                    jM4235getColor0d7_KjU2 = j;
                }
                int i10 = (i9 >> 18) & 14;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-182681442, i10, -1, "androidx.compose.material3.internal.labelTextStyleColor (TextFieldImpl.kt:459)");
                }
                FiniteAnimationSpec finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6);
                int i11 = i10 | 384;
                InputPhase inputPhase = (InputPhase) transition.getTargetState();
                composerStartRestartGroup.startReplaceGroup(-759924327);
                if (ComposerKt.isTraceInProgress()) {
                    textFieldImplKt$DecoratedLabel$labelScope$1$12 = textFieldImplKt$DecoratedLabel$labelScope$1$14;
                    i3 = i9;
                    ComposerKt.traceEventStart(-759924327, 0, -1, "androidx.compose.material3.internal.labelTextStyleColor.<anonymous> (TextFieldImpl.kt:462)");
                } else {
                    textFieldImplKt$DecoratedLabel$labelScope$1$12 = textFieldImplKt$DecoratedLabel$labelScope$1$14;
                    i3 = i9;
                }
                int[] iArr2 = WhenMappings.$EnumSwitchMapping$1;
                long j2 = iArr2[inputPhase.ordinal()] == 1 ? jM4235getColor0d7_KjU : jM4235getColor0d7_KjU2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composerStartRestartGroup.endReplaceGroup();
                ColorSpace colorSpaceM3000getColorSpaceimpl = Color.m3000getColorSpaceimpl(j2);
                boolean zChanged = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                TwoWayConverter twoWayConverter2 = (TwoWayConverter) objRememberedValue2;
                int i12 = (i11 & 14) | 3072;
                if (transition.isSeeking()) {
                    twoWayConverter = twoWayConverter2;
                    iArr = iArr2;
                    i6 = i12;
                    objM2 = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transition);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1666573488);
                    boolean z5 = (((i12 & 14) ^ 6) > 4 && composerStartRestartGroup.changed(transition)) || (i12 & 6) == 4;
                    objM2 = composerStartRestartGroup.rememberedValue();
                    if (z5 || objM2 == companion.getEmpty()) {
                        Snapshot.Companion companion2 = Snapshot.Companion;
                        Snapshot currentThreadSnapshot = companion2.getCurrentThreadSnapshot();
                        if (currentThreadSnapshot != null) {
                            twoWayConverter = twoWayConverter2;
                            readObserver = currentThreadSnapshot.getReadObserver();
                        } else {
                            twoWayConverter = twoWayConverter2;
                            readObserver = null;
                        }
                        iArr = iArr2;
                        Snapshot snapshotMakeCurrentNonObservable = companion2.makeCurrentNonObservable(currentThreadSnapshot);
                        i6 = i12;
                        try {
                            Object currentState = transition.getCurrentState();
                            companion2.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                            composerStartRestartGroup.updateRememberedValue(currentState);
                            objM2 = currentState;
                        } catch (Throwable th) {
                            companion2.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                            throw th;
                        }
                    } else {
                        twoWayConverter = twoWayConverter2;
                        iArr = iArr2;
                        i6 = i12;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                InputPhase inputPhase2 = (InputPhase) objM2;
                composerStartRestartGroup.startReplaceGroup(-759924327);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-759924327, 0, -1, "androidx.compose.material3.internal.labelTextStyleColor.<anonymous> (TextFieldImpl.kt:462)");
                }
                long j3 = iArr[inputPhase2.ordinal()] == 1 ? jM4235getColor0d7_KjU : jM4235getColor0d7_KjU2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composerStartRestartGroup.endReplaceGroup();
                Color colorM2994boximpl = Color.m2994boximpl(j3);
                int i13 = i6 & 14;
                int i14 = i13 ^ 6;
                boolean z6 = (i14 > 4 && composerStartRestartGroup.changed(transition)) || (i6 & 6) == 4;
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z6 || objRememberedValue3 == companion.getEmpty()) {
                    TextFieldImplKt$affixOpacity$$inlined$animateFloat$1 textFieldImplKt$affixOpacity$$inlined$animateFloat$1 = new TextFieldImplKt$affixOpacity$$inlined$animateFloat$1(6);
                    textFieldImplKt$affixOpacity$$inlined$animateFloat$1.$this_animateValue = transition;
                    VarHandle.storeStoreFence();
                    objRememberedValue3 = SnapshotStateKt.derivedStateOf(textFieldImplKt$affixOpacity$$inlined$animateFloat$1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                InputPhase inputPhase3 = (InputPhase) ((State) objRememberedValue3).getValue();
                composerStartRestartGroup.startReplaceGroup(-759924327);
                if (ComposerKt.isTraceInProgress()) {
                    color = colorM2994boximpl;
                    i7 = i13;
                    ComposerKt.traceEventStart(-759924327, 0, -1, "androidx.compose.material3.internal.labelTextStyleColor.<anonymous> (TextFieldImpl.kt:462)");
                } else {
                    color = colorM2994boximpl;
                    i7 = i13;
                }
                if (iArr[inputPhase3.ordinal()] != 1) {
                    jM4235getColor0d7_KjU = jM4235getColor0d7_KjU2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composerStartRestartGroup.endReplaceGroup();
                Color colorM2994boximpl2 = Color.m2994boximpl(jM4235getColor0d7_KjU);
                boolean z7 = (i14 > 4 && composerStartRestartGroup.changed(transition)) || (i6 & 6) == 4;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z7 || objRememberedValue4 == companion.getEmpty()) {
                    TextFieldImplKt$affixOpacity$$inlined$animateFloat$1 textFieldImplKt$affixOpacity$$inlined$animateFloat$12 = new TextFieldImplKt$affixOpacity$$inlined$animateFloat$1(7);
                    textFieldImplKt$affixOpacity$$inlined$animateFloat$12.$this_animateValue = transition;
                    VarHandle.storeStoreFence();
                    objRememberedValue4 = SnapshotStateKt.derivedStateOf(textFieldImplKt$affixOpacity$$inlined$animateFloat$12);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.startReplaceGroup(1730286052);
                if (ComposerKt.isTraceInProgress()) {
                    i8 = -1;
                    ComposerKt.traceEventStart(1730286052, 0, -1, "androidx.compose.material3.internal.labelTextStyleColor.<anonymous> (TextFieldImpl.kt:461)");
                } else {
                    i8 = -1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composerStartRestartGroup.endReplaceGroup();
                i4 = i8;
                textFieldImplKt$DecoratedLabel$labelScope$1$1 = textFieldImplKt$DecoratedLabel$labelScope$1$12;
                State stateCreateTransitionAnimation = TransitionKt.createTransitionAnimation(transition, color, colorM2994boximpl2, finiteAnimationSpecValue, twoWayConverter, "LabelTextStyleColor", composerStartRestartGroup, i7 | 196608);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composerStartRestartGroup.endReplaceGroup();
                state2 = stateCreateTransitionAnimation;
            } else {
                textFieldImplKt$DecoratedLabel$labelScope$1$1 = textFieldImplKt$DecoratedLabel$labelScope$1$14;
                i3 = i9;
                i4 = -1;
                composerStartRestartGroup.startReplaceGroup(-601031335);
                composerStartRestartGroup.endReplaceGroup();
                state2 = null;
            }
            int i15 = (i3 >> 18) & 14;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1365844622, i15, i4, "androidx.compose.material3.internal.labelContentColor (TextFieldImpl.kt:470)");
            }
            FiniteAnimationSpec finiteAnimationSpecValue2 = MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6);
            int i16 = i15 | 384;
            composerStartRestartGroup.startReplaceGroup(1139343725);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1139343725, 0, i4, "androidx.compose.material3.internal.labelContentColor.<anonymous> (TextFieldImpl.kt:476)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            ColorSpace colorSpaceM3000getColorSpaceimpl2 = Color.m3000getColorSpaceimpl(j);
            boolean zChanged2 = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl2);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            TwoWayConverter twoWayConverter3 = (TwoWayConverter) objRememberedValue5;
            int i17 = (i16 & 14) | 3072;
            if (transition.isSeeking()) {
                i5 = i17;
                finiteAnimationSpec = finiteAnimationSpecValue2;
                objM = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transition);
            } else {
                composerStartRestartGroup.startReplaceGroup(1666573488);
                boolean z8 = (((i17 & 14) ^ 6) > 4 && composerStartRestartGroup.changed(transition)) || (i17 & 6) == 4;
                objM = composerStartRestartGroup.rememberedValue();
                if (z8 || objM == companion.getEmpty()) {
                    Snapshot.Companion companion3 = Snapshot.Companion;
                    Snapshot currentThreadSnapshot2 = companion3.getCurrentThreadSnapshot();
                    Function1 readObserver2 = currentThreadSnapshot2 != null ? currentThreadSnapshot2.getReadObserver() : null;
                    i5 = i17;
                    Snapshot snapshotMakeCurrentNonObservable2 = companion3.makeCurrentNonObservable(currentThreadSnapshot2);
                    finiteAnimationSpec = finiteAnimationSpecValue2;
                    try {
                        Object currentState2 = transition.getCurrentState();
                        companion3.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                        composerStartRestartGroup.updateRememberedValue(currentState2);
                        objM = currentState2;
                    } catch (Throwable th2) {
                        companion3.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                        throw th2;
                    }
                } else {
                    i5 = i17;
                    finiteAnimationSpec = finiteAnimationSpecValue2;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.startReplaceGroup(1139343725);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1139343725, 0, -1, "androidx.compose.material3.internal.labelContentColor.<anonymous> (TextFieldImpl.kt:476)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl3 = Color.m2994boximpl(j);
            int i18 = i5 & 14;
            int i19 = i18 ^ 6;
            boolean z9 = (i19 > 4 && composerStartRestartGroup.changed(transition)) || (i5 & 6) == 4;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z9 || objRememberedValue6 == companion.getEmpty()) {
                TextFieldImplKt$affixOpacity$$inlined$animateFloat$1 textFieldImplKt$affixOpacity$$inlined$animateFloat$13 = new TextFieldImplKt$affixOpacity$$inlined$animateFloat$1(2);
                textFieldImplKt$affixOpacity$$inlined$animateFloat$13.$this_animateValue = transition;
                VarHandle.storeStoreFence();
                objRememberedValue6 = SnapshotStateKt.derivedStateOf(textFieldImplKt$affixOpacity$$inlined$animateFloat$13);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.startReplaceGroup(1139343725);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1139343725, 0, -1, "androidx.compose.material3.internal.labelContentColor.<anonymous> (TextFieldImpl.kt:476)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl4 = Color.m2994boximpl(j);
            boolean z10 = (i19 > 4 && composerStartRestartGroup.changed(transition)) || (i5 & 6) == 4;
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z10 || objRememberedValue7 == companion.getEmpty()) {
                TextFieldImplKt$affixOpacity$$inlined$animateFloat$1 textFieldImplKt$affixOpacity$$inlined$animateFloat$14 = new TextFieldImplKt$affixOpacity$$inlined$animateFloat$1(3);
                textFieldImplKt$affixOpacity$$inlined$animateFloat$14.$this_animateValue = transition;
                VarHandle.storeStoreFence();
                objRememberedValue7 = SnapshotStateKt.derivedStateOf(textFieldImplKt$affixOpacity$$inlined$animateFloat$14);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.startReplaceGroup(-1207102280);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1207102280, 0, -1, "androidx.compose.material3.internal.labelContentColor.<anonymous> (TextFieldImpl.kt:474)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCreateTransitionAnimation2 = TransitionKt.createTransitionAnimation(transition, colorM2994boximpl3, colorM2994boximpl4, finiteAnimationSpec, twoWayConverter3, "LabelContentColor", composerStartRestartGroup, i18 | 196608);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            textStyle3 = textStyle;
            TextStyle textStyleLerp = TextStyleKt.lerp(textStyle2, textStyle3, state != null ? ((Number) state.getValue()).floatValue() : 1.0f);
            if (z4) {
                state2.getClass();
                textStyleLerp = textStyleLerp.m4232copyp1EtxEg((16645977 & 1) != 0 ? textStyleLerp.spanStyle.m4189getColor0d7_KjU() : ((Color) state2.getValue()).value, (16645977 & 2) != 0 ? textStyleLerp.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? textStyleLerp.spanStyle.getFontWeight() : null, textStyleLerp.spanStyle.m4191getFontStyle4Lr2A7w(), textStyleLerp.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? textStyleLerp.spanStyle.getFontFamily() : null, textStyleLerp.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? textStyleLerp.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, textStyleLerp.spanStyle.m4188getBaselineShift5SSeXJ0(), textStyleLerp.spanStyle.getTextGeometricTransform(), textStyleLerp.spanStyle.getLocaleList(), textStyleLerp.spanStyle.m4187getBackground0d7_KjU(), textStyleLerp.spanStyle.getTextDecoration(), textStyleLerp.spanStyle.getShadow(), textStyleLerp.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? textStyleLerp.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? textStyleLerp.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? textStyleLerp.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, textStyleLerp.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? textStyleLerp.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? textStyleLerp.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? textStyleLerp.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? textStyleLerp.paragraphStyle.m4156getHyphensvmbZdU8() : 0, textStyleLerp.paragraphStyle.getTextMotion());
            }
            long j4 = ((Color) stateCreateTransitionAnimation2.getValue()).value;
            TextFieldImplKt$$ExternalSyntheticLambda21 textFieldImplKt$$ExternalSyntheticLambda21 = new TextFieldImplKt$$ExternalSyntheticLambda21();
            function32 = function3;
            textFieldImplKt$$ExternalSyntheticLambda21.f$0 = function32;
            textFieldImplKt$$ExternalSyntheticLambda21.f$1 = textFieldImplKt$DecoratedLabel$labelScope$1$1;
            VarHandle.storeStoreFence();
            i2 = 1;
            m1940Decoration3JVO9M(j4, textStyleLerp, ComposableLambdaKt.rememberComposableLambda(57043598, true, textFieldImplKt$$ExternalSyntheticLambda21, composerStartRestartGroup, 54), composerStartRestartGroup, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function32 = function3;
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TextFieldImplKt$$ExternalSyntheticLambda1 textFieldImplKt$$ExternalSyntheticLambda1 = new TextFieldImplKt$$ExternalSyntheticLambda1(i2);
            textFieldImplKt$$ExternalSyntheticLambda1.f$0 = state;
            textFieldImplKt$$ExternalSyntheticLambda1.f$1 = textFieldColors;
            textFieldImplKt$$ExternalSyntheticLambda1.f$2 = z;
            textFieldImplKt$$ExternalSyntheticLambda1.f$3 = z2;
            textFieldImplKt$$ExternalSyntheticLambda1.f$4 = z3;
            textFieldImplKt$$ExternalSyntheticLambda1.f$5 = z4;
            textFieldImplKt$$ExternalSyntheticLambda1.f$6 = transition;
            textFieldImplKt$$ExternalSyntheticLambda1.f$7 = textStyle3;
            textFieldImplKt$$ExternalSyntheticLambda1.f$8 = textStyle2;
            textFieldImplKt$$ExternalSyntheticLambda1.f$9 = function32;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textFieldImplKt$$ExternalSyntheticLambda1);
        }
    }

    /* renamed from: Decoration-3J-VO9M, reason: not valid java name */
    public static final void m1940Decoration3JVO9M(long j, TextStyle textStyle, Function2 function2, Composer composer, int i) {
        long j2;
        TextStyle textStyle2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(396611577);
        int i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i | (composerStartRestartGroup.changed(textStyle) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(396611577, i2, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:362)");
            }
            j2 = j;
            textStyle2 = textStyle;
            function22 = function2;
            ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j2, textStyle2, function22, composerStartRestartGroup, i2 & Transitions.TRANSIT_END_RECENTS_TRANSITION);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            textStyle2 = textStyle;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TextFieldImplKt$$ExternalSyntheticLambda24 textFieldImplKt$$ExternalSyntheticLambda24 = new TextFieldImplKt$$ExternalSyntheticLambda24();
            textFieldImplKt$$ExternalSyntheticLambda24.f$0 = j2;
            textFieldImplKt$$ExternalSyntheticLambda24.f$1 = textStyle2;
            textFieldImplKt$$ExternalSyntheticLambda24.f$2 = function22;
            textFieldImplKt$$ExternalSyntheticLambda24.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textFieldImplKt$$ExternalSyntheticLambda24);
        }
    }

    /* renamed from: Decoration-Iv8Zu3U, reason: not valid java name */
    public static final void m1941DecorationIv8Zu3U(long j, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(590397809);
        int i2 = i | (composerStartRestartGroup.changed(j) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function2) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(590397809, i2, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:367)");
            }
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(j)), function2, composerStartRestartGroup, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TextFieldImplKt$$ExternalSyntheticLambda13 textFieldImplKt$$ExternalSyntheticLambda13 = new TextFieldImplKt$$ExternalSyntheticLambda13(2);
            textFieldImplKt$$ExternalSyntheticLambda13.f$0 = j;
            textFieldImplKt$$ExternalSyntheticLambda13.f$1 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textFieldImplKt$$ExternalSyntheticLambda13);
        }
    }

    public static final Modifier defaultErrorSemantics(Modifier modifier, boolean z, String str) {
        if (!z) {
            return modifier;
        }
        TextFieldImplKt$$ExternalSyntheticLambda18 textFieldImplKt$$ExternalSyntheticLambda18 = new TextFieldImplKt$$ExternalSyntheticLambda18(0);
        textFieldImplKt$$ExternalSyntheticLambda18.f$0 = str;
        VarHandle.storeStoreFence();
        return SemanticsModifierKt.semantics(modifier, false, textFieldImplKt$$ExternalSyntheticLambda18);
    }

    public static final float getAboveLabelBottomPadding() {
        return AboveLabelBottomPadding;
    }

    public static final float getAboveLabelHorizontalPadding() {
        return AboveLabelHorizontalPadding;
    }

    public static final Alignment.Horizontal getExpandedAlignment(TextFieldLabelPosition textFieldLabelPosition) {
        if (textFieldLabelPosition instanceof TextFieldLabelPosition.Above) {
            return ((TextFieldLabelPosition.Above) textFieldLabelPosition).getAlignment();
        }
        if (textFieldLabelPosition instanceof TextFieldLabelPosition.Attached) {
            return ((TextFieldLabelPosition.Attached) textFieldLabelPosition).getExpandedAlignment();
        }
        Gson$$ExternalSyntheticBUOutline0.m(textFieldLabelPosition, "Unknown position: ");
        return null;
    }

    public static final float getMinFocusedLabelLineHeight() {
        return MinFocusedLabelLineHeight;
    }

    public static final float getMinSupportingTextLineHeight() {
        return MinSupportingTextLineHeight;
    }

    public static final float getMinTextLineHeight() {
        return MinTextLineHeight;
    }

    public static final Alignment.Horizontal getMinimizedAlignment(TextFieldLabelPosition textFieldLabelPosition) {
        if (textFieldLabelPosition instanceof TextFieldLabelPosition.Above) {
            return ((TextFieldLabelPosition.Above) textFieldLabelPosition).getAlignment();
        }
        if (textFieldLabelPosition instanceof TextFieldLabelPosition.Attached) {
            return ((TextFieldLabelPosition.Attached) textFieldLabelPosition).getMinimizedAlignment();
        }
        Gson$$ExternalSyntheticBUOutline0.m(textFieldLabelPosition, "Unknown position: ");
        return null;
    }

    public static final float getPrefixSuffixTextPadding() {
        return PrefixSuffixTextPadding;
    }

    public static final float getSupportingTopPadding() {
        return SupportingTopPadding;
    }

    public static final float getTextFieldPadding() {
        return TextFieldPadding;
    }

    public static final float minimizedLabelHalfHeight(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1251545215, i, -1, "androidx.compose.material3.internal.minimizedLabelHalfHeight (TextFieldImpl.kt:512)");
        }
        long jM4244getLineHeightXSAIIZE = MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall().m4244getLineHeightXSAIIZE();
        long jM2489getBodySmallLineHeightXSAIIZE = TypeScaleTokens.INSTANCE.m2489getBodySmallLineHeightXSAIIZE();
        if ((1095216660480L & jM4244getLineHeightXSAIIZE) != 4294967296L) {
            jM4244getLineHeightXSAIIZE = jM2489getBodySmallLineHeightXSAIIZE;
        }
        float fM4514constructorimpl = Dp.m4514constructorimpl(((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo234toDpGaN1DYA(jM4244getLineHeightXSAIIZE) / 2.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fM4514constructorimpl;
    }

    public static final Modifier textFieldBackground(Modifier modifier, ColorProducer colorProducer, Shape shape) {
        TextFieldImplKt$$ExternalSyntheticLambda19 textFieldImplKt$$ExternalSyntheticLambda19 = new TextFieldImplKt$$ExternalSyntheticLambda19(0);
        textFieldImplKt$$ExternalSyntheticLambda19.f$0 = shape;
        textFieldImplKt$$ExternalSyntheticLambda19.f$1 = colorProducer;
        VarHandle.storeStoreFence();
        return DrawModifierKt.drawWithCache(modifier, textFieldImplKt$$ExternalSyntheticLambda19);
    }

    public static final float textFieldHorizontalIconPadding(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1986450462, i, -1, "androidx.compose.material3.internal.textFieldHorizontalIconPadding (TextFieldImpl.kt:505)");
        }
        float fM4514constructorimpl = ((Dp) composer.consume(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize())).value;
        if (Float.isNaN(fM4514constructorimpl)) {
            fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
        }
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(Dp.m4514constructorimpl(fM4514constructorimpl - SmallIconButtonTokens.INSTANCE.m2445getIconSizeD9Ej5fM()) / 2.0f);
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(0.0f);
        if (fM4514constructorimpl2 < fM4514constructorimpl3) {
            fM4514constructorimpl2 = fM4514constructorimpl3;
        }
        float fM4514constructorimpl4 = Dp.m4514constructorimpl(fM4514constructorimpl2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fM4514constructorimpl4;
    }

    public static final Modifier textFieldLabelMinHeight(Modifier modifier, Function0 function0) {
        TextFieldImplKt$$ExternalSyntheticLambda17 textFieldImplKt$$ExternalSyntheticLambda17 = new TextFieldImplKt$$ExternalSyntheticLambda17();
        textFieldImplKt$$ExternalSyntheticLambda17.f$0 = function0;
        VarHandle.storeStoreFence();
        return LayoutModifierKt.layout(modifier, textFieldImplKt$$ExternalSyntheticLambda17);
    }
}

package com.android.systemui.volume.dialog.sliders.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.systemui.lifecycle.SnapshotViewBindingKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.volume.dialog.sliders.ui.compose.Contents;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class VolumeDialogSliderTrackKt {
    /* JADX WARN: Removed duplicated region for block: B:106:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /* renamed from: SliderTrack-q58E_xs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6926SliderTrackq58E_xs(androidx.compose.material3.SliderState r33, boolean r34, androidx.compose.ui.Modifier r35, androidx.compose.material3.SliderColors r36, float r37, float r38, float r39, float r40, boolean r41, kotlin.jvm.functions.Function4 r42, kotlin.jvm.functions.Function4 r43, kotlin.jvm.functions.Function4 r44, kotlin.jvm.functions.Function4 r45, androidx.compose.runtime.Composer r46, int r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.compose.VolumeDialogSliderTrackKt.m6926SliderTrackq58E_xs(androidx.compose.material3.SliderState, boolean, androidx.compose.ui.Modifier, androidx.compose.material3.SliderColors, float, float, float, float, boolean, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function4, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public static final void TrackIcon(Function4 function4, boolean z, Contents contents, TrackMeasurePolicy trackMeasurePolicy, SliderColors sliderColors, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        long jM1599getActiveTickColor0d7_KjU;
        Composer composerStartRestartGroup = composer.startRestartGroup(1469436747);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function4) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(contents) : composerStartRestartGroup.changedInstance(contents) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(trackMeasurePolicy) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(sliderColors) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        int i3 = i2 | 196608;
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1469436747, i3, -1, "com.android.systemui.volume.dialog.sliders.ui.compose.TrackIcon (VolumeDialogSliderTrack.kt:140)");
            }
            if (function4 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    VolumeDialogSliderTrackKt$$ExternalSyntheticLambda1 volumeDialogSliderTrackKt$$ExternalSyntheticLambda1 = new VolumeDialogSliderTrackKt$$ExternalSyntheticLambda1(0);
                    volumeDialogSliderTrackKt$$ExternalSyntheticLambda1.f$0 = function4;
                    volumeDialogSliderTrackKt$$ExternalSyntheticLambda1.f$1 = z;
                    volumeDialogSliderTrackKt$$ExternalSyntheticLambda1.f$2 = contents;
                    volumeDialogSliderTrackKt$$ExternalSyntheticLambda1.f$3 = trackMeasurePolicy;
                    volumeDialogSliderTrackKt$$ExternalSyntheticLambda1.f$4 = sliderColors;
                    volumeDialogSliderTrackKt$$ExternalSyntheticLambda1.f$5 = modifier2;
                    volumeDialogSliderTrackKt$$ExternalSyntheticLambda1.f$6 = i;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(volumeDialogSliderTrackKt$$ExternalSyntheticLambda1);
                    return;
                }
                return;
            }
            if (contents instanceof Contents.Inactive) {
                jM1599getActiveTickColor0d7_KjU = z ? sliderColors.m1606getInactiveTickColor0d7_KjU() : sliderColors.m1603getDisabledInactiveTickColor0d7_KjU();
            } else {
                if (!(contents instanceof Contents.Active)) {
                    if (contents instanceof Contents.Track) {
                        SnapshotViewBindingKt$$ExternalSyntheticBUOutline0.m(contents, " is unsupported by the TrackIcon");
                        return;
                    } else {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return;
                    }
                }
                jM1599getActiveTickColor0d7_KjU = z ? sliderColors.m1599getActiveTickColor0d7_KjU() : sliderColors.m1601getDisabledActiveTickColor0d7_KjU();
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(LayoutIdKt.layoutId(modifier2, contents), 0.0f, 1, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (trackMeasurePolicy.isVisible(contents) != null) {
                composerStartRestartGroup.startReplaceGroup(-1982322578);
                ProvidedValue providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(jM1599getActiveTickColor0d7_KjU));
                VolumeDialogSliderTrackKt$$ExternalSyntheticLambda2 volumeDialogSliderTrackKt$$ExternalSyntheticLambda2 = new VolumeDialogSliderTrackKt$$ExternalSyntheticLambda2();
                volumeDialogSliderTrackKt$$ExternalSyntheticLambda2.f$0 = function4;
                volumeDialogSliderTrackKt$$ExternalSyntheticLambda2.f$1 = boxScopeInstance;
                volumeDialogSliderTrackKt$$ExternalSyntheticLambda2.f$2 = trackMeasurePolicy;
                VarHandle.storeStoreFence();
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1290978806, true, volumeDialogSliderTrackKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1988775011);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            VolumeDialogSliderTrackKt$$ExternalSyntheticLambda1 volumeDialogSliderTrackKt$$ExternalSyntheticLambda12 = new VolumeDialogSliderTrackKt$$ExternalSyntheticLambda1(1);
            volumeDialogSliderTrackKt$$ExternalSyntheticLambda12.f$0 = function4;
            volumeDialogSliderTrackKt$$ExternalSyntheticLambda12.f$1 = z;
            volumeDialogSliderTrackKt$$ExternalSyntheticLambda12.f$2 = contents;
            volumeDialogSliderTrackKt$$ExternalSyntheticLambda12.f$3 = trackMeasurePolicy;
            volumeDialogSliderTrackKt$$ExternalSyntheticLambda12.f$4 = sliderColors;
            volumeDialogSliderTrackKt$$ExternalSyntheticLambda12.f$5 = modifier2;
            volumeDialogSliderTrackKt$$ExternalSyntheticLambda12.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(volumeDialogSliderTrackKt$$ExternalSyntheticLambda12);
        }
    }
}

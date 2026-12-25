package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ResizeableItemFrameKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final SpringSpec MedLowBounceSpring = AnimationSpecKt.spring$default(0.7f, 400.0f, null, 4);
    private static final SpringSpec MedLowNoBounceSpring = AnimationSpecKt.spring$default(1.0f, 400.0f, null, 4);
    private static final SpringSpec NoBounceFastSpring = AnimationSpecKt.spring$default(1.0f, 10000.0f, null, 4);
    private static final SpringSpec HighStiffnessSpring = AnimationSpecKt.spring$default(1.0f, 10000.0f, null, 4);
    private static final SpringSpec HandleFadeSpring = AnimationSpecKt.spring$default(1.0f, 1500.0f, null, 4);
    private static final SpringSpec HandleScaleSpring = AnimationSpecKt.spring$default(0.5f, 1500.0f, null, 4);

    /* JADX WARN: Removed duplicated region for block: B:79:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AccessibilityButtons(androidx.compose.foundation.layout.BoxScope r24, com.android.systemui.communal.ui.viewmodel.ResizeHandle r25, boolean r26, boolean r27, boolean r28, kotlin.jvm.functions.Function0 r29, kotlin.jvm.functions.Function0 r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt.AccessibilityButtons(androidx.compose.foundation.layout.BoxScope, com.android.systemui.communal.ui.viewmodel.ResizeHandle, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void AccessibilityResizeButtonWrapper(boolean z, ImageVector imageVector, String str, Function0 function0, boolean z2, Composer composer, int i) {
        boolean z3;
        ImageVector imageVector2;
        String str2;
        Function0 function02;
        boolean z4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-400805683);
        int i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i | (composerStartRestartGroup.changed(imageVector) ? 32 : 16) | (composerStartRestartGroup.changed(str) ? 256 : 128) | (composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024) | (composerStartRestartGroup.changed(z2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-400805683, i2, -1, "com.android.systemui.communal.ui.compose.AccessibilityResizeButtonWrapper (ResizeableItemFrame.kt:211)");
            }
            Modifier modifierM491height3ABfNKs = SizeKt.m491height3ABfNKs(Modifier.Companion, ResizeFrameDimensions.INSTANCE.m5653getTouchTargetSizeD9Ej5fM());
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM491height3ABfNKs);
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
            z3 = z;
            imageVector2 = imageVector;
            str2 = str;
            function02 = function0;
            z4 = z2;
            ResizeButton(z3, imageVector2, str2, function02, z4, null, composerStartRestartGroup, i2 & 65534);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z3 = z;
            imageVector2 = imageVector;
            str2 = str;
            function02 = function0;
            z4 = z2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ResizeableItemFrameKt$$ExternalSyntheticLambda13 resizeableItemFrameKt$$ExternalSyntheticLambda13 = new ResizeableItemFrameKt$$ExternalSyntheticLambda13();
            resizeableItemFrameKt$$ExternalSyntheticLambda13.f$0 = z3;
            resizeableItemFrameKt$$ExternalSyntheticLambda13.f$1 = imageVector2;
            resizeableItemFrameKt$$ExternalSyntheticLambda13.f$2 = str2;
            resizeableItemFrameKt$$ExternalSyntheticLambda13.f$3 = function02;
            resizeableItemFrameKt$$ExternalSyntheticLambda13.f$4 = z4;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(resizeableItemFrameKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
    /* renamed from: DragHandle-QSRXp68, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5654DragHandleQSRXp68(float r20, kotlin.jvm.functions.Function0 r21, androidx.compose.ui.Modifier r22, float r23, long r24, long r26, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt.m5654DragHandleQSRXp68(float, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, float, long, long, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:363:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Type inference failed for: r0v68, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v69, types: [com.android.systemui.communal.ui.compose.ResizeableItemFrameKt$$ExternalSyntheticLambda21, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r12v1, types: [androidx.compose.runtime.Composer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v22, types: [androidx.compose.material3.MaterialTheme] */
    /* JADX WARN: Type inference failed for: r66v0, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    /* renamed from: ResizableItemFrame-kAcpLy0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5655ResizableItemFramekAcpLy0(java.lang.String r46, long r47, androidx.compose.foundation.lazy.grid.LazyGridState r49, androidx.compose.foundation.layout.PaddingValues r50, androidx.compose.foundation.layout.Arrangement.Vertical r51, androidx.compose.ui.Modifier r52, boolean r53, float r54, float r55, long r56, float r58, float r59, int r60, int r61, int r62, kotlin.jvm.functions.Function0 r63, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r64, kotlin.jvm.functions.Function1 r65, kotlin.jvm.functions.Function2 r66, androidx.compose.runtime.Composer r67, int r68, int r69, int r70) {
        /*
            Method dump skipped, instructions count: 1869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt.m5655ResizableItemFramekAcpLy0(java.lang.String, long, androidx.compose.foundation.lazy.grid.LazyGridState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Modifier, boolean, float, float, long, float, float, int, int, int, kotlin.jvm.functions.Function0, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0640  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ResizeButton(boolean r31, androidx.compose.ui.graphics.vector.ImageVector r32, java.lang.String r33, kotlin.jvm.functions.Function0 r34, boolean r35, androidx.compose.ui.Modifier r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instructions count: 1707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt.ResizeButton(boolean, androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, kotlin.jvm.functions.Function0, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011e  */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* renamed from: UnifiedResizeHandle-Y92LkZI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5656UnifiedResizeHandleY92LkZI(androidx.compose.foundation.layout.BoxScope r34, com.android.systemui.communal.ui.compose.ResizeHandleUiState r35, androidx.compose.foundation.gestures.AnchoredDraggableState r36, kotlin.jvm.functions.Function0 r37, kotlin.jvm.functions.Function0 r38, kotlin.jvm.functions.Function0 r39, float r40, float r41, kotlin.jvm.functions.Function0 r42, androidx.compose.ui.Modifier r43, androidx.compose.runtime.Composer r44, int r45) {
        /*
            Method dump skipped, instructions count: 2223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt.m5656UnifiedResizeHandleY92LkZI(androidx.compose.foundation.layout.BoxScope, com.android.systemui.communal.ui.compose.ResizeHandleUiState, androidx.compose.foundation.gestures.AnchoredDraggableState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, float, float, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: UpdateGridLayoutInfo-PiiTyQc, reason: not valid java name */
    public static final void m5657UpdateGridLayoutInfoPiiTyQc(ResizeableItemFrameViewModel resizeableItemFrameViewModel, String str, LazyGridState lazyGridState, PaddingValues paddingValues, Arrangement.Vertical vertical, int i, int i2, int i3, long j, Composer composer, int i4) {
        int i5;
        int i6;
        int i7;
        long j2;
        int i8;
        Composer composer2;
        Object resizeableItemFrameKt$UpdateGridLayoutInfo$1$1;
        int i9;
        Object[] objArr;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
        String str2 = str;
        LazyGridState lazyGridState2 = lazyGridState;
        PaddingValues paddingValues2 = paddingValues;
        Arrangement.Vertical vertical2 = vertical;
        Composer composerStartRestartGroup = composer.startRestartGroup(1899037231);
        if ((i4 & 6) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(resizeableItemFrameViewModel2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(lazyGridState2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(paddingValues2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(vertical2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((i4 & 196608) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((i4 & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((i4 & 12582912) == 0) {
            i5 |= composerStartRestartGroup.changed(i3) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i5 |= composerStartRestartGroup.changed(j) ? 67108864 : 33554432;
        }
        if (composerStartRestartGroup.shouldExecute((38347923 & i5) != 38347922, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1899037231, i5, -1, "com.android.systemui.communal.ui.compose.UpdateGridLayoutInfo (ResizeableItemFrame.kt:158)");
            }
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            int i10 = i5;
            Object[] objArr2 = {density, resizeableItemFrameViewModel, str2, lazyGridState2, paddingValues2, vertical2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), GridItemSpan.m557boximpl(j)};
            boolean zChanged = composerStartRestartGroup.changed(density) | ((57344 & i10) == 16384) | ((i10 & 7168) == 2048) | ((i10 & 896) == 256) | ((i10 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | composerStartRestartGroup.changedInstance(resizeableItemFrameViewModel) | ((3670016 & i10) == 1048576) | ((458752 & i10) == 131072) | ((234881024 & i10) == 67108864) | ((29360128 & i10) == 8388608);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                str2 = str;
                lazyGridState2 = lazyGridState;
                paddingValues2 = paddingValues;
                i6 = i;
                i7 = i2;
                j2 = j;
                i9 = 0;
                i8 = i3;
                composer2 = composerStartRestartGroup;
                objArr = objArr2;
                resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
                vertical2 = vertical;
                resizeableItemFrameKt$UpdateGridLayoutInfo$1$1 = new ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1(density, vertical2, paddingValues2, lazyGridState2, str2, resizeableItemFrameViewModel2, i7, i6, j2, i8, null);
                composer2.updateRememberedValue(resizeableItemFrameKt$UpdateGridLayoutInfo$1$1);
            } else {
                str2 = str;
                lazyGridState2 = lazyGridState;
                vertical2 = vertical;
                i6 = i;
                resizeableItemFrameKt$UpdateGridLayoutInfo$1$1 = objRememberedValue;
                i7 = i2;
                j2 = j;
                i9 = 0;
                paddingValues2 = paddingValues;
                i8 = i3;
                objArr = objArr2;
                composer2 = composerStartRestartGroup;
                resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
            }
            EffectsKt.LaunchedEffect(objArr, (Function2) resizeableItemFrameKt$UpdateGridLayoutInfo$1$1, composer2, i9);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i6 = i;
            i7 = i2;
            j2 = j;
            i8 = i3;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ResizeableItemFrameKt$$ExternalSyntheticLambda0 resizeableItemFrameKt$$ExternalSyntheticLambda0 = new ResizeableItemFrameKt$$ExternalSyntheticLambda0();
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$0 = resizeableItemFrameViewModel2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$1 = str2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$2 = lazyGridState2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$3 = paddingValues2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$4 = vertical2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$5 = i6;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$6 = i7;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$7 = i8;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$8 = j2;
            resizeableItemFrameKt$$ExternalSyntheticLambda0.f$9 = i4;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(resizeableItemFrameKt$$ExternalSyntheticLambda0);
        }
    }
}

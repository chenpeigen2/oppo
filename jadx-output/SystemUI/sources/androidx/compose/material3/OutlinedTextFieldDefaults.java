package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.TextFieldLabelPosition;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldType;
import androidx.compose.material3.tokens.OutlinedTextFieldTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OutlinedTextFieldDefaults {
    public static final OutlinedTextFieldDefaults INSTANCE = new OutlinedTextFieldDefaults();
    public static final float MinHeight = Dp.m4514constructorimpl(56.0f);
    public static final float MinWidth = Dp.m4514constructorimpl(280.0f);
    public static final float UnfocusedBorderThickness = Dp.m4514constructorimpl(1.0f);
    public static final float FocusedBorderThickness = Dp.m4514constructorimpl(2.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.OutlinedTextFieldDefaults$decorator$2, reason: invalid class name */
    public final class AnonymousClass2 implements TextFieldDecorator {
        public /* synthetic */ TextFieldColors $colors;
        public /* synthetic */ Function2 $container;
        public /* synthetic */ PaddingValues $contentPadding;
        public /* synthetic */ boolean $enabled;
        public /* synthetic */ InteractionSource $interactionSource;
        public /* synthetic */ boolean $isError;
        public /* synthetic */ Function3 $label;
        public /* synthetic */ TextFieldLabelPosition $labelPosition;
        public /* synthetic */ Function2 $leadingIcon;
        public /* synthetic */ TextFieldLineLimits $lineLimits;
        public /* synthetic */ Function2 $placeholder;
        public /* synthetic */ Function2 $prefix;
        public /* synthetic */ TextFieldState $state;
        public /* synthetic */ Function2 $suffix;
        public /* synthetic */ Function2 $supportingText;
        public /* synthetic */ Function2 $trailingIcon;

        @Override // androidx.compose.foundation.text.input.TextFieldDecorator
        public final void Decoration(Function2 function2, Composer composer, int i) {
            int i2;
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(794272399);
            if ((i & 6) == 0) {
                i2 = i | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(794272399, i2, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator.<no name provided>.Decoration (TextFieldDefaults.kt:973)");
                }
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, this.$state.getText(), function2, this.$labelPosition, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, Intrinsics.areEqual(this.$lineLimits, TextFieldLineLimits.SingleLine.INSTANCE), this.$enabled, this.$isError, this.$interactionSource, this.$contentPadding, this.$colors, this.$container, composer2, ((i2 << 6) & 896) | 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                OutlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0 outlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0 = new OutlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0();
                outlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0.f$0 = this;
                outlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0.f$1 = function2;
                outlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(outlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0);
            }
        }
    }

    /* renamed from: contentPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m1510contentPaddinga9UjIt4$default(OutlinedTextFieldDefaults outlinedTextFieldDefaults) {
        return outlinedTextFieldDefaults.m1514contentPaddinga9UjIt4(TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getTextFieldPadding());
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* renamed from: Container-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1511Container4EFweAY(boolean r31, boolean r32, androidx.compose.foundation.interaction.InteractionSource r33, androidx.compose.ui.Modifier r34, androidx.compose.material3.TextFieldColors r35, androidx.compose.ui.graphics.Shape r36, float r37, float r38, androidx.compose.runtime.Composer r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldDefaults.m1511Container4EFweAY(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.ui.Modifier, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    @Deprecated
    /* renamed from: ContainerBox-nbWgWpA, reason: not valid java name */
    public final void m1512ContainerBoxnbWgWpA(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, int i, int i2) {
        int i3;
        TextFieldColors textFieldColorsColors;
        Shape shape2;
        float f3;
        float f4;
        TextFieldColors textFieldColors2;
        Shape shape3;
        float f5;
        float f6;
        int i4;
        int i5;
        Composer composerStartRestartGroup = composer.startRestartGroup(1461761386);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(interactionSource) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                textFieldColorsColors = textFieldColors;
                int i6 = composerStartRestartGroup.changed(textFieldColorsColors) ? 2048 : 1024;
                i3 |= i6;
            } else {
                textFieldColorsColors = textFieldColors;
            }
            i3 |= i6;
        } else {
            textFieldColorsColors = textFieldColors;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                shape2 = shape;
                int i7 = composerStartRestartGroup.changed(shape2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
                i3 |= i7;
            } else {
                shape2 = shape;
            }
            i3 |= i7;
        } else {
            shape2 = shape;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                f3 = f;
                if (composerStartRestartGroup.changed(f3)) {
                    i5 = 131072;
                }
                i3 |= i5;
            } else {
                f3 = f;
            }
            i5 = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
            i3 |= i5;
        } else {
            f3 = f;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f4 = f2;
                if (composerStartRestartGroup.changed(f4)) {
                    i4 = ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE;
                }
                i3 |= i4;
            } else {
                f4 = f2;
            }
            i4 = OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
            i3 |= i4;
        } else {
            f4 = f2;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(this) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((4793491 & i3) != 4793490, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    f3 = FocusedBorderThickness;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    f4 = UnfocusedBorderThickness;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
            }
            float f7 = f4;
            int i8 = i3;
            textFieldColors2 = textFieldColorsColors;
            shape3 = shape2;
            f5 = f3;
            f6 = f7;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1461761386, i8, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1455)");
            }
            Modifier.Companion companion = Modifier.Companion;
            int i9 = (i8 & 14) | 3072 | (i8 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i8 & 896);
            int i10 = i8 << 3;
            m1511Container4EFweAY(z, z2, interactionSource, companion, textFieldColors2, shape3, f5, f6, composerStartRestartGroup, (i10 & 234881024) | i9 | (57344 & i10) | (458752 & i10) | (3670016 & i10) | (29360128 & i10), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            textFieldColors2 = textFieldColorsColors;
            shape3 = shape2;
            f5 = f3;
            f6 = f4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            OutlinedTextFieldDefaults$$ExternalSyntheticLambda5 outlinedTextFieldDefaults$$ExternalSyntheticLambda5 = new OutlinedTextFieldDefaults$$ExternalSyntheticLambda5();
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$0 = this;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$1 = z;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$2 = z2;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$3 = interactionSource;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$4 = textFieldColors2;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$5 = shape3;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$6 = f5;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$7 = f6;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$8 = i;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda5.f$9 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(outlinedTextFieldDefaults$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DecorationBox(java.lang.String r43, kotlin.jvm.functions.Function2 r44, boolean r45, boolean r46, androidx.compose.ui.text.input.VisualTransformation r47, androidx.compose.foundation.interaction.InteractionSource r48, boolean r49, kotlin.jvm.functions.Function2 r50, kotlin.jvm.functions.Function2 r51, kotlin.jvm.functions.Function2 r52, kotlin.jvm.functions.Function2 r53, kotlin.jvm.functions.Function2 r54, kotlin.jvm.functions.Function2 r55, kotlin.jvm.functions.Function2 r56, androidx.compose.material3.TextFieldColors r57, androidx.compose.foundation.layout.PaddingValues r58, kotlin.jvm.functions.Function2 r59, androidx.compose.runtime.Composer r60, int r61, int r62, int r63) {
        /*
            Method dump skipped, instructions count: 1115
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public final TextFieldColors colors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-471651810, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1188)");
        }
        TextFieldColors defaultOutlinedTextFieldColors = getDefaultOutlinedTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultOutlinedTextFieldColors;
    }

    /* renamed from: colors-0hiis_0, reason: not valid java name */
    public final TextFieldColors m1513colors0hiis_0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, Composer composer, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        long j43;
        TextSelectionColors textSelectionColors2;
        long jM3028getUnspecified0d7_KjU = (i6 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i6 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i6 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i6 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i6 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i6 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i6 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long j44 = jM3028getUnspecified0d7_KjU;
        long jM3028getUnspecified0d7_KjU8 = (i6 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long jM3028getUnspecified0d7_KjU9 = (i6 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        long jM3028getUnspecified0d7_KjU10 = (i6 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j10;
        TextSelectionColors textSelectionColors3 = (i6 & 1024) != 0 ? null : textSelectionColors;
        long jM3028getUnspecified0d7_KjU11 = (i6 & 2048) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j11;
        long jM3028getUnspecified0d7_KjU12 = (i6 & 4096) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j12;
        long jM3028getUnspecified0d7_KjU13 = (i6 & 8192) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j13;
        long jM3028getUnspecified0d7_KjU14 = (i6 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j14;
        long jM3028getUnspecified0d7_KjU15 = (32768 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j15;
        long jM3028getUnspecified0d7_KjU16 = (65536 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j16;
        long jM3028getUnspecified0d7_KjU17 = (131072 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j17;
        long jM3028getUnspecified0d7_KjU18 = (262144 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j18;
        long jM3028getUnspecified0d7_KjU19 = (524288 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j19;
        long jM3028getUnspecified0d7_KjU20 = (1048576 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j20;
        long jM3028getUnspecified0d7_KjU21 = (2097152 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j21;
        long jM3028getUnspecified0d7_KjU22 = (4194304 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j22;
        long jM3028getUnspecified0d7_KjU23 = (8388608 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j23;
        long jM3028getUnspecified0d7_KjU24 = (16777216 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j24;
        long jM3028getUnspecified0d7_KjU25 = (33554432 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j25;
        long jM3028getUnspecified0d7_KjU26 = (67108864 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j26;
        long jM3028getUnspecified0d7_KjU27 = (134217728 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j27;
        long jM3028getUnspecified0d7_KjU28 = (268435456 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j28;
        long jM3028getUnspecified0d7_KjU29 = (536870912 & i6) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j29;
        long jM3028getUnspecified0d7_KjU30 = (i6 & 1073741824) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j30;
        long jM3028getUnspecified0d7_KjU31 = (i7 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j31;
        long jM3028getUnspecified0d7_KjU32 = (i7 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j32;
        long jM3028getUnspecified0d7_KjU33 = (i7 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j33;
        long jM3028getUnspecified0d7_KjU34 = (i7 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j34;
        long jM3028getUnspecified0d7_KjU35 = (i7 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j35;
        long jM3028getUnspecified0d7_KjU36 = (i7 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j36;
        long jM3028getUnspecified0d7_KjU37 = (i7 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j37;
        long jM3028getUnspecified0d7_KjU38 = (i7 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j38;
        long jM3028getUnspecified0d7_KjU39 = (i7 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j39;
        long jM3028getUnspecified0d7_KjU40 = (i7 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j40;
        long jM3028getUnspecified0d7_KjU41 = (i7 & 1024) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j41;
        long jM3028getUnspecified0d7_KjU42 = (i7 & 2048) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j42;
        if (ComposerKt.isTraceInProgress()) {
            j43 = jM3028getUnspecified0d7_KjU42;
            textSelectionColors2 = textSelectionColors3;
            ComposerKt.traceEventStart(1767617725, i, i2, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1290)");
        } else {
            j43 = jM3028getUnspecified0d7_KjU42;
            textSelectionColors2 = textSelectionColors3;
        }
        TextFieldColors textFieldColorsM1666copyejIjP34 = getDefaultOutlinedTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i5 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT).m1666copyejIjP34(j44, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU8, jM3028getUnspecified0d7_KjU9, jM3028getUnspecified0d7_KjU10, textSelectionColors2, jM3028getUnspecified0d7_KjU11, jM3028getUnspecified0d7_KjU12, jM3028getUnspecified0d7_KjU13, jM3028getUnspecified0d7_KjU14, jM3028getUnspecified0d7_KjU15, jM3028getUnspecified0d7_KjU16, jM3028getUnspecified0d7_KjU17, jM3028getUnspecified0d7_KjU18, jM3028getUnspecified0d7_KjU19, jM3028getUnspecified0d7_KjU20, jM3028getUnspecified0d7_KjU21, jM3028getUnspecified0d7_KjU22, jM3028getUnspecified0d7_KjU23, jM3028getUnspecified0d7_KjU24, jM3028getUnspecified0d7_KjU25, jM3028getUnspecified0d7_KjU26, jM3028getUnspecified0d7_KjU27, jM3028getUnspecified0d7_KjU28, jM3028getUnspecified0d7_KjU29, jM3028getUnspecified0d7_KjU30, jM3028getUnspecified0d7_KjU31, jM3028getUnspecified0d7_KjU32, jM3028getUnspecified0d7_KjU33, jM3028getUnspecified0d7_KjU34, jM3028getUnspecified0d7_KjU35, jM3028getUnspecified0d7_KjU36, jM3028getUnspecified0d7_KjU37, jM3028getUnspecified0d7_KjU38, jM3028getUnspecified0d7_KjU39, jM3028getUnspecified0d7_KjU40, jM3028getUnspecified0d7_KjU41, j43);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textFieldColorsM1666copyejIjP34;
    }

    /* renamed from: contentPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1514contentPaddinga9UjIt4(float f, float f2, float f3, float f4) {
        return PaddingKt.m461PaddingValuesa9UjIt4(f, f2, f3, f4);
    }

    public final TextFieldDecorator decorator(TextFieldState textFieldState, boolean z, TextFieldLineLimits textFieldLineLimits, OutputTransformation outputTransformation, InteractionSource interactionSource, TextFieldLabelPosition textFieldLabelPosition, Function3 function3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z2, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function27, Composer composer, int i, int i2, int i3) {
        OutlinedTextFieldDefaults outlinedTextFieldDefaults;
        TextFieldColors textFieldColorsColors;
        TextFieldColors textFieldColors2;
        PaddingValues paddingValues2;
        Function2 function2RememberComposableLambda;
        TextFieldLabelPosition attached = (i3 & 32) != 0 ? new TextFieldLabelPosition.Attached() : textFieldLabelPosition;
        Function3 function32 = (i3 & 64) != 0 ? null : function3;
        Function2 function28 = (i3 & 128) != 0 ? null : function2;
        Function2 function29 = (i3 & 256) != 0 ? null : function22;
        Function2 function210 = (i3 & 512) != 0 ? null : function23;
        Function2 function211 = (i3 & 1024) != 0 ? null : function24;
        Function2 function212 = (i3 & 2048) != 0 ? null : function25;
        Function2 function213 = (i3 & 4096) == 0 ? function26 : null;
        boolean z3 = (i3 & 8192) != 0 ? false : z2;
        if ((i3 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
            outlinedTextFieldDefaults = this;
            textFieldColorsColors = outlinedTextFieldDefaults.colors(composer, (i2 >> 21) & 14);
        } else {
            outlinedTextFieldDefaults = this;
            textFieldColorsColors = textFieldColors;
        }
        PaddingValues paddingValuesM1510contentPaddinga9UjIt4$default = (i3 & 32768) != 0 ? m1510contentPaddinga9UjIt4$default(outlinedTextFieldDefaults) : paddingValues;
        if ((i3 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0) {
            paddingValues2 = paddingValuesM1510contentPaddinga9UjIt4$default;
            OutlinedTextFieldDefaults$$ExternalSyntheticLambda2 outlinedTextFieldDefaults$$ExternalSyntheticLambda2 = new OutlinedTextFieldDefaults$$ExternalSyntheticLambda2(1);
            outlinedTextFieldDefaults$$ExternalSyntheticLambda2.f$0 = z;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda2.f$1 = z3;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda2.f$2 = interactionSource;
            outlinedTextFieldDefaults$$ExternalSyntheticLambda2.f$3 = textFieldColorsColors;
            VarHandle.storeStoreFence();
            textFieldColors2 = textFieldColorsColors;
            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-163468598, true, outlinedTextFieldDefaults$$ExternalSyntheticLambda2, composer, 54);
        } else {
            textFieldColors2 = textFieldColorsColors;
            paddingValues2 = paddingValuesM1510contentPaddinga9UjIt4$default;
            function2RememberComposableLambda = function27;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-449059361, i, i2, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator (TextFieldDefaults.kt:972)");
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$state = textFieldState;
        anonymousClass2.$lineLimits = textFieldLineLimits;
        anonymousClass2.$labelPosition = attached;
        anonymousClass2.$label = function32;
        anonymousClass2.$placeholder = function28;
        anonymousClass2.$leadingIcon = function29;
        anonymousClass2.$trailingIcon = function210;
        anonymousClass2.$prefix = function211;
        anonymousClass2.$suffix = function212;
        anonymousClass2.$supportingText = function213;
        anonymousClass2.$enabled = z;
        anonymousClass2.$isError = z3;
        anonymousClass2.$interactionSource = interactionSource;
        anonymousClass2.$contentPadding = paddingValues2;
        anonymousClass2.$colors = textFieldColors2;
        anonymousClass2.$container = function2RememberComposableLambda;
        VarHandle.storeStoreFence();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return anonymousClass2;
    }

    public final TextFieldColors getDefaultOutlinedTextFieldColors(ColorScheme colorScheme, Composer composer, int i) {
        TextFieldColors textFieldColors;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-292363577, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1338)");
        }
        TextFieldColors defaultOutlinedTextFieldColorsCached$material3 = colorScheme.getDefaultOutlinedTextFieldColorsCached$material3();
        if (defaultOutlinedTextFieldColorsCached$material3 == null) {
            composer.startReplaceGroup(390452338);
            composer.endReplaceGroup();
            textFieldColors = null;
        } else {
            composer.startReplaceGroup(390452339);
            TextSelectionColors textSelectionColors = (TextSelectionColors) composer.consume(TextSelectionColorsKt.getLocalTextSelectionColors());
            if (!Intrinsics.areEqual(defaultOutlinedTextFieldColorsCached$material3.getTextSelectionColors(), textSelectionColors)) {
                defaultOutlinedTextFieldColorsCached$material3 = defaultOutlinedTextFieldColorsCached$material3.m1666copyejIjP34(defaultOutlinedTextFieldColorsCached$material3.focusedTextColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedTextColor, defaultOutlinedTextFieldColorsCached$material3.disabledTextColor, defaultOutlinedTextFieldColorsCached$material3.errorTextColor, defaultOutlinedTextFieldColorsCached$material3.focusedContainerColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedContainerColor, defaultOutlinedTextFieldColorsCached$material3.disabledContainerColor, defaultOutlinedTextFieldColorsCached$material3.errorContainerColor, defaultOutlinedTextFieldColorsCached$material3.cursorColor, defaultOutlinedTextFieldColorsCached$material3.errorCursorColor, ((-22529) & 1024) != 0 ? defaultOutlinedTextFieldColorsCached$material3.textSelectionColors : textSelectionColors, ((-22529) & 2048) != 0 ? defaultOutlinedTextFieldColorsCached$material3.focusedIndicatorColor : 0L, ((-22529) & 4096) != 0 ? defaultOutlinedTextFieldColorsCached$material3.unfocusedIndicatorColor : 0L, defaultOutlinedTextFieldColorsCached$material3.disabledIndicatorColor, ((-22529) & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? defaultOutlinedTextFieldColorsCached$material3.errorIndicatorColor : 0L, defaultOutlinedTextFieldColorsCached$material3.focusedLeadingIconColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedLeadingIconColor, defaultOutlinedTextFieldColorsCached$material3.disabledLeadingIconColor, defaultOutlinedTextFieldColorsCached$material3.errorLeadingIconColor, defaultOutlinedTextFieldColorsCached$material3.focusedTrailingIconColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedTrailingIconColor, defaultOutlinedTextFieldColorsCached$material3.disabledTrailingIconColor, defaultOutlinedTextFieldColorsCached$material3.errorTrailingIconColor, defaultOutlinedTextFieldColorsCached$material3.focusedLabelColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedLabelColor, defaultOutlinedTextFieldColorsCached$material3.disabledLabelColor, defaultOutlinedTextFieldColorsCached$material3.errorLabelColor, defaultOutlinedTextFieldColorsCached$material3.focusedPlaceholderColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedPlaceholderColor, defaultOutlinedTextFieldColorsCached$material3.disabledPlaceholderColor, defaultOutlinedTextFieldColorsCached$material3.errorPlaceholderColor, defaultOutlinedTextFieldColorsCached$material3.focusedSupportingTextColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedSupportingTextColor, defaultOutlinedTextFieldColorsCached$material3.disabledSupportingTextColor, defaultOutlinedTextFieldColorsCached$material3.errorSupportingTextColor, defaultOutlinedTextFieldColorsCached$material3.focusedPrefixColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedPrefixColor, defaultOutlinedTextFieldColorsCached$material3.disabledPrefixColor, defaultOutlinedTextFieldColorsCached$material3.errorPrefixColor, defaultOutlinedTextFieldColorsCached$material3.focusedSuffixColor, defaultOutlinedTextFieldColorsCached$material3.unfocusedSuffixColor, defaultOutlinedTextFieldColorsCached$material3.disabledSuffixColor, defaultOutlinedTextFieldColorsCached$material3.errorSuffixColor);
                colorScheme.setDefaultOutlinedTextFieldColorsCached$material3(defaultOutlinedTextFieldColorsCached$material3);
            }
            composer.endReplaceGroup();
            textFieldColors = defaultOutlinedTextFieldColorsCached$material3;
        }
        if (textFieldColors == null) {
            composer.startReplaceGroup(-1788321191);
            OutlinedTextFieldTokens outlinedTextFieldTokens = OutlinedTextFieldTokens.INSTANCE;
            long jFromToken = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getFocusInputColor());
            long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputColor());
            long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getDisabledInputColor());
            long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), 0.38f, Color.m3000getColorSpaceimpl(jFromToken3));
            long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getErrorInputColor());
            Color.Companion companion = Color.Companion;
            long jM3027getTransparent0d7_KjU = companion.m3027getTransparent0d7_KjU();
            long jM3027getTransparent0d7_KjU2 = companion.m3027getTransparent0d7_KjU();
            long jM3027getTransparent0d7_KjU3 = companion.m3027getTransparent0d7_KjU();
            long jM3027getTransparent0d7_KjU4 = companion.m3027getTransparent0d7_KjU();
            long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getCaretColor());
            long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getErrorFocusCaretColor());
            TextSelectionColors textSelectionColors2 = (TextSelectionColors) composer.consume(TextSelectionColorsKt.getLocalTextSelectionColors());
            long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getFocusOutlineColor());
            long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getOutlineColor());
            long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getDisabledOutlineColor());
            long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken9), Color.m3001getGreenimpl(jFromToken9), Color.m2999getBlueimpl(jFromToken9), 0.12f, Color.m3000getColorSpaceimpl(jFromToken9));
            long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getErrorOutlineColor());
            long jFromToken11 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getFocusLeadingIconColor());
            long jFromToken12 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getLeadingIconColor());
            long jFromToken13 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getDisabledLeadingIconColor());
            long jColor3 = ColorKt.Color(Color.m3002getRedimpl(jFromToken13), Color.m3001getGreenimpl(jFromToken13), Color.m2999getBlueimpl(jFromToken13), 0.38f, Color.m3000getColorSpaceimpl(jFromToken13));
            long jFromToken14 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getErrorLeadingIconColor());
            long jFromToken15 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getFocusTrailingIconColor());
            long jFromToken16 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getTrailingIconColor());
            long jFromToken17 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getDisabledTrailingIconColor());
            long jColor4 = ColorKt.Color(Color.m3002getRedimpl(jFromToken17), Color.m3001getGreenimpl(jFromToken17), Color.m2999getBlueimpl(jFromToken17), 0.38f, Color.m3000getColorSpaceimpl(jFromToken17));
            long jFromToken18 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getErrorTrailingIconColor());
            long jFromToken19 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getFocusLabelColor());
            long jFromToken20 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getLabelColor());
            long jFromToken21 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getDisabledLabelColor());
            long jColor5 = ColorKt.Color(Color.m3002getRedimpl(jFromToken21), Color.m3001getGreenimpl(jFromToken21), Color.m2999getBlueimpl(jFromToken21), 0.38f, Color.m3000getColorSpaceimpl(jFromToken21));
            long jFromToken22 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getErrorLabelColor());
            long jFromToken23 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputPlaceholderColor());
            long jFromToken24 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputPlaceholderColor());
            long jFromToken25 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getDisabledInputColor());
            long jColor6 = ColorKt.Color(Color.m3002getRedimpl(jFromToken25), Color.m3001getGreenimpl(jFromToken25), Color.m2999getBlueimpl(jFromToken25), 0.38f, Color.m3000getColorSpaceimpl(jFromToken25));
            long jFromToken26 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputPlaceholderColor());
            long jFromToken27 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getFocusSupportingColor());
            long jFromToken28 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getSupportingColor());
            long jFromToken29 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getDisabledSupportingColor());
            long jColor7 = ColorKt.Color(Color.m3002getRedimpl(jFromToken29), Color.m3001getGreenimpl(jFromToken29), Color.m2999getBlueimpl(jFromToken29), 0.38f, Color.m3000getColorSpaceimpl(jFromToken29));
            long jFromToken30 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getErrorSupportingColor());
            long jFromToken31 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputPrefixColor());
            long jFromToken32 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputPrefixColor());
            long jFromToken33 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputPrefixColor());
            long jColor8 = ColorKt.Color(Color.m3002getRedimpl(jFromToken33), Color.m3001getGreenimpl(jFromToken33), Color.m2999getBlueimpl(jFromToken33), 0.38f, Color.m3000getColorSpaceimpl(jFromToken33));
            long jFromToken34 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputPrefixColor());
            long jFromToken35 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputSuffixColor());
            long jFromToken36 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputSuffixColor());
            long jFromToken37 = ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputSuffixColor());
            TextFieldColors textFieldColors2 = new TextFieldColors(jFromToken, jFromToken2, jColor, jFromToken4, jM3027getTransparent0d7_KjU, jM3027getTransparent0d7_KjU2, jM3027getTransparent0d7_KjU3, jM3027getTransparent0d7_KjU4, jFromToken5, jFromToken6, textSelectionColors2, jFromToken7, jFromToken8, jColor2, jFromToken10, jFromToken11, jFromToken12, jColor3, jFromToken14, jFromToken15, jFromToken16, jColor4, jFromToken18, jFromToken19, jFromToken20, jColor5, jFromToken22, jFromToken23, jFromToken24, jColor6, jFromToken26, jFromToken27, jFromToken28, jColor7, jFromToken30, jFromToken31, jFromToken32, jColor8, jFromToken34, jFromToken35, jFromToken36, ColorKt.Color(Color.m3002getRedimpl(jFromToken37), Color.m3001getGreenimpl(jFromToken37), Color.m2999getBlueimpl(jFromToken37), 0.38f, Color.m3000getColorSpaceimpl(jFromToken37)), ColorSchemeKt.fromToken(colorScheme, outlinedTextFieldTokens.getInputSuffixColor()));
            colorScheme.setDefaultOutlinedTextFieldColorsCached$material3(textFieldColors2);
            composer.endReplaceGroup();
            textFieldColors = textFieldColors2;
        } else {
            composer.startReplaceGroup(-1788515437);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textFieldColors;
    }

    /* renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m1515getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1516getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m1517getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    public final Shape getShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1066756961, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:866)");
        }
        Shape value = ShapesKt.getValue(OutlinedTextFieldTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m1518getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }
}

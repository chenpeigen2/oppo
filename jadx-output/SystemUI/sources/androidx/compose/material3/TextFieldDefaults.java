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
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldDefaults {
    public static final float FocusedBorderThickness;
    public static final float FocusedIndicatorThickness;
    public static final TextFieldDefaults INSTANCE = new TextFieldDefaults();
    public static final float MinHeight = Dp.m4514constructorimpl(56.0f);
    public static final float MinWidth = Dp.m4514constructorimpl(280.0f);
    public static final float UnfocusedBorderThickness;
    public static final float UnfocusedIndicatorThickness;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.TextFieldDefaults$decorator$2, reason: invalid class name */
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
            Composer composerStartRestartGroup = composer.startRestartGroup(-94654579);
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
                    ComposerKt.traceEventStart(-94654579, i2, -1, "androidx.compose.material3.TextFieldDefaults.decorator.<no name provided>.Decoration (TextFieldDefaults.kt:179)");
                }
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Filled, this.$state.getText(), function2, this.$labelPosition, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, Intrinsics.areEqual(this.$lineLimits, TextFieldLineLimits.SingleLine.INSTANCE), this.$enabled, this.$isError, this.$interactionSource, this.$contentPadding, this.$colors, this.$container, composer2, ((i2 << 6) & 896) | 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                TextFieldDefaults$decorator$2$$ExternalSyntheticLambda0 textFieldDefaults$decorator$2$$ExternalSyntheticLambda0 = new TextFieldDefaults$decorator$2$$ExternalSyntheticLambda0();
                textFieldDefaults$decorator$2$$ExternalSyntheticLambda0.f$0 = this;
                textFieldDefaults$decorator$2$$ExternalSyntheticLambda0.f$1 = function2;
                textFieldDefaults$decorator$2$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(textFieldDefaults$decorator$2$$ExternalSyntheticLambda0);
            }
        }
    }

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(1.0f);
        UnfocusedIndicatorThickness = fM4514constructorimpl;
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(2.0f);
        FocusedIndicatorThickness = fM4514constructorimpl2;
        UnfocusedBorderThickness = fM4514constructorimpl;
        FocusedBorderThickness = fM4514constructorimpl2;
    }

    /* renamed from: contentPaddingWithLabel-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m1712contentPaddingWithLabela9UjIt4$default(TextFieldDefaults textFieldDefaults) {
        return textFieldDefaults.m1719contentPaddingWithLabela9UjIt4(TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getTextFieldPadding(), TextFieldKt.getTextFieldWithLabelVerticalPadding(), TextFieldKt.getTextFieldWithLabelVerticalPadding());
    }

    /* renamed from: contentPaddingWithoutLabel-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m1713contentPaddingWithoutLabela9UjIt4$default(TextFieldDefaults textFieldDefaults) {
        return textFieldDefaults.m1720contentPaddingWithoutLabela9UjIt4(TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getTextFieldPadding());
    }

    @Deprecated
    /* renamed from: getFocusedBorderThickness-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1714getFocusedBorderThicknessD9Ej5fM$annotations() {
    }

    @Deprecated
    /* renamed from: getUnfocusedBorderThickness-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1715getUnfocusedBorderThicknessD9Ej5fM$annotations() {
    }

    /* renamed from: supportingTextPadding-a9UjIt4$material3$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m1716supportingTextPaddinga9UjIt4$material3$default(TextFieldDefaults textFieldDefaults) {
        return textFieldDefaults.m1729supportingTextPaddinga9UjIt4$material3(TextFieldImplKt.getTextFieldPadding(), TextFieldImplKt.getSupportingTopPadding(), TextFieldImplKt.getTextFieldPadding(), Dp.m4514constructorimpl(0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /* renamed from: Container-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1717Container4EFweAY(boolean r28, boolean r29, androidx.compose.foundation.interaction.InteractionSource r30, androidx.compose.ui.Modifier r31, androidx.compose.material3.TextFieldColors r32, androidx.compose.ui.graphics.Shape r33, float r34, float r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.m1717Container4EFweAY(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.ui.Modifier, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f7  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ContainerBox(boolean r15, boolean r16, androidx.compose.foundation.interaction.InteractionSource r17, androidx.compose.material3.TextFieldColors r18, androidx.compose.ui.graphics.Shape r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.ContainerBox(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DecorationBox(java.lang.String r47, kotlin.jvm.functions.Function2 r48, boolean r49, boolean r50, androidx.compose.ui.text.input.VisualTransformation r51, androidx.compose.foundation.interaction.InteractionSource r52, boolean r53, kotlin.jvm.functions.Function2 r54, kotlin.jvm.functions.Function2 r55, kotlin.jvm.functions.Function2 r56, kotlin.jvm.functions.Function2 r57, kotlin.jvm.functions.Function2 r58, kotlin.jvm.functions.Function2 r59, kotlin.jvm.functions.Function2 r60, androidx.compose.ui.graphics.Shape r61, androidx.compose.material3.TextFieldColors r62, androidx.compose.foundation.layout.PaddingValues r63, kotlin.jvm.functions.Function2 r64, androidx.compose.runtime.Composer r65, int r66, int r67, int r68) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.DecorationBox(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    public final TextFieldColors colors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(831731228, i, -1, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:480)");
        }
        TextFieldColors textFieldColorsDefaultTextFieldColors$material3 = defaultTextFieldColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), (TextSelectionColors) composer.consume(TextSelectionColorsKt.getLocalTextSelectionColors()));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textFieldColorsDefaultTextFieldColors$material3;
    }

    /* renamed from: colors-0hiis_0, reason: not valid java name */
    public final TextFieldColors m1718colors0hiis_0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, Composer composer, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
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
            ComposerKt.traceEventStart(1513344955, i, i2, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:582)");
        } else {
            j43 = jM3028getUnspecified0d7_KjU42;
            textSelectionColors2 = textSelectionColors3;
        }
        TextFieldColors textFieldColorsM1666copyejIjP34 = defaultTextFieldColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6), (TextSelectionColors) composer.consume(TextSelectionColorsKt.getLocalTextSelectionColors())).m1666copyejIjP34(j44, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU8, jM3028getUnspecified0d7_KjU9, jM3028getUnspecified0d7_KjU10, textSelectionColors2, jM3028getUnspecified0d7_KjU11, jM3028getUnspecified0d7_KjU12, jM3028getUnspecified0d7_KjU13, jM3028getUnspecified0d7_KjU14, jM3028getUnspecified0d7_KjU15, jM3028getUnspecified0d7_KjU16, jM3028getUnspecified0d7_KjU17, jM3028getUnspecified0d7_KjU18, jM3028getUnspecified0d7_KjU19, jM3028getUnspecified0d7_KjU20, jM3028getUnspecified0d7_KjU21, jM3028getUnspecified0d7_KjU22, jM3028getUnspecified0d7_KjU23, jM3028getUnspecified0d7_KjU24, jM3028getUnspecified0d7_KjU25, jM3028getUnspecified0d7_KjU26, jM3028getUnspecified0d7_KjU27, jM3028getUnspecified0d7_KjU28, jM3028getUnspecified0d7_KjU29, jM3028getUnspecified0d7_KjU30, jM3028getUnspecified0d7_KjU31, jM3028getUnspecified0d7_KjU32, jM3028getUnspecified0d7_KjU33, jM3028getUnspecified0d7_KjU34, jM3028getUnspecified0d7_KjU35, jM3028getUnspecified0d7_KjU36, jM3028getUnspecified0d7_KjU37, jM3028getUnspecified0d7_KjU38, jM3028getUnspecified0d7_KjU39, jM3028getUnspecified0d7_KjU40, jM3028getUnspecified0d7_KjU41, j43);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textFieldColorsM1666copyejIjP34;
    }

    /* renamed from: contentPaddingWithLabel-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1719contentPaddingWithLabela9UjIt4(float f, float f2, float f3, float f4) {
        return PaddingKt.m461PaddingValuesa9UjIt4(f, f3, f2, f4);
    }

    /* renamed from: contentPaddingWithoutLabel-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1720contentPaddingWithoutLabela9UjIt4(float f, float f2, float f3, float f4) {
        return PaddingKt.m461PaddingValuesa9UjIt4(f, f2, f3, f4);
    }

    public final TextFieldDecorator decorator(TextFieldState textFieldState, boolean z, TextFieldLineLimits textFieldLineLimits, OutputTransformation outputTransformation, InteractionSource interactionSource, TextFieldLabelPosition textFieldLabelPosition, Function3 function3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z2, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function27, Composer composer, int i, int i2, int i3) {
        TextFieldDefaults textFieldDefaults;
        TextFieldColors textFieldColorsColors;
        PaddingValues paddingValues2;
        TextFieldColors textFieldColors2;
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
            textFieldDefaults = this;
            textFieldColorsColors = textFieldDefaults.colors(composer, (i2 >> 21) & 14);
        } else {
            textFieldDefaults = this;
            textFieldColorsColors = textFieldColors;
        }
        PaddingValues paddingValuesM1713contentPaddingWithoutLabela9UjIt4$default = (i3 & 32768) != 0 ? (function32 == null || (attached instanceof TextFieldLabelPosition.Above)) ? m1713contentPaddingWithoutLabela9UjIt4$default(textFieldDefaults) : m1712contentPaddingWithLabela9UjIt4$default(textFieldDefaults) : paddingValues;
        if ((i3 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0) {
            TextFieldDefaults$$ExternalSyntheticLambda3 textFieldDefaults$$ExternalSyntheticLambda3 = new TextFieldDefaults$$ExternalSyntheticLambda3();
            textFieldDefaults$$ExternalSyntheticLambda3.f$0 = z;
            textFieldDefaults$$ExternalSyntheticLambda3.f$1 = z3;
            textFieldDefaults$$ExternalSyntheticLambda3.f$2 = interactionSource;
            textFieldDefaults$$ExternalSyntheticLambda3.f$3 = textFieldColorsColors;
            VarHandle.storeStoreFence();
            textFieldColors2 = textFieldColorsColors;
            paddingValues2 = paddingValuesM1713contentPaddingWithoutLabela9UjIt4$default;
            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(245572296, true, textFieldDefaults$$ExternalSyntheticLambda3, composer, 54);
        } else {
            paddingValues2 = paddingValuesM1713contentPaddingWithoutLabela9UjIt4$default;
            textFieldColors2 = textFieldColorsColors;
            function2RememberComposableLambda = function27;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(320881373, i, i2, "androidx.compose.material3.TextFieldDefaults.decorator (TextFieldDefaults.kt:178)");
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

    public final TextFieldColors defaultTextFieldColors$material3(ColorScheme colorScheme, TextSelectionColors textSelectionColors) {
        TextFieldColors defaultTextFieldColorsCached$material3 = colorScheme.getDefaultTextFieldColorsCached$material3();
        if (defaultTextFieldColorsCached$material3 != null) {
            if (!Intrinsics.areEqual(defaultTextFieldColorsCached$material3.getTextSelectionColors(), textSelectionColors)) {
                defaultTextFieldColorsCached$material3 = defaultTextFieldColorsCached$material3.m1666copyejIjP34(defaultTextFieldColorsCached$material3.focusedTextColor, defaultTextFieldColorsCached$material3.unfocusedTextColor, defaultTextFieldColorsCached$material3.disabledTextColor, defaultTextFieldColorsCached$material3.errorTextColor, defaultTextFieldColorsCached$material3.focusedContainerColor, defaultTextFieldColorsCached$material3.unfocusedContainerColor, defaultTextFieldColorsCached$material3.disabledContainerColor, defaultTextFieldColorsCached$material3.errorContainerColor, defaultTextFieldColorsCached$material3.cursorColor, defaultTextFieldColorsCached$material3.errorCursorColor, ((-22529) & 1024) != 0 ? defaultTextFieldColorsCached$material3.textSelectionColors : textSelectionColors, ((-22529) & 2048) != 0 ? defaultTextFieldColorsCached$material3.focusedIndicatorColor : 0L, ((-22529) & 4096) != 0 ? defaultTextFieldColorsCached$material3.unfocusedIndicatorColor : 0L, defaultTextFieldColorsCached$material3.disabledIndicatorColor, ((-22529) & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? defaultTextFieldColorsCached$material3.errorIndicatorColor : 0L, defaultTextFieldColorsCached$material3.focusedLeadingIconColor, defaultTextFieldColorsCached$material3.unfocusedLeadingIconColor, defaultTextFieldColorsCached$material3.disabledLeadingIconColor, defaultTextFieldColorsCached$material3.errorLeadingIconColor, defaultTextFieldColorsCached$material3.focusedTrailingIconColor, defaultTextFieldColorsCached$material3.unfocusedTrailingIconColor, defaultTextFieldColorsCached$material3.disabledTrailingIconColor, defaultTextFieldColorsCached$material3.errorTrailingIconColor, defaultTextFieldColorsCached$material3.focusedLabelColor, defaultTextFieldColorsCached$material3.unfocusedLabelColor, defaultTextFieldColorsCached$material3.disabledLabelColor, defaultTextFieldColorsCached$material3.errorLabelColor, defaultTextFieldColorsCached$material3.focusedPlaceholderColor, defaultTextFieldColorsCached$material3.unfocusedPlaceholderColor, defaultTextFieldColorsCached$material3.disabledPlaceholderColor, defaultTextFieldColorsCached$material3.errorPlaceholderColor, defaultTextFieldColorsCached$material3.focusedSupportingTextColor, defaultTextFieldColorsCached$material3.unfocusedSupportingTextColor, defaultTextFieldColorsCached$material3.disabledSupportingTextColor, defaultTextFieldColorsCached$material3.errorSupportingTextColor, defaultTextFieldColorsCached$material3.focusedPrefixColor, defaultTextFieldColorsCached$material3.unfocusedPrefixColor, defaultTextFieldColorsCached$material3.disabledPrefixColor, defaultTextFieldColorsCached$material3.errorPrefixColor, defaultTextFieldColorsCached$material3.focusedSuffixColor, defaultTextFieldColorsCached$material3.unfocusedSuffixColor, defaultTextFieldColorsCached$material3.disabledSuffixColor, defaultTextFieldColorsCached$material3.errorSuffixColor);
                colorScheme.setDefaultTextFieldColorsCached$material3(defaultTextFieldColorsCached$material3);
            }
            if (defaultTextFieldColorsCached$material3 != null) {
                return defaultTextFieldColorsCached$material3;
            }
        }
        FilledTextFieldTokens filledTextFieldTokens = FilledTextFieldTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusInputColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledInputColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken3), Color.m3001getGreenimpl(jFromToken3), Color.m2999getBlueimpl(jFromToken3), filledTextFieldTokens.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(jFromToken3));
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorInputColor());
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor());
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor());
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor());
        long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor());
        long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getCaretColor());
        long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorFocusCaretColor());
        long jFromToken11 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusActiveIndicatorColor());
        long jFromToken12 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getActiveIndicatorColor());
        long jFromToken13 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledActiveIndicatorColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken13), Color.m3001getGreenimpl(jFromToken13), Color.m2999getBlueimpl(jFromToken13), filledTextFieldTokens.getDisabledActiveIndicatorOpacity(), Color.m3000getColorSpaceimpl(jFromToken13));
        long jFromToken14 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorActiveIndicatorColor());
        long jFromToken15 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusLeadingIconColor());
        long jFromToken16 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getLeadingIconColor());
        long jFromToken17 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledLeadingIconColor());
        long jColor3 = ColorKt.Color(Color.m3002getRedimpl(jFromToken17), Color.m3001getGreenimpl(jFromToken17), Color.m2999getBlueimpl(jFromToken17), filledTextFieldTokens.getDisabledLeadingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken17));
        long jFromToken18 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorLeadingIconColor());
        long jFromToken19 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusTrailingIconColor());
        long jFromToken20 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getTrailingIconColor());
        long jFromToken21 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledTrailingIconColor());
        long jColor4 = ColorKt.Color(Color.m3002getRedimpl(jFromToken21), Color.m3001getGreenimpl(jFromToken21), Color.m2999getBlueimpl(jFromToken21), filledTextFieldTokens.getDisabledTrailingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken21));
        long jFromToken22 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorTrailingIconColor());
        long jFromToken23 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusLabelColor());
        long jFromToken24 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getLabelColor());
        long jFromToken25 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledLabelColor());
        long jColor5 = ColorKt.Color(Color.m3002getRedimpl(jFromToken25), Color.m3001getGreenimpl(jFromToken25), Color.m2999getBlueimpl(jFromToken25), filledTextFieldTokens.getDisabledLabelOpacity(), Color.m3000getColorSpaceimpl(jFromToken25));
        long jFromToken26 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorLabelColor());
        long jFromToken27 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPlaceholderColor());
        long jFromToken28 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPlaceholderColor());
        long jFromToken29 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledInputColor());
        long jColor6 = ColorKt.Color(Color.m3002getRedimpl(jFromToken29), Color.m3001getGreenimpl(jFromToken29), Color.m2999getBlueimpl(jFromToken29), filledTextFieldTokens.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(jFromToken29));
        long jFromToken30 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPlaceholderColor());
        long jFromToken31 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusSupportingColor());
        long jFromToken32 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getSupportingColor());
        long jFromToken33 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledSupportingColor());
        long jColor7 = ColorKt.Color(Color.m3002getRedimpl(jFromToken33), Color.m3001getGreenimpl(jFromToken33), Color.m2999getBlueimpl(jFromToken33), filledTextFieldTokens.getDisabledSupportingOpacity(), Color.m3000getColorSpaceimpl(jFromToken33));
        long jFromToken34 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorSupportingColor());
        long jFromToken35 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor());
        long jFromToken36 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor());
        long jFromToken37 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor());
        long jColor8 = ColorKt.Color(Color.m3002getRedimpl(jFromToken37), Color.m3001getGreenimpl(jFromToken37), Color.m2999getBlueimpl(jFromToken37), filledTextFieldTokens.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(jFromToken37));
        long jFromToken38 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor());
        long jFromToken39 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor());
        long jFromToken40 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor());
        long jFromToken41 = ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor());
        TextFieldColors textFieldColors = new TextFieldColors(jFromToken, jFromToken2, jColor, jFromToken4, jFromToken5, jFromToken6, jFromToken7, jFromToken8, jFromToken9, jFromToken10, textSelectionColors, jFromToken11, jFromToken12, jColor2, jFromToken14, jFromToken15, jFromToken16, jColor3, jFromToken18, jFromToken19, jFromToken20, jColor4, jFromToken22, jFromToken23, jFromToken24, jColor5, jFromToken26, jFromToken27, jFromToken28, jColor6, jFromToken30, jFromToken31, jFromToken32, jColor7, jFromToken34, jFromToken35, jFromToken36, jColor8, jFromToken38, jFromToken39, jFromToken40, ColorKt.Color(Color.m3002getRedimpl(jFromToken41), Color.m3001getGreenimpl(jFromToken41), Color.m2999getBlueimpl(jFromToken41), filledTextFieldTokens.getDisabledInputOpacity(), Color.m3000getColorSpaceimpl(jFromToken41)), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor()));
        colorScheme.setDefaultTextFieldColorsCached$material3(textFieldColors);
        return textFieldColors;
    }

    public final Shape getFilledShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(611926497, i, -1, "androidx.compose.material3.TextFieldDefaults.<get-filledShape> (TextFieldDefaults.kt:769)");
        }
        Shape shape = getShape(composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shape;
    }

    /* renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m1721getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* renamed from: getFocusedIndicatorThickness-D9Ej5fM, reason: not valid java name */
    public final float m1722getFocusedIndicatorThicknessD9Ej5fM() {
        return FocusedIndicatorThickness;
    }

    /* renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m1723getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m1724getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    public final Shape getOutlinedShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-584749279, i, -1, "androidx.compose.material3.TextFieldDefaults.<get-outlinedShape> (TextFieldDefaults.kt:761)");
        }
        Shape shape = OutlinedTextFieldDefaults.INSTANCE.getShape(composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shape;
    }

    public final Shape getShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1941327459, i, -1, "androidx.compose.material3.TextFieldDefaults.<get-shape> (TextFieldDefaults.kt:68)");
        }
        Shape value = ShapesKt.getValue(FilledTextFieldTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m1725getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }

    /* renamed from: getUnfocusedIndicatorThickness-D9Ej5fM, reason: not valid java name */
    public final float m1726getUnfocusedIndicatorThicknessD9Ej5fM() {
        return UnfocusedIndicatorThickness;
    }

    /* renamed from: indicatorLine-AWlRVLg, reason: not valid java name */
    public final Modifier m1727indicatorLineAWlRVLg(Modifier modifier, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2) {
        return modifier.then(new IndicatorLineElement(z, z2, interactionSource, textFieldColors, shape, f, f2));
    }

    @Deprecated
    /* renamed from: outlinedTextFieldPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1728outlinedTextFieldPaddinga9UjIt4(float f, float f2, float f3, float f4) {
        return OutlinedTextFieldDefaults.INSTANCE.m1514contentPaddinga9UjIt4(f, f2, f3, f4);
    }

    /* renamed from: supportingTextPadding-a9UjIt4$material3, reason: not valid java name */
    public final PaddingValues m1729supportingTextPaddinga9UjIt4$material3(float f, float f2, float f3, float f4) {
        return PaddingKt.m461PaddingValuesa9UjIt4(f, f2, f3, f4);
    }

    @Deprecated
    /* renamed from: textFieldWithLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1730textFieldWithLabelPaddinga9UjIt4(float f, float f2, float f3, float f4) {
        return m1719contentPaddingWithLabela9UjIt4(f, f2, f3, f4);
    }

    @Deprecated
    /* renamed from: textFieldWithoutLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m1731textFieldWithoutLabelPaddinga9UjIt4(float f, float f2, float f3, float f4) {
        return m1720contentPaddingWithoutLabela9UjIt4(f, f2, f3, f4);
    }
}

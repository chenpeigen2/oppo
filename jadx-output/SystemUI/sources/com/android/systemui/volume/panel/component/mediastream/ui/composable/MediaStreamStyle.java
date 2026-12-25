package com.android.systemui.volume.panel.component.mediastream.ui.composable;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaStreamStyle {
    public static final Companion Companion = new Companion();
    public final long backgroundColor;
    public final long deviceIconColor;
    private final TextStyle deviceNameTextStyle;
    private final TextStyle labelTextStyle;
    public final float paddingStart;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MediaStreamStyle style(boolean z, Composer composer, int i) {
            MediaStreamStyle mediaStreamStyle;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(591525269, i, -1, "com.android.systemui.volume.panel.component.mediastream.ui.composable.MediaStreamStyle.Companion.style (MediaStreamStyle.kt:38)");
            }
            if (z) {
                composer.startReplaceGroup(-121360578);
                float fM4514constructorimpl = Dp.m4514constructorimpl(18.0f);
                long jM5006getSurfaceEffect10d7_KjU = ((AndroidColorScheme) composer.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5006getSurfaceEffect10d7_KjU();
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                TextStyle labelMedium = materialTheme.getTypography(composer, 0).getLabelMedium();
                TextStyle textStyleM4232copyp1EtxEg = labelMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? labelMedium.spanStyle.m4189getColor0d7_KjU() : materialTheme.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU(), (16645977 & 2) != 0 ? labelMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? labelMedium.spanStyle.getFontWeight() : null, labelMedium.spanStyle.m4191getFontStyle4Lr2A7w(), labelMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? labelMedium.spanStyle.getFontFamily() : null, labelMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? labelMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, labelMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), labelMedium.spanStyle.getTextGeometricTransform(), labelMedium.spanStyle.getLocaleList(), labelMedium.spanStyle.m4187getBackground0d7_KjU(), labelMedium.spanStyle.getTextDecoration(), labelMedium.spanStyle.getShadow(), labelMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? labelMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? labelMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? labelMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, labelMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? labelMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? labelMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? labelMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? labelMedium.paragraphStyle.m4156getHyphensvmbZdU8() : 0, labelMedium.paragraphStyle.getTextMotion());
                TextStyle titleSmall = materialTheme.getTypography(composer, 0).getTitleSmall();
                mediaStreamStyle = new MediaStreamStyle(fM4514constructorimpl, jM5006getSurfaceEffect10d7_KjU, textStyleM4232copyp1EtxEg, titleSmall.m4232copyp1EtxEg((16645977 & 1) != 0 ? titleSmall.spanStyle.m4189getColor0d7_KjU() : materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), (16645977 & 2) != 0 ? titleSmall.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? titleSmall.spanStyle.getFontWeight() : null, titleSmall.spanStyle.m4191getFontStyle4Lr2A7w(), titleSmall.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? titleSmall.spanStyle.getFontFamily() : null, titleSmall.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? titleSmall.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, titleSmall.spanStyle.m4188getBaselineShift5SSeXJ0(), titleSmall.spanStyle.getTextGeometricTransform(), titleSmall.spanStyle.getLocaleList(), titleSmall.spanStyle.m4187getBackground0d7_KjU(), titleSmall.spanStyle.getTextDecoration(), titleSmall.spanStyle.getShadow(), titleSmall.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? titleSmall.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? titleSmall.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? titleSmall.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, titleSmall.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? titleSmall.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? titleSmall.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? titleSmall.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? titleSmall.paragraphStyle.m4156getHyphensvmbZdU8() : 0, titleSmall.paragraphStyle.getTextMotion()), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU());
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-120667790);
                float fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
                composer.startReplaceGroup(-120440684);
                MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                long jM1189getSurface0d7_KjU = materialTheme2.getColorScheme(composer, 0).m1189getSurface0d7_KjU();
                composer.endReplaceGroup();
                TextStyle labelMedium2 = materialTheme2.getTypography(composer, 0).getLabelMedium();
                TextStyle textStyleM4232copyp1EtxEg2 = labelMedium2.m4232copyp1EtxEg((16645977 & 1) != 0 ? labelMedium2.spanStyle.m4189getColor0d7_KjU() : materialTheme2.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), (16645977 & 2) != 0 ? labelMedium2.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? labelMedium2.spanStyle.getFontWeight() : null, labelMedium2.spanStyle.m4191getFontStyle4Lr2A7w(), labelMedium2.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? labelMedium2.spanStyle.getFontFamily() : null, labelMedium2.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? labelMedium2.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, labelMedium2.spanStyle.m4188getBaselineShift5SSeXJ0(), labelMedium2.spanStyle.getTextGeometricTransform(), labelMedium2.spanStyle.getLocaleList(), labelMedium2.spanStyle.m4187getBackground0d7_KjU(), labelMedium2.spanStyle.getTextDecoration(), labelMedium2.spanStyle.getShadow(), labelMedium2.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? labelMedium2.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? labelMedium2.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? labelMedium2.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, labelMedium2.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? labelMedium2.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? labelMedium2.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? labelMedium2.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? labelMedium2.paragraphStyle.m4156getHyphensvmbZdU8() : 0, labelMedium2.paragraphStyle.getTextMotion());
                TextStyle titleMedium = materialTheme2.getTypography(composer, 0).getTitleMedium();
                mediaStreamStyle = new MediaStreamStyle(fM4514constructorimpl2, jM1189getSurface0d7_KjU, textStyleM4232copyp1EtxEg2, titleMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? titleMedium.spanStyle.m4189getColor0d7_KjU() : materialTheme2.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), (16645977 & 2) != 0 ? titleMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? titleMedium.spanStyle.getFontWeight() : null, titleMedium.spanStyle.m4191getFontStyle4Lr2A7w(), titleMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? titleMedium.spanStyle.getFontFamily() : null, titleMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? titleMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, titleMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), titleMedium.spanStyle.getTextGeometricTransform(), titleMedium.spanStyle.getLocaleList(), titleMedium.spanStyle.m4187getBackground0d7_KjU(), titleMedium.spanStyle.getTextDecoration(), titleMedium.spanStyle.getShadow(), titleMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? titleMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? titleMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? titleMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, titleMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? titleMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? titleMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? titleMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? titleMedium.paragraphStyle.m4156getHyphensvmbZdU8() : 0, titleMedium.paragraphStyle.getTextMotion()), materialTheme2.getColorScheme(composer, 0).m1180getPrimary0d7_KjU());
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return mediaStreamStyle;
        }
    }

    public MediaStreamStyle(float f, long j, TextStyle textStyle, TextStyle textStyle2, long j2) {
        this.paddingStart = f;
        this.backgroundColor = j;
        this.labelTextStyle = textStyle;
        this.deviceNameTextStyle = textStyle2;
        this.deviceIconColor = j2;
    }

    public final TextStyle component3() {
        return this.labelTextStyle;
    }

    public final TextStyle component4() {
        return this.deviceNameTextStyle;
    }

    /* renamed from: copy-wQJk5xk, reason: not valid java name */
    public final MediaStreamStyle m6930copywQJk5xk(float f, long j, TextStyle textStyle, TextStyle textStyle2, long j2) {
        return new MediaStreamStyle(f, j, textStyle, textStyle2, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaStreamStyle)) {
            return false;
        }
        MediaStreamStyle mediaStreamStyle = (MediaStreamStyle) obj;
        if (!Dp.m4515equalsimpl0(this.paddingStart, mediaStreamStyle.paddingStart)) {
            return false;
        }
        long j = mediaStreamStyle.backgroundColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.backgroundColor, j) && Intrinsics.areEqual(this.labelTextStyle, mediaStreamStyle.labelTextStyle) && Intrinsics.areEqual(this.deviceNameTextStyle, mediaStreamStyle.deviceNameTextStyle) && ULong.m10838equalsimpl0(this.deviceIconColor, mediaStreamStyle.deviceIconColor);
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m6931getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    /* renamed from: getDeviceIconColor-0d7_KjU, reason: not valid java name */
    public final long m6932getDeviceIconColor0d7_KjU() {
        return this.deviceIconColor;
    }

    public final TextStyle getDeviceNameTextStyle() {
        return this.deviceNameTextStyle;
    }

    public final TextStyle getLabelTextStyle() {
        return this.labelTextStyle;
    }

    /* renamed from: getPaddingStart-D9Ej5fM, reason: not valid java name */
    public final float m6933getPaddingStartD9Ej5fM() {
        return this.paddingStart;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        int iHashCode = Float.hashCode(this.paddingStart) * 31;
        Color.Companion companion2 = Color.Companion;
        return Long.hashCode(this.deviceIconColor) + RecordingInputConnection$$ExternalSyntheticOutline0.m(this.deviceNameTextStyle, RecordingInputConnection$$ExternalSyntheticOutline0.m(this.labelTextStyle, ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.backgroundColor), 31), 31);
    }

    public String toString() {
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.paddingStart);
        String strM3003toStringimpl = Color.m3003toStringimpl(this.backgroundColor);
        TextStyle textStyle = this.labelTextStyle;
        TextStyle textStyle2 = this.deviceNameTextStyle;
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.deviceIconColor);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("MediaStreamStyle(paddingStart=", strM4516toStringimpl, ", backgroundColor=", strM3003toStringimpl, ", labelTextStyle=");
        sbM.append(textStyle);
        sbM.append(", deviceNameTextStyle=");
        sbM.append(textStyle2);
        sbM.append(", deviceIconColor=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl2, ")");
    }
}

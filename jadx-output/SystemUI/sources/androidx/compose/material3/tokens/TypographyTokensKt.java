package androidx.compose.material3.tokens;

import androidx.compose.material3.internal.DefaultPlatformTextStyle_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.LineHeightStyle;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TypographyTokensKt {
    private static final LineHeightStyle DefaultLineHeightStyle;
    private static final TextStyle DefaultTextStyle;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.Alignment.Companion.m4438getCenterPIaL0Z0(), LineHeightStyle.Trim.Companion.m4449getNoneEVpEnUU());
        DefaultLineHeightStyle = lineHeightStyle;
        TextStyle textStyle = TextStyle.Companion.getDefault();
        DefaultTextStyle = textStyle.m4232copyp1EtxEg((16645977 & 1) != 0 ? textStyle.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? textStyle.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, textStyle.spanStyle.m4191getFontStyle4Lr2A7w(), textStyle.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, textStyle.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? textStyle.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, textStyle.spanStyle.m4188getBaselineShift5SSeXJ0(), textStyle.spanStyle.getTextGeometricTransform(), textStyle.spanStyle.getLocaleList(), textStyle.spanStyle.m4187getBackground0d7_KjU(), textStyle.spanStyle.getTextDecoration(), textStyle.spanStyle.getShadow(), textStyle.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? textStyle.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? textStyle.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? textStyle.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, textStyle.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? textStyle.platformStyle : DefaultPlatformTextStyle_androidKt.defaultPlatformTextStyle(), (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : lineHeightStyle, (16645977 & 2097152) != 0 ? textStyle.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? textStyle.paragraphStyle.m4156getHyphensvmbZdU8() : 0, textStyle.paragraphStyle.getTextMotion());
    }

    public static final LineHeightStyle getDefaultLineHeightStyle() {
        return DefaultLineHeightStyle;
    }

    public static final TextStyle getDefaultTextStyle() {
        return DefaultTextStyle;
    }
}

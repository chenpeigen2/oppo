package androidx.compose.ui.unit;

import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FontScaling {
    float getFontScale();

    /* renamed from: toDp-GaN1DYA */
    default float mo234toDpGaN1DYA(long j) {
        if (!TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(j), TextUnitType.Companion.m4598getSpUIouoOA())) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        FontScaleConverterFactory fontScaleConverterFactory = FontScaleConverterFactory.INSTANCE;
        float fontScale = getFontScale();
        fontScaleConverterFactory.getClass();
        if (fontScale < 1.03f) {
            return Dp.m4514constructorimpl(getFontScale() * TextUnit.m4585getValueimpl(j));
        }
        FontScaleConverter fontScaleConverterForScale = fontScaleConverterFactory.forScale(getFontScale());
        if (fontScaleConverterForScale != null) {
            return Dp.m4514constructorimpl(fontScaleConverterForScale.convertSpToDp(TextUnit.m4585getValueimpl(j)));
        }
        return Dp.m4514constructorimpl(getFontScale() * TextUnit.m4585getValueimpl(j));
    }

    /* renamed from: toSp-0xMU5do */
    default long mo241toSp0xMU5do(float f) {
        FontScaleConverterFactory fontScaleConverterFactory = FontScaleConverterFactory.INSTANCE;
        float fontScale = getFontScale();
        fontScaleConverterFactory.getClass();
        if (fontScale < 1.03f) {
            return TextUnitKt.pack(f / getFontScale(), 4294967296L);
        }
        FontScaleConverter fontScaleConverterForScale = fontScaleConverterFactory.forScale(getFontScale());
        return TextUnitKt.pack(fontScaleConverterForScale != null ? fontScaleConverterForScale.convertDpToSp(f) : f / getFontScale(), 4294967296L);
    }
}

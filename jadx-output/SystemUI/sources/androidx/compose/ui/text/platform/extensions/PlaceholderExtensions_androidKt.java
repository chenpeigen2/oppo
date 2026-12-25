package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.emoji2.text.EmojiSpan;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PlaceholderExtensions_androidKt {
    public static final void setPlaceholders(Spannable spannable, List<AnnotatedString.Range> list, Density density) {
        int i;
        int i2;
        int i3;
        Density density2;
        int i4;
        float f;
        int size = list.size();
        int i5 = 0;
        while (i5 < size) {
            AnnotatedString.Range range = list.get(i5);
            Placeholder placeholder = (Placeholder) range.item;
            int i6 = range.start;
            int i7 = range.end;
            for (Object obj : spannable.getSpans(i6, i7, EmojiSpan.class)) {
                spannable.removeSpan((EmojiSpan) obj);
            }
            float fM4585getValueimpl = TextUnit.m4585getValueimpl(placeholder.m4168getWidthXSAIIZE());
            long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(placeholder.m4168getWidthXSAIIZE());
            TextUnitType.Companion companion = TextUnitType.Companion;
            if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
                i = i5;
                i2 = 0;
            } else {
                i = i5;
                i2 = TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA()) ? 1 : 2;
            }
            float fM4585getValueimpl2 = TextUnit.m4585getValueimpl(placeholder.m4166getHeightXSAIIZE());
            long jM4584getTypeUIouoOA2 = TextUnit.m4584getTypeUIouoOA(placeholder.m4166getHeightXSAIIZE());
            int i8 = TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA2, companion.m4598getSpUIouoOA()) ? 0 : TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA2, companion.m4597getEmUIouoOA()) ? 1 : 2;
            int iM4167getPlaceholderVerticalAlignJ6kI3mc = placeholder.m4167getPlaceholderVerticalAlignJ6kI3mc();
            PlaceholderVerticalAlign.Companion companion2 = PlaceholderVerticalAlign.Companion;
            if (iM4167getPlaceholderVerticalAlignJ6kI3mc == companion2.m4170getAboveBaselineJ6kI3mc()) {
                density2 = density;
                f = fM4585getValueimpl2;
                i4 = 0;
            } else if (iM4167getPlaceholderVerticalAlignJ6kI3mc == companion2.m4176getTopJ6kI3mc()) {
                density2 = density;
                f = fM4585getValueimpl2;
                i4 = 1;
            } else if (iM4167getPlaceholderVerticalAlignJ6kI3mc == companion2.m4171getBottomJ6kI3mc()) {
                density2 = density;
                f = fM4585getValueimpl2;
                i4 = 2;
            } else {
                if (iM4167getPlaceholderVerticalAlignJ6kI3mc == companion2.m4172getCenterJ6kI3mc()) {
                    i3 = 3;
                } else if (iM4167getPlaceholderVerticalAlignJ6kI3mc == companion2.m4175getTextTopJ6kI3mc()) {
                    i3 = 4;
                } else if (iM4167getPlaceholderVerticalAlignJ6kI3mc == companion2.m4173getTextBottomJ6kI3mc()) {
                    i3 = 5;
                } else {
                    if (iM4167getPlaceholderVerticalAlignJ6kI3mc != companion2.m4174getTextCenterJ6kI3mc()) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Invalid PlaceholderVerticalAlign");
                        return;
                    }
                    i3 = 6;
                }
                density2 = density;
                i4 = i3;
                f = fM4585getValueimpl2;
            }
            SpannableExtensions_androidKt.setSpan(spannable, new PlaceholderSpan(fM4585getValueimpl, i2, f, i8, density2, i4), i6, i7);
            i5 = i + 1;
        }
    }
}

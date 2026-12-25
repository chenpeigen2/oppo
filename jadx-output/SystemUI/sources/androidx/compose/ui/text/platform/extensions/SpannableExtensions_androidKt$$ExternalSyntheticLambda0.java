package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SpannableExtensions_androidKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ Spannable f$0;
    public /* synthetic */ Function4 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Spannable spannable = this.f$0;
        Function4 function4 = this.f$1;
        SpanStyle spanStyle = (SpanStyle) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        FontFamily fontFamily = spanStyle.getFontFamily();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontStyle fontStyleM4191getFontStyle4Lr2A7w = spanStyle.m4191getFontStyle4Lr2A7w();
        FontStyle fontStyleM4274boximpl = FontStyle.m4274boximpl(fontStyleM4191getFontStyle4Lr2A7w != null ? fontStyleM4191getFontStyle4Lr2A7w.value : FontStyle.Companion.m4279getNormal_LCdwA());
        FontSynthesis fontSynthesisM4192getFontSynthesisZQGJjVo = spanStyle.m4192getFontSynthesisZQGJjVo();
        spannable.setSpan(new TypefaceSpan((Typeface) function4.invoke(fontFamily, fontWeight, fontStyleM4274boximpl, FontSynthesis.m4280boximpl(fontSynthesisM4192getFontSynthesisZQGJjVo != null ? fontSynthesisM4192getFontSynthesisZQGJjVo.value : FontSynthesis.Companion.m4282getAllGVVA2EU()))), iIntValue, iIntValue2, 33);
        return Unit.INSTANCE;
    }
}

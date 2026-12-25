package androidx.compose.ui.text.platform;

import android.text.TextUtils;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.EmojiSupportMatch;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Density;
import java.util.List;
import java.util.Locale;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AndroidParagraphIntrinsics_androidKt {
    public static final ParagraphIntrinsics ActualParagraphIntrinsics(String str, TextStyle textStyle, List<? extends AnnotatedString.Range> list, List<AnnotatedString.Range> list2, Density density, FontFamily.Resolver resolver) {
        return new AndroidParagraphIntrinsics(str, textStyle, list, list2, resolver, density);
    }

    public static final boolean access$getHasEmojiCompat(TextStyle textStyle) {
        PlatformParagraphStyle paragraphStyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        EmojiSupportMatch emojiSupportMatchM4130boximpl = (platformStyle == null || (paragraphStyle = platformStyle.getParagraphStyle()) == null) ? null : EmojiSupportMatch.m4130boximpl(paragraphStyle.m4177getEmojiSupportMatch_3YsG6Y());
        int iM4134getNone_3YsG6Y = EmojiSupportMatch.Companion.m4134getNone_3YsG6Y();
        boolean z = false;
        if (emojiSupportMatchM4130boximpl != null && emojiSupportMatchM4130boximpl.value == iM4134getNone_3YsG6Y) {
            z = true;
        }
        return !z;
    }

    /* renamed from: resolveTextDirectionHeuristics-HklW4sA, reason: not valid java name */
    public static final int m4367resolveTextDirectionHeuristicsHklW4sA(int i, LocaleList localeList) {
        Locale platformLocale;
        TextDirection.Companion companion = TextDirection.Companion;
        if (i == companion.m4462getContentOrLtrs_7Xco()) {
            return 2;
        }
        if (i == companion.m4463getContentOrRtls_7Xco()) {
            return 3;
        }
        if (i == companion.m4464getLtrs_7Xco()) {
            return 0;
        }
        if (i == companion.m4465getRtls_7Xco()) {
            return 1;
        }
        if (i != companion.m4461getContents_7Xco() && i != companion.m4466getUnspecifieds_7Xco()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Invalid TextDirection.");
            return 0;
        }
        if (localeList == null || (platformLocale = localeList.get(0).getPlatformLocale()) == null) {
            platformLocale = Locale.getDefault();
        }
        int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale(platformLocale);
        return (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) ? 2 : 3;
    }
}

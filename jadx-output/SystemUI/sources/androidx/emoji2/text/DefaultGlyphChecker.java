package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.emoji2.text.EmojiCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultGlyphChecker implements EmojiCompat.GlyphChecker {
    public static final ThreadLocal sStringBuilder = new ThreadLocal();
    public TextPaint mTextPaint;

    private static StringBuilder getStringBuilder() {
        ThreadLocal threadLocal = sStringBuilder;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    public final boolean hasGlyph(CharSequence charSequence, int i, int i2) {
        StringBuilder stringBuilder = getStringBuilder();
        stringBuilder.setLength(0);
        while (i < i2) {
            stringBuilder.append(charSequence.charAt(i));
            i++;
        }
        return this.mTextPaint.hasGlyph(stringBuilder.toString());
    }
}

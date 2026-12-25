package androidx.slice;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.text.Annotation;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.AlignmentSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Pair;
import androidx.versionedparcelable.CustomVersionedParcelable;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Arrays;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceItem extends CustomVersionedParcelable {
    public String mFormat;
    public String[] mHints;
    public SliceItemHolder mHolder;
    public Object mObj;
    public CharSequence mSanitizedText;
    public String mSubType;

    public SliceItem(Object obj, String str, String str2, List list) {
        this(obj, str, str2, (String[]) list.toArray(new String[list.size()]));
    }

    public static void fixSpannableText(Spannable spannable) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            Object obj2 = ((obj instanceof AlignmentSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof StyleSpan)) ? obj : null;
            if (obj2 != obj) {
                if (obj2 != null) {
                    spannable.setSpan(obj2, spannable.getSpanStart(obj), spannable.getSpanEnd(obj), spannable.getSpanFlags(obj));
                }
                spannable.removeSpan(obj);
            }
        }
    }

    public static CharSequence redactSpannableText(Spannable spannable) {
        Spannable spannableAppend = spannable;
        for (Annotation annotation : (Annotation[]) spannable.getSpans(0, spannable.length(), Annotation.class)) {
            if ("androidx.slice.content".equals(annotation.getKey()) && "sensitive".equals(annotation.getValue())) {
                int spanStart = spannable.getSpanStart(annotation);
                int spanEnd = spannable.getSpanEnd(annotation);
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(spannableAppend.subSequence(0, spanStart));
                int i = spanEnd - spanStart;
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < i; i2++) {
                    sb.append('*');
                }
                spannableAppend = spannableStringBuilderAppend.append((CharSequence) sb.toString()).append(spannableAppend.subSequence(spanEnd, spannable.length()));
            }
        }
        return spannableAppend;
    }

    public final void fireActionInternal(Context context, Intent intent) throws PendingIntent.CanceledException {
        ObjectsCompat.requireNonNull(this.mObj, "Object must be non-null for FORMAT_ACTION");
        Object obj = ((Pair) this.mObj).first;
        if (obj instanceof PendingIntent) {
            ((PendingIntent) obj).send(context, 0, intent, null, null);
        } else {
            obj.getClass();
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    public PendingIntent getAction() {
        ObjectsCompat.requireNonNull(this.mObj, "Object must be non-null");
        Object obj = ((Pair) this.mObj).first;
        if (obj instanceof PendingIntent) {
            return (PendingIntent) obj;
        }
        return null;
    }

    public String getFormat() {
        return this.mFormat;
    }

    public String[] getHintArray() {
        return this.mHints;
    }

    public List<String> getHints() {
        return Arrays.asList(this.mHints);
    }

    public IconCompat getIcon() {
        return (IconCompat) this.mObj;
    }

    public int getInt() {
        ObjectsCompat.requireNonNull(this.mObj, "Object must be non-null for FORMAT_INT");
        return ((Integer) this.mObj).intValue();
    }

    public long getLong() {
        ObjectsCompat.requireNonNull(this.mObj, "Object must be non-null for FORMAT_LONG");
        return ((Long) this.mObj).longValue();
    }

    public CharSequence getRedactedText() {
        CharSequence text = getText();
        if (text instanceof Spannable) {
            return redactSpannableText((Spannable) text);
        }
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            for (Annotation annotation : (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class)) {
                if ("androidx.slice.content".equals(annotation.getKey()) && "sensitive".equals(annotation.getValue())) {
                    return redactSpannableText(new SpannableString(text));
                }
            }
        }
        return text;
    }

    public RemoteInput getRemoteInput() {
        return (RemoteInput) this.mObj;
    }

    public CharSequence getSanitizedText() {
        if (this.mSanitizedText == null) {
            CharSequence text = getText();
            if (text instanceof Spannable) {
                fixSpannableText((Spannable) text);
            } else if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                int i = 0;
                Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
                int length = spans.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Object obj = spans[i];
                    if (!(obj instanceof AlignmentSpan) && !(obj instanceof ForegroundColorSpan) && !(obj instanceof RelativeSizeSpan) && !(obj instanceof StyleSpan)) {
                        SpannableString spannableString = new SpannableString(text);
                        fixSpannableText(spannableString);
                        text = spannableString;
                        break;
                    }
                    i++;
                }
            }
            this.mSanitizedText = text;
        }
        return this.mSanitizedText;
    }

    public Slice getSlice() {
        ObjectsCompat.requireNonNull(this.mObj, "Object must be non-null for FORMAT_SLICE");
        boolean zEquals = "action".equals(getFormat());
        Object obj = this.mObj;
        return zEquals ? (Slice) ((Pair) obj).second : (Slice) obj;
    }

    public String getSubType() {
        return this.mSubType;
    }

    public CharSequence getText() {
        return (CharSequence) this.mObj;
    }

    public final boolean hasAnyHints(String... strArr) {
        for (String str : strArr) {
            if (ArrayUtils.contains(this.mHints, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.SliceItem.toString(java.lang.String):java.lang.String");
    }

    public SliceItem(Object obj, String str, String str2, String[] strArr) {
        this.mHints = strArr;
        this.mFormat = str;
        this.mSubType = str2;
        this.mObj = obj;
    }

    public SliceItem() {
        this.mHints = Slice.NO_HINTS;
        this.mFormat = "text";
        this.mSubType = null;
    }

    public SliceItem(PendingIntent pendingIntent, Slice slice, String str, String[] strArr) {
        this(new Pair(pendingIntent, slice), "action", str, strArr);
    }

    public final String toString() {
        return toString("");
    }
}

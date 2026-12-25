package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import androidx.emoji2.viewsintegration.EmojiInputFilter;
import androidx.emoji2.viewsintegration.EmojiTextViewHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AppCompatEmojiTextHelper {
    public final EmojiTextViewHelper mEmojiTextViewHelper;
    public final TextView mView;

    public AppCompatEmojiTextHelper(TextView textView) {
        this.mView = textView;
        EmojiTextViewHelper emojiTextViewHelper = new EmojiTextViewHelper();
        EmojiTextViewHelper.SkippingHelper19 skippingHelper19 = new EmojiTextViewHelper.SkippingHelper19();
        EmojiTextViewHelper.HelperInternal19 helperInternal19 = new EmojiTextViewHelper.HelperInternal19();
        helperInternal19.mTextView = textView;
        helperInternal19.mEnabled = true;
        EmojiInputFilter emojiInputFilter = new EmojiInputFilter();
        emojiInputFilter.mTextView = textView;
        VarHandle.storeStoreFence();
        helperInternal19.mEmojiInputFilter = emojiInputFilter;
        VarHandle.storeStoreFence();
        skippingHelper19.mHelperDelegate = helperInternal19;
        VarHandle.storeStoreFence();
        emojiTextViewHelper.mHelper = skippingHelper19;
        VarHandle.storeStoreFence();
        this.mEmojiTextViewHelper = emojiTextViewHelper;
    }

    public final InputFilter[] getFilters(InputFilter[] inputFilterArr) {
        return this.mEmojiTextViewHelper.mHelper.getFilters(inputFilterArr);
    }

    public final void loadFromAttributes(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.mView.getContext().obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            setEnabled(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setAllCaps(boolean z) {
        this.mEmojiTextViewHelper.setAllCaps(z);
    }

    public void setEnabled(boolean z) {
        this.mEmojiTextViewHelper.setEnabled(z);
    }
}

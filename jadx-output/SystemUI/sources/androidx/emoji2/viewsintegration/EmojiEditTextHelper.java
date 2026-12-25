package androidx.emoji2.viewsintegration;

import android.widget.EditText;
import androidx.core.util.Preconditions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmojiEditTextHelper {
    public EditText mEditText;
    public int mEmojiReplaceStrategy;
    public int mMaxEmojiCount;
    public EmojiTextWatcher mTextWatcher;

    public int getEmojiReplaceStrategy() {
        return this.mEmojiReplaceStrategy;
    }

    public int getMaxEmojiCount() {
        return this.mMaxEmojiCount;
    }

    public void setEmojiReplaceStrategy(int i) {
        this.mEmojiReplaceStrategy = i;
        this.mTextWatcher.setEmojiReplaceStrategy(i);
    }

    public void setEnabled(boolean z) throws Throwable {
        this.mTextWatcher.setEnabled(z);
    }

    public void setMaxEmojiCount(int i) {
        Preconditions.checkArgumentNonnegative(i, "maxEmojiCount should be greater than 0");
        this.mMaxEmojiCount = i;
        this.mTextWatcher.setMaxEmojiCount(i);
    }
}

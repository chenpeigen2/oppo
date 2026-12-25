package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.appcompat.R$styleable;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.viewsintegration.EmojiEditTextHelper;
import androidx.emoji2.viewsintegration.EmojiEditableFactory;
import androidx.emoji2.viewsintegration.EmojiInputConnection;
import androidx.emoji2.viewsintegration.EmojiKeyListener;
import androidx.emoji2.viewsintegration.EmojiTextWatcher;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AppCompatEmojiEditTextHelper {
    public final EmojiEditTextHelper mEmojiEditTextHelper;
    public final EditText mView;

    public AppCompatEmojiEditTextHelper(EditText editText) {
        this.mView = editText;
        EmojiEditTextHelper emojiEditTextHelper = new EmojiEditTextHelper();
        emojiEditTextHelper.mMaxEmojiCount = Integer.MAX_VALUE;
        emojiEditTextHelper.mEmojiReplaceStrategy = 0;
        emojiEditTextHelper.mEditText = editText;
        EmojiTextWatcher emojiTextWatcher = new EmojiTextWatcher();
        emojiTextWatcher.mMaxEmojiCount = Integer.MAX_VALUE;
        emojiTextWatcher.mEmojiReplaceStrategy = 0;
        emojiTextWatcher.mEditText = editText;
        emojiTextWatcher.mEnabled = true;
        VarHandle.storeStoreFence();
        emojiEditTextHelper.mTextWatcher = emojiTextWatcher;
        editText.addTextChangedListener(emojiTextWatcher);
        editText.setEditableFactory(EmojiEditableFactory.getInstance());
        VarHandle.storeStoreFence();
        this.mEmojiEditTextHelper = emojiEditTextHelper;
    }

    public final KeyListener getKeyListener(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        this.mEmojiEditTextHelper.getClass();
        if (keyListener instanceof EmojiKeyListener) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        EmojiKeyListener.EmojiCompatHandleKeyDownHelper emojiCompatHandleKeyDownHelper = new EmojiKeyListener.EmojiCompatHandleKeyDownHelper();
        EmojiKeyListener emojiKeyListener = new EmojiKeyListener();
        emojiKeyListener.mKeyListener = keyListener;
        emojiKeyListener.mEmojiCompatHandleKeyDownHelper = emojiCompatHandleKeyDownHelper;
        VarHandle.storeStoreFence();
        return emojiKeyListener;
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

    public final EmojiInputConnection onCreateInputConnection(InputConnection inputConnection, EditorInfo editorInfo) {
        EmojiEditTextHelper emojiEditTextHelper = this.mEmojiEditTextHelper;
        emojiEditTextHelper.getClass();
        if (inputConnection == null) {
            return null;
        }
        if (inputConnection instanceof EmojiInputConnection) {
            return (EmojiInputConnection) inputConnection;
        }
        EditText editText = emojiEditTextHelper.mEditText;
        EmojiInputConnection.EmojiCompatDeleteHelper emojiCompatDeleteHelper = new EmojiInputConnection.EmojiCompatDeleteHelper();
        EmojiInputConnection emojiInputConnection = new EmojiInputConnection(inputConnection, false);
        emojiInputConnection.mTextView = editText;
        emojiInputConnection.mEmojiCompatDeleteHelper = emojiCompatDeleteHelper;
        if (!EmojiCompat.isConfigured()) {
            VarHandle.storeStoreFence();
            return emojiInputConnection;
        }
        EmojiCompat.get().updateEditorInfo(editorInfo);
        VarHandle.storeStoreFence();
        return emojiInputConnection;
    }

    public void setEnabled(boolean z) {
        this.mEmojiEditTextHelper.setEnabled(z);
    }
}

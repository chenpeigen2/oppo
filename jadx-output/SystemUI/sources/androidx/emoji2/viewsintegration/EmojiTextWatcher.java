package androidx.emoji2.viewsintegration;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;
import java.lang.invoke.VarHandle;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmojiTextWatcher implements TextWatcher {
    public EditText mEditText;
    public int mEmojiReplaceStrategy;
    public boolean mEnabled;
    public InitCallbackImpl mInitCallback;
    public int mLastEditLength;
    public int mLastEditPosition;
    public int mMaxEmojiCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InitCallbackImpl extends EmojiCompat.InitCallback implements Runnable {
        public Reference mViewRef;

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onInitialized() {
            Handler handler;
            EditText editText = (EditText) this.mViewRef.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            EmojiTextWatcher.processTextOnEnablingEvent((EditText) this.mViewRef.get(), 1);
        }
    }

    public static void processTextOnEnablingEvent(EditText editText, int i) throws Throwable {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat emojiCompat = EmojiCompat.get();
            if (editableText == null) {
                length = 0;
            } else {
                emojiCompat.getClass();
                length = editableText.length();
            }
            emojiCompat.process(0, length, editableText, Integer.MAX_VALUE, 0);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) throws Throwable {
        if (!this.mEditText.isInEditMode() && this.mEnabled && EmojiCompat.isConfigured()) {
            int i = this.mLastEditPosition;
            int i2 = this.mLastEditLength;
            if (i2 > 0) {
                int loadState = EmojiCompat.get().getLoadState();
                if (loadState != 0) {
                    if (loadState == 1) {
                        EmojiCompat.get().process(i, i + i2, editable, this.mMaxEmojiCount, this.mEmojiReplaceStrategy);
                        return;
                    } else if (loadState != 3) {
                        return;
                    }
                }
                EmojiCompat.get().registerInitCallback(getInitCallback());
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public int getEmojiReplaceStrategy() {
        return this.mEmojiReplaceStrategy;
    }

    public EmojiCompat.InitCallback getInitCallback() {
        if (this.mInitCallback == null) {
            EditText editText = this.mEditText;
            InitCallbackImpl initCallbackImpl = new InitCallbackImpl();
            initCallbackImpl.mViewRef = new WeakReference(editText);
            VarHandle.storeStoreFence();
            this.mInitCallback = initCallbackImpl;
        }
        return this.mInitCallback;
    }

    public int getMaxEmojiCount() {
        return this.mMaxEmojiCount;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.mLastEditPosition = i;
        this.mLastEditLength = i3;
    }

    public void setEmojiReplaceStrategy(int i) {
        this.mEmojiReplaceStrategy = i;
    }

    public void setEnabled(boolean z) throws Throwable {
        if (this.mEnabled != z) {
            if (this.mInitCallback != null) {
                EmojiCompat emojiCompat = EmojiCompat.get();
                InitCallbackImpl initCallbackImpl = this.mInitCallback;
                emojiCompat.getClass();
                ArraySet<EmojiCompat.InitWithExecutor> arraySet = emojiCompat.mInitCallbacks;
                Preconditions.checkNotNull(initCallbackImpl, "initCallback cannot be null");
                ((ReentrantReadWriteLock) emojiCompat.mInitLock).writeLock().lock();
                try {
                    ArrayList arrayList = new ArrayList();
                    for (EmojiCompat.InitWithExecutor initWithExecutor : arraySet) {
                        if (initWithExecutor.mInitCallback == initCallbackImpl) {
                            arrayList.add(initWithExecutor);
                        }
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        arraySet.remove((EmojiCompat.InitWithExecutor) obj);
                    }
                    ((ReentrantReadWriteLock) emojiCompat.mInitLock).writeLock().unlock();
                } catch (Throwable th) {
                    ((ReentrantReadWriteLock) emojiCompat.mInitLock).writeLock().unlock();
                    throw th;
                }
            }
            this.mEnabled = z;
            if (z) {
                processTextOnEnablingEvent(this.mEditText, EmojiCompat.get().getLoadState());
            }
        }
    }

    public void setMaxEmojiCount(int i) {
        this.mMaxEmojiCount = i;
    }
}

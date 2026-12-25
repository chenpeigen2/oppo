package androidx.emoji2.viewsintegration;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
import java.lang.invoke.VarHandle;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EmojiInputFilter implements InputFilter {
    public InitCallbackImpl mInitCallback;
    public TextView mTextView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class InitCallbackImpl extends EmojiCompat.InitCallback implements Runnable {
        public Reference mEmojiInputFilterReference;
        public Reference mViewRef;

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        public final void onInitialized() {
            Handler handler;
            TextView textView = (TextView) this.mViewRef.get();
            if (textView == null || (handler = textView.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            InputFilter[] filters;
            TextView textView = (TextView) this.mViewRef.get();
            InputFilter inputFilter = (InputFilter) this.mEmojiInputFilterReference.get();
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return;
            }
            int length = 0;
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    if (textView.isAttachedToWindow()) {
                        CharSequence text = textView.getText();
                        EmojiCompat emojiCompat = EmojiCompat.get();
                        if (text != null) {
                            emojiCompat.getClass();
                            length = text.length();
                        }
                        CharSequence charSequenceProcess = emojiCompat.process(0, length, text, Integer.MAX_VALUE, 0);
                        if (text == charSequenceProcess) {
                            return;
                        }
                        int selectionStart = Selection.getSelectionStart(charSequenceProcess);
                        int selectionEnd = Selection.getSelectionEnd(charSequenceProcess);
                        textView.setText(charSequenceProcess);
                        if (charSequenceProcess instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequenceProcess;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r0 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence filter(java.lang.CharSequence r7, int r8, int r9, android.text.Spanned r10, int r11, int r12) {
        /*
            r6 = this;
            android.widget.TextView r0 = r6.mTextView
            boolean r0 = r0.isInEditMode()
            if (r0 == 0) goto L9
            goto L50
        L9:
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()
            int r0 = r0.getLoadState()
            if (r0 == 0) goto L51
            r1 = 1
            if (r0 == r1) goto L1a
            r8 = 3
            if (r0 == r8) goto L51
            goto L50
        L1a:
            if (r12 != 0) goto L2d
            if (r11 != 0) goto L2d
            int r10 = r10.length()
            if (r10 != 0) goto L2d
            android.widget.TextView r6 = r6.mTextView
            java.lang.CharSequence r6 = r6.getText()
            if (r7 != r6) goto L2d
            goto L50
        L2d:
            if (r7 == 0) goto L50
            if (r8 != 0) goto L39
            int r6 = r7.length()
            if (r9 != r6) goto L39
        L37:
            r3 = r7
            goto L3e
        L39:
            java.lang.CharSequence r7 = r7.subSequence(r8, r9)
            goto L37
        L3e:
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()
            int r2 = r3.length()
            r4 = 2147483647(0x7fffffff, float:NaN)
            r5 = 0
            r1 = 0
            java.lang.CharSequence r6 = r0.process(r1, r2, r3, r4, r5)
            return r6
        L50:
            return r7
        L51:
            androidx.emoji2.text.EmojiCompat r8 = androidx.emoji2.text.EmojiCompat.get()
            androidx.emoji2.text.EmojiCompat$InitCallback r6 = r6.getInitCallback()
            r8.registerInitCallback(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.viewsintegration.EmojiInputFilter.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
    }

    public EmojiCompat.InitCallback getInitCallback() {
        if (this.mInitCallback == null) {
            TextView textView = this.mTextView;
            InitCallbackImpl initCallbackImpl = new InitCallbackImpl();
            initCallbackImpl.mViewRef = new WeakReference(textView);
            initCallbackImpl.mEmojiInputFilterReference = new WeakReference(this);
            VarHandle.storeStoreFence();
            this.mInitCallback = initCallbackImpl;
        }
        return this.mInitCallback;
    }
}

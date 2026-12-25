package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;
import java.lang.invoke.VarHandle;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmojiProcessor {
    public int[] mEmojiAsDefaultStyleExceptions;
    public EmojiCompat.GlyphChecker mGlyphChecker;
    public MetadataRepo mMetadataRepo;
    public EmojiCompat.SpanFactory mSpanFactory;
    public boolean mUseEmojiAsDefaultStyle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface EmojiProcessCallback {
        Object getResult();

        boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProcessorSm {
        public int mCurrentDepth;
        public MetadataRepo.Node mCurrentNode;
        public int[] mEmojiAsDefaultStyleExceptions;
        public MetadataRepo.Node mFlushNode;
        public int mLastCodepoint;
        public MetadataRepo.Node mRootNode;
        public int mState;
        public boolean mUseEmojiAsDefaultStyle;

        public TypefaceEmojiRasterizer getCurrentMetadata() {
            return this.mCurrentNode.getData();
        }

        public TypefaceEmojiRasterizer getFlushMetadata() {
            return this.mFlushNode.getData();
        }

        public final void reset() {
            this.mState = 1;
            this.mCurrentNode = this.mRootNode;
            this.mCurrentDepth = 0;
        }

        public final boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
            int[] iArr = this.mEmojiAsDefaultStyleExceptions;
            if (this.mCurrentNode.getData().isDefaultEmoji() || this.mLastCodepoint == 65039) {
                return true;
            }
            return this.mUseEmojiAsDefaultStyle && (iArr == null || Arrays.binarySearch(iArr, this.mCurrentNode.getData().getCodepointAt(0)) < 0);
        }
    }

    public static boolean delete(Editable editable, KeyEvent keyEvent, boolean z) {
        EmojiSpan[] emojiSpanArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (emojiSpanArr = (EmojiSpan[]) editable.getSpans(selectionStart, selectionEnd, EmojiSpan.class)) != null && emojiSpanArr.length > 0) {
                for (EmojiSpan emojiSpan : emojiSpanArr) {
                    int spanStart = editable.getSpanStart(emojiSpan);
                    int spanEnd = editable.getSpanEnd(emojiSpan);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean hasGlyph(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if (typefaceEmojiRasterizer.getHasGlyph() == 0) {
            EmojiCompat.GlyphChecker glyphChecker = this.mGlyphChecker;
            typefaceEmojiRasterizer.getSdkAdded();
            typefaceEmojiRasterizer.setHasGlyph(((DefaultGlyphChecker) glyphChecker).hasGlyph(charSequence, i, i2));
        }
        return typefaceEmojiRasterizer.getHasGlyph() == 2;
    }

    public final Object process(CharSequence charSequence, int i, int i2, int i3, boolean z, EmojiProcessCallback emojiProcessCallback) {
        int i4;
        char c;
        MetadataRepo.Node rootNode = this.mMetadataRepo.getRootNode();
        boolean z2 = this.mUseEmojiAsDefaultStyle;
        int[] iArr = this.mEmojiAsDefaultStyleExceptions;
        ProcessorSm processorSm = new ProcessorSm();
        processorSm.mState = 1;
        processorSm.mRootNode = rootNode;
        processorSm.mCurrentNode = rootNode;
        processorSm.mUseEmojiAsDefaultStyle = z2;
        processorSm.mEmojiAsDefaultStyleExceptions = iArr;
        VarHandle.storeStoreFence();
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zHandleEmoji = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (iCharCount < i2 && i5 < i3 && zHandleEmoji) {
                SparseArray sparseArray = processorSm.mCurrentNode.mChildren;
                MetadataRepo.Node node = sparseArray == null ? null : (MetadataRepo.Node) sparseArray.get(iCodePointAt);
                if (processorSm.mState == 2) {
                    if (node != null) {
                        processorSm.mCurrentNode = node;
                        processorSm.mCurrentDepth++;
                    } else {
                        if (iCodePointAt == 65038) {
                            processorSm.reset();
                        } else if (iCodePointAt != 65039) {
                            if (processorSm.mCurrentNode.getData() == null) {
                                processorSm.reset();
                            } else if (processorSm.mCurrentDepth != 1 || processorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                                processorSm.mFlushNode = processorSm.mCurrentNode;
                                processorSm.reset();
                                c = 3;
                            } else {
                                processorSm.reset();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (node == null) {
                    processorSm.reset();
                    c = 1;
                } else {
                    processorSm.mState = 2;
                    processorSm.mCurrentNode = node;
                    processorSm.mCurrentDepth = 1;
                    c = 2;
                }
                processorSm.mLastCodepoint = iCodePointAt;
                if (c == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c == 3) {
                    if (z || !hasGlyph(charSequence, i4, iCharCount, processorSm.getFlushMetadata())) {
                        zHandleEmoji = emojiProcessCallback.handleEmoji(charSequence, i4, iCharCount, processorSm.getFlushMetadata());
                        i5++;
                    }
                }
            }
            break loop0;
        }
        if (processorSm.mState == 2 && processorSm.mCurrentNode.getData() != null && ((processorSm.mCurrentDepth > 1 || processorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) && i5 < i3 && zHandleEmoji && (z || !hasGlyph(charSequence, i4, iCharCount, processorSm.getCurrentMetadata())))) {
            emojiProcessCallback.handleEmoji(charSequence, i4, iCharCount, processorSm.getCurrentMetadata());
        }
        return emojiProcessCallback.getResult();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmojiProcessAddSpanCallback implements EmojiProcessCallback {
        public EmojiCompat.SpanFactory mSpanFactory;
        public UnprecomputeTextOnModificationSpannable spannable;

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if ((typefaceEmojiRasterizer.mCache & 4) > 0) {
                return true;
            }
            if (this.spannable == null) {
                this.spannable = new UnprecomputeTextOnModificationSpannable(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            ((EmojiCompat.DefaultSpanFactory) this.mSpanFactory).getClass();
            TypefaceEmojiSpan typefaceEmojiSpan = new TypefaceEmojiSpan();
            typefaceEmojiSpan.mTmpFontMetrics = new Paint.FontMetricsInt();
            typefaceEmojiSpan.mWidth = (short) -1;
            typefaceEmojiSpan.mHeight = (short) -1;
            typefaceEmojiSpan.mRatio = 1.0f;
            typefaceEmojiSpan.mRasterizer = typefaceEmojiRasterizer;
            this.spannable.setSpan(typefaceEmojiSpan, i, i2, 33);
            return true;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public UnprecomputeTextOnModificationSpannable getResult() {
            return this.spannable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmojiProcessLookupCallback implements EmojiProcessCallback {
        public final int mOffset;
        public int start = -1;
        public int end = -1;

        public EmojiProcessLookupCallback(int i) {
            this.mOffset = i;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            int i3 = this.mOffset;
            if (i > i3 || i3 >= i2) {
                return i2 <= i3;
            }
            this.start = i;
            this.end = i2;
            return false;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public EmojiProcessLookupCallback getResult() {
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MarkExclusionCallback implements EmojiProcessCallback {
        public String mExclusion;

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public final boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (!TextUtils.equals(charSequence.subSequence(i, i2), this.mExclusion)) {
                return true;
            }
            typefaceEmojiRasterizer.setExclusion(true);
            return false;
        }

        @Override // androidx.emoji2.text.EmojiProcessor.EmojiProcessCallback
        public MarkExclusionCallback getResult() {
            return this;
        }
    }
}

package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.text.TextPaint;
import android.view.inputmethod.EditorInfo;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.EmojiProcessor;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.emoji2.text.flatbuffer.Utf8;
import androidx.emoji2.text.flatbuffer.Utf8Safe;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EmojiCompat {
    public static final Object INSTANCE_LOCK = new Object();
    public static volatile EmojiCompat sInstance;
    public final int[] mEmojiAsDefaultStyleExceptions;
    public final int mEmojiSpanIndicatorColor;
    public final boolean mEmojiSpanIndicatorEnabled;
    public final GlyphChecker mGlyphChecker;
    public final CompatInternal mHelper;
    public final ArraySet mInitCallbacks;
    public final ReadWriteLock mInitLock;
    public volatile int mLoadState;
    public final int mMetadataLoadStrategy;
    public final MetadataRepoLoader mMetadataLoader;
    public final boolean mReplaceAll;
    public final SpanFactory mSpanFactory;
    public final boolean mUseEmojiAsDefaultStyle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class CompatInternal {
        public EmojiCompat mEmojiCompat;
        public volatile MetadataRepo mMetadataRepo;
        public volatile EmojiProcessor mProcessor;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.emoji2.text.EmojiCompat$CompatInternal$1, reason: invalid class name */
        public final class AnonymousClass1 extends MetadataRepoLoaderCallback {
            public /* synthetic */ CompatInternal this$0;

            @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
            public final void onFailed(Throwable th) {
                this.this$0.mEmojiCompat.onMetadataLoadFailed(th);
            }

            @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
            public final void onLoaded(MetadataRepo metadataRepo) {
                CompatInternal compatInternal = this.this$0;
                compatInternal.mMetadataRepo = metadataRepo;
                MetadataRepo metadataRepo2 = compatInternal.mMetadataRepo;
                EmojiCompat emojiCompat = compatInternal.mEmojiCompat;
                SpanFactory spanFactory = emojiCompat.mSpanFactory;
                GlyphChecker glyphChecker = emojiCompat.mGlyphChecker;
                boolean z = emojiCompat.mUseEmojiAsDefaultStyle;
                int[] iArr = emojiCompat.mEmojiAsDefaultStyleExceptions;
                Set<int[]> emojiExclusions = EmojiExclusions.getEmojiExclusions();
                EmojiProcessor emojiProcessor = new EmojiProcessor();
                emojiProcessor.mSpanFactory = spanFactory;
                emojiProcessor.mMetadataRepo = metadataRepo2;
                emojiProcessor.mGlyphChecker = glyphChecker;
                emojiProcessor.mUseEmojiAsDefaultStyle = z;
                emojiProcessor.mEmojiAsDefaultStyleExceptions = iArr;
                if (!emojiExclusions.isEmpty()) {
                    for (int[] iArr2 : emojiExclusions) {
                        String str = new String(iArr2, 0, iArr2.length);
                        EmojiProcessor.MarkExclusionCallback markExclusionCallback = new EmojiProcessor.MarkExclusionCallback();
                        markExclusionCallback.mExclusion = str;
                        VarHandle.storeStoreFence();
                        emojiProcessor.process(str, 0, str.length(), 1, true, markExclusionCallback);
                    }
                }
                VarHandle.storeStoreFence();
                compatInternal.mProcessor = emojiProcessor;
                EmojiCompat emojiCompat2 = compatInternal.mEmojiCompat;
                ArraySet arraySet = emojiCompat2.mInitCallbacks;
                ArrayList arrayList = new ArrayList(arraySet.getSize());
                ((ReentrantReadWriteLock) emojiCompat2.mInitLock).writeLock().lock();
                try {
                    emojiCompat2.mLoadState = 1;
                    arrayList.addAll(arraySet);
                    arraySet.clear();
                    for (int i = 0; i < arrayList.size(); i++) {
                        InitWithExecutor initWithExecutor = (InitWithExecutor) arrayList.get(i);
                        ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = initWithExecutor.mExecutor;
                        EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0();
                        emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0.f$0 = initWithExecutor;
                        VarHandle.storeStoreFence();
                        concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0);
                    }
                } finally {
                    ((ReentrantReadWriteLock) emojiCompat2.mInitLock).writeLock().unlock();
                }
            }
        }

        public String getAssetSignature() {
            MetadataList metadataList = this.mMetadataRepo.getMetadataList();
            int i__offset = metadataList.__offset(8);
            String str = null;
            if (i__offset != 0) {
                int i = i__offset + metadataList.bb_pos;
                ByteBuffer byteBuffer = metadataList.bb;
                Utf8 utf8 = metadataList.utf8;
                int i2 = byteBuffer.getInt(i) + i;
                int i3 = byteBuffer.getInt(i2);
                int i4 = i2 + 4;
                ((Utf8Safe) utf8).getClass();
                if (byteBuffer.hasArray()) {
                    byte[] bArrArray = byteBuffer.array();
                    int iArrayOffset = byteBuffer.arrayOffset() + i4;
                    if ((iArrayOffset | i3 | ((bArrArray.length - iArrayOffset) - i3)) < 0) {
                        Internal$$ExternalSyntheticBUOutline0.m("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArrArray.length), Integer.valueOf(iArrayOffset), Integer.valueOf(i3)});
                        return null;
                    }
                    int i5 = iArrayOffset + i3;
                    char[] cArr = new char[i3];
                    int i6 = 0;
                    while (iArrayOffset < i5) {
                        byte b = bArrArray[iArrayOffset];
                        if (b < 0) {
                            break;
                        }
                        iArrayOffset++;
                        cArr[i6] = (char) b;
                        i6++;
                    }
                    int i7 = i6;
                    while (iArrayOffset < i5) {
                        int i8 = iArrayOffset + 1;
                        byte b2 = bArrArray[iArrayOffset];
                        if (b2 >= 0) {
                            int i9 = i7 + 1;
                            cArr[i7] = (char) b2;
                            while (i8 < i5) {
                                byte b3 = bArrArray[i8];
                                if (b3 < 0) {
                                    break;
                                }
                                i8++;
                                cArr[i9] = (char) b3;
                                i9++;
                            }
                            i7 = i9;
                            iArrayOffset = i8;
                        } else if (b2 < -32) {
                            if (i8 >= i5) {
                                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
                                return null;
                            }
                            iArrayOffset += 2;
                            Utf8.DecodeUtil.handleTwoBytes(b2, bArrArray[i8], cArr, i7);
                            i7++;
                        } else if (b2 < -16) {
                            if (i8 >= i5 - 1) {
                                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
                                return null;
                            }
                            int i10 = iArrayOffset + 2;
                            iArrayOffset += 3;
                            Utf8.DecodeUtil.handleThreeBytes(b2, bArrArray[i8], bArrArray[i10], cArr, i7);
                            i7++;
                        } else {
                            if (i8 >= i5 - 2) {
                                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
                                return null;
                            }
                            byte b4 = bArrArray[i8];
                            int i11 = iArrayOffset + 3;
                            byte b5 = bArrArray[iArrayOffset + 2];
                            iArrayOffset += 4;
                            Utf8.DecodeUtil.handleFourBytes(b2, b4, b5, bArrArray[i11], cArr, i7);
                            i7 += 2;
                        }
                    }
                    str = new String(cArr, 0, i7);
                } else {
                    if ((i4 | i3 | ((byteBuffer.limit() - i4) - i3)) < 0) {
                        Internal$$ExternalSyntheticBUOutline0.m("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i4), Integer.valueOf(i3)});
                        return null;
                    }
                    int i12 = i4 + i3;
                    char[] cArr2 = new char[i3];
                    int i13 = 0;
                    while (i4 < i12) {
                        byte b6 = byteBuffer.get(i4);
                        if (b6 < 0) {
                            break;
                        }
                        i4++;
                        cArr2[i13] = (char) b6;
                        i13++;
                    }
                    int i14 = i13;
                    while (i4 < i12) {
                        int i15 = i4 + 1;
                        byte b7 = byteBuffer.get(i4);
                        if (b7 >= 0) {
                            int i16 = i14 + 1;
                            cArr2[i14] = (char) b7;
                            while (i15 < i12) {
                                byte b8 = byteBuffer.get(i15);
                                if (b8 < 0) {
                                    break;
                                }
                                i15++;
                                cArr2[i16] = (char) b8;
                                i16++;
                            }
                            i14 = i16;
                            i4 = i15;
                        } else if (b7 < -32) {
                            if (i15 >= i12) {
                                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
                                return null;
                            }
                            i4 += 2;
                            Utf8.DecodeUtil.handleTwoBytes(b7, byteBuffer.get(i15), cArr2, i14);
                            i14++;
                        } else if (b7 < -16) {
                            if (i15 >= i12 - 1) {
                                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
                                return null;
                            }
                            int i17 = i4 + 2;
                            i4 += 3;
                            Utf8.DecodeUtil.handleThreeBytes(b7, byteBuffer.get(i15), byteBuffer.get(i17), cArr2, i14);
                            i14++;
                        } else {
                            if (i15 >= i12 - 2) {
                                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
                                return null;
                            }
                            byte b9 = byteBuffer.get(i15);
                            int i18 = i4 + 3;
                            byte b10 = byteBuffer.get(i4 + 2);
                            i4 += 4;
                            Utf8.DecodeUtil.handleFourBytes(b7, b9, b10, byteBuffer.get(i18), cArr2, i14);
                            i14 += 2;
                        }
                    }
                    str = new String(cArr2, 0, i14);
                }
            }
            return str == null ? "" : str;
        }

        public final void loadMetadata() {
            EmojiCompat emojiCompat = this.mEmojiCompat;
            try {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                emojiCompat.mMetadataLoader.load(anonymousClass1);
            } catch (Throwable th) {
                emojiCompat.onMetadataLoadFailed(th);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class Config {
        public int[] mEmojiAsDefaultStyleExceptions;
        public boolean mEmojiSpanIndicatorEnabled;
        public GlyphChecker mGlyphChecker;
        public final MetadataRepoLoader mMetadataLoader;
        public boolean mReplaceAll;
        public SpanFactory mSpanFactory;
        public boolean mUseEmojiAsDefaultStyle;
        public int mEmojiSpanIndicatorColor = -16711936;
        public int mMetadataLoadStrategy = 0;

        public Config(MetadataRepoLoader metadataRepoLoader) {
            DefaultGlyphChecker defaultGlyphChecker = new DefaultGlyphChecker();
            TextPaint textPaint = new TextPaint();
            defaultGlyphChecker.mTextPaint = textPaint;
            textPaint.setTextSize(10.0f);
            VarHandle.storeStoreFence();
            this.mGlyphChecker = defaultGlyphChecker;
            this.mMetadataLoader = metadataRepoLoader;
        }

        public final MetadataRepoLoader getMetadataRepoLoader() {
            return this.mMetadataLoader;
        }

        public Config setEmojiSpanIndicatorColor(int i) {
            this.mEmojiSpanIndicatorColor = i;
            return this;
        }

        public Config setEmojiSpanIndicatorEnabled(boolean z) {
            this.mEmojiSpanIndicatorEnabled = z;
            return this;
        }

        public Config setGlyphChecker(GlyphChecker glyphChecker) {
            Preconditions.checkNotNull(glyphChecker, "GlyphChecker cannot be null");
            this.mGlyphChecker = glyphChecker;
            return this;
        }

        public Config setMetadataLoadStrategy(int i) {
            this.mMetadataLoadStrategy = i;
            return this;
        }

        public Config setReplaceAll(boolean z) {
            this.mReplaceAll = z;
            return this;
        }

        public Config setSpanFactory(SpanFactory spanFactory) {
            this.mSpanFactory = spanFactory;
            return this;
        }

        public Config setUseEmojiAsDefaultStyle(boolean z) {
            this.mUseEmojiAsDefaultStyle = z;
            this.mEmojiAsDefaultStyleExceptions = null;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class DefaultSpanFactory implements SpanFactory {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface GlyphChecker {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class InitCallback {
        public void onFailed() {
        }

        public abstract void onInitialized();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class InitWithExecutor {
        public ConcurrencyHelpers$$ExternalSyntheticLambda0 mExecutor;
        public InitCallback mInitCallback;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface MetadataRepoLoader {
        void load(MetadataRepoLoaderCallback metadataRepoLoaderCallback);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class MetadataRepoLoaderCallback {
        public abstract void onFailed(Throwable th);

        public abstract void onLoaded(MetadataRepo metadataRepo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface SpanFactory {
    }

    public EmojiCompat(EmojiCompatInitializer.BackgroundDefaultConfig backgroundDefaultConfig) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.mInitLock = reentrantReadWriteLock;
        this.mLoadState = 3;
        this.mReplaceAll = backgroundDefaultConfig.mReplaceAll;
        this.mUseEmojiAsDefaultStyle = backgroundDefaultConfig.mUseEmojiAsDefaultStyle;
        this.mEmojiAsDefaultStyleExceptions = backgroundDefaultConfig.mEmojiAsDefaultStyleExceptions;
        this.mEmojiSpanIndicatorEnabled = backgroundDefaultConfig.mEmojiSpanIndicatorEnabled;
        this.mEmojiSpanIndicatorColor = backgroundDefaultConfig.mEmojiSpanIndicatorColor;
        this.mMetadataLoader = backgroundDefaultConfig.mMetadataLoader;
        int i = backgroundDefaultConfig.mMetadataLoadStrategy;
        this.mMetadataLoadStrategy = i;
        this.mGlyphChecker = backgroundDefaultConfig.mGlyphChecker;
        this.mInitCallbacks = new ArraySet(0);
        SpanFactory spanFactory = backgroundDefaultConfig.mSpanFactory;
        this.mSpanFactory = spanFactory == null ? new DefaultSpanFactory() : spanFactory;
        CompatInternal compatInternal = new CompatInternal();
        compatInternal.mEmojiCompat = this;
        VarHandle.storeStoreFence();
        this.mHelper = compatInternal;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.mLoadState = 0;
            } catch (Throwable th) {
                ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (getLoadState() == 0) {
            compatInternal.loadMetadata();
        }
    }

    public static EmojiCompat get() {
        EmojiCompat emojiCompat;
        synchronized (INSTANCE_LOCK) {
            emojiCompat = sInstance;
            Preconditions.checkState("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", emojiCompat != null);
        }
        return emojiCompat;
    }

    public static boolean isConfigured() {
        return sInstance != null;
    }

    public String getAssetSignature() {
        Preconditions.checkState("Not initialized yet", isInitialized());
        return this.mHelper.getAssetSignature();
    }

    public int getEmojiSpanIndicatorColor() {
        return this.mEmojiSpanIndicatorColor;
    }

    public final int getEmojiStart(int i, CharSequence charSequence) {
        Preconditions.checkState("Not initialized yet", isInitialized());
        Preconditions.checkNotNull(charSequence, "charSequence cannot be null");
        EmojiProcessor emojiProcessor = this.mHelper.mProcessor;
        emojiProcessor.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            EmojiSpan[] emojiSpanArr = (EmojiSpan[]) spanned.getSpans(i, i + 1, EmojiSpan.class);
            if (emojiSpanArr.length > 0) {
                return spanned.getSpanStart(emojiSpanArr[0]);
            }
        }
        return ((EmojiProcessor.EmojiProcessLookupCallback) emojiProcessor.process(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor.EmojiProcessLookupCallback(i))).start;
    }

    public int getLoadState() {
        ((ReentrantReadWriteLock) this.mInitLock).readLock().lock();
        try {
            return this.mLoadState;
        } finally {
            ((ReentrantReadWriteLock) this.mInitLock).readLock().unlock();
        }
    }

    public final boolean isInitialized() {
        return getLoadState() == 1;
    }

    public final void load() {
        Preconditions.checkState("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.mMetadataLoadStrategy == 1);
        if (isInitialized()) {
            return;
        }
        ((ReentrantReadWriteLock) this.mInitLock).writeLock().lock();
        try {
            if (this.mLoadState == 0) {
                return;
            }
            this.mLoadState = 0;
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            this.mHelper.loadMetadata();
        } finally {
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
        }
    }

    public final void onMetadataLoadFailed(Throwable th) {
        ArraySet arraySet = this.mInitCallbacks;
        ArrayList arrayList = new ArrayList(arraySet.getSize());
        ((ReentrantReadWriteLock) this.mInitLock).writeLock().lock();
        try {
            this.mLoadState = 2;
            arrayList.addAll(arraySet);
            arraySet.clear();
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            for (int i = 0; i < arrayList.size(); i++) {
                InitWithExecutor initWithExecutor = (InitWithExecutor) arrayList.get(i);
                ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = initWithExecutor.mExecutor;
                EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1();
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$0 = initWithExecutor;
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$1 = th;
                VarHandle.storeStoreFence();
                concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1);
            }
        } catch (Throwable th2) {
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7 A[Catch: all -> 0x009a, TRY_ENTER, TryCatch #1 {all -> 0x009a, blocks: (B:31:0x0070, B:34:0x0075, B:36:0x0079, B:38:0x0088, B:45:0x00a7, B:47:0x00b3, B:49:0x00b6, B:51:0x00ba, B:53:0x00ca, B:54:0x00cd, B:64:0x00eb), top: B:90:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ba A[Catch: all -> 0x009a, TryCatch #1 {all -> 0x009a, blocks: (B:31:0x0070, B:34:0x0075, B:36:0x0079, B:38:0x0088, B:45:0x00a7, B:47:0x00b3, B:49:0x00b6, B:51:0x00ba, B:53:0x00ca, B:54:0x00cd, B:64:0x00eb), top: B:90:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc A[Catch: all -> 0x012e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x012e, blocks: (B:58:0x00dc, B:67:0x00fe, B:43:0x009d), top: B:92:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence process(int r11, int r12, java.lang.CharSequence r13, int r14, int r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiCompat.process(int, int, java.lang.CharSequence, int, int):java.lang.CharSequence");
    }

    public final void registerInitCallback(InitCallback initCallback) {
        Handler handlerCreateAsync = Handler.createAsync(Looper.getMainLooper());
        Objects.requireNonNull(handlerCreateAsync);
        ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
        concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handlerCreateAsync;
        VarHandle.storeStoreFence();
        Preconditions.checkNotNull(initCallback, "initCallback cannot be null");
        InitWithExecutor initWithExecutor = new InitWithExecutor();
        initWithExecutor.mInitCallback = initCallback;
        initWithExecutor.mExecutor = concurrencyHelpers$$ExternalSyntheticLambda0;
        ((ReentrantReadWriteLock) this.mInitLock).writeLock().lock();
        try {
            if (this.mLoadState == 1) {
                EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda0();
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0.f$0 = initWithExecutor;
                VarHandle.storeStoreFence();
                concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda0);
            } else if (this.mLoadState == 2) {
                IllegalStateException illegalStateException = new IllegalStateException("Initialization failed prior to registering this callback, please add an initialization callback to the EmojiCompat.Config instead to see the cause.");
                EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 = new EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1();
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$0 = initWithExecutor;
                emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1.f$1 = illegalStateException;
                VarHandle.storeStoreFence();
                concurrencyHelpers$$ExternalSyntheticLambda0.execute(emojiCompat$InitWithExecutor$$ExternalSyntheticLambda1);
            } else {
                this.mInitCallbacks.add(initWithExecutor);
            }
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
        } catch (Throwable th) {
            ((ReentrantReadWriteLock) this.mInitLock).writeLock().unlock();
            throw th;
        }
    }

    public final void updateEditorInfo(EditorInfo editorInfo) {
        if (!isInitialized() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        CompatInternal compatInternal = this.mHelper;
        compatInternal.getClass();
        editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", compatInternal.mMetadataRepo.getMetadataVersion());
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", compatInternal.mEmojiCompat.mReplaceAll);
    }
}

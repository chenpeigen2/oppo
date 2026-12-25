package androidx.emoji2.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.provider.FontsContractCompat$FontInfo;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FontRequestEmojiCompatConfig.FontRequestMetadataLoader f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = this.f$0;
        synchronized (fontRequestMetadataLoader.mLock) {
            try {
                if (fontRequestMetadataLoader.mCallback == null) {
                    return;
                }
                try {
                    FontsContractCompat$FontInfo fontsContractCompat$FontInfoRetrieveFontInfo = fontRequestMetadataLoader.retrieveFontInfo();
                    int resultCode = fontsContractCompat$FontInfoRetrieveFontInfo.getResultCode();
                    if (resultCode == 2) {
                        synchronized (fontRequestMetadataLoader.mLock) {
                        }
                    }
                    if (resultCode != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + resultCode + ")");
                    }
                    try {
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        FontRequestEmojiCompatConfig.FontProviderHelper fontProviderHelper = fontRequestMetadataLoader.mFontProviderHelper;
                        Context context = fontRequestMetadataLoader.mContext;
                        fontProviderHelper.getClass();
                        Typeface typefaceCreateFromFontInfo = TypefaceCompat.createFromFontInfo(context, new FontsContractCompat$FontInfo[]{fontsContractCompat$FontInfoRetrieveFontInfo}, 0);
                        ByteBuffer byteBufferMmap = TypefaceCompatUtil.mmap(fontRequestMetadataLoader.mContext, fontsContractCompat$FontInfoRetrieveFontInfo.getUri());
                        if (byteBufferMmap == null || typefaceCreateFromFontInfo == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            MetadataRepo metadataRepo = new MetadataRepo(typefaceCreateFromFontInfo, MetadataListReader.read(byteBufferMmap));
                            Trace.endSection();
                            synchronized (fontRequestMetadataLoader.mLock) {
                                try {
                                    EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback = fontRequestMetadataLoader.mCallback;
                                    if (metadataRepoLoaderCallback != null) {
                                        metadataRepoLoaderCallback.onLoaded(metadataRepo);
                                    }
                                } finally {
                                }
                            }
                            fontRequestMetadataLoader.cleanUp();
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (fontRequestMetadataLoader.mLock) {
                        try {
                            EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback2 = fontRequestMetadataLoader.mCallback;
                            if (metadataRepoLoaderCallback2 != null) {
                                metadataRepoLoaderCallback2.onFailed(th2);
                            }
                            fontRequestMetadataLoader.cleanUp();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }
}

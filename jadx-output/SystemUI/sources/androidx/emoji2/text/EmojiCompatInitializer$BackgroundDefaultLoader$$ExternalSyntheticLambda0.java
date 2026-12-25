package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiCompatInitializer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmojiCompatInitializer$BackgroundDefaultLoader$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ EmojiCompatInitializer.BackgroundDefaultLoader f$0;
    public /* synthetic */ EmojiCompat.MetadataRepoLoaderCallback f$1;
    public /* synthetic */ ThreadPoolExecutor f$2;

    @Override // java.lang.Runnable
    public final void run() {
        EmojiCompatInitializer.BackgroundDefaultLoader backgroundDefaultLoader = this.f$0;
        EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback = this.f$1;
        ThreadPoolExecutor threadPoolExecutor = this.f$2;
        try {
            FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigCreate = DefaultEmojiCompatConfig.create(backgroundDefaultLoader.mContext);
            if (fontRequestEmojiCompatConfigCreate == null) {
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            }
            fontRequestEmojiCompatConfigCreate.setLoadingExecutor(threadPoolExecutor);
            EmojiCompat.MetadataRepoLoader metadataRepoLoader = fontRequestEmojiCompatConfigCreate.getMetadataRepoLoader();
            EmojiCompatInitializer.BackgroundDefaultLoader.AnonymousClass1 anonymousClass1 = new EmojiCompatInitializer.BackgroundDefaultLoader.AnonymousClass1();
            anonymousClass1.val$loaderCallback = metadataRepoLoaderCallback;
            anonymousClass1.val$executor = threadPoolExecutor;
            VarHandle.storeStoreFence();
            metadataRepoLoader.load(anonymousClass1);
        } catch (Throwable th) {
            metadataRepoLoaderCallback.onFailed(th);
            threadPoolExecutor.shutdown();
        }
    }
}

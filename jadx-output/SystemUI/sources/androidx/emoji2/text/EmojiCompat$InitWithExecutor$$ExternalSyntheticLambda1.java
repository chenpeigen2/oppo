package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmojiCompat$InitWithExecutor$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ EmojiCompat.InitWithExecutor f$0;
    public /* synthetic */ Throwable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.mInitCallback.onFailed();
    }
}

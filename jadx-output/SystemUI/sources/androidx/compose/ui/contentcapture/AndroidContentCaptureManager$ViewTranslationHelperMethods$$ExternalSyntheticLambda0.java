package androidx.compose.ui.contentcapture;

import android.util.LongSparseArray;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AndroidContentCaptureManager f$0;
    public /* synthetic */ LongSparseArray f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AndroidContentCaptureManager androidContentCaptureManager = this.f$0;
        LongSparseArray longSparseArray = this.f$1;
        AndroidContentCaptureManager.ViewTranslationHelperMethods.INSTANCE.getClass();
        AndroidContentCaptureManager.ViewTranslationHelperMethods.doTranslation(androidContentCaptureManager, longSparseArray);
    }
}

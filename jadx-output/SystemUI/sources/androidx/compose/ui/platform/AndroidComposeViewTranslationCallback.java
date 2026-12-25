package androidx.compose.ui.platform;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AndroidComposeViewTranslationCallback implements ViewTranslationCallback {
    public static final AndroidComposeViewTranslationCallback INSTANCE = new AndroidComposeViewTranslationCallback();

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onClearTranslation(View view) {
        ((AndroidComposeView) view).getContentCaptureManager$ui().onClearTranslation$ui();
        return true;
    }

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onHideTranslation(View view) {
        ((AndroidComposeView) view).getContentCaptureManager$ui().onHideTranslation$ui();
        return true;
    }

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onShowTranslation(View view) {
        ((AndroidComposeView) view).getContentCaptureManager$ui().onShowTranslation$ui();
        return true;
    }
}

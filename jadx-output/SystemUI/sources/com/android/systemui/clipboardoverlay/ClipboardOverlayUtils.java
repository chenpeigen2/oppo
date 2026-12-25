package com.android.systemui.clipboardoverlay;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.android.systemui.DependencyEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClipboardOverlayUtils {
    public static ClipboardOverlayControllerEx mClipboardOverlayControllerEx;
    public final TextClassifier mTextClassifier;

    public ClipboardOverlayUtils(TextClassificationManager textClassificationManager) {
        this.mTextClassifier = textClassificationManager.getTextClassifier();
    }

    public static ClipboardOverlayControllerEx getClipboardOverlayControllerEx() {
        if (mClipboardOverlayControllerEx == null) {
            mClipboardOverlayControllerEx = (ClipboardOverlayControllerEx) DependencyEx.sDependency.getDependency(ClipboardOverlayControllerEx.class);
        }
        return mClipboardOverlayControllerEx;
    }
}

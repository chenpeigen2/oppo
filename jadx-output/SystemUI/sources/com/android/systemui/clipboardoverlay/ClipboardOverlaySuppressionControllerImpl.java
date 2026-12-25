package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import com.android.internal.annotations.VisibleForTesting;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ClipboardOverlaySuppressionControllerImpl implements ClipboardOverlaySuppressionController {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_SUPPRESS_OVERLAY = "com.android.systemui.SUPPRESS_CLIPBOARD_OVERLAY";
    public static final String SHELL_PACKAGE = "com.android.shell";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @VisibleForTesting
        public static /* synthetic */ void getEXTRA_SUPPRESS_OVERLAY$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getSHELL_PACKAGE$annotations() {
        }
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardOverlaySuppressionController
    public boolean shouldSuppressOverlay(ClipData clipData, String str, boolean z) {
        if ((!z && (str == null || !ClipboardListener.ALLOWED_PACKAGES.contains(str))) || clipData == null || clipData.getDescription().getExtras() == null) {
            return false;
        }
        return clipData.getDescription().getExtras().getBoolean(EXTRA_SUPPRESS_OVERLAY, false);
    }
}

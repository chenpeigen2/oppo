package com.android.systemui.clipboardoverlay;

import android.content.ClipData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ClipboardOverlaySuppressionController {
    boolean shouldSuppressOverlay(ClipData clipData, String str, boolean z);
}

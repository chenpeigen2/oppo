package com.oplus.splitscreen;

import android.content.ClipData;
import android.content.Intent;
import android.util.Slog;
import android.view.DragEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class SplitScreenDragUtils {
    public static int parseDragFlag(DragEvent dragEvent) {
        try {
            ClipData clipData = dragEvent.getClipData();
            ClipData.Item itemAt = clipData != null ? clipData.getItemAt(0) : null;
            Intent intent = itemAt != null ? itemAt.getIntent() : null;
            if (intent != null && intent.hasExtra("android.intent.extra.SMART_SIDE_BAR_RECT")) {
                return 1;
            }
            if (intent != null && intent.hasExtra("android.intent.extra.WRITTING_PEN_LAUNCH")) {
                return 2;
            }
            if (intent != null) {
                return intent.hasExtra("android.intent.extra.TASK_BAR_RECT") ? 3 : -1;
            }
            return -1;
        } catch (Exception e) {
            Slog.w("com.oplus.splitscreen.SplitScreenDragUtils", "parseDragFlag()  parse extra failed " + e);
            return -1;
        }
    }
}

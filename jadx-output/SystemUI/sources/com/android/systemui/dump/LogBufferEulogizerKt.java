package com.android.systemui.dump;

import android.icu.text.SimpleDateFormat;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LogBufferEulogizerKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT, Locale.US);
    private static final String TAG = "BufferEulogizer";
}

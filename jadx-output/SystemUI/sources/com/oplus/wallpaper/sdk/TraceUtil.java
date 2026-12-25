package com.oplus.wallpaper.sdk;

import android.content.Context;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TraceUtil {
    protected static final String CACHE_DIR = "wallpaper_setter_cache";
    private static final boolean DEBUG_VERBOSE = false;
    private static final String DIVIDE_STRING = "******************************";
    private static final int MAX_TRACE_FILE_BYTE = 524288;
    private static final int MAX_TRACE_FILE_COUNT = 2;
    private static final String TAG = "TraceUtil";
    private static final String TRACE_FILE = "log_trace";
    private static volatile TraceUtil sInstance;
    private Context mContext;
    private StringBuilder mStateTrace;
    private int mTraceStateCacheCount = 0;
    private SimpleDateFormat mSimpleDateFormat = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT, Locale.US);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.wallpaper.sdk.TraceUtil$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$wallpaper$sdk$TraceUtil$TraceLevel;

        static {
            int[] iArr = new int[TraceLevel.values().length];
            $SwitchMap$com$oplus$wallpaper$sdk$TraceUtil$TraceLevel = iArr;
            try {
                iArr[TraceLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$wallpaper$sdk$TraceUtil$TraceLevel[TraceLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum TraceLevel {
        INFO,
        ERROR
    }

    private TraceUtil(Context context) {
        this.mContext = null;
        if (context != null) {
            this.mContext = context.getApplicationContext();
        } else {
            a$$ExternalSyntheticBUOutline0.m("TraceUtil, context is null!");
            throw null;
        }
    }

    private void deleteLogsFileIfNecessary() {
        if (this.mContext == null) {
            Log.e(TAG, "deleteLogsFileIfNecessary. The mContext is null!");
            return;
        }
        File file = new File(this.mContext.getFilesDir(), CACHE_DIR);
        if (file.exists()) {
            File file2 = new File(file, TRACE_FILE);
            if (file2.exists() && file2.length() >= 524288) {
                int i = 1;
                while (i >= 0) {
                    File file3 = i == 0 ? new File(file, TRACE_FILE) : new File(file, ListPopupWindow$$ExternalSyntheticOutline0.m(i, TRACE_FILE));
                    if (!file3.exists()) {
                        Log.d(TAG, "deleteLogsFileIfNecessary. The launcher state trace file is not exist. The file is " + file3);
                    } else if (i != 1) {
                        if (!file3.renameTo(new File(file, TRACE_FILE + (i + 1)))) {
                            Log.w(TAG, "deleteLogsFileIfNecessary. Rename launcher state trace file fail! The file is " + file3);
                        }
                    } else if (!file3.delete()) {
                        Log.w(TAG, "deleteLogsFileIfNecessary. Delete launcher state trace file fail! The file is " + file3);
                    }
                    i--;
                }
            }
        }
    }

    public static TraceUtil getInstance(Context context) {
        if (sInstance == null) {
            synchronized (TraceUtil.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new TraceUtil(context);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private String getLabelForTraceLevel(TraceLevel traceLevel) {
        int i = AnonymousClass1.$SwitchMap$com$oplus$wallpaper$sdk$TraceUtil$TraceLevel[traceLevel.ordinal()];
        return i != 1 ? i != 2 ? "" : "E" : "I";
    }

    private void writeLogsToFile() throws Throwable {
        OutputStreamWriter outputStreamWriter;
        if (this.mStateTrace == null) {
            Log.i(TAG, "writeLogsToFile. The mStateTrace is null!");
            return;
        }
        if (this.mContext == null) {
            Log.e(TAG, "writeLogsToFile. The mContext is null!");
            return;
        }
        OutputStreamWriter outputStreamWriter2 = null;
        try {
            try {
                try {
                    deleteLogsFileIfNecessary();
                    File file = new File(this.mContext.getFilesDir(), CACHE_DIR);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, TRACE_FILE);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2, true), Charset.forName("gbk"));
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                outputStreamWriter.write(this.mStateTrace.toString());
                outputStreamWriter.flush();
                this.mStateTrace = null;
                this.mTraceStateCacheCount = 0;
                Log.d(TAG, "writeLogsToFile success.");
                outputStreamWriter.close();
            } catch (Exception e2) {
                e = e2;
                outputStreamWriter2 = outputStreamWriter;
                Log.e(TAG, "writeLogsToFile. e is " + e);
                if (outputStreamWriter2 != null) {
                    outputStreamWriter2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter2 = outputStreamWriter;
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
        }
    }

    public void logE(String str, String str2) {
        if (this.mStateTrace == null) {
            this.mStateTrace = new StringBuilder();
        }
        StringBuilder sb = this.mStateTrace;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mSimpleDateFormat.format(new Date()));
        sb2.append(" ");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb2, getLabelForTraceLevel(TraceLevel.ERROR), " ", str, IssueRecordingState.TAG_TITLE_DELIMITER);
        sb2.append(str2);
        sb2.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
        sb.append(sb2.toString());
    }

    public void logI(String str, String str2) {
        if (this.mStateTrace == null) {
            this.mStateTrace = new StringBuilder();
        }
        StringBuilder sb = this.mStateTrace;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mSimpleDateFormat.format(new Date()));
        sb2.append(" ");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb2, getLabelForTraceLevel(TraceLevel.INFO), " ", str, IssueRecordingState.TAG_TITLE_DELIMITER);
        sb2.append(str2);
        sb2.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
        sb.append(sb2.toString());
    }

    public void stopTrace() throws Throwable {
        Log.d(TAG, "stopTrace.");
        writeLogsToFile();
    }
}

package com.oplusos.wallpaperserver;

import android.os.Looper;
import android.util.Log;
import android.util.PrintWriterPrinter;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DyWallpaperService$mCallbacks$1$onCallbackDied$2 implements Runnable {
    public static final DyWallpaperService$mCallbacks$1$onCallbackDied$2 INSTANCE = new DyWallpaperService$mCallbacks$1$onCallbackDied$2();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            StringWriter stringWriter = new StringWriter();
            Looper.getMainLooper().dump(new PrintWriterPrinter(new PrintWriter(stringWriter)), "");
            if (StringsKt__StringsKt.contains((CharSequence) stringWriter.toString(), (CharSequence) "barrier=", false)) {
                Log.d("DyWallpaperService", stringWriter.toString());
            }
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }
}

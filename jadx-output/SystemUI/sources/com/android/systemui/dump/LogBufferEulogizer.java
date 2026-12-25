package com.android.systemui.dump;

import android.content.Context;
import android.icu.text.SimpleDateFormat;
import android.util.Log;
import com.android.systemui.util.io.Files;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.stream.Stream;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogBufferEulogizer {
    private final DumpManager dumpManager;
    private final Files files;
    private final Path logPath;
    public final long maxLogAgeToDump;
    public final long minWriteGap;
    private final SystemClock systemClock;

    /* JADX WARN: Illegal instructions before constructor call */
    public LogBufferEulogizer(Context context, DumpManager dumpManager, SystemClock systemClock, Files files) {
        Path path = Paths.get(context.getFilesDir().toPath().toString(), "log_buffers.txt");
        int i = LogBufferEulogizerKt.$r8$clinit;
        this(dumpManager, systemClock, files, path, 300000L, 172800000L);
    }

    public final long getMillisSinceLastWrite(Path path) throws IOException {
        BasicFileAttributes attributes;
        FileTime fileTimeLastModifiedTime;
        try {
            this.files.getClass();
            attributes = java.nio.file.Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, new LinkOption[0]);
        } catch (IOException unused) {
            attributes = null;
        }
        ((SystemClockImpl) this.systemClock).getClass();
        return System.currentTimeMillis() - ((attributes == null || (fileTimeLastModifiedTime = attributes.lastModifiedTime()) == null) ? 0L : fileTimeLastModifiedTime.toMillis());
    }

    public final void readEulogyIfPresent(PrintWriter printWriter) {
        try {
            long millisSinceLastWrite = getMillisSinceLastWrite(this.logPath);
            if (millisSinceLastWrite > this.maxLogAgeToDump) {
                Log.i("BufferEulogizer", "Not eulogizing buffers; they are " + (millisSinceLastWrite / 3600000) + " hours old");
                return;
            }
            Files files = this.files;
            Path path = this.logPath;
            files.getClass();
            Stream<String> streamLines = java.nio.file.Files.lines(path);
            try {
                printWriter.println();
                printWriter.println();
                printWriter.println("=============== BUFFERS FROM MOST RECENT CRASH ===============");
                LogBufferEulogizer$readEulogyIfPresent$1$1 logBufferEulogizer$readEulogyIfPresent$1$1 = new LogBufferEulogizer$readEulogyIfPresent$1$1();
                logBufferEulogizer$readEulogyIfPresent$1$1.$pw = printWriter;
                VarHandle.storeStoreFence();
                streamLines.forEach(logBufferEulogizer$readEulogyIfPresent$1$1);
                AutoCloseableKt.closeFinally(streamLines, null);
            } finally {
            }
        } catch (IOException unused) {
        } catch (UncheckedIOException e) {
            Log.e("BufferEulogizer", "UncheckedIOException while dumping the core", e);
        }
    }

    public final <T extends Throwable> T record(T t) throws IOException {
        ((SystemClockImpl) this.systemClock).getClass();
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        Log.i("BufferEulogizer", "Performing emergency dump of log buffers");
        long millisSinceLastWrite = getMillisSinceLastWrite(this.logPath);
        if (millisSinceLastWrite < this.minWriteGap) {
            Log.w("BufferEulogizer", "Cannot dump logs, last write was only " + millisSinceLastWrite + " ms ago");
            return t;
        }
        long jUptimeMillis2 = 0;
        try {
            Files files = this.files;
            Path path = this.logPath;
            OpenOption[] openOptionArr = {StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};
            files.getClass();
            BufferedWriter bufferedWriterNewBufferedWriter = java.nio.file.Files.newBufferedWriter(path, StandardCharsets.UTF_8, openOptionArr);
            try {
                PrintWriter printWriter = new PrintWriter(bufferedWriterNewBufferedWriter);
                SimpleDateFormat simpleDateFormat = LogBufferEulogizerKt.DATE_FORMAT;
                ((SystemClockImpl) this.systemClock).getClass();
                printWriter.println(simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())));
                printWriter.println();
                printWriter.println("Dump triggered by exception:");
                t.printStackTrace(printWriter);
                DumpHandler.Companion.dumpEntries(this.dumpManager.getLogBuffers(), printWriter);
                ((SystemClockImpl) this.systemClock).getClass();
                jUptimeMillis2 = android.os.SystemClock.uptimeMillis() - jUptimeMillis;
                printWriter.println();
                printWriter.println("Buffer eulogy took " + jUptimeMillis2 + "ms");
                CloseableKt.closeFinally(bufferedWriterNewBufferedWriter, null);
            } finally {
            }
        } catch (Exception e) {
            Log.e("BufferEulogizer", "Exception while attempting to dump buffers, bailing", e);
        }
        Log.i("BufferEulogizer", "Buffer eulogy took " + jUptimeMillis2 + "ms");
        return t;
    }

    public LogBufferEulogizer(DumpManager dumpManager, SystemClock systemClock, Files files, Path path, long j, long j2) {
        this.dumpManager = dumpManager;
        this.systemClock = systemClock;
        this.files = files;
        this.logPath = path;
        this.minWriteGap = j;
        this.maxLogAgeToDump = j2;
    }
}

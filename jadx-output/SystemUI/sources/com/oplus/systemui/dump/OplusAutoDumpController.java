package com.oplus.systemui.dump;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.icu.text.SimpleDateFormat;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysEntry;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.util.io.Files;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplus.systemui.dump.OplusAutoDumpController;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusAutoDumpController implements CoreStartable {
    private static final String ACTION_SCREENSHOT = "com.oplus.screenshot.intent.PREVIEW";
    public static final Companion Companion = new Companion();
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.US);
    private static final String LOG_BUFFER_DUMP_FILE_PREFIX = "log_buffer_dump_";
    private static final String LOG_BUFFER_DUMP_FILE_SUFFIX = ".txt";
    private static final String PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    private static final String TAG = "OplusAutoDumpController";
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final DumpHandler dumpHandler;
    private final DumpManager dumpManager;
    private final Files files;
    public boolean isScreenOff;
    public volatile long latestDumpTime;
    private Runnable logBufferDumpRunnable;
    public int mDumpFileIndex;
    private final NotificationResolverEx notificationResolverEx;
    private final ScreenLifecycle screenLifecycle;
    private final OplusAutoDumpController$screenObserver$1 screenObserver;
    public long screenOffTime;
    private final OplusAutoDumpController$screenShotReceiver$1 screenShotReceiver;
    public boolean started;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.dump.OplusAutoDumpController$onBootCompleted$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusAutoDumpController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        Log.d("SystemUi--Statusbar", "OplusAutoDumpController-->init logbuffer dump info on work thread");
                    }
                    OplusAutoDumpController.access$deleteAllLogBufferDumpFiles(this.this$0);
                    OplusAutoDumpController oplusAutoDumpController = this.this$0;
                    oplusAutoDumpController.isScreenOff = oplusAutoDumpController.screenLifecycle.getScreenState() == 0;
                    this.this$0.screenLifecycle.addObserver(this.this$0.screenObserver);
                    OplusAutoDumpController.access$updateLogBufferDumpTimer(this.this$0);
                    break;
                case 1:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        Log.d("SystemUi--Statusbar", "OplusAutoDumpController-->onScreenTurnedOff");
                    }
                    OplusAutoDumpController oplusAutoDumpController2 = this.this$0;
                    oplusAutoDumpController2.isScreenOff = true;
                    ((SystemClockImpl) oplusAutoDumpController2.systemClock).getClass();
                    oplusAutoDumpController2.screenOffTime = android.os.SystemClock.uptimeMillis();
                    OplusAutoDumpController.access$updateLogBufferDumpTimer(this.this$0);
                    break;
                case 2:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        Log.d("SystemUi--Statusbar", "OplusAutoDumpController-->onScreenTurnedOn");
                    }
                    OplusAutoDumpController oplusAutoDumpController3 = this.this$0;
                    oplusAutoDumpController3.isScreenOff = false;
                    oplusAutoDumpController3.cancelLogBufferDumpTimer();
                    break;
                case 3:
                    OplusAutoDumpController.access$saveDump(this.this$0);
                    break;
                default:
                    OplusAutoDumpController.access$performLogBufferDump(this.this$0);
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.dump.OplusAutoDumpController$screenShotReceiver$1] */
    public OplusAutoDumpController(Context context, BroadcastDispatcher broadcastDispatcher, DumpHandler dumpHandler, DumpManager dumpManager, final Handler handler, NotificationResolverEx notificationResolverEx, ScreenLifecycle screenLifecycle, SystemClock systemClock, Files files) {
        this.context = context;
        this.broadcastDispatcher = broadcastDispatcher;
        this.dumpHandler = dumpHandler;
        this.dumpManager = dumpManager;
        this.notificationResolverEx = notificationResolverEx;
        this.screenLifecycle = screenLifecycle;
        this.systemClock = systemClock;
        this.files = files;
        this.screenShotReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.dump.OplusAutoDumpController$screenShotReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "OplusAutoDumpController-->onReceive");
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.i$default(LogUtil.TAG_COMMON, "OplusAutoDumpController", "LogUtil.dDebug true", null, 8);
                    Handler handler2 = handler;
                    OplusAutoDumpController oplusAutoDumpController = this;
                    OplusAutoDumpController.AnonymousClass1 anonymousClass1 = new OplusAutoDumpController.AnonymousClass1(3);
                    anonymousClass1.this$0 = oplusAutoDumpController;
                    VarHandle.storeStoreFence();
                    handler2.post(anonymousClass1);
                }
            }
        };
        OplusAutoDumpController$screenObserver$1 oplusAutoDumpController$screenObserver$1 = new OplusAutoDumpController$screenObserver$1();
        oplusAutoDumpController$screenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenObserver = oplusAutoDumpController$screenObserver$1;
    }

    public static final void access$deleteAllLogBufferDumpFiles(OplusAutoDumpController oplusAutoDumpController) {
        File[] fileArrListFiles;
        Companion companion = Companion;
        Context context = oplusAutoDumpController.context;
        companion.getClass();
        File filesDir = context.getFilesDir();
        if (!filesDir.exists() || !filesDir.isDirectory() || (fileArrListFiles = filesDir.listFiles(OplusAutoDumpController$deleteAllLogBufferDumpFiles$dumpFiles$1.INSTANCE)) == null || fileArrListFiles.length == 0) {
            return;
        }
        deleteLogBufferDumpFiles(fileArrListFiles);
    }

    public static final void access$performLogBufferDump(OplusAutoDumpController oplusAutoDumpController) throws IOException {
        String str;
        OplusSysUiSchedMgr.Companion.getInstance().setScreenOffThresholdReached(true);
        OplusUiOffloadThread.Companion.getInstance().runOnSubThread(OplusAutoDumpController$performLogBufferDump$1.INSTANCE);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusAutoDumpController-->Performing scheduled dump of log buffers");
        }
        Companion companion = Companion;
        Context context = oplusAutoDumpController.context;
        companion.getClass();
        SimpleDateFormat simpleDateFormat = DATE_FORMAT;
        Path path = Paths.get(context.getFilesDir().toPath().toString(), Bundler$$ExternalSyntheticOutline0.m(LOG_BUFFER_DUMP_FILE_PREFIX, simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())), LOG_BUFFER_DUMP_FILE_SUFFIX));
        Collection<DumpsysEntry.LogBufferEntry> logBuffers = oplusAutoDumpController.dumpManager.getLogBuffers();
        Collection<DumpsysEntry.TableLogBufferEntry> tableLogBuffers = oplusAutoDumpController.dumpManager.getTableLogBuffers();
        try {
            try {
                Files files = oplusAutoDumpController.files;
                OpenOption[] openOptionArr = {StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};
                files.getClass();
                BufferedWriter bufferedWriterNewBufferedWriter = java.nio.file.Files.newBufferedWriter(path, StandardCharsets.UTF_8, openOptionArr);
                try {
                    PrintWriter printWriter = new PrintWriter(bufferedWriterNewBufferedWriter);
                    ((SystemClockImpl) oplusAutoDumpController.systemClock).getClass();
                    printWriter.println("Timestamp: " + simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())));
                    ((SystemClockImpl) oplusAutoDumpController.systemClock).getClass();
                    long jUptimeMillis = android.os.SystemClock.uptimeMillis();
                    str = LogUtil.TAG_STATUSBAR;
                    try {
                        printWriter.println("Screen Off Duration: " + ((jUptimeMillis - oplusAutoDumpController.screenOffTime) / 60000) + " minutes");
                        printWriter.println(StringsKt__StringsJVMKt.repeat("=", 80));
                        printWriter.println();
                        if (!logBuffers.isEmpty()) {
                            printWriter.println(StringsKt__StringsJVMKt.repeat("=", 80));
                            printWriter.println("LogBuffers (" + logBuffers.size() + " total)");
                            printWriter.println(StringsKt__StringsJVMKt.repeat("=", 80));
                            printWriter.println();
                            DumpHandler.Companion.dumpEntries(logBuffers, printWriter);
                            printWriter.println();
                        }
                        if (!tableLogBuffers.isEmpty()) {
                            printWriter.println(StringsKt__StringsJVMKt.repeat("=", 80));
                            printWriter.println("TableLogBuffers (" + tableLogBuffers.size() + " total)");
                            printWriter.println(StringsKt__StringsJVMKt.repeat("=", 80));
                            printWriter.println();
                            for (DumpsysEntry.TableLogBufferEntry tableLogBufferEntry : tableLogBuffers) {
                                printWriter.println("--- " + tableLogBufferEntry.getName() + " ---");
                                tableLogBufferEntry.getTable().dump(printWriter, new String[0]);
                                printWriter.println();
                            }
                        }
                        CloseableKt.closeFinally(bufferedWriterNewBufferedWriter, null);
                        File file = path.toFile();
                        if (file.length() > 52428800) {
                            LogUtil.w$default(str, TAG, "Log buffer dump file exceeds 50MB (" + (file.length() / 1024) + "KB), ignored", null, 8);
                            file.delete();
                        } else {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(str)) {
                                String str2 = LogUtil.TAG + str;
                                StringBuilder sb = new StringBuilder();
                                sb.append(TAG);
                                sb.append(LogUtil.SEPARATOR);
                                sb.append("Successfully dumped log buffers to: " + path);
                                Log.d(str2, sb.toString());
                            }
                            oplusAutoDumpController.cleanupOldLogBufferDumpFiles();
                            ((SystemClockImpl) oplusAutoDumpController.systemClock).getClass();
                            oplusAutoDumpController.latestDumpTime = System.currentTimeMillis();
                        }
                        clearAllBuffers(logBuffers, tableLogBuffers);
                        oplusAutoDumpController.notificationResolverEx.clearAllPackageIcons();
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(bufferedWriterNewBufferedWriter, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = LogUtil.TAG_STATUSBAR;
                }
            } catch (Exception e) {
                e = e;
                str = LogUtil.TAG_STATUSBAR;
                LogUtil.e(str, TAG, "Failed to dump log buffers to file", e);
            }
        } catch (Exception e2) {
            e = e2;
            LogUtil.e(str, TAG, "Failed to dump log buffers to file", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016d A[Catch: all -> 0x002d, TryCatch #9 {all -> 0x002d, blocks: (B:4:0x000f, B:6:0x001f, B:8:0x0025, B:11:0x0030, B:13:0x005f, B:20:0x0078, B:26:0x008d, B:28:0x0095, B:30:0x009b, B:31:0x00a2, B:36:0x00ec, B:40:0x0107, B:42:0x010f, B:45:0x0119, B:46:0x011c, B:39:0x00f4, B:78:0x017c, B:82:0x0184, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b0, B:91:0x01b3, B:84:0x0188, B:62:0x0146, B:66:0x014e, B:69:0x0165, B:71:0x016d, B:68:0x0152, B:16:0x0067, B:18:0x006c), top: B:105:0x000f, inners: #1, #4, #7, #8 }] */
    /* JADX WARN: Type inference failed for: r0v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r5v17, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$saveDump(com.oplus.systemui.dump.OplusAutoDumpController r14) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.dump.OplusAutoDumpController.access$saveDump(com.oplus.systemui.dump.OplusAutoDumpController):void");
    }

    public static final void access$updateLogBufferDumpTimer(OplusAutoDumpController oplusAutoDumpController) {
        oplusAutoDumpController.cancelLogBufferDumpTimer();
        if (oplusAutoDumpController.isScreenOff) {
            ((SystemClockImpl) oplusAutoDumpController.systemClock).getClass();
            long jUptimeMillis = 180000 - (android.os.SystemClock.uptimeMillis() - oplusAutoDumpController.screenOffTime);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4);
            anonymousClass1.this$0 = oplusAutoDumpController;
            VarHandle.storeStoreFence();
            oplusAutoDumpController.logBufferDumpRunnable = anonymousClass1;
            if (jUptimeMillis <= 0) {
                SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
            } else {
                SystemUIThreadUtil.sWorkHandler.postDelayed(anonymousClass1, jUptimeMillis);
            }
        }
    }

    public static void clearAllBuffers(Collection collection, Collection collection2) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            LogBuffer buffer = ((DumpsysEntry.LogBufferEntry) it.next()).getBuffer();
            try {
                Field declaredField = LogBuffer.class.getDeclaredField("buffer");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(buffer);
                if (obj == null) {
                    LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "Failed to clear LogBuffer: ringBuffer field is null", null, 8);
                } else {
                    Field declaredField2 = obj.getClass().getDeclaredField("omega");
                    declaredField2.setAccessible(true);
                    declaredField2.setLong(obj, 0L);
                    Field declaredField3 = obj.getClass().getDeclaredField("buffer");
                    declaredField3.setAccessible(true);
                    Object obj2 = declaredField3.get(obj);
                    List list = TypeIntrinsics.isMutableList(obj2) ? (List) obj2 : null;
                    if (list != null) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            list.set(i, null);
                        }
                    }
                }
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_STATUSBAR, TAG, "Failed to clear LogBuffer", e);
            }
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            TableLogBuffer table = ((DumpsysEntry.TableLogBufferEntry) it2.next()).getTable();
            try {
                Class<?> cls = table.getClass();
                Field declaredField4 = cls.getDeclaredField("buffer");
                declaredField4.setAccessible(true);
                Object obj3 = declaredField4.get(table);
                if (obj3 == null) {
                    LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "Failed to clear TableLogBuffer: ringBuffer field is null", null, 8);
                } else {
                    Field declaredField5 = obj3.getClass().getDeclaredField("omega");
                    declaredField5.setAccessible(true);
                    declaredField5.setLong(obj3, 0L);
                    Field declaredField6 = obj3.getClass().getDeclaredField("buffer");
                    declaredField6.setAccessible(true);
                    Object obj4 = declaredField6.get(obj3);
                    List list2 = TypeIntrinsics.isMutableList(obj4) ? (List) obj4 : null;
                    if (list2 != null) {
                        int size2 = list2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            list2.set(i2, null);
                        }
                    }
                    Field declaredField7 = cls.getDeclaredField("lastEvictedValues");
                    declaredField7.setAccessible(true);
                    Object obj5 = declaredField7.get(table);
                    Map map = (obj5 instanceof Map) && (!(obj5 instanceof KMappedMarker) || (obj5 instanceof KMutableMap)) ? (Map) obj5 : null;
                    if (map != null) {
                        map.clear();
                    }
                }
            } catch (Exception e2) {
                LogUtil.e(LogUtil.TAG_STATUSBAR, TAG, "Failed to clear TableLogBuffer", e2);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusAutoDumpController-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("Cleared ", collection.size(), collection2.size(), " LogBuffers and ", " TableLogBuffers")));
        }
    }

    public static int deleteLogBufferDumpFiles(File[] fileArr) {
        int i = 0;
        for (File file : fileArr) {
            try {
                if (file.delete()) {
                    i++;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        String str = LogUtil.TAG + LogUtil.TAG_STATUSBAR;
                        StringBuilder sb = new StringBuilder();
                        sb.append(TAG);
                        sb.append(LogUtil.SEPARATOR);
                        sb.append("Deleted log buffer dump file: " + file.getName());
                        Log.d(str, sb.toString());
                    }
                } else {
                    LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "Failed to delete log buffer dump file: " + file.getName(), null, 8);
                }
            } catch (Exception e) {
                LogUtil.e(LogUtil.TAG_STATUSBAR, TAG, "Error deleting log buffer dump file: " + file.getName(), e);
            }
        }
        return i;
    }

    private final int getMDumpFileIndex() {
        int i = this.mDumpFileIndex % 5;
        this.mDumpFileIndex = i + 1;
        return i;
    }

    public final void cancelLogBufferDumpTimer() {
        Runnable runnable = this.logBufferDumpRunnable;
        if (runnable != null) {
            SystemUIThreadUtil.removeCallbacksInWorkThread(runnable);
            this.logBufferDumpRunnable = null;
        }
    }

    public final void cleanupOldLogBufferDumpFiles() {
        File[] fileArrListFiles;
        Companion companion = Companion;
        Context context = this.context;
        companion.getClass();
        File filesDir = context.getFilesDir();
        if (!filesDir.exists() || !filesDir.isDirectory() || (fileArrListFiles = filesDir.listFiles(OplusAutoDumpController$cleanupOldLogBufferDumpFiles$dumpFiles$1.INSTANCE)) == null || fileArrListFiles.length <= 3) {
            return;
        }
        List listSortedWith = ArraysKt___ArraysKt.sortedWith(fileArrListFiles, new OplusAutoDumpController$dump$$inlined$sortedByDescending$1(1));
        int iDeleteLogBufferDumpFiles = deleteLogBufferDumpFiles((File[]) CollectionsKt___CollectionsKt.take(listSortedWith, listSortedWith.size() - 3).toArray(new File[0]));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(iDeleteLogBufferDumpFiles, "Cleaned up ", " old log buffer dump files, keeping 3 most recent files", "OplusAutoDumpController-->", "SystemUi--Statusbar");
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) throws IOException {
        try {
            Companion companion = Companion;
            Context context = this.context;
            companion.getClass();
            File[] fileArrListFiles = context.getFilesDir().listFiles(OplusAutoDumpController$dump$dumpFiles$1.INSTANCE);
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            printWriter.println("logBufferDumpFilesCount: " + fileArrListFiles.length + " (max: 3)");
            if (this.latestDumpTime > 0) {
                printWriter.println("latestLogBufferDumpTime: " + DATE_FORMAT.format(Long.valueOf(this.latestDumpTime)));
            }
            if (fileArrListFiles.length == 0) {
                return;
            }
            List listSortedWith = ArraysKt___ArraysKt.sortedWith(fileArrListFiles, new OplusAutoDumpController$dump$$inlined$sortedByDescending$1(0));
            printWriter.println();
            printWriter.println("LOG BUFFER DUMP FILE CONTENTS");
            int i = 0;
            for (Object obj : CollectionsKt___CollectionsKt.take(listSortedWith, 3)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                File file = (File) obj;
                if (i > 0) {
                    printWriter.println();
                    printWriter.println(StringsKt__StringsJVMKt.repeat("=", 80));
                }
                printWriter.println("File: " + file.getName());
                Companion companion2 = Companion;
                Context context2 = this.context;
                companion2.getClass();
                printWriter.println("Path: " + Paths.get(context2.getApplicationInfo().dataDir, new String[0]).relativize(file.toPath()).toString());
                printWriter.println("Size: " + (file.length() / 1024) + "KB");
                if (file.length() > 10485760) {
                    printWriter.println("... skipped content (exceeds 10MB)");
                } else {
                    Path path = file.toPath();
                    this.files.getClass();
                    Stream<String> streamLines = java.nio.file.Files.lines(path);
                    try {
                        OplusAutoDumpController$dump$1$1$1 oplusAutoDumpController$dump$1$1$1 = new OplusAutoDumpController$dump$1$1$1();
                        oplusAutoDumpController$dump$1$1$1.$pw = printWriter;
                        VarHandle.storeStoreFence();
                        streamLines.forEach(oplusAutoDumpController$dump$1$1$1);
                        AutoCloseableKt.closeFinally(streamLines, null);
                    } finally {
                    }
                }
                i = i2;
            }
            printWriter.println("END OF LOG BUFFER DUMP FILE CONTENTS");
        } catch (Exception e) {
            ActionReceiver$$ExternalSyntheticOutline1.m("  logBufferDumpFilesCount: error reading files: ", e.getMessage(), printWriter);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("start: ", "OplusAutoDumpController-->", "SystemUi--Statusbar", this.started);
        }
        if (this.started) {
            return;
        }
        this.broadcastDispatcher.registerReceiver(this.screenShotReceiver, new IntentFilter(ACTION_SCREENSHOT), null, UserHandle.ALL, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
        this.started = true;
    }
}

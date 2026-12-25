package com.oplus.systemui.media.seedling;

import android.content.Context;
import com.oplus.pantanal.seedling.file.FileShareHelper;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MediaFileManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaFileManager";
    private static volatile MediaFileManager instance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MediaFileManager getInstance() {
            MediaFileManager mediaFileManager;
            MediaFileManager mediaFileManager2 = MediaFileManager.instance;
            if (mediaFileManager2 != null) {
                return mediaFileManager2;
            }
            synchronized (this) {
                mediaFileManager = MediaFileManager.instance;
                if (mediaFileManager == null) {
                    mediaFileManager = new MediaFileManager();
                    MediaFileManager.instance = mediaFileManager;
                }
            }
            return mediaFileManager;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.MediaFileManager$deleteAllFile$1, reason: invalid class name */
    public final class AnonymousClass1 implements Callable {
        public /* synthetic */ File $path;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            switch (this.$r8$classId) {
                case 0:
                    return "remove all files. path = " + this.$path;
                default:
                    return "path = " + this.$path + " is not exists";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.MediaFileManager$deleteAllFile$2, reason: invalid class name */
    public final class AnonymousClass2 implements Callable {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Object call() {
            return "remove all files seccess";
        }
    }

    public static void deleteAllFileInner(File file) {
        File[] fileArrListFiles = file.listFiles();
        fileArrListFiles.getClass();
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                deleteAllFileInner(file2);
            } else {
                file2.delete();
            }
        }
    }

    public final void deleteAllFile(Context context) {
        File defaultShareFileDir = FileShareHelper.INSTANCE.getDefaultShareFileDir(context);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$path = defaultShareFileDir;
        VarHandle.storeStoreFence();
        OplusNotificationLogger.logMediaSeedlingDebug(TAG, anonymousClass1);
        if (defaultShareFileDir.exists()) {
            deleteAllFileInner(defaultShareFileDir);
            OplusNotificationLogger.logMediaSeedlingDebug(TAG, AnonymousClass2.INSTANCE);
        } else {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.$path = defaultShareFileDir;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaSeedlingDebug(TAG, anonymousClass12);
        }
    }
}

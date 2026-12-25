package com.oplus.systemui.media.seedling.utils;

import android.graphics.Bitmap;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FileUtil$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ File f$0;
    public /* synthetic */ Bitmap f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        File file = this.f$0;
        Bitmap bitmap = this.f$1;
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileUtil$saveBitmapToFile$1$2 fileUtil$saveBitmapToFile$1$2 = new FileUtil$saveBitmapToFile$1$2(1);
                fileUtil$saveBitmapToFile$1$2.$e = file;
                VarHandle.storeStoreFence();
                OplusNotificationLogger.logMediaSeedlingDebug("FileUtil", fileUtil$saveBitmapToFile$1$2);
                bitmap.compress(Bitmap.CompressFormat.PNG, 85, fileOutputStream);
                fileOutputStream.flush();
                CloseableKt.closeFinally(fileOutputStream, null);
            } finally {
            }
        } catch (FileNotFoundException e) {
            FileUtil$saveBitmapToFile$1$2 fileUtil$saveBitmapToFile$1$22 = new FileUtil$saveBitmapToFile$1$2(0);
            fileUtil$saveBitmapToFile$1$22.$e = e;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaSeedlingDebug("FileUtil", fileUtil$saveBitmapToFile$1$22);
        } catch (IOException e2) {
            FileUtil$saveBitmapToFile$1$2 fileUtil$saveBitmapToFile$1$23 = new FileUtil$saveBitmapToFile$1$2(2);
            fileUtil$saveBitmapToFile$1$23.$e = e2;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaSeedlingDebug("FileUtil", fileUtil$saveBitmapToFile$1$23);
        } catch (SecurityException e3) {
            FileUtil$saveBitmapToFile$1$2 fileUtil$saveBitmapToFile$1$24 = new FileUtil$saveBitmapToFile$1$2(3);
            fileUtil$saveBitmapToFile$1$24.$e = e3;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaSeedlingDebug("FileUtil", fileUtil$saveBitmapToFile$1$24);
        }
        return Unit.INSTANCE;
    }
}

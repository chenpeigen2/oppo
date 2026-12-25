package com.android.wm.shell.bubbles.storage;

import android.content.Context;
import android.util.AtomicFile;
import android.util.Log;
import android.util.SparseArray;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubblePersistentRepository {
    private final AtomicFile bubbleFile;

    public BubblePersistentRepository(Context context) {
        this.bubbleFile = new AtomicFile(new File(context.getFilesDir(), "overflow_bubbles.xml"), "overflow-bubbles");
    }

    public final boolean persistsToDisk(SparseArray<List<BubbleEntity>> sparseArray) {
        synchronized (this.bubbleFile) {
            try {
                FileOutputStream fileOutputStreamStartWrite = this.bubbleFile.startWrite();
                fileOutputStreamStartWrite.getClass();
                try {
                    BubbleXmlHelperKt.writeXml(fileOutputStreamStartWrite, sparseArray);
                    this.bubbleFile.finishWrite(fileOutputStreamStartWrite);
                } catch (Exception e) {
                    Log.e("BubblePersistentRepository", "Failed to save bubble file, restoring backup", e);
                    this.bubbleFile.failWrite(fileOutputStreamStartWrite);
                    return false;
                }
            } catch (IOException e2) {
                Log.e("BubblePersistentRepository", "Failed to save bubble file", e2);
                return false;
            }
        }
        return true;
    }

    public final SparseArray<List<BubbleEntity>> readFromDisk() {
        synchronized (this.bubbleFile) {
            if (!this.bubbleFile.exists()) {
                return new SparseArray<>();
            }
            try {
                FileInputStream fileInputStreamOpenRead = this.bubbleFile.openRead();
                try {
                    SparseArray<List<BubbleEntity>> xml = BubbleXmlHelperKt.readXml(fileInputStreamOpenRead);
                    CloseableKt.closeFinally(fileInputStreamOpenRead, null);
                    return xml;
                } finally {
                }
            } catch (Throwable th) {
                Log.e("BubblePersistentRepository", "Failed to open bubble file", th);
                return new SparseArray<>();
            }
        }
    }
}

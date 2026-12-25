package com.heytap.accessory.stream.utils;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StreamUtils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransferThread extends Thread {
        public InputStream a;
        public OutputStream b;
        public int c;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws IOException {
            OutputStream outputStream;
            byte[] bArr = new byte[this.c];
            while (true) {
                try {
                    try {
                        try {
                            int i = this.a.read(bArr);
                            outputStream = this.b;
                            if (i <= 0) {
                                break;
                            } else {
                                outputStream.write(bArr, 0, i);
                            }
                        } catch (IOException e) {
                            Log.e("TransferThread", e.getMessage());
                            try {
                                this.a.close();
                                this.a = null;
                            } catch (IOException unused) {
                            }
                            this.b.close();
                        }
                    } finally {
                    }
                } catch (IOException unused2) {
                    return;
                }
            }
            outputStream.flush();
            try {
                this.a.close();
                this.a = null;
            } catch (IOException unused3) {
            }
            this.b.close();
            this.b = null;
        }
    }

    public static ParcelFileDescriptor pipeFrom(InputStream inputStream, int i) throws IOException {
        int i2;
        ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
        ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArrCreatePipe[1]);
        TransferThread transferThread = new TransferThread("ParcelFileDescriptor Transfer Thread");
        transferThread.a = inputStream;
        transferThread.b = autoCloseOutputStream;
        if (i != 1) {
            i2 = 32768;
            if (i != 2) {
                if (i != 4) {
                    Log.w("StreamUtils", "unsupported transport time, return default packet length");
                } else {
                    i2 = 4840;
                }
            }
        } else {
            i2 = 64888;
        }
        transferThread.c = i2;
        transferThread.setDaemon(true);
        transferThread.start();
        return parcelFileDescriptor;
    }
}

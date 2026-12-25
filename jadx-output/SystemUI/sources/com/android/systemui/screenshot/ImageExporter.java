package com.android.systemui.screenshot;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.FileUtils;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface;
import com.android.internal.annotations.VisibleForTesting;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAmount;
import java.util.UUID;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ImageExporter {
    public static final Duration PENDING_ENTRY_TTL = Duration.ofHours(24);
    public static final String SCREENSHOTS_PATH = Environment.DIRECTORY_PICTURES + File.separator + Environment.DIRECTORY_SCREENSHOTS;
    public Bitmap.CompressFormat mCompressFormat = Bitmap.CompressFormat.PNG;
    public int mQuality = 100;
    public final ContentResolver mResolver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ImageExporter$1, reason: invalid class name */
    public abstract /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$CompressFormat;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            $SwitchMap$android$graphics$Bitmap$CompressFormat = iArr;
            try {
                iArr[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$CompressFormat[Bitmap.CompressFormat.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$CompressFormat[Bitmap.CompressFormat.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$CompressFormat[Bitmap.CompressFormat.WEBP_LOSSLESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$CompressFormat[Bitmap.CompressFormat.WEBP_LOSSY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ImageExportException extends IOException {
        public ImageExportException(String str) {
            super(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Result {
        public String fileName;
        public Bitmap.CompressFormat format;
        public UUID requestId;
        public long timestamp;
        public Uri uri;

        public final String toString() {
            return "Result{uri=" + this.uri + ", requestId=" + this.requestId + ", fileName='" + this.fileName + "', timestamp=" + this.timestamp + ", format=" + this.format + '}';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Task {
        public final Bitmap mBitmap;
        public final ZonedDateTime mCaptureTime;
        public final Uri mCustomSaveUri;
        public final String mFileName;
        public final Bitmap.CompressFormat mFormat;
        public final UserHandle mOwner;
        public final int mQuality;
        public final UUID mRequestId;
        public final ContentResolver mResolver;

        public Task(ContentResolver contentResolver, UUID uuid, Bitmap bitmap, ZonedDateTime zonedDateTime, Bitmap.CompressFormat compressFormat, int i, UserHandle userHandle, String str, Uri uri) {
            this.mResolver = contentResolver;
            this.mRequestId = uuid;
            this.mBitmap = bitmap;
            this.mCaptureTime = zonedDateTime;
            this.mFormat = compressFormat;
            this.mQuality = i;
            this.mOwner = userHandle;
            this.mFileName = str;
            this.mCustomSaveUri = uri;
        }

        public final Result execute() {
            Uri uriM6636$$Nest$smcreateEntry;
            String str = this.mFileName;
            Trace.beginSection("ImageExporter_execute");
            Result result = new Result();
            try {
                try {
                    boolean z = this.mCustomSaveUri != null;
                    uriM6636$$Nest$smcreateEntry = ImageExporter.m6636$$Nest$smcreateEntry(this.mResolver, this.mFormat, this.mCaptureTime, str, this.mOwner);
                    try {
                        if (Thread.currentThread().isInterrupted()) {
                            throw new InterruptedException();
                        }
                        ImageExporter.m6639$$Nest$smwriteImage(this.mResolver, this.mBitmap, this.mFormat, this.mQuality, uriM6636$$Nest$smcreateEntry);
                        if (Thread.currentThread().isInterrupted()) {
                            throw new InterruptedException();
                        }
                        ImageExporter.m6638$$Nest$smwriteExif(this.mResolver, uriM6636$$Nest$smcreateEntry, this.mRequestId, this.mBitmap.getWidth(), this.mBitmap.getHeight(), this.mCaptureTime);
                        if (Thread.currentThread().isInterrupted()) {
                            throw new InterruptedException();
                        }
                        if (this.mCustomSaveUri == null || z) {
                            ImageExporter.m6637$$Nest$smpublishEntry(this.mResolver, uriM6636$$Nest$smcreateEntry);
                        }
                        result.timestamp = this.mCaptureTime.toInstant().toEpochMilli();
                        result.requestId = this.mRequestId;
                        result.uri = uriM6636$$Nest$smcreateEntry;
                        result.fileName = str;
                        result.format = this.mFormat;
                        return result;
                    } catch (ImageExportException e) {
                        e = e;
                        if (uriM6636$$Nest$smcreateEntry != null) {
                            this.mResolver.delete(uriM6636$$Nest$smcreateEntry, null);
                        }
                        throw e;
                    }
                } finally {
                    Trace.endSection();
                }
            } catch (ImageExportException e2) {
                e = e2;
                uriM6636$$Nest$smcreateEntry = null;
            }
        }

        public final String toString() {
            return "export [" + this.mBitmap + "] to [" + this.mFormat + "] at quality " + this.mQuality;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0009, B:4:0x0017, B:5:0x001b, B:15:0x003a, B:16:0x0041, B:11:0x002f), top: B:20:0x0009 }] */
    /* renamed from: -$$Nest$smcreateEntry, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri m6636$$Nest$smcreateEntry(android.content.ContentResolver r3, android.graphics.Bitmap.CompressFormat r4, java.time.ZonedDateTime r5, java.lang.String r6, android.os.UserHandle r7) {
        /*
            java.lang.String r0 = "Screenshot"
            java.lang.String r1 = "Inserted new URI: "
            java.lang.String r2 = "ImageExporter_createEntry"
            android.os.Trace.beginSection(r2)
            android.content.ContentValues r4 = createMetadata(r5, r4, r6)     // Catch: java.lang.Throwable -> L42
            android.net.Uri r5 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L42
            int r6 = r7.getIdentifier()     // Catch: java.lang.Throwable -> L42
            android.net.Uri r5 = android.content.ContentProvider.maybeAddUserId(r5, r6)     // Catch: java.lang.Throwable -> L42
            android.net.Uri r3 = r3.insert(r5, r4)     // Catch: java.lang.IllegalStateException -> L2d java.lang.Throwable -> L42
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.IllegalStateException -> L2b java.lang.Throwable -> L42
            r4.<init>(r1)     // Catch: java.lang.IllegalStateException -> L2b java.lang.Throwable -> L42
            r4.append(r3)     // Catch: java.lang.IllegalStateException -> L2b java.lang.Throwable -> L42
            java.lang.String r4 = r4.toString()     // Catch: java.lang.IllegalStateException -> L2b java.lang.Throwable -> L42
            android.util.Log.d(r0, r4)     // Catch: java.lang.IllegalStateException -> L2b java.lang.Throwable -> L42
            goto L34
        L2b:
            r4 = move-exception
            goto L2f
        L2d:
            r4 = move-exception
            r3 = 0
        L2f:
            java.lang.String r5 = "Failed to create new entry"
            android.util.Log.w(r0, r5, r4)     // Catch: java.lang.Throwable -> L42
        L34:
            if (r3 == 0) goto L3a
            android.os.Trace.endSection()
            return r3
        L3a:
            com.android.systemui.screenshot.ImageExporter$ImageExportException r3 = new com.android.systemui.screenshot.ImageExporter$ImageExportException     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = "ContentResolver#insert returned null."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L42
            throw r3     // Catch: java.lang.Throwable -> L42
        L42:
            r3 = move-exception
            android.os.Trace.endSection()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ImageExporter.m6636$$Nest$smcreateEntry(android.content.ContentResolver, android.graphics.Bitmap$CompressFormat, java.time.ZonedDateTime, java.lang.String, android.os.UserHandle):android.net.Uri");
    }

    /* renamed from: -$$Nest$smpublishEntry, reason: not valid java name */
    public static void m6637$$Nest$smpublishEntry(ContentResolver contentResolver, Uri uri) {
        Trace.beginSection("ImageExporter_publishEntry");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_pending", (Integer) 0);
            contentValues.putNull("date_expires");
            if (contentResolver.update(uri, contentValues, null) >= 1) {
            } else {
                throw new ImageExportException("Failed to publish entry. ContentResolver#update reported no rows updated.");
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: -$$Nest$smwriteExif, reason: not valid java name */
    public static void m6638$$Nest$smwriteExif(ContentResolver contentResolver, Uri uri, UUID uuid, int i, int i2, ZonedDateTime zonedDateTime) {
        Trace.beginSection("ImageExporter_writeExif");
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFile = contentResolver.openFile(uri, "rw", null);
                if (parcelFileDescriptorOpenFile == null) {
                    throw new ImageExportException("ContentResolver#openFile returned null.");
                }
                try {
                    ExifInterface exifInterface = new ExifInterface(parcelFileDescriptorOpenFile.getFileDescriptor());
                    updateExifAttributes(exifInterface, uuid, i, i2, zonedDateTime);
                    try {
                        exifInterface.saveAttributes();
                        FileUtils.closeQuietly(parcelFileDescriptorOpenFile);
                        Trace.endSection();
                    } catch (IOException e) {
                        throw new ImageExportException("ExifInterface threw an exception writing to the file descriptor.", e);
                    }
                } catch (IOException e2) {
                    throw new ImageExportException("ExifInterface threw an exception reading from the file descriptor.", e2);
                }
            } catch (FileNotFoundException e3) {
                throw new ImageExportException("ContentResolver#openFile threw an exception.", e3);
            }
        } catch (Throwable th) {
            FileUtils.closeQuietly((AutoCloseable) null);
            Trace.endSection();
            throw th;
        }
    }

    /* renamed from: -$$Nest$smwriteImage, reason: not valid java name */
    public static void m6639$$Nest$smwriteImage(ContentResolver contentResolver, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, Uri uri) {
        Trace.beginSection("ImageExporter_writeImage");
        try {
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
                try {
                    SystemClock.elapsedRealtime();
                    if (!bitmap.compress(compressFormat, i, outputStreamOpenOutputStream)) {
                        throw new ImageExportException("Bitmap.compress returned false. (Failure unknown)");
                    }
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                } catch (Throwable th) {
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } finally {
                Trace.endSection();
            }
        } catch (IOException e) {
            throw new ImageExportException("ContentResolver#openOutputStream threw an exception.", e);
        }
    }

    public ImageExporter(ContentResolver contentResolver) {
        this.mResolver = contentResolver;
    }

    @VisibleForTesting
    public static String createFilename(ZonedDateTime zonedDateTime, Bitmap.CompressFormat compressFormat, int i) {
        return i == 0 ? String.format("Screenshot_%1$tY%<tm%<td-%<tH%<tM%<tS.%2$s", zonedDateTime, fileExtension(compressFormat)) : String.format("Screenshot_%1$tY%<tm%<td-%<tH%<tM%<tS-display-%2$d.%3$s", zonedDateTime, Integer.valueOf(i), fileExtension(compressFormat));
    }

    public static ContentValues createMetadata(ZonedDateTime zonedDateTime, Bitmap.CompressFormat compressFormat, String str) {
        String str2;
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", SCREENSHOTS_PATH);
        contentValues.put("_display_name", str);
        int i = AnonymousClass1.$SwitchMap$android$graphics$Bitmap$CompressFormat[compressFormat.ordinal()];
        if (i == 1) {
            str2 = "image/jpeg";
        } else if (i == 2) {
            str2 = "image/png";
        } else if (i == 3 || i == 4 || i == 5) {
            str2 = "image/webp";
        } else {
            Path$$ExternalSyntheticBUOutline0.m("Unknown CompressFormat!");
            str2 = null;
        }
        contentValues.put("mime_type", str2);
        contentValues.put("date_added", Long.valueOf(zonedDateTime.toEpochSecond()));
        contentValues.put("date_modified", Long.valueOf(zonedDateTime.toEpochSecond()));
        contentValues.put("date_expires", Long.valueOf(zonedDateTime.plus((TemporalAmount) PENDING_ENTRY_TTL).toEpochSecond()));
        contentValues.put("is_pending", (Integer) 1);
        return contentValues;
    }

    @VisibleForTesting
    public static String createSystemFileDisplayName(String str, Bitmap.CompressFormat compressFormat) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, ".");
        sbM16m.append(fileExtension(compressFormat));
        return sbM16m.toString();
    }

    public static String fileExtension(Bitmap.CompressFormat compressFormat) {
        int i = AnonymousClass1.$SwitchMap$android$graphics$Bitmap$CompressFormat[compressFormat.ordinal()];
        if (i == 1) {
            return "jpg";
        }
        if (i == 2) {
            return "png";
        }
        if (i == 3 || i == 4 || i == 5) {
            return "webp";
        }
        Path$$ExternalSyntheticBUOutline0.m("Unknown CompressFormat!");
        return null;
    }

    public static void updateExifAttributes(ExifInterface exifInterface, UUID uuid, int i, int i2, ZonedDateTime zonedDateTime) {
        exifInterface.setAttribute("ImageUniqueID", uuid.toString());
        exifInterface.setAttribute("Software", "Android " + Build.DISPLAY);
        exifInterface.setAttribute("ImageWidth", Integer.toString(i));
        exifInterface.setAttribute("ImageLength", Integer.toString(i2));
        String str = DateTimeFormatter.ofPattern("yyyy:MM:dd HH:mm:ss").format(zonedDateTime);
        String str2 = DateTimeFormatter.ofPattern("SSS").format(zonedDateTime);
        String str3 = DateTimeFormatter.ofPattern("xxx").format(zonedDateTime);
        exifInterface.setAttribute("DateTimeOriginal", str);
        exifInterface.setAttribute("SubSecTimeOriginal", str2);
        exifInterface.setAttribute("OffsetTimeOriginal", str3);
    }

    public void setFormat(Bitmap.CompressFormat compressFormat) {
        this.mCompressFormat = compressFormat;
    }

    public void setQuality(int i) {
        this.mQuality = i;
    }
}

package com.android.settingslib.datastore;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackupZipCodec implements BackupCodec {
    public final int compressionLevel;
    private final String name;
    public static final Companion Companion = new Companion();
    private static final BackupZipCodec DEFAULT_COMPRESSION = new BackupZipCodec(-1, "ZipDefault");
    private static final BackupZipCodec BEST_COMPRESSION = new BackupZipCodec(9, "ZipBestCompression");
    private static final BackupZipCodec BEST_SPEED = new BackupZipCodec(1, "ZipBestSpeed");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BackupZipCodec getBEST_COMPRESSION() {
            return BackupZipCodec.BEST_COMPRESSION;
        }

        public final BackupZipCodec getBEST_SPEED() {
            return BackupZipCodec.BEST_SPEED;
        }

        public final BackupZipCodec getDEFAULT_COMPRESSION() {
            return BackupZipCodec.DEFAULT_COMPRESSION;
        }
    }

    public BackupZipCodec(int i, String str) {
        this.compressionLevel = i;
        this.name = str;
    }

    @Override // com.android.settingslib.datastore.BackupCodec
    public InflaterInputStream decode(InputStream inputStream) {
        return new InflaterInputStream(inputStream);
    }

    @Override // com.android.settingslib.datastore.BackupCodec
    public DeflaterOutputStream encode(OutputStream outputStream) {
        return new DeflaterOutputStream(outputStream, new Deflater(this.compressionLevel));
    }

    @Override // com.android.settingslib.datastore.BackupCodec
    public byte getId() {
        return (byte) 1;
    }

    @Override // com.android.settingslib.datastore.BackupCodec
    public String getName() {
        return this.name;
    }
}

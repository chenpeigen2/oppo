package com.android.settingslib.datastore;

import android.app.backup.BackupDataInputStream;
import android.app.backup.BackupDataOutput;
import android.app.backup.BackupHelper;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.collection.MutableScatterMap;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.datastore.BackupRestoreFileArchiverKt;
import com.android.systemui.recordissue.IssueRecordingState;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.CheckedOutputStream;
import java.util.zip.Checksum;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BackupRestoreStorage implements BackupHelper {
    public static final Companion Companion = new Companion();
    private List<? extends BackupRestoreEntity> entities;
    private final MutableScatterMap entityStates = new MutableScatterMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Checksum createChecksum() {
            return new CRC32();
        }
    }

    public static /* synthetic */ void getEntities$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore$annotations() {
    }

    public static /* synthetic */ void getEntityStates$annotations() {
    }

    public abstract List<BackupRestoreEntity> createBackupRestoreEntities();

    public BackupCodec defaultCodec() {
        return BackupZipCodec.Companion.getBEST_COMPRESSION();
    }

    public boolean enableBackup(BackupContext backupContext) {
        return true;
    }

    public final List<BackupRestoreEntity> getEntities$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore() {
        return this.entities;
    }

    public final MutableScatterMap getEntityStates() {
        return this.entityStates;
    }

    public abstract String getName();

    public void onRestoreFinished() {
    }

    @Override // android.app.backup.BackupHelper
    public final void performBackup(ParcelFileDescriptor parcelFileDescriptor, BackupDataOutput backupDataOutput, ParcelFileDescriptor parcelFileDescriptor2) throws IOException {
        readEntityStates$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore(parcelFileDescriptor, this.entityStates);
        BackupContext backupContext = new BackupContext(backupDataOutput);
        if (!enableBackup(backupContext)) {
            Log.i("BackupRestoreStorage", "[" + getName() + "] Backup disabled");
            return;
        }
        Log.i("BackupRestoreStorage", "[" + getName() + "] Backup start");
        Checksum checksumCreateChecksum = Companion.createChecksum();
        Iterator<BackupRestoreEntity> it = createBackupRestoreEntities().iterator();
        while (it.hasNext()) {
            BackupRestoreFileArchiverKt.AnonymousClass1 anonymousClass1 = (BackupRestoreFileArchiverKt.AnonymousClass1) it.next();
            String key = anonymousClass1.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            checksumCreateChecksum.reset();
            CheckedOutputStream checkedOutputStream = new CheckedOutputStream(byteArrayOutputStream, checksumCreateChecksum);
            BackupCodec backupCodecCodec = anonymousClass1.codec();
            if (backupCodecCodec == null) {
                backupCodecCodec = defaultCodec();
            }
            try {
                OutputStream outputStreamWrapBackupOutputStream = wrapBackupOutputStream(backupCodecCodec, checkedOutputStream);
                try {
                    EntityBackupResult entityBackupResultBackup = anonymousClass1.backup(backupContext, outputStreamWrapBackupOutputStream);
                    CloseableKt.closeFinally(outputStreamWrapBackupOutputStream, null);
                    int iOrdinal = entityBackupResultBackup.ordinal();
                    if (iOrdinal == 0) {
                        long value = checksumCreateChecksum.getValue();
                        Long l = (Long) this.entityStates.put(key, Long.valueOf(value));
                        if (l != null && l.longValue() == value) {
                            String name = getName();
                            int size = byteArrayOutputStream.size();
                            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", name, "] Backup entity ", key, " unchanged: ");
                            sbM.append(size);
                            sbM.append(" bytes");
                            Log.i("BackupRestoreStorage", sbM.toString());
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            int length = byteArray.length;
                            backupDataOutput.writeEntityHeader(key, length);
                            backupDataOutput.writeEntityData(byteArray, length);
                            StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("[", getName(), "] Backup entity ", key, IssueRecordingState.TAG_TITLE_DELIMITER);
                            sbM2.append(length);
                            sbM2.append(" bytes");
                            Log.i("BackupRestoreStorage", sbM2.toString());
                        }
                    } else if (iOrdinal == 1) {
                        Log.i("BackupRestoreStorage", CarZone$$ExternalSyntheticOutline0.m("[", getName(), "] Backup entity ", key, " intact"));
                    } else if (iOrdinal != 2) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return;
                    } else {
                        this.entityStates.remove(key);
                        backupDataOutput.writeEntityHeader(key, -1);
                        Log.i("BackupRestoreStorage", CarZone$$ExternalSyntheticOutline0.m("[", getName(), "] Backup entity ", key, " deleted"));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamWrapBackupOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Log.e("BackupRestoreStorage", CursorUtil$$ExternalSyntheticOutline0.m("[", getName(), "] Fail to backup entity ", key), e);
            }
        }
        writeAndClearEntityStates(parcelFileDescriptor2);
        Log.i("BackupRestoreStorage", "[" + getName() + "] Backup end");
    }

    public final void readEntityStates$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore(ParcelFileDescriptor parcelFileDescriptor, MutableScatterMap mutableScatterMap) throws IOException {
        FileDescriptor fileDescriptor;
        mutableScatterMap.clear();
        if (parcelFileDescriptor == null || (fileDescriptor = parcelFileDescriptor.getFileDescriptor()) == null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(fileDescriptor));
        try {
            byte b = dataInputStream.readByte();
            if (b != 0) {
                Log.w("BackupRestoreStorage", "[" + getName() + "] Unexpected state version, read:" + ((int) b) + ", expected:0");
                return;
            }
            int i = dataInputStream.readInt();
            while (true) {
                int i2 = i - 1;
                if (i <= 0) {
                    return;
                }
                String utf = dataInputStream.readUTF();
                long j = dataInputStream.readLong();
                utf.getClass();
                mutableScatterMap.set(utf, Long.valueOf(j));
                i = i2;
            }
        } catch (Exception e) {
            if (e instanceof EOFException) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("[", getName(), "] Hit EOF when read state file", "BackupRestoreStorage");
            } else {
                Log.e("BackupRestoreStorage", "[" + getName() + "] Fail to read state file", e);
            }
            mutableScatterMap.clear();
        }
    }

    @Override // android.app.backup.BackupHelper
    public void restoreEntity(BackupDataInputStream backupDataInputStream) {
        Object next;
        String key = backupDataInputStream.getKey();
        Collection collection = this.entities;
        Collection collection2 = collection;
        if (collection == null) {
            List<BackupRestoreEntity> listCreateBackupRestoreEntities = createBackupRestoreEntities();
            this.entities = listCreateBackupRestoreEntities;
            collection2 = listCreateBackupRestoreEntities;
        }
        Iterator<T> it = collection2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((BackupRestoreFileArchiverKt.AnonymousClass1) ((BackupRestoreEntity) next)).getKey(), key)) {
                    break;
                }
            }
        }
        BackupRestoreEntity backupRestoreEntity = (BackupRestoreEntity) next;
        if (backupRestoreEntity == null) {
            Log.w("BackupRestoreStorage", "[" + getName() + "] Cannot find handler for entity " + key);
            return;
        }
        String name = getName();
        int size = backupDataInputStream.size();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("[", name, "] Restore ", key, IssueRecordingState.TAG_TITLE_DELIMITER);
        sbM.append(size);
        sbM.append(" bytes");
        Log.i("BackupRestoreStorage", sbM.toString());
        key.getClass();
        new RestoreContext(key);
        BackupCodec backupCodecCodec = ((BackupRestoreFileArchiverKt.AnonymousClass1) backupRestoreEntity).codec();
        if (backupCodecCodec == null) {
            backupCodecCodec = defaultCodec();
        }
        LimitedNoCloseInputStream limitedNoCloseInputStream = new LimitedNoCloseInputStream(backupDataInputStream);
        Checksum checksumCreateChecksum = Companion.createChecksum();
        try {
            wrapRestoreInputStream(backupCodecCodec, new CheckedInputStream(limitedNoCloseInputStream, checksumCreateChecksum));
            this.entityStates.set(key, Long.valueOf(checksumCreateChecksum.getValue()));
        } catch (Exception e) {
            Log.e("BackupRestoreStorage", CursorUtil$$ExternalSyntheticOutline0.m("[", getName(), "] Fail to restore entity ", key), e);
        }
    }

    public final void setEntities$frameworks__base__packages__SettingsLib__DataStore__android_common__SettingsLibDataStore(List<? extends BackupRestoreEntity> list) {
        this.entities = list;
    }

    public OutputStream wrapBackupOutputStream(BackupCodec backupCodec, OutputStream outputStream) {
        outputStream.write(backupCodec.getId());
        return backupCodec.encode(outputStream);
    }

    public InputStream wrapRestoreInputStream(BackupCodec backupCodec, InputStream inputStream) throws IOException {
        int i = inputStream.read();
        byte id = backupCodec.getId();
        if (i == id) {
            return backupCodec.decode(inputStream);
        }
        Log.i("BackupRestoreStorage", "Expect codec id " + ((int) id) + " but got " + i);
        return BackupCodec.Companion.fromId((byte) i).decode(inputStream);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void writeAndClearEntityStates(android.os.ParcelFileDescriptor r18) throws java.io.IOException {
        /*
            r17 = this;
            r1 = r17
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            java.io.FileDescriptor r2 = r18.getFileDescriptor()
            r0.<init>(r2)
            java.io.DataOutputStream r2 = new java.io.DataOutputStream
            r2.<init>(r0)
            r0 = 0
            r2.writeByte(r0)     // Catch: java.lang.Exception -> L66
            androidx.collection.MutableScatterMap r3 = r1.entityStates     // Catch: java.lang.Exception -> L66
            int r3 = r3.getSize()     // Catch: java.lang.Exception -> L66
            r2.writeInt(r3)     // Catch: java.lang.Exception -> L66
            androidx.collection.MutableScatterMap r3 = r1.entityStates     // Catch: java.lang.Exception -> L66
            java.lang.Object[] r4 = r3.keys     // Catch: java.lang.Exception -> L66
            java.lang.Object[] r5 = r3.values     // Catch: java.lang.Exception -> L66
            long[] r3 = r3.metadata     // Catch: java.lang.Exception -> L66
            int r6 = r3.length     // Catch: java.lang.Exception -> L66
            int r6 = r6 + (-2)
            if (r6 < 0) goto L79
            r7 = r0
        L2b:
            r8 = r3[r7]     // Catch: java.lang.Exception -> L66
            long r10 = ~r8     // Catch: java.lang.Exception -> L66
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L71
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Exception -> L66
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r0
        L45:
            if (r12 >= r10) goto L6f
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L68
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r4[r13]     // Catch: java.lang.Exception -> L66
            r13 = r5[r13]     // Catch: java.lang.Exception -> L66
            java.lang.Number r13 = (java.lang.Number) r13     // Catch: java.lang.Exception -> L66
            long r0 = r13.longValue()     // Catch: java.lang.Exception -> L66
            java.lang.String r14 = (java.lang.String) r14     // Catch: java.lang.Exception -> L66
            r2.writeUTF(r14)     // Catch: java.lang.Exception -> L66
            r2.writeLong(r0)     // Catch: java.lang.Exception -> L66
            goto L68
        L66:
            r0 = move-exception
            goto L7f
        L68:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            r0 = 0
            r1 = r17
            goto L45
        L6f:
            if (r10 != r11) goto L79
        L71:
            if (r7 == r6) goto L79
            int r7 = r7 + 1
            r0 = 0
            r1 = r17
            goto L2b
        L79:
            r2.flush()     // Catch: java.lang.Exception -> L66
        L7c:
            r1 = r17
            goto L9c
        L7f:
            java.lang.String r1 = r17.getName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "["
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = "] Fail to write state file"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "BackupRestoreStorage"
            android.util.Log.e(r2, r1, r0)
            goto L7c
        L9c:
            androidx.collection.MutableScatterMap r0 = r1.entityStates
            r0.clear()
            androidx.collection.MutableScatterMap r0 = r1.entityStates
            int r1 = r0._capacity
            int r2 = r0._size
            int r2 = androidx.collection.ScatterMapKt.unloadedCapacity(r2)
            int r2 = androidx.collection.ScatterMapKt.normalizeCapacity(r2)
            if (r2 >= r1) goto Lb4
            r0.resizeStorage$collection(r2)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.datastore.BackupRestoreStorage.writeAndClearEntityStates(android.os.ParcelFileDescriptor):void");
    }

    @Override // android.app.backup.BackupHelper
    public final void writeNewStateDescription(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        this.entities = null;
        writeAndClearEntityStates(parcelFileDescriptor);
        onRestoreFinished();
    }
}

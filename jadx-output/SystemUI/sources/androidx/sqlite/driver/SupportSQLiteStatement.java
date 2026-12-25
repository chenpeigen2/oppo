package androidx.sqlite.driver;

import android.database.Cursor;
import androidx.room.coroutines.ConnectionPoolImpl$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SupportSQLiteStatement implements SQLiteStatement {
    public static final Companion Companion = new Companion();
    private final SupportSQLiteDatabase db;
    public boolean isClosed;
    private final String sql;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class TransactionOperation {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ TransactionOperation[] $VALUES;
            public static final TransactionOperation BEGIN_DEFERRED;
            public static final TransactionOperation BEGIN_EXCLUSIVE;
            public static final TransactionOperation BEGIN_IMMEDIATE;
            public static final TransactionOperation END;
            public static final TransactionOperation ROLLBACK;

            static {
                TransactionOperation transactionOperation = new TransactionOperation("END", 0);
                END = transactionOperation;
                TransactionOperation transactionOperation2 = new TransactionOperation("ROLLBACK", 1);
                ROLLBACK = transactionOperation2;
                TransactionOperation transactionOperation3 = new TransactionOperation("BEGIN_EXCLUSIVE", 2);
                BEGIN_EXCLUSIVE = transactionOperation3;
                TransactionOperation transactionOperation4 = new TransactionOperation("BEGIN_IMMEDIATE", 3);
                BEGIN_IMMEDIATE = transactionOperation4;
                TransactionOperation transactionOperation5 = new TransactionOperation("BEGIN_DEFERRED", 4);
                BEGIN_DEFERRED = transactionOperation5;
                TransactionOperation[] transactionOperationArr = {transactionOperation, transactionOperation2, transactionOperation3, transactionOperation4, transactionOperation5};
                $VALUES = transactionOperationArr;
                $ENTRIES = EnumEntriesKt.enumEntries(transactionOperationArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static TransactionOperation valueOf(String str) {
                return (TransactionOperation) Enum.valueOf(TransactionOperation.class, str);
            }

            public static TransactionOperation[] values() {
                return (TransactionOperation[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final androidx.sqlite.driver.SupportSQLiteStatement create(androidx.sqlite.db.SupportSQLiteDatabase r7, java.lang.String r8) {
            /*
                r6 = this;
                java.lang.CharSequence r6 = kotlin.text.StringsKt__StringsKt.trim(r8)
                java.lang.String r6 = r6.toString()
                java.util.Locale r0 = java.util.Locale.ROOT
                java.lang.String r6 = r6.toUpperCase(r0)
                java.lang.String r1 = androidx.sqlite.util.SQLStatementParserKt.getStatementPrefix(r6)
                if (r1 != 0) goto L1a
                androidx.sqlite.driver.SupportSQLiteStatement$OtherSQLiteStatement r6 = new androidx.sqlite.driver.SupportSQLiteStatement$OtherSQLiteStatement
                r6.<init>(r7, r8)
                return r6
            L1a:
                int r2 = r1.hashCode()
                r3 = 0
                r4 = 0
                switch(r2) {
                    case 65636: goto L4f;
                    case 66913: goto L43;
                    case 68795: goto L3a;
                    case 81327: goto L24;
                    default: goto L23;
                }
            L23:
                goto L57
            L24:
                java.lang.String r2 = "ROL"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L2d
                goto L57
            L2d:
                java.lang.String r2 = " TO "
                boolean r2 = kotlin.text.StringsKt__StringsKt.contains(r6, r2, r3)
                if (r2 == 0) goto L37
            L35:
                r2 = r4
                goto L70
            L37:
                androidx.sqlite.driver.SupportSQLiteStatement$Companion$TransactionOperation r2 = androidx.sqlite.driver.SupportSQLiteStatement.Companion.TransactionOperation.ROLLBACK
                goto L70
            L3a:
                java.lang.String r2 = "END"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L4c
                goto L57
            L43:
                java.lang.String r2 = "COM"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L4c
                goto L57
            L4c:
                androidx.sqlite.driver.SupportSQLiteStatement$Companion$TransactionOperation r2 = androidx.sqlite.driver.SupportSQLiteStatement.Companion.TransactionOperation.END
                goto L70
            L4f:
                java.lang.String r2 = "BEG"
                boolean r2 = r1.equals(r2)
                if (r2 != 0) goto L58
            L57:
                goto L35
            L58:
                java.lang.String r2 = "EXCLUSIVE"
                boolean r2 = kotlin.text.StringsKt__StringsKt.contains(r6, r2, r3)
                if (r2 == 0) goto L63
                androidx.sqlite.driver.SupportSQLiteStatement$Companion$TransactionOperation r2 = androidx.sqlite.driver.SupportSQLiteStatement.Companion.TransactionOperation.BEGIN_EXCLUSIVE
                goto L70
            L63:
                java.lang.String r2 = "IMMEDIATE"
                boolean r2 = kotlin.text.StringsKt__StringsKt.contains(r6, r2, r3)
                if (r2 == 0) goto L6e
                androidx.sqlite.driver.SupportSQLiteStatement$Companion$TransactionOperation r2 = androidx.sqlite.driver.SupportSQLiteStatement.Companion.TransactionOperation.BEGIN_IMMEDIATE
                goto L70
            L6e:
                androidx.sqlite.driver.SupportSQLiteStatement$Companion$TransactionOperation r2 = androidx.sqlite.driver.SupportSQLiteStatement.Companion.TransactionOperation.BEGIN_DEFERRED
            L70:
                if (r2 == 0) goto L78
                androidx.sqlite.driver.SupportSQLiteStatement$TransactionSQLiteStatement r6 = new androidx.sqlite.driver.SupportSQLiteStatement$TransactionSQLiteStatement
                r6.<init>(r7, r8, r2)
                return r6
            L78:
                java.lang.String r2 = "PRA"
                boolean r5 = r1.equals(r2)
                if (r5 == 0) goto L96
                java.lang.String r6 = r6.toLowerCase(r0)
                java.lang.String r0 = "journal_mode"
                java.lang.String r5 = ""
                java.lang.String r6 = kotlin.text.StringsKt__StringsKt.substringAfter(r6, r0, r5)
                java.lang.String r0 = "="
                boolean r6 = kotlin.text.StringsKt__StringsKt.contains(r6, r0, r3)
                if (r6 == 0) goto L96
                androidx.sqlite.driver.SupportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation r4 = androidx.sqlite.driver.SupportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation.INSTANCE
            L96:
                if (r4 == 0) goto La3
                androidx.sqlite.driver.SupportSQLiteStatement$JournalModeSetStatement r6 = new androidx.sqlite.driver.SupportSQLiteStatement$JournalModeSetStatement
                androidx.sqlite.driver.SupportSQLiteStatement$RowSQLiteStatement r0 = new androidx.sqlite.driver.SupportSQLiteStatement$RowSQLiteStatement
                r0.<init>(r7, r8)
                r6.<init>(r7, r8, r0)
                return r6
            La3:
                int r6 = r1.hashCode()
                r0 = 79487(0x1367f, float:1.11385E-40)
                if (r6 == r0) goto Lc9
                r0 = 81978(0x1403a, float:1.14876E-40)
                if (r6 == r0) goto Lc0
                r0 = 85954(0x14fc2, float:1.20447E-40)
                if (r6 == r0) goto Lb7
                goto Ld5
            Lb7:
                java.lang.String r6 = "WIT"
                boolean r6 = r1.equals(r6)
                if (r6 != 0) goto Lcf
                goto Ld5
            Lc0:
                java.lang.String r6 = "SEL"
                boolean r6 = r1.equals(r6)
                if (r6 != 0) goto Lcf
                goto Ld5
            Lc9:
                boolean r6 = r1.equals(r2)
                if (r6 == 0) goto Ld5
            Lcf:
                androidx.sqlite.driver.SupportSQLiteStatement$RowSQLiteStatement r6 = new androidx.sqlite.driver.SupportSQLiteStatement$RowSQLiteStatement
                r6.<init>(r7, r8)
                return r6
            Ld5:
                androidx.sqlite.driver.SupportSQLiteStatement$OtherSQLiteStatement r6 = new androidx.sqlite.driver.SupportSQLiteStatement$OtherSQLiteStatement
                r6.<init>(r7, r8)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.sqlite.driver.SupportSQLiteStatement.Companion.create(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):androidx.sqlite.driver.SupportSQLiteStatement");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class JournalModeSetStatement extends SupportSQLiteStatement {
        private final SupportSQLiteStatement delegate;

        public JournalModeSetStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str, SupportSQLiteStatement supportSQLiteStatement) {
            super(supportSQLiteDatabase, str);
            this.delegate = supportSQLiteStatement;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindBlob(int i, byte[] bArr) {
            this.delegate.bindBlob(i, bArr);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            this.delegate.bindLong(i, j);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            this.delegate.bindNull(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindText(int i, String str) {
            this.delegate.bindText(i, str);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void clearBindings() {
            this.delegate.clearBindings();
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            this.delegate.close();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public byte[] getBlob(int i) {
            return this.delegate.getBlob(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean getBoolean() {
            return this.delegate.getBoolean();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getColumnName(int i) {
            return this.delegate.getColumnName(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public List<String> getColumnNames() {
            return this.delegate.getColumnNames();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            return this.delegate.getLong(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getText(int i) {
            return this.delegate.getText(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            return this.delegate.isNull(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void reset() {
            this.delegate.reset();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            boolean zStep = this.delegate.step();
            if (StringsKt__StringsJVMKt.equals(getText(0), "wal", true)) {
                getDb().enableWriteAheadLogging();
                return zStep;
            }
            getDb().disableWriteAheadLogging();
            return zStep;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OtherSQLiteStatement extends SupportSQLiteStatement {
        private final androidx.sqlite.db.SupportSQLiteStatement delegate;

        public OtherSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
            super(supportSQLiteDatabase, str);
            this.delegate = supportSQLiteDatabase.compileStatement(str);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindBlob(int i, byte[] bArr) {
            throwIfClosed();
            this.delegate.bindBlob(i, bArr);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            throwIfClosed();
            this.delegate.bindLong(i, j);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            throwIfClosed();
            this.delegate.bindNull(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindText(int i, String str) {
            throwIfClosed();
            this.delegate.bindString(i, str);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void clearBindings() {
            throwIfClosed();
            this.delegate.clearBindings();
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws IOException {
            this.delegate.close();
            setClosed(true);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public byte[] getBlob(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            throwIfClosed();
            return 0;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getColumnName(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public /* bridge */ /* synthetic */ List getColumnNames() {
            return super.getColumnNames();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getText(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            throwIfClosed();
            this.delegate.execute();
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RowSQLiteStatement extends SupportSQLiteStatement {
        public static final Companion Companion = new Companion();
        private int[] bindingTypes;
        private byte[][] blobBindings;
        private Cursor cursor;
        private double[] doubleBindings;
        private long[] longBindings;
        private String[] stringBindings;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public RowSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
            super(supportSQLiteDatabase, str);
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        public static void throwIfInvalidColumn(Cursor cursor, int i) {
            if (i < 0 || i >= cursor.getColumnCount()) {
                throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(25, "column index out of range");
            }
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindBlob(int i, byte[] bArr) {
            throwIfClosed();
            ensureCapacity(4, i);
            this.bindingTypes[i] = 4;
            this.blobBindings[i] = bArr;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            throwIfClosed();
            ensureCapacity(1, i);
            this.bindingTypes[i] = 1;
            this.longBindings[i] = j;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            throwIfClosed();
            ensureCapacity(5, i);
            this.bindingTypes[i] = 5;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindText(int i, String str) {
            throwIfClosed();
            ensureCapacity(3, i);
            this.bindingTypes[i] = 3;
            this.stringBindings[i] = str;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void clearBindings() {
            throwIfClosed();
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            if (!this.isClosed) {
                clearBindings();
                reset();
            }
            setClosed(true);
        }

        public final void ensureCapacity(int i, int i2) {
            int i3 = i2 + 1;
            int[] iArr = this.bindingTypes;
            if (iArr.length < i3) {
                this.bindingTypes = Arrays.copyOf(iArr, i3);
            }
            if (i == 1) {
                long[] jArr = this.longBindings;
                if (jArr.length < i3) {
                    this.longBindings = Arrays.copyOf(jArr, i3);
                    return;
                }
                return;
            }
            if (i == 2) {
                double[] dArr = this.doubleBindings;
                if (dArr.length < i3) {
                    this.doubleBindings = Arrays.copyOf(dArr, i3);
                    return;
                }
                return;
            }
            if (i == 3) {
                String[] strArr = this.stringBindings;
                if (strArr.length < i3) {
                    this.stringBindings = (String[]) Arrays.copyOf(strArr, i3);
                    return;
                }
                return;
            }
            if (i != 4) {
                return;
            }
            byte[][] bArr = this.blobBindings;
            if (bArr.length < i3) {
                this.blobBindings = (byte[][]) Arrays.copyOf(bArr, i3);
            }
        }

        public final void ensureCursor() {
            if (this.cursor == null) {
                SupportSQLiteDatabase db = getDb();
                SupportSQLiteStatement$RowSQLiteStatement$ensureCursor$1 supportSQLiteStatement$RowSQLiteStatement$ensureCursor$1 = new SupportSQLiteStatement$RowSQLiteStatement$ensureCursor$1();
                supportSQLiteStatement$RowSQLiteStatement$ensureCursor$1.this$0 = this;
                VarHandle.storeStoreFence();
                this.cursor = db.query(supportSQLiteStatement$RowSQLiteStatement$ensureCursor$1);
            }
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public byte[] getBlob(int i) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i);
            return cursorThrowIfNoRow.getBlob(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getColumnName(int i) {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                throwIfInvalidColumn(cursor, i);
                return cursor.getColumnName(i);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public /* bridge */ /* synthetic */ List getColumnNames() {
            return super.getColumnNames();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i);
            return cursorThrowIfNoRow.getLong(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getText(int i) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i);
            return cursorThrowIfNoRow.getString(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i);
            return cursorThrowIfNoRow.isNull(i);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void reset() {
            throwIfClosed();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                cursor.close();
            }
            this.cursor = null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return false;
        }

        public final Cursor throwIfNoRow() {
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor;
            }
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "no row");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransactionSQLiteStatement extends SupportSQLiteStatement {
        private final Companion.TransactionOperation operation;

        public TransactionSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str, Companion.TransactionOperation transactionOperation) {
            super(supportSQLiteDatabase, str);
            this.operation = transactionOperation;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindBlob(int i, byte[] bArr) {
            throwIfClosed();
            SQLite.throwSQLiteException(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            throwIfClosed();
            SQLite.throwSQLiteException(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public void bindText(int i, String str) {
            throwIfClosed();
            SQLite.throwSQLiteException(25, "column index out of range");
            throw new KotlinNothingValueException();
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            setClosed(true);
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public byte[] getBlob(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            throwIfClosed();
            return 0;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getColumnName(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public /* bridge */ /* synthetic */ List getColumnNames() {
            return super.getColumnNames();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        public final Companion.TransactionOperation getOperation() {
            return this.operation;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public String getText(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            int iOrdinal = this.operation.ordinal();
            if (iOrdinal == 0) {
                getDb().setTransactionSuccessful();
                getDb().endTransaction();
                return false;
            }
            if (iOrdinal == 1) {
                getDb().endTransaction();
                return false;
            }
            if (iOrdinal == 2) {
                getDb().beginTransaction();
                return false;
            }
            if (iOrdinal == 3) {
                getDb().beginTransactionNonExclusive();
                return false;
            }
            if (iOrdinal == 4) {
                getDb().beginTransactionReadOnly();
                return false;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return false;
        }
    }

    public SupportSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        this.db = supportSQLiteDatabase;
        this.sql = str;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public abstract /* synthetic */ void bindBlob(int i, byte[] bArr);

    @Override // androidx.sqlite.SQLiteStatement
    public abstract /* synthetic */ void bindText(int i, String str);

    @Override // androidx.sqlite.SQLiteStatement
    public void clearBindings() {
        throwIfClosed();
    }

    @Override // androidx.sqlite.SQLiteStatement
    public abstract /* synthetic */ byte[] getBlob(int i);

    @Override // androidx.sqlite.SQLiteStatement
    public abstract /* synthetic */ int getColumnCount();

    @Override // androidx.sqlite.SQLiteStatement
    public abstract /* synthetic */ String getColumnName(int i);

    @Override // androidx.sqlite.SQLiteStatement
    public /* bridge */ /* synthetic */ List getColumnNames() {
        return super.getColumnNames();
    }

    public final SupportSQLiteDatabase getDb() {
        return this.db;
    }

    public final String getSql() {
        return this.sql;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public abstract /* synthetic */ String getText(int i);

    @Override // androidx.sqlite.SQLiteStatement
    public void reset() {
        throwIfClosed();
    }

    public final void setClosed(boolean z) {
        this.isClosed = z;
    }

    public final void throwIfClosed() {
        if (this.isClosed) {
            throw ConnectionPoolImpl$$ExternalSyntheticOutline0.m(21, "statement is closed");
        }
    }
}

package androidx.sqlite.driver;

import androidx.sqlite.db.SupportSQLiteProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.driver.SupportSQLiteStatement;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SupportSQLiteStatement$RowSQLiteStatement$ensureCursor$1 implements SupportSQLiteQuery {
    public /* synthetic */ SupportSQLiteStatement.RowSQLiteStatement this$0;

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public final void bindTo(SupportSQLiteProgram supportSQLiteProgram) {
        SupportSQLiteStatement.RowSQLiteStatement rowSQLiteStatement = this.this$0;
        int length = rowSQLiteStatement.bindingTypes.length;
        for (int i = 1; i < length; i++) {
            int i2 = rowSQLiteStatement.bindingTypes[i];
            if (i2 == 1) {
                supportSQLiteProgram.bindLong(i, rowSQLiteStatement.longBindings[i]);
            } else if (i2 == 2) {
                supportSQLiteProgram.bindDouble(i, rowSQLiteStatement.doubleBindings[i]);
            } else if (i2 == 3) {
                String str = rowSQLiteStatement.stringBindings[i];
                str.getClass();
                supportSQLiteProgram.bindString(i, str);
            } else if (i2 == 4) {
                byte[] bArr = rowSQLiteStatement.blobBindings[i];
                bArr.getClass();
                supportSQLiteProgram.bindBlob(i, bArr);
            } else if (i2 == 5) {
                supportSQLiteProgram.bindNull(i);
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public int getArgCount() {
        return this.this$0.bindingTypes.length;
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public String getSql() {
        return this.this$0.getSql();
    }
}

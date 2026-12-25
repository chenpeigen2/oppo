package androidx.sqlite.db;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SupportSQLiteStatement extends SupportSQLiteProgram {
    @Override // androidx.sqlite.db.SupportSQLiteProgram
    /* synthetic */ void bindBlob(int i, byte[] bArr);

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    /* synthetic */ void bindString(int i, String str);

    void execute();

    int executeUpdateDelete();

    String simpleQueryForString();
}

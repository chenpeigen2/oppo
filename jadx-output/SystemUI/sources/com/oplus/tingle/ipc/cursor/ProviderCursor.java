package com.oplus.tingle.ipc.cursor;

import android.database.MatrixCursor;
import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ProviderCursor extends MatrixCursor {
    public static final String[] DEFAULT_COLUMNS = {"col"};
    public static volatile ProviderCursor mCursor = null;
    public Bundle binderExtras;

    @Override // android.database.AbstractCursor, android.database.Cursor
    public Bundle getExtras() {
        return this.binderExtras;
    }
}

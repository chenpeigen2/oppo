package com.oplus.pantanal.seedling.clientstate;

import android.database.ContentObserver;
import com.oplus.pantanal.seedling.util.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CardClientInitUtils$registerInitContentObserver$1$2 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Logger.INSTANCE.i("CardClientInitUtils", "registerInitContentObserver onChange appContextRef:" + CardClientInitUtils.appContextRef);
        CardClientInitUtils.tryQueryCurClientState();
    }
}

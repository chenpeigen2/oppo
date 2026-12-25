package com.android.systemui.display.data.repository;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpableFromToString;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PerDisplayRepoDumpHelper implements PerDisplayRepository.InitCallback {
    private final DumpManager dumpManager;

    public PerDisplayRepoDumpHelper(DumpManager dumpManager) {
        this.dumpManager = dumpManager;
    }

    @Override // com.android.app.displaylib.PerDisplayRepository.InitCallback
    public void onInit(String str, Object obj) {
        DumpManager dumpManager = this.dumpManager;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("PerDisplayRepository-", str);
        DumpableFromToString dumpableFromToString = new DumpableFromToString();
        dumpableFromToString.instance = obj;
        VarHandle.storeStoreFence();
        dumpManager.registerNormalDumpable(strM, dumpableFromToString);
    }
}

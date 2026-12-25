package com.android.systemui.display.data.repository;

import com.android.app.displaylib.PerDisplayRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayPhoneModule {
    public static final DisplayPhoneModule INSTANCE = new DisplayPhoneModule();

    public final PerDisplayRepository displayPhoneSubcomponentRepository(PerDisplayRepository perDisplayRepository) {
        return perDisplayRepository;
    }
}

package com.android.systemui.display.data.repository;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.flags.DisplayComponentRepositoryFlag;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayComponentRepository {
    public static final DisplayComponentRepository INSTANCE = new DisplayComponentRepository();

    public final PerDisplayRepository provideDisplayComponentRepository(PerDisplayInstanceRepositoryImpl.Factory factory, DisplayComponentInstanceProvider displayComponentInstanceProvider) {
        DisplayComponentRepositoryFlag.INSTANCE.getClass();
        return factory.create("DisplayComponentInstanceProvider", displayComponentInstanceProvider, null, (28 & 8) == 0, (28 & 16) == 0);
    }
}

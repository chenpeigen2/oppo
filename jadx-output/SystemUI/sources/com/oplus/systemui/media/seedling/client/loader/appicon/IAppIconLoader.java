package com.oplus.systemui.media.seedling.client.loader.appicon;

import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IAppIconLoader {
    Object load(SeedlingMediaData seedlingMediaData);

    boolean update(Object obj, SeedlingMediaData seedlingMediaData);
}

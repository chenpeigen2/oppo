package com.android.systemui.scene.domain;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneDomainModule {
    public static final SceneDomainModule INSTANCE = new SceneDomainModule();

    public static final TableLogBuffer provideSceneFrameworkTableLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
        return tableLogBufferFactory.create("SceneFrameworkTableLog", 100);
    }
}

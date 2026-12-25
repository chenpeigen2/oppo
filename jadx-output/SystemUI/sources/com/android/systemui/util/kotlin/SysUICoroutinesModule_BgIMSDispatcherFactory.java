package com.android.systemui.util.kotlin;

import dagger.internal.Factory;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SysUICoroutinesModule_BgIMSDispatcherFactory implements Factory {
    public static CoroutineDispatcher bgIMSDispatcher(SysUICoroutinesModule sysUICoroutinesModule, Executor executor) {
        CoroutineDispatcher coroutineDispatcherBgIMSDispatcher = sysUICoroutinesModule.bgIMSDispatcher(executor);
        coroutineDispatcherBgIMSDispatcher.getClass();
        return coroutineDispatcherBgIMSDispatcher;
    }
}

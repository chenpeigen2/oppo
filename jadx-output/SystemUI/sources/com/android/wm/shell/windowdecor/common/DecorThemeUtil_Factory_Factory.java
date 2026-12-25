package com.android.wm.shell.windowdecor.common;

import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DecorThemeUtil_Factory_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final DecorThemeUtil_Factory_Factory INSTANCE = new DecorThemeUtil_Factory_Factory();

        private InstanceHolder() {
        }
    }

    public static DecorThemeUtil_Factory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DecorThemeUtil.Factory newInstance() {
        return new DecorThemeUtil.Factory();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DecorThemeUtil.Factory get() {
        return newInstance();
    }
}

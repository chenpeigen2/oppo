package com.android.wm.shell.compatui.letterbox.state;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxTaskInfoRepository_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final LetterboxTaskInfoRepository_Factory INSTANCE = new LetterboxTaskInfoRepository_Factory();

        private InstanceHolder() {
        }
    }

    public static LetterboxTaskInfoRepository_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LetterboxTaskInfoRepository newInstance() {
        return new LetterboxTaskInfoRepository();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxTaskInfoRepository get() {
        return newInstance();
    }
}

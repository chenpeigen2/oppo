package com.android.wm.shell.compatui.letterbox.roundedcorners;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxRoundedCornersDrawableFactory_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InstanceHolder {
        static final LetterboxRoundedCornersDrawableFactory_Factory INSTANCE = new LetterboxRoundedCornersDrawableFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static LetterboxRoundedCornersDrawableFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LetterboxRoundedCornersDrawableFactory newInstance() {
        return new LetterboxRoundedCornersDrawableFactory();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxRoundedCornersDrawableFactory get() {
        return newInstance();
    }
}

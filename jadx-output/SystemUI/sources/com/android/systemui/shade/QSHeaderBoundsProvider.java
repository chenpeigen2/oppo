package com.android.systemui.shade;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSHeaderBoundsProvider {
    private final Function1 boundsOnScreenProvider;
    private final Function0 heightProvider;
    private final Function0 leftProvider;

    public QSHeaderBoundsProvider(Function0 function0, Function0 function02, Function1 function1) {
        this.leftProvider = function0;
        this.heightProvider = function02;
        this.boundsOnScreenProvider = function1;
    }

    public final Function1 getBoundsOnScreenProvider() {
        return this.boundsOnScreenProvider;
    }

    public final Function0 getHeightProvider() {
        return this.heightProvider;
    }

    public final Function0 getLeftProvider() {
        return this.leftProvider;
    }
}

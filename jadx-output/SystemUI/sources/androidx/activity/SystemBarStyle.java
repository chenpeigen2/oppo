package androidx.activity;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SystemBarStyle {
    public static final Companion Companion = new Companion();
    public final int darkScrim;
    private final Function1 detectDarkMode;
    public final int lightScrim;
    public final int nightMode;

    public SystemBarStyle(int i, int i2, int i3, Function1 function1) {
        this.lightScrim = i;
        this.darkScrim = i2;
        this.nightMode = i3;
        this.detectDarkMode = function1;
    }

    public static final SystemBarStyle auto(int i, int i2) {
        return Companion.auto(i, i2);
    }

    public static final SystemBarStyle dark(int i) {
        return Companion.dark(i);
    }

    public static final SystemBarStyle light(int i, int i2) {
        return Companion.light(i, i2);
    }

    public final int getDarkScrim$activity() {
        return this.darkScrim;
    }

    public final Function1 getDetectDarkMode$activity() {
        return this.detectDarkMode;
    }

    public final int getNightMode$activity() {
        return this.nightMode;
    }

    public final int getScrimWithEnforcedContrast$activity(boolean z) {
        if (this.nightMode == 0) {
            return 0;
        }
        return z ? this.darkScrim : this.lightScrim;
    }

    public static final SystemBarStyle auto(int i, int i2, Function1 function1) {
        return Companion.auto(i, i2, function1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SystemBarStyle auto(int i, int i2) {
            return auto(i, i2, new SystemBarStyle$Companion$$ExternalSyntheticLambda0(2));
        }

        public final SystemBarStyle dark(int i) {
            return new SystemBarStyle(i, i, 2, new SystemBarStyle$Companion$$ExternalSyntheticLambda0(1));
        }

        public final SystemBarStyle light(int i, int i2) {
            return new SystemBarStyle(i, i2, 1, new SystemBarStyle$Companion$$ExternalSyntheticLambda0(0));
        }

        public final SystemBarStyle auto(int i, int i2, Function1 function1) {
            return new SystemBarStyle(i, i2, 0, function1);
        }
    }
}

package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowInsetsKt {
    private static final FixedIntInsets EmptyWindowInsets = new FixedIntInsets(0, 0, 0, 0);

    public static final WindowInsets WindowInsets(int i, int i2, int i3, int i4) {
        return new FixedIntInsets(i, i2, i3, i4);
    }

    /* renamed from: WindowInsets-a9UjIt4, reason: not valid java name */
    public static final WindowInsets m527WindowInsetsa9UjIt4(float f, float f2, float f3, float f4) {
        FixedDpInsets fixedDpInsets = new FixedDpInsets();
        fixedDpInsets.leftDp = f;
        fixedDpInsets.topDp = f2;
        fixedDpInsets.rightDp = f3;
        fixedDpInsets.bottomDp = f4;
        VarHandle.storeStoreFence();
        return fixedDpInsets;
    }

    /* renamed from: WindowInsets-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ WindowInsets m528WindowInsetsa9UjIt4$default(float f, float f2, int i) {
        float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
        if ((i & 4) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        return m527WindowInsetsa9UjIt4(f, fM4514constructorimpl, f2, Dp.m4514constructorimpl(0.0f));
    }

    public static final WindowInsets add(WindowInsets windowInsets, WindowInsets windowInsets2) {
        return new AddedInsets(windowInsets, windowInsets2);
    }

    public static final WindowInsets asInsets(PaddingValues paddingValues) {
        return new PaddingValuesInsets(paddingValues);
    }

    public static final PaddingValues asPaddingValues(WindowInsets windowInsets, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1485016250, i, -1, "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:221)");
        }
        InsetsPaddingValues insetsPaddingValues = new InsetsPaddingValues(windowInsets, (Density) composer.consume(CompositionLocalsKt.getLocalDensity()));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return insetsPaddingValues;
    }

    public static final WindowInsets exclude(WindowInsets windowInsets, WindowInsets windowInsets2) {
        return new ExcludeInsets(windowInsets, windowInsets2);
    }

    /* renamed from: only-bOOhFvg, reason: not valid java name */
    public static final WindowInsets m529onlybOOhFvg(WindowInsets windowInsets, int i) {
        return new LimitInsets(windowInsets, i);
    }

    public static final WindowInsets union(WindowInsets windowInsets, WindowInsets windowInsets2) {
        return new UnionInsets(windowInsets, windowInsets2);
    }

    public static final WindowInsets WindowInsets() {
        return EmptyWindowInsets;
    }

    public static final PaddingValues asPaddingValues(WindowInsets windowInsets, Density density) {
        return new InsetsPaddingValues(windowInsets, density);
    }
}

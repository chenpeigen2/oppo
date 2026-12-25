package androidx.compose.runtime;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PausableCompositionKt {
    public static final PausableComposition PausableComposition(Applier applier, CompositionContext compositionContext) {
        return new CompositionImpl(compositionContext, applier);
    }
}

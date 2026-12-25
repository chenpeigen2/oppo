package android.view;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChoreographerAddon {
    public static final ChoreographerAddon INSTANCE = new ChoreographerAddon();

    public static final IChoreographerExt getChoreographerExt(Choreographer choreographer) {
        return choreographer.mChoreographerExt;
    }
}

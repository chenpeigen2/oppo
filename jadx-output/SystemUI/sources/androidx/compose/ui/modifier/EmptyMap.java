package androidx.compose.ui.modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EmptyMap extends ModifierLocalMap {
    public static final EmptyMap INSTANCE = new EmptyMap();

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public boolean contains$ui(ModifierLocal modifierLocal) {
        return false;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public <T> T get$ui(ModifierLocal modifierLocal) {
        throw new IllegalStateException("");
    }

    public <T> Void set$ui(ModifierLocal modifierLocal, T t) {
        throw new IllegalStateException("");
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    /* renamed from: set$ui, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ void mo3898set$ui(ModifierLocal modifierLocal, Object obj) {
        set$ui(modifierLocal, (ModifierLocal) obj);
    }
}

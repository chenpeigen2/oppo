package androidx.compose.foundation.style;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BooleanPredefinedKey extends StyleStateKey implements PredefinedKey {
    public final int mask;

    public BooleanPredefinedKey(int i, boolean z) {
        super(Boolean.valueOf(z));
        this.mask = i;
    }

    public final int getMask() {
        return this.mask;
    }

    @Override // androidx.compose.foundation.style.StyleStateKey
    public Boolean getValueFrom$foundation(MutableStyleState mutableStyleState) {
        return Boolean.valueOf((this.mask & mutableStyleState.getPredefinedState$foundation()) != 0);
    }

    public void setValueTo$foundation(boolean z, MutableStyleState mutableStyleState) {
        int predefinedState$foundation = mutableStyleState.getPredefinedState$foundation();
        int i = this.mask & (~predefinedState$foundation);
        if (!z) {
            predefinedState$foundation = 0;
        }
        mutableStyleState.setPredefinedState$foundation(i | predefinedState$foundation);
    }

    @Override // androidx.compose.foundation.style.StyleStateKey
    public final /* bridge */ /* synthetic */ void setValueTo$foundation(Object obj, MutableStyleState mutableStyleState) {
        setValueTo$foundation(((Boolean) obj).booleanValue(), mutableStyleState);
    }
}

package androidx.compose.runtime.retain;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RetainedValuesStore {
    Object consumeExitedValueOrDefault(Object obj, Object obj2);

    void onContentEnteredComposition();

    void onContentExitComposition();

    void saveExitingValue(Object obj, Object obj2);
}

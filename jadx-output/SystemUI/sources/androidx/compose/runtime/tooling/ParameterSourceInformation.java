package androidx.compose.runtime.tooling;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ParameterSourceInformation {
    private final String inlineClass;
    private final String name;
    public final int sortedIndex;

    public ParameterSourceInformation(int i, String str, String str2) {
        this.sortedIndex = i;
        this.name = str;
        this.inlineClass = str2;
    }

    public final String getInlineClass() {
        return this.inlineClass;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSortedIndex() {
        return this.sortedIndex;
    }

    public /* synthetic */ ParameterSourceInformation(int i, String str, int i2) {
        this(i, (String) null, (i2 & 4) != 0 ? null : str);
    }
}

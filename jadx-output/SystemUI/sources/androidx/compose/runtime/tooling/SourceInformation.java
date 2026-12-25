package androidx.compose.runtime.tooling;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SourceInformation {
    private final String functionName;
    public final boolean isCall;
    private final List<LocationSourceInformation> locations;
    private final String packageHash;
    private final List<ParameterSourceInformation> parameters;
    private final String rawData;
    private final String sourceFile;

    public SourceInformation(boolean z, boolean z2, String str, String str2, List<ParameterSourceInformation> list, String str3, List<LocationSourceInformation> list2, String str4) {
        this.isCall = z;
        this.functionName = str;
        this.sourceFile = str2;
        this.parameters = list;
        this.packageHash = str3;
        this.locations = list2;
        this.rawData = str4;
    }

    public final String getFunctionName() {
        return this.functionName;
    }

    public final List<LocationSourceInformation> getLocations() {
        return this.locations;
    }

    public final String getPackageHash() {
        return this.packageHash;
    }

    public final List<ParameterSourceInformation> getParameters() {
        return this.parameters;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getSourceFile() {
        return this.sourceFile;
    }
}

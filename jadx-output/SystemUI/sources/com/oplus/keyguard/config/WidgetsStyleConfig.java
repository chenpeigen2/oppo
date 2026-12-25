package com.oplus.keyguard.config;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WidgetsStyleConfig extends Config {
    private final String styleWidgetsConfig;

    public /* synthetic */ WidgetsStyleConfig(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ WidgetsStyleConfig copy$default(WidgetsStyleConfig widgetsStyleConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = widgetsStyleConfig.styleWidgetsConfig;
        }
        return widgetsStyleConfig.copy(str);
    }

    public final WidgetsStyleConfig copy(String str) {
        return new WidgetsStyleConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WidgetsStyleConfig) && Intrinsics.areEqual(this.styleWidgetsConfig, ((WidgetsStyleConfig) obj).styleWidgetsConfig);
    }

    public final String getStyleWidgetsConfig() {
        return this.styleWidgetsConfig;
    }

    public int hashCode() {
        String str = this.styleWidgetsConfig;
        return (str != null ? str.hashCode() : 0) * 31;
    }

    public String toString() {
        return FileProvider$$ExternalSyntheticOutline0.m("styleWidgetsConfig=", this.styleWidgetsConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WidgetsStyleConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public WidgetsStyleConfig(String str) {
        this.styleWidgetsConfig = str;
    }
}

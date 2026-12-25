package com.android.systemui.kairos.util;

import kotlin.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FullNameTag implements NameData {
    private final Lazy name;
    private final String operatorName;

    public FullNameTag(Lazy lazy, String str) {
        this.name = lazy;
        this.operatorName = str;
    }

    public final Lazy getName() {
        return this.name;
    }

    public final String getOperatorName() {
        return this.operatorName;
    }

    public String toString() {
        return "Name(name=" + this.name.getValue() + ", operatorName=" + this.operatorName + ")";
    }
}

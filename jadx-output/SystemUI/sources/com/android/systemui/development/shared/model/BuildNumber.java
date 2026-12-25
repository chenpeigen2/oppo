package com.android.systemui.development.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BuildNumber {
    private final String value;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static String m5704constructorimpl(String str) {
        return str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof BuildNumber) && Intrinsics.areEqual(this.value, ((BuildNumber) obj).value);
    }

    public final String getValue() {
        return this.value;
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("BuildNumber(value=", this.value, ")");
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m5705unboximpl() {
        return this.value;
    }
}

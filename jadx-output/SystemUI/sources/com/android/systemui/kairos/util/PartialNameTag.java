package com.android.systemui.kairos.util;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PartialNameTag implements NameTag {
    private final Function0 name;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static Function0 m5893constructorimpl(Function0 function0) {
        return function0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PartialNameTag) && Intrinsics.areEqual(this.name, ((PartialNameTag) obj).name);
    }

    public final Function0 getName() {
        return this.name;
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return "PartialNameTag(name=" + this.name + ")";
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Function0 m5894unboximpl() {
        return this.name;
    }
}

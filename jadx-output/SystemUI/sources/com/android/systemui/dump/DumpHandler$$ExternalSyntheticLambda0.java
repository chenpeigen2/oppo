package com.android.systemui.dump;

import com.android.systemui.ProtoDumpable;
import com.android.systemui.dump.DumpsysEntry;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DumpHandler$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DumpHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) obj;
                if (ArraysKt___ArraysKt.contains(DumpHandlerKt.PRIORITY_OPTIONS, str)) {
                    return str;
                }
                Path$$ExternalSyntheticBUOutline0.m$1();
                return null;
            default:
                return Boolean.valueOf(((DumpsysEntry.DumpableEntry) obj).getDumpable() instanceof ProtoDumpable);
        }
    }
}

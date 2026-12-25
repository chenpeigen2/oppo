package com.google.protobuf;

import com.google.protobuf.Descriptors;
import java.util.function.ToIntFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class Descriptors$FieldDescriptor$$ExternalSyntheticLambda0 implements ToIntFunction {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((Descriptors.FieldDescriptor) obj).getNumber();
            default:
                return ((Descriptors.EnumValueDescriptor) obj).getNumber();
        }
    }
}

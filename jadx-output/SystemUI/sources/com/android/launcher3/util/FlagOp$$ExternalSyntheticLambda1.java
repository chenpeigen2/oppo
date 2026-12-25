package com.android.launcher3.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FlagOp$$ExternalSyntheticLambda1 implements FlagOp {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlagOp f$0;
    public /* synthetic */ int f$1;

    @Override // com.android.launcher3.util.FlagOp
    public final int apply(int i) {
        switch (this.$r8$classId) {
            case 0:
                return this.f$1 | this.f$0.apply(i);
            default:
                FlagOp flagOp = this.f$0;
                int i2 = this.f$1;
                return (~i2) & flagOp.apply(i);
        }
    }
}

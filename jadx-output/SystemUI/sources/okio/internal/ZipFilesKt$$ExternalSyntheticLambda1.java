package okio.internal;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.BufferedSource;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZipFilesKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BufferedSource f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$ObjectRef f$2;
    public /* synthetic */ Ref$ObjectRef f$3;

    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.lang.Integer] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.$r8$classId) {
            case 0:
                BufferedSource bufferedSource = this.f$0;
                Ref$ObjectRef ref$ObjectRef = this.f$1;
                Ref$ObjectRef ref$ObjectRef2 = this.f$2;
                Ref$ObjectRef ref$ObjectRef3 = this.f$3;
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue == 21589) {
                    if (jLongValue < 1) {
                        Path$$ExternalSyntheticBUOutline0.m$2("bad zip: extended timestamp extra too short");
                        break;
                    } else {
                        byte b = bufferedSource.readByte();
                        boolean z = (b & 1) == 1;
                        boolean z2 = (b & 2) == 2;
                        boolean z3 = (b & 4) == 4;
                        long j = z ? 5L : 1L;
                        if (z2) {
                            j += 4;
                        }
                        if (z3) {
                            j += 4;
                        }
                        if (jLongValue < j) {
                            Path$$ExternalSyntheticBUOutline0.m$2("bad zip: extended timestamp extra too short");
                            break;
                        } else {
                            if (z) {
                                ref$ObjectRef.element = Integer.valueOf(bufferedSource.readIntLe());
                            }
                            if (z2) {
                                ref$ObjectRef2.element = Integer.valueOf(bufferedSource.readIntLe());
                            }
                            if (z3) {
                                ref$ObjectRef3.element = Integer.valueOf(bufferedSource.readIntLe());
                            }
                        }
                    }
                }
                break;
            default:
                Ref$ObjectRef ref$ObjectRef4 = this.f$1;
                BufferedSource bufferedSource2 = this.f$0;
                Ref$ObjectRef ref$ObjectRef5 = this.f$2;
                Ref$ObjectRef ref$ObjectRef6 = this.f$3;
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 == 1) {
                    if (ref$ObjectRef4.element != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$2("bad zip: NTFS extra attribute tag 0x0001 repeated");
                        break;
                    } else if (jLongValue2 != 24) {
                        Path$$ExternalSyntheticBUOutline0.m$2("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                        break;
                    } else {
                        ref$ObjectRef4.element = Long.valueOf(bufferedSource2.readLongLe());
                        ref$ObjectRef5.element = Long.valueOf(bufferedSource2.readLongLe());
                        ref$ObjectRef6.element = Long.valueOf(bufferedSource2.readLongLe());
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

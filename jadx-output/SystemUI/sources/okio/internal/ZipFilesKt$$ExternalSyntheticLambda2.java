package okio.internal;

import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.BufferedSource;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZipFilesKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ Ref$LongRef f$2;
    public /* synthetic */ BufferedSource f$3;
    public /* synthetic */ Ref$LongRef f$4;
    public /* synthetic */ Ref$LongRef f$5;
    public /* synthetic */ Ref$ObjectRef f$6;
    public /* synthetic */ Ref$ObjectRef f$7;
    public /* synthetic */ Ref$ObjectRef f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        long j = this.f$1;
        Ref$LongRef ref$LongRef = this.f$2;
        BufferedSource bufferedSource = this.f$3;
        Ref$LongRef ref$LongRef2 = this.f$4;
        Ref$LongRef ref$LongRef3 = this.f$5;
        Ref$ObjectRef ref$ObjectRef = this.f$6;
        Ref$ObjectRef ref$ObjectRef2 = this.f$7;
        Ref$ObjectRef ref$ObjectRef3 = this.f$8;
        int iIntValue = ((Integer) obj).intValue();
        long jLongValue = ((Long) obj2).longValue();
        if (iIntValue != 1) {
            if (iIntValue == 10) {
                if (jLongValue < 4) {
                    Path$$ExternalSyntheticBUOutline0.m$2("bad zip: NTFS extra too short");
                    return null;
                }
                bufferedSource.skip(4L);
                ZipFilesKt$$ExternalSyntheticLambda1 zipFilesKt$$ExternalSyntheticLambda1 = new ZipFilesKt$$ExternalSyntheticLambda1(1);
                zipFilesKt$$ExternalSyntheticLambda1.f$1 = ref$ObjectRef;
                zipFilesKt$$ExternalSyntheticLambda1.f$0 = bufferedSource;
                zipFilesKt$$ExternalSyntheticLambda1.f$2 = ref$ObjectRef2;
                zipFilesKt$$ExternalSyntheticLambda1.f$3 = ref$ObjectRef3;
                VarHandle.storeStoreFence();
                ZipFilesKt.readExtra(bufferedSource, (int) (jLongValue - 4), zipFilesKt$$ExternalSyntheticLambda1);
            }
        } else {
            if (ref$BooleanRef.element) {
                Path$$ExternalSyntheticBUOutline0.m$2("bad zip: zip64 extra repeated");
                return null;
            }
            ref$BooleanRef.element = true;
            if (jLongValue < j) {
                Path$$ExternalSyntheticBUOutline0.m$2("bad zip: zip64 extra too short");
                return null;
            }
            long longLe = ref$LongRef.element;
            if (longLe == 4294967295L) {
                longLe = bufferedSource.readLongLe();
            }
            ref$LongRef.element = longLe;
            ref$LongRef2.element = ref$LongRef2.element == 4294967295L ? bufferedSource.readLongLe() : 0L;
            ref$LongRef3.element = ref$LongRef3.element == 4294967295L ? bufferedSource.readLongLe() : 0L;
        }
        return Unit.INSTANCE;
    }
}

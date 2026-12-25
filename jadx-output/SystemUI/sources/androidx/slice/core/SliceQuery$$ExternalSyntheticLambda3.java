package androidx.slice.core;

import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliceQuery$$ExternalSyntheticLambda3 implements SliceQuery.Filter {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ SliceQuery$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.slice.core.SliceQuery.Filter
    public final boolean filter(SliceItem sliceItem) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                String str2 = this.f$1;
                if (SliceQuery.checkFormat(sliceItem, str) && str2.equals(sliceItem.getSubType())) {
                    break;
                }
                break;
            default:
                String str3 = this.f$0;
                String str4 = this.f$1;
                if (SliceQuery.checkFormat(sliceItem, str3) && str4.equals(sliceItem.getSubType())) {
                    break;
                }
                break;
        }
        return true;
    }
}

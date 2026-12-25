package androidx.slice.core;

import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliceQuery$$ExternalSyntheticLambda1 implements SliceQuery.Filter {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ String[] f$1;
    public /* synthetic */ String[] f$2;

    public /* synthetic */ SliceQuery$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.slice.core.SliceQuery.Filter
    public final boolean filter(SliceItem sliceItem) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                String[] strArr = this.f$1;
                String[] strArr2 = this.f$2;
                if (!SliceQuery.checkFormat(sliceItem, str) || !SliceQuery.hasHints(sliceItem, strArr) || SliceQuery.hasAnyHints(sliceItem, strArr2)) {
                }
                break;
            case 1:
                String str2 = this.f$0;
                String[] strArr3 = this.f$1;
                String[] strArr4 = this.f$2;
                if (!SliceQuery.checkFormat(sliceItem, str2) || !SliceQuery.hasHints(sliceItem, strArr3) || SliceQuery.hasAnyHints(sliceItem, strArr4)) {
                }
                break;
            default:
                String str3 = this.f$0;
                String[] strArr5 = this.f$1;
                String[] strArr6 = this.f$2;
                if (!SliceQuery.checkFormat(sliceItem, str3) || !SliceQuery.hasHints(sliceItem, strArr5) || SliceQuery.hasAnyHints(sliceItem, strArr6)) {
                }
                break;
        }
        return false;
    }
}

package com.android.systemui.communal.util;

import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizeUtils {
    public static final ResizeUtils INSTANCE = new ResizeUtils();

    public final List<CommunalContentModel> resizeOngoingItems(List<? extends CommunalContentModel> list, int i) {
        int i2;
        ArrayList arrayList = new ArrayList();
        List<? extends CommunalContentModel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it = list2.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if ((((CommunalContentModel) it.next()) instanceof CommunalContentModel.Ongoing) && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        int i3 = i2 % i;
        int i4 = i3 != 0 ? i - i3 : 0;
        int i5 = i;
        for (CommunalContentModel communalContentModel : list) {
            if (communalContentModel instanceof CommunalContentModel.Ongoing) {
                if (i5 == 0) {
                    i5 = i;
                }
                int i6 = 1;
                if (i4 > 0 && i5 > 1) {
                    i6 = 2;
                }
                ((CommunalContentModel.Ongoing) communalContentModel).setSize(CommunalContentSize.Responsive.m5599boximpl(i6));
                arrayList.add(communalContentModel);
                i4 -= i6 - 1;
                i5 -= i6;
            } else {
                if (i2 > 0 && i5 > 0) {
                    arrayList.add(new CommunalContentModel.Spacer(CommunalContentSize.Responsive.m5599boximpl(i5)));
                }
                arrayList.add(communalContentModel);
                i5 = -1;
            }
        }
        return arrayList;
    }
}

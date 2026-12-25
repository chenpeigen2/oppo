package com.android.systemui.biometrics;

import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$msgIdWithHighestFrequency$1 implements Comparator {
    public /* synthetic */ FaceHelpMessageDebouncer this$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3;
        Object objPrevious;
        Map.Entry entry = (Map.Entry) obj;
        Map.Entry entry2 = (Map.Entry) obj2;
        entry.getClass();
        int iIntValue = ((Number) entry.getKey()).intValue();
        int iIntValue2 = ((Number) entry.getValue()).intValue();
        entry2.getClass();
        int iIntValue3 = ((Number) entry2.getKey()).intValue();
        int iIntValue4 = ((Number) entry2.getValue()).intValue();
        if (iIntValue2 != iIntValue4) {
            return Intrinsics.compare(iIntValue2, iIntValue4);
        }
        List list = this.this$0.helpFaceAuthStatuses;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            obj3 = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((HelpFaceAuthenticationStatus) objPrevious).getMsgId() == iIntValue) {
                break;
            }
        }
        objPrevious.getClass();
        long j = ((HelpFaceAuthenticationStatus) objPrevious).createdAt;
        List list2 = this.this$0.helpFaceAuthStatuses;
        ListIterator listIterator2 = list2.listIterator(list2.size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                break;
            }
            Object objPrevious2 = listIterator2.previous();
            if (((HelpFaceAuthenticationStatus) objPrevious2).getMsgId() == iIntValue3) {
                obj3 = objPrevious2;
                break;
            }
        }
        obj3.getClass();
        return Intrinsics.compare(j, ((HelpFaceAuthenticationStatus) obj3).createdAt);
    }
}

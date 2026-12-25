package com.android.systemui.statusbar;

import com.android.systemui.DejankUtils;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarStateControllerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ StatusBarStateControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        Comparator comparator = StatusBarStateControllerImpl.sComparator;
        int i = 0;
        boolean z = fFloatValue > 0.0f;
        if (statusBarStateControllerImpl.mIsExpanded != z) {
            statusBarStateControllerImpl.mIsExpanded = z;
            String strConcat = statusBarStateControllerImpl.getClass().getSimpleName().concat("#setIsExpanded");
            DejankUtils.startDetectingBlockingIpcs(strConcat);
            ArrayList arrayList = new ArrayList(statusBarStateControllerImpl.mListeners);
            int size = arrayList.size();
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ((SysuiStatusBarStateController.RankedListener) obj2).mListener.onExpandedChanged(statusBarStateControllerImpl.mIsExpanded);
            }
            DejankUtils.stopDetectingBlockingIpcs(strConcat);
        }
    }
}

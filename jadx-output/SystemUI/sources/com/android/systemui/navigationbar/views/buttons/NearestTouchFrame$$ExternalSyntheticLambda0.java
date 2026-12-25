package com.android.systemui.navigationbar.views.buttons;

import android.view.View;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NearestTouchFrame$$ExternalSyntheticLambda0 implements Comparator {
    public /* synthetic */ NearestTouchFrame f$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        NearestTouchFrame nearestTouchFrame = this.f$0;
        boolean z = nearestTouchFrame.mIsVertical;
        ((View) obj).getLocationInWindow(nearestTouchFrame.mTmpInt);
        int[] iArr = nearestTouchFrame.mTmpInt;
        int i = iArr[z ? 1 : 0] - nearestTouchFrame.mOffset[z ? 1 : 0];
        ((View) obj2).getLocationInWindow(iArr);
        return i - (nearestTouchFrame.mTmpInt[z ? 1 : 0] - nearestTouchFrame.mOffset[z ? 1 : 0]);
    }
}

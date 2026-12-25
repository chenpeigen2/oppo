package com.coui.appcompat.poplist;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.poplist.RegionBasedLongPressDetector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIPopupListWindow$$ExternalSyntheticLambda0 implements RegionBasedLongPressDetector.CancelPredicate, RegionBasedLongPressDetector.OnLongPressListener {
    public /* synthetic */ COUIPopupListWindow f$0;

    public boolean shouldCancel() {
        COUIPopupListWindow cOUIPopupListWindow = this.f$0;
        View view = cOUIPopupListWindow.mListUnderDetectionForLongPress;
        if (view == null || !(view instanceof RecyclerView)) {
            return false;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return (recyclerView.computeVerticalScrollOffset() == cOUIPopupListWindow.mScrollYAtLongPressDetectionStart && recyclerView.computeHorizontalScrollOffset() == cOUIPopupListWindow.mScrollXAtLongPressDetectionStart) ? false : true;
    }
}

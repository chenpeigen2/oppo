package com.oplus.flashback.manager.panel;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackRecyclerView extends RecyclerView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Context mContext;
    public boolean mEnable;

    public FlashBackRecyclerView(Context context) {
        super(context);
        this.mEnable = false;
        this.mContext = context;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchConfigurationChanged(Configuration configuration) {
        super.dispatchConfigurationChanged(configuration);
        LogUtils.d("FlashBackRecyclerView", "dispatchConfigurationChanged newConfig : " + configuration);
        ArrayList<ViewState> recyclerViewList = FlashViewsWindowManager.getInstance(this.mContext).getRecyclerViewList();
        FlashBackRecyclerView$$ExternalSyntheticLambda0 flashBackRecyclerView$$ExternalSyntheticLambda0 = new FlashBackRecyclerView$$ExternalSyntheticLambda0();
        flashBackRecyclerView$$ExternalSyntheticLambda0.f$0 = configuration;
        VarHandle.storeStoreFence();
        recyclerViewList.forEach(flashBackRecyclerView$$ExternalSyntheticLambda0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.mEnable && getItemDecorationCount() > 0) {
            FlashViewItemDecoration flashViewItemDecoration = (FlashViewItemDecoration) getItemDecorationAt(0);
            removeItemDecorationAt(0);
            flashViewItemDecoration.setSpace(100);
            addItemDecoration(flashViewItemDecoration, 0);
        }
        super.onDraw(canvas);
    }

    public void setTopItemDecorationFadeEnable(boolean z) {
        this.mEnable = z;
    }

    public void setWindowManager(FlashViewsWindowManager flashViewsWindowManager) {
    }

    public FlashBackRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEnable = false;
        this.mContext = context;
    }

    public FlashBackRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mEnable = false;
        this.mContext = context;
    }
}

package com.oplus.systemui.qs.base.customizer;

import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.plugins.qs.QSTileQueryHelper;
import com.oplus.systemui.qs.customize.OplusQSCustomizer;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Observable;
import java.util.Observer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPagerDragHelper extends Observable implements View.OnDragListener, Observer {
    public OplusQSBaseDragAdapter mAdapter;
    public final OplusQSCustomizer.AnonymousClass6 mCallback;
    public final String mClassName;
    public QSTileQueryHelper.OplusTileInfo mDragStartTile;
    public final Handler mHandler;
    public OplusPagerGridLayoutManager mLayoutManager;
    public RecyclerView mOriginView;
    public final ShowPageRunnable mShowPageRunnable;
    public final AnonymousClass1 mTransparentShadowBuilder;
    public String mTag = "";
    public int mStartDragPosition = -1;
    public int mInsertPosition = -1;
    public boolean mIsReadyToShowPage = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.customizer.OplusPagerDragHelper$1, reason: invalid class name */
    public final class AnonymousClass1 extends View.DragShadowBuilder {
        @Override // android.view.View.DragShadowBuilder
        public final void onDrawShadow(Canvas canvas) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowPageRunnable implements Runnable {
        public boolean nextPage;
        public RecyclerView rv;
        public /* synthetic */ OplusPagerDragHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusPagerDragHelper oplusPagerDragHelper = this.this$0;
            RecyclerView recyclerView = this.rv;
            boolean z = this.nextPage;
            if (recyclerView != null) {
                oplusPagerDragHelper.log("show next page:" + z);
                if (recyclerView.getLayoutManager() instanceof OplusPagerGridLayoutManager) {
                    OplusPagerGridLayoutManager oplusPagerGridLayoutManager = (OplusPagerGridLayoutManager) recyclerView.getLayoutManager();
                    if (oplusPagerGridLayoutManager.mShouldReverseLayout) {
                        if (z) {
                            oplusPagerGridLayoutManager.smoothScrollToPage(oplusPagerGridLayoutManager.getPageIndexByOffset() - 1);
                        } else {
                            oplusPagerGridLayoutManager.smoothScrollToPage(oplusPagerGridLayoutManager.getPageIndexByOffset() + 1);
                        }
                    } else if (z) {
                        oplusPagerGridLayoutManager.smoothScrollToPage(oplusPagerGridLayoutManager.getPageIndexByOffset() + 1);
                    } else {
                        oplusPagerGridLayoutManager.smoothScrollToPage(oplusPagerGridLayoutManager.getPageIndexByOffset() - 1);
                    }
                }
            }
            OplusPagerDragHelper oplusPagerDragHelper2 = this.this$0;
            oplusPagerDragHelper2.mIsReadyToShowPage = false;
            oplusPagerDragHelper2.readyShowPage(this.rv, this.nextPage);
        }
    }

    public OplusPagerDragHelper(OplusQSCustomizer.AnonymousClass6 anonymousClass6) {
        ShowPageRunnable showPageRunnable = new ShowPageRunnable();
        showPageRunnable.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShowPageRunnable = showPageRunnable;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mClassName = "OplusPagerDragHelper";
        this.mTransparentShadowBuilder = new AnonymousClass1();
        this.mCallback = anonymousClass6;
    }

    private int getEmptyTileIndex() {
        for (int i = 0; i < this.mAdapter.getItemCount(); i++) {
            QSTileQueryHelper.OplusTileInfo tile = this.mAdapter.getTile(i);
            if (tile != null && !tile.getVisible() && tile.getSpec() == null) {
                return i;
            }
        }
        return -1;
    }

    public final void checkHighlightTileSize() {
        boolean zM10425$$Nest$mhandleCheckHighLightTileSize;
        int i;
        OplusQSCustomizer.AnonymousClass6 anonymousClass6 = this.mCallback;
        if (anonymousClass6 != null) {
            switch (anonymousClass6.$r8$classId) {
                case 1:
                    zM10425$$Nest$mhandleCheckHighLightTileSize = OplusQSCustomizer.m10425$$Nest$mhandleCheckHighLightTileSize(anonymousClass6.this$0);
                    break;
                case 2:
                    zM10425$$Nest$mhandleCheckHighLightTileSize = OplusQSCustomizer.m10425$$Nest$mhandleCheckHighLightTileSize(anonymousClass6.this$0);
                    break;
                default:
                    zM10425$$Nest$mhandleCheckHighLightTileSize = OplusQSCustomizer.m10425$$Nest$mhandleCheckHighLightTileSize(anonymousClass6.this$0);
                    break;
            }
            if (!zM10425$$Nest$mhandleCheckHighLightTileSize || this.mAdapter.getEditType() == IQSCustomizer$EditType.BOTTOM || (i = this.mInsertPosition) <= 0) {
                return;
            }
            this.mInsertPosition = i - 1;
        }
    }

    public final void log(String str) {
        if (!TextUtils.isEmpty(this.mTag) && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, this.mClassName + "-" + this.mTag, str);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d7  */
    @Override // android.view.View.OnDragListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDrag(android.view.View r10, android.view.DragEvent r11) {
        /*
            Method dump skipped, instructions count: 964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.customizer.OplusPagerDragHelper.onDrag(android.view.View, android.view.DragEvent):boolean");
    }

    public final void readyShowPage(RecyclerView recyclerView, boolean z) {
        if (this.mIsReadyToShowPage) {
            return;
        }
        this.mIsReadyToShowPage = true;
        ShowPageRunnable showPageRunnable = this.mShowPageRunnable;
        showPageRunnable.rv = recyclerView;
        showPageRunnable.nextPage = z;
        this.mHandler.postDelayed(showPageRunnable, 800L);
    }

    public void setTag(String str) {
        this.mTag = str;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        log("receive observable notify , now remove tile:" + this.mInsertPosition);
        int i = this.mInsertPosition;
        if (i != -1) {
            this.mAdapter.removeTile(i);
        }
        this.mInsertPosition = -1;
        this.mIsReadyToShowPage = false;
        this.mHandler.removeCallbacks(this.mShowPageRunnable);
    }
}

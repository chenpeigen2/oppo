package com.oplus.flashback.manager.panel;

import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.flashback.manager.DragViewHelper;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashBackViewAdapter extends RecyclerView.Adapter {
    public static int mFakeSize;
    public static boolean mUseFake;
    public ArrayMap holderList;
    public ArrayList mFlashViewList;
    public onItemClickListener mOnItemClickListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashBackViewAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnLongClickListener {
        public /* synthetic */ FlashBackViewAdapter this$0;
        public /* synthetic */ int val$position;

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            onItemClickListener onitemclicklistener = this.this$0.mOnItemClickListener;
            int i = this.val$position;
            FlashViewsWindowManager.AnonymousClass2 anonymousClass2 = (FlashViewsWindowManager.AnonymousClass2) onitemclicklistener;
            anonymousClass2.getClass();
            LogUtils.d("FlashViewsWindowManager", "onLongClick " + i);
            anonymousClass2.this$0.mPerformLongClick = true;
            FlashViewsWindowManager$2$$ExternalSyntheticLambda0 flashViewsWindowManager$2$$ExternalSyntheticLambda0 = new FlashViewsWindowManager$2$$ExternalSyntheticLambda0();
            flashViewsWindowManager$2$$ExternalSyntheticLambda0.f$0 = anonymousClass2;
            flashViewsWindowManager$2$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            FlashViewsWindowManager.postFrameCallback(flashViewsWindowManager$2$$ExternalSyntheticLambda0);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashBackViewAdapter$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ FlashBackViewAdapter this$0;
        public /* synthetic */ int val$position;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            onItemClickListener onitemclicklistener = this.this$0.mOnItemClickListener;
            int i = this.val$position;
            FlashViewsWindowManager flashViewsWindowManager = ((FlashViewsWindowManager.AnonymousClass2) onitemclicklistener).this$0;
            if (flashViewsWindowManager.mRecyclerViewList.size() > i) {
                try {
                    ((ViewState) flashViewsWindowManager.mRecyclerViewList.get(i)).openClientApp(flashViewsWindowManager.mContext);
                } catch (Exception e) {
                    LogUtils.e("FlashViewsWindowManager", "open client app failed!");
                    e.printStackTrace();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashBackViewAdapter$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnTouchListener {
        public /* synthetic */ FlashBackViewAdapter this$0;
        public /* synthetic */ int val$position;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            onItemClickListener onitemclicklistener = this.this$0.mOnItemClickListener;
            int i = this.val$position;
            FlashViewsWindowManager flashViewsWindowManager = ((FlashViewsWindowManager.AnonymousClass2) onitemclicklistener).this$0;
            ViewHolderAnimator viewHolderAnimator = flashViewsWindowManager.mViewHolderAnimator;
            DragViewHelper dragViewHelper = flashViewsWindowManager.mDragViewHelper;
            if (viewHolderAnimator != null && flashViewsWindowManager.mRecyclerViewList.size() > i) {
                if (motionEvent.getAction() == 0) {
                    dragViewHelper.scaleDragView(true);
                    ViewHolderAnimator viewHolderAnimator2 = flashViewsWindowManager.mViewHolderAnimator;
                    View view2 = ((ViewState) flashViewsWindowManager.mRecyclerViewList.get(i)).view;
                    viewHolderAnimator2.getClass();
                    ViewHolderAnimator.playItemZoomAnimation(view2, true);
                    return false;
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (flashViewsWindowManager.mPerformLongClick) {
                        flashViewsWindowManager.mPerformLongClick = false;
                    }
                    ViewHolderAnimator viewHolderAnimator3 = flashViewsWindowManager.mViewHolderAnimator;
                    View view3 = ((ViewState) flashViewsWindowManager.mRecyclerViewList.get(i)).view;
                    viewHolderAnimator3.getClass();
                    ViewHolderAnimator.playItemZoomAnimation(view3, false);
                    dragViewHelper.scaleDragView(false);
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FlashViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout mHolderLayout;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface onItemClickListener {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return mUseFake ? mFakeSize : this.mFlashViewList.size();
    }

    public int getShowingViewSize() {
        return Math.min(this.mFlashViewList.size(), this.holderList.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        FlashViewHolder flashViewHolder = (FlashViewHolder) viewHolder;
        flashViewHolder.mHolderLayout.removeAllViews();
        if (this.mFlashViewList.size() <= i) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) ((ViewState) this.mFlashViewList.get(i)).view.getParent();
        if (linearLayout != null) {
            linearLayout.removeView(((ViewState) this.mFlashViewList.get(i)).view);
        }
        flashViewHolder.mHolderLayout.addView(((ViewState) this.mFlashViewList.get(i)).view);
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d("FlashBackViewAdapter", "onBindViewHolder " + i);
        }
        if (this.holderList.get(Integer.valueOf(i)) != null) {
            this.holderList.remove(Integer.valueOf(i));
        }
        this.holderList.put(Integer.valueOf(i), flashViewHolder);
        LinearLayout linearLayout2 = flashViewHolder.mHolderLayout;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$position = i;
        VarHandle.storeStoreFence();
        linearLayout2.setOnLongClickListener(anonymousClass1);
        LinearLayout linearLayout3 = flashViewHolder.mHolderLayout;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$position = i;
        VarHandle.storeStoreFence();
        linearLayout3.setOnClickListener(anonymousClass2);
        LinearLayout linearLayout4 = flashViewHolder.mHolderLayout;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$position = i;
        VarHandle.storeStoreFence();
        linearLayout4.setOnTouchListener(anonymousClass3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.flashback_recycler_item, viewGroup, false);
        FlashViewHolder flashViewHolder = new FlashViewHolder(viewM);
        flashViewHolder.mHolderLayout = (LinearLayout) viewM.findViewById(R.id.recyclerview_item);
        return flashViewHolder;
    }

    public void setOnItemClickListener(onItemClickListener onitemclicklistener) {
        this.mOnItemClickListener = onitemclicklistener;
    }
}

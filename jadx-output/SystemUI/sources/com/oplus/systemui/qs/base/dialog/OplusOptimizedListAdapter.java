package com.oplus.systemui.qs.base.dialog;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusOptimizedListAdapter extends ListAdapter {
    private final AtomicReference<List<Object>> mCacheList;
    private final AtomicReference<Runnable> mCachedCallBack;
    private final AtomicBoolean mCanSubmit;
    private final AtomicBoolean mNeedRefresh;

    public OplusOptimizedListAdapter(AsyncDifferConfig asyncDifferConfig) {
        ListAdapter.AnonymousClass1 anonymousClass1 = new ListAdapter.AnonymousClass1();
        AsyncListDiffer asyncListDiffer = new AsyncListDiffer(new AdapterListUpdateCallback(this), asyncDifferConfig);
        this.mDiffer = asyncListDiffer;
        ((CopyOnWriteArrayList) asyncListDiffer.mListeners).add(anonymousClass1);
        this.mCacheList = new AtomicReference<>();
        this.mCachedCallBack = new AtomicReference<>();
        this.mNeedRefresh = new AtomicBoolean(false);
        this.mCanSubmit = new AtomicBoolean(true);
    }

    public final void internalSubmitList(List list, Runnable runnable) {
        if (!this.mCanSubmit.compareAndSet(true, false)) {
            this.mNeedRefresh.set(true);
            this.mCacheList.set(list);
            this.mCachedCallBack.set(runnable);
        } else {
            OplusOptimizedListAdapter$internalSubmitList$internalCallback$1 oplusOptimizedListAdapter$internalSubmitList$internalCallback$1 = new OplusOptimizedListAdapter$internalSubmitList$internalCallback$1();
            oplusOptimizedListAdapter$internalSubmitList$internalCallback$1.this$0 = this;
            oplusOptimizedListAdapter$internalSubmitList$internalCallback$1.$commitCallback = runnable;
            VarHandle.storeStoreFence();
            super.submitList(list, oplusOptimizedListAdapter$internalSubmitList$internalCallback$1);
        }
    }

    public void submitList(List<Object> list) {
        internalSubmitList(list, null);
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(List<Object> list, Runnable runnable) {
        internalSubmitList(list, runnable);
    }

    public OplusOptimizedListAdapter(DiffUtil.ItemCallback itemCallback) {
        super(itemCallback);
        this.mCacheList = new AtomicReference<>();
        this.mCachedCallBack = new AtomicReference<>();
        this.mNeedRefresh = new AtomicBoolean(false);
        this.mCanSubmit = new AtomicBoolean(true);
    }
}

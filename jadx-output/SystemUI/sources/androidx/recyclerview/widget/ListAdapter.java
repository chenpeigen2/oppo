package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ListAdapter extends RecyclerView.Adapter {
    public AsyncListDiffer mDiffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.recyclerview.widget.ListAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public AnonymousClass1() {
        }
    }

    public ListAdapter(DiffUtil.ItemCallback itemCallback) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        AdapterListUpdateCallback adapterListUpdateCallback = new AdapterListUpdateCallback(this);
        synchronized (AsyncDifferConfig.Builder.sExecutorLock) {
            try {
                if (AsyncDifferConfig.Builder.sDiffExecutor == null) {
                    AsyncDifferConfig.Builder.sDiffExecutor = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Executor executor = AsyncDifferConfig.Builder.sDiffExecutor;
        AsyncDifferConfig asyncDifferConfig = new AsyncDifferConfig();
        asyncDifferConfig.mMainThreadExecutor = null;
        asyncDifferConfig.mBackgroundThreadExecutor = executor;
        asyncDifferConfig.mDiffCallback = itemCallback;
        VarHandle.storeStoreFence();
        AsyncListDiffer asyncListDiffer = new AsyncListDiffer(adapterListUpdateCallback, asyncDifferConfig);
        this.mDiffer = asyncListDiffer;
        ((CopyOnWriteArrayList) asyncListDiffer.mListeners).add(anonymousClass1);
    }

    public List<Object> getCurrentList() {
        return this.mDiffer.getCurrentList();
    }

    public final Object getItem(int i) {
        return this.mDiffer.getCurrentList().get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDiffer.getCurrentList().size();
    }

    public void submitList(List list, Runnable runnable) {
        this.mDiffer.submitList(list, runnable);
    }
}

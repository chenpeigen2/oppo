package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AsyncListDiffer {
    public static final MainThreadExecutor sMainThreadExecutor;
    public final AsyncDifferConfig mConfig;
    public List mList;
    public final List mListeners;
    public final Executor mMainThreadExecutor;
    public int mMaxScheduledGeneration;
    public List mReadOnlyList;
    public final AdapterListUpdateCallback mUpdateCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.recyclerview.widget.AsyncListDiffer$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AsyncListDiffer this$0;
        public /* synthetic */ Runnable val$commitCallback;
        public /* synthetic */ List val$newList;
        public /* synthetic */ List val$oldList;
        public /* synthetic */ int val$runGeneration;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00461 extends DiffUtil.Callback {
            public /* synthetic */ AnonymousClass1 this$1;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                AnonymousClass1 anonymousClass1 = this.this$1;
                Object obj = anonymousClass1.val$oldList.get(i);
                Object obj2 = anonymousClass1.val$newList.get(i2);
                if (obj != null && obj2 != null) {
                    return anonymousClass1.this$0.mConfig.getDiffCallback().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                AnonymousClass1 anonymousClass1 = this.this$1;
                Object obj = anonymousClass1.val$oldList.get(i);
                Object obj2 = anonymousClass1.val$newList.get(i2);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : anonymousClass1.this$0.mConfig.getDiffCallback().areItemsTheSame(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                AnonymousClass1 anonymousClass1 = this.this$1;
                Object obj = anonymousClass1.val$oldList.get(i);
                Object obj2 = anonymousClass1.val$newList.get(i2);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return anonymousClass1.this$0.mConfig.getDiffCallback().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return this.this$1.val$newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                return this.this$1.val$oldList.size();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$2, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass2 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;
            public /* synthetic */ DiffUtil.DiffResult val$result;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass1 anonymousClass1 = this.this$1;
                AsyncListDiffer asyncListDiffer = anonymousClass1.this$0;
                if (asyncListDiffer.mMaxScheduledGeneration == anonymousClass1.val$runGeneration) {
                    List list = anonymousClass1.val$newList;
                    DiffUtil.DiffResult diffResult = this.val$result;
                    Runnable runnable = anonymousClass1.val$commitCallback;
                    asyncListDiffer.mList = list;
                    asyncListDiffer.mReadOnlyList = Collections.unmodifiableList(list);
                    diffResult.dispatchUpdatesTo(asyncListDiffer.mUpdateCallback);
                    asyncListDiffer.onCurrentListChanged(runnable);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            C00461 c00461 = new C00461();
            c00461.this$1 = this;
            VarHandle.storeStoreFence();
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(c00461);
            Executor executor = this.this$0.mMainThreadExecutor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$1 = this;
            anonymousClass2.val$result = diffResultCalculateDiff;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class MainThreadExecutor implements Executor {
        public Handler mHandler;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.mHandler.post(runnable);
        }
    }

    static {
        MainThreadExecutor mainThreadExecutor = new MainThreadExecutor();
        mainThreadExecutor.mHandler = new Handler(Looper.getMainLooper());
        VarHandle.storeStoreFence();
        sMainThreadExecutor = mainThreadExecutor;
    }

    public AsyncListDiffer(RecyclerView.Adapter adapter, DiffUtil.ItemCallback itemCallback) {
        AdapterListUpdateCallback adapterListUpdateCallback = new AdapterListUpdateCallback(adapter);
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
        this(adapterListUpdateCallback, asyncDifferConfig);
    }

    public List<Object> getCurrentList() {
        return this.mReadOnlyList;
    }

    public final void onCurrentListChanged(Runnable runnable) {
        Iterator it = ((CopyOnWriteArrayList) this.mListeners).iterator();
        while (it.hasNext()) {
            ListAdapter listAdapter = ListAdapter.this;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void submitList(List list, Runnable runnable) {
        int i = this.mMaxScheduledGeneration + 1;
        this.mMaxScheduledGeneration = i;
        List list2 = this.mList;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        AdapterListUpdateCallback adapterListUpdateCallback = this.mUpdateCallback;
        if (list == null) {
            int size = list2.size();
            this.mList = null;
            this.mReadOnlyList = Collections.EMPTY_LIST;
            adapterListUpdateCallback.onRemoved(0, size);
            onCurrentListChanged(runnable);
            return;
        }
        if (list2 == null) {
            this.mList = list;
            this.mReadOnlyList = Collections.unmodifiableList(list);
            adapterListUpdateCallback.onInserted(0, list.size());
            onCurrentListChanged(runnable);
            return;
        }
        Executor backgroundThreadExecutor = this.mConfig.getBackgroundThreadExecutor();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$oldList = list2;
        anonymousClass1.val$newList = list;
        anonymousClass1.val$runGeneration = i;
        anonymousClass1.val$commitCallback = runnable;
        VarHandle.storeStoreFence();
        backgroundThreadExecutor.execute(anonymousClass1);
    }

    public AsyncListDiffer(AdapterListUpdateCallback adapterListUpdateCallback, AsyncDifferConfig asyncDifferConfig) {
        this.mListeners = new CopyOnWriteArrayList();
        this.mReadOnlyList = Collections.EMPTY_LIST;
        this.mUpdateCallback = adapterListUpdateCallback;
        this.mConfig = asyncDifferConfig;
        if (asyncDifferConfig.getMainThreadExecutor() != null) {
            this.mMainThreadExecutor = asyncDifferConfig.getMainThreadExecutor();
        } else {
            this.mMainThreadExecutor = sMainThreadExecutor;
        }
    }
}

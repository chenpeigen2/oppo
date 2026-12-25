package com.android.systemui.mediaprojection.appselector.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.mediaprojection.appselector.view.RecentTaskViewHolder;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecentTasksAdapter extends RecyclerView.Adapter {
    private final List<RecentTask> items;
    private final RecentTaskClickListener listener;
    private final RecentTaskViewHolder.Factory viewHolderFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RecentTasksAdapter create(List<RecentTask> list, RecentTaskClickListener recentTaskClickListener);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RecentTaskClickListener {
        void onRecentAppClicked(RecentTask recentTask, View view);
    }

    public static Unit $r8$lambda$pW8UtLAmXFYfIusix3NbOQ2s0ec(RecentTasksAdapter recentTasksAdapter, RecentTask recentTask, RecentTaskViewHolder recentTaskViewHolder) {
        recentTasksAdapter.listener.onRecentAppClicked(recentTask, recentTaskViewHolder.itemView);
        return Unit.INSTANCE;
    }

    public RecentTasksAdapter(List<RecentTask> list, RecentTaskClickListener recentTaskClickListener, RecentTaskViewHolder.Factory factory) {
        this.items = list;
        this.listener = recentTaskClickListener;
        this.viewHolderFactory = factory;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecentTaskViewHolder recentTaskViewHolder, int i) {
        RecentTask recentTask = this.items.get(i);
        RecentTasksAdapter$$ExternalSyntheticLambda0 recentTasksAdapter$$ExternalSyntheticLambda0 = new RecentTasksAdapter$$ExternalSyntheticLambda0();
        recentTasksAdapter$$ExternalSyntheticLambda0.f$0 = this;
        recentTasksAdapter$$ExternalSyntheticLambda0.f$1 = recentTask;
        recentTasksAdapter$$ExternalSyntheticLambda0.f$2 = recentTaskViewHolder;
        VarHandle.storeStoreFence();
        recentTaskViewHolder.bind(recentTask, recentTasksAdapter$$ExternalSyntheticLambda0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecentTaskViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.viewHolderFactory.create((ViewGroup) OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.media_projection_task_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecentTaskViewHolder recentTaskViewHolder) {
        recentTaskViewHolder.onRecycled();
    }
}

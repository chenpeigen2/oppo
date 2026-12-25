package com.android.systemui.mediaprojection.appselector.view;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.window.RemoteTransition;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.display.DisplayExtensionsKt;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorResultHandler;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.mediaprojection.appselector.view.RecentTasksAdapter;
import com.android.systemui.mediaprojection.appselector.view.TaskPreviewSizeProvider;
import com.android.systemui.util.recycler.HorizontalSpacerItemDecoration;
import com.android.wm.shell.shared.split.SplitBounds;
import com.android.wm.shell.splitscreen.SplitScreen;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionRecentsViewController implements RecentTasksAdapter.RecentTaskClickListener, TaskPreviewSizeProvider.TaskPreviewSizeListener {
    private final IActivityTaskManager activityTaskManager;
    private List<RecentTask> lastBoundData;
    private final RecentTasksAdapter.Factory recentTasksAdapterFactory;
    private final MediaProjectionAppSelectorResultHandler resultHandler;
    private final Optional<SplitScreen> splitScreen;
    private final TaskPreviewSizeProvider taskViewSizeProvider;
    private Views views;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Views {
        private final View progress;
        private final View recentsContainer;
        private final RecyclerView recycler;
        private final ViewGroup root;

        public Views(ViewGroup viewGroup, View view, View view2, RecyclerView recyclerView) {
            this.root = viewGroup;
            this.recentsContainer = view;
            this.progress = view2;
            this.recycler = recyclerView;
        }

        public final View getProgress() {
            return this.progress;
        }

        public final View getRecentsContainer() {
            return this.recentsContainer;
        }

        public final RecyclerView getRecycler() {
            return this.recycler;
        }

        public final ViewGroup getRoot() {
            return this.root;
        }
    }

    public static Unit $r8$lambda$gtgH7HgWVfwT9ueYwHzxStYz6kY(MediaProjectionRecentsViewController mediaProjectionRecentsViewController, ActivityOptions.LaunchCookie launchCookie, int i) {
        mediaProjectionRecentsViewController.resultHandler.returnSelectedApp(launchCookie, i);
        return Unit.INSTANCE;
    }

    public MediaProjectionRecentsViewController(RecentTasksAdapter.Factory factory, TaskPreviewSizeProvider taskPreviewSizeProvider, IActivityTaskManager iActivityTaskManager, MediaProjectionAppSelectorResultHandler mediaProjectionAppSelectorResultHandler, Optional<SplitScreen> optional) {
        this.recentTasksAdapterFactory = factory;
        this.taskViewSizeProvider = taskPreviewSizeProvider;
        this.activityTaskManager = iActivityTaskManager;
        this.resultHandler = mediaProjectionAppSelectorResultHandler;
        this.splitScreen = optional;
        taskPreviewSizeProvider.addCallback((TaskPreviewSizeProvider.TaskPreviewSizeListener) this);
    }

    private final void setTaskHeightSize(View view) {
        int dimensionPixelSize = (view.getContext().getResources().getDimensionPixelSize(R.dimen.media_projection_app_selector_task_icon_margin) * 2) + view.getContext().getResources().getDimensionPixelSize(R.dimen.media_projection_app_selector_task_icon_size) + this.taskViewSizeProvider.getSize().height();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = dimensionPixelSize;
        view.setLayoutParams(layoutParams);
    }

    public final void bind(List<RecentTask> list) {
        Views views = this.views;
        if (views != null) {
            if (list.isEmpty()) {
                views.getRoot().setVisibility(8);
                return;
            }
            views.getProgress().setVisibility(8);
            views.getRecycler().setVisibility(0);
            views.getRoot().setVisibility(0);
            views.getRecycler().setAdapter(this.recentTasksAdapterFactory.create(list, this));
        }
        this.lastBoundData = list;
    }

    public final ViewGroup createView(ViewGroup viewGroup) throws Resources.NotFoundException {
        ViewGroup root;
        Views views = this.views;
        if (views != null && (root = views.getRoot()) != null) {
            return root;
        }
        ViewGroup viewGroup2 = (ViewGroup) OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.media_projection_recent_tasks, viewGroup, false);
        View viewRequireViewById = viewGroup2.requireViewById(R.id.media_projection_recent_tasks_container);
        setTaskHeightSize(viewRequireViewById);
        View viewRequireViewById2 = viewGroup2.requireViewById(R.id.media_projection_recent_tasks_loader);
        RecyclerView recyclerView = (RecyclerView) viewGroup2.requireViewById(R.id.media_projection_recent_tasks_recycler);
        viewGroup.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        int dimensionPixelOffset = viewGroup.getResources().getDimensionPixelOffset(R.dimen.media_projection_app_selector_recents_padding);
        HorizontalSpacerItemDecoration horizontalSpacerItemDecoration = new HorizontalSpacerItemDecoration();
        horizontalSpacerItemDecoration.offset = dimensionPixelOffset;
        VarHandle.storeStoreFence();
        recyclerView.addItemDecoration(horizontalSpacerItemDecoration);
        Views views2 = new Views(viewGroup2, viewRequireViewById, viewRequireViewById2, recyclerView);
        this.views = views2;
        List<RecentTask> list = this.lastBoundData;
        if (list != null) {
            bind(list);
        }
        return views2.getRoot();
    }

    public final boolean getHasRecentTasks() {
        if (this.lastBoundData != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    @Override // com.android.systemui.mediaprojection.appselector.view.RecentTasksAdapter.RecentTaskClickListener
    public void onRecentAppClicked(RecentTask recentTask, View view) {
        View view2;
        ActivityOptions activityOptionsMakeScaleUpAnimation;
        int taskId;
        MediaProjectionRecentsViewController$$ExternalSyntheticLambda0 mediaProjectionRecentsViewController$$ExternalSyntheticLambda0;
        ActivityOptions.LaunchCookie launchCookie = new ActivityOptions.LaunchCookie();
        if (recentTask.isForegroundTask) {
            activityOptionsMakeScaleUpAnimation = ActivityOptions.makeCustomTaskAnimation(view.getContext(), 0, android.R.anim.screen_rotate_0_exit, null, null, null);
            activityOptionsMakeScaleUpAnimation.getClass();
        } else {
            if (!this.splitScreen.isPresent() || recentTask.getSplitBounds() == null) {
                view2 = view;
                activityOptionsMakeScaleUpAnimation = ActivityOptions.makeScaleUpAnimation(view2, 0, 0, view.getWidth(), view.getHeight());
                activityOptionsMakeScaleUpAnimation.getClass();
                activityOptionsMakeScaleUpAnimation.setPendingIntentBackgroundActivityStartMode(1);
                activityOptionsMakeScaleUpAnimation.setLaunchDisplayId(view2.getContext().getDisplayId());
                activityOptionsMakeScaleUpAnimation.setLaunchCookie(launchCookie);
                taskId = recentTask.getTaskId();
                SplitBounds splitBounds = recentTask.getSplitBounds();
                mediaProjectionRecentsViewController$$ExternalSyntheticLambda0 = new MediaProjectionRecentsViewController$$ExternalSyntheticLambda0();
                mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$0 = this;
                mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$1 = launchCookie;
                mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$2 = taskId;
                VarHandle.storeStoreFence();
                if (this.splitScreen.isPresent() || recentTask.getSplitBounds() == null || recentTask.isForegroundTask) {
                    this.activityTaskManager.startActivityFromRecents(taskId, activityOptionsMakeScaleUpAnimation.toBundle());
                    mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.invoke();
                }
                splitBounds.getClass();
                int i = splitBounds.leftTopTaskId;
                int i2 = taskId == i ? 1 : 0;
                if (i2 != 0) {
                    i = splitBounds.rightBottomTaskId;
                }
                int i3 = i;
                this.splitScreen.get().startTasks(taskId, activityOptionsMakeScaleUpAnimation.toBundle(), i3, null, i2 ^ 1, splitBounds.snapPosition, new RemoteTransition(new RemoteRecentSplitTaskTransitionRunner(taskId, i3, view2.getLocationOnScreen(), DisplayExtensionsKt.getNaturalBounds(view2.getContext().getDisplay()), mediaProjectionRecentsViewController$$ExternalSyntheticLambda0), view2.getContext().getIApplicationThread(), "startSplitScreenTask"), null);
                return;
            }
            activityOptionsMakeScaleUpAnimation = ActivityOptions.makeBasic();
            activityOptionsMakeScaleUpAnimation.getClass();
        }
        view2 = view;
        activityOptionsMakeScaleUpAnimation.setPendingIntentBackgroundActivityStartMode(1);
        activityOptionsMakeScaleUpAnimation.setLaunchDisplayId(view2.getContext().getDisplayId());
        activityOptionsMakeScaleUpAnimation.setLaunchCookie(launchCookie);
        taskId = recentTask.getTaskId();
        SplitBounds splitBounds2 = recentTask.getSplitBounds();
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0 = new MediaProjectionRecentsViewController$$ExternalSyntheticLambda0();
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$0 = this;
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$1 = launchCookie;
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.f$2 = taskId;
        VarHandle.storeStoreFence();
        if (this.splitScreen.isPresent()) {
        }
        this.activityTaskManager.startActivityFromRecents(taskId, activityOptionsMakeScaleUpAnimation.toBundle());
        mediaProjectionRecentsViewController$$ExternalSyntheticLambda0.invoke();
    }

    @Override // com.android.systemui.mediaprojection.appselector.view.TaskPreviewSizeProvider.TaskPreviewSizeListener
    public void onTaskSizeChanged(Rect rect) {
        View recentsContainer;
        Views views = this.views;
        if (views == null || (recentsContainer = views.getRecentsContainer()) == null) {
            return;
        }
        setTaskHeightSize(recentsContainer);
    }
}

package com.android.systemui.mediaprojection.appselector.view;

import android.content.ComponentName;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.appselector.data.BadgedAppIconLoader;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.mediaprojection.appselector.data.RecentTaskLabelLoader;
import com.android.systemui.mediaprojection.appselector.data.RecentTaskThumbnailLoader;
import com.android.systemui.mediaprojection.appselector.view.TaskPreviewSizeProvider;
import com.android.systemui.shared.recents.model.ThumbnailData;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecentTaskViewHolder extends RecyclerView.ViewHolder implements ConfigurationController.ConfigurationListener, TaskPreviewSizeProvider.TaskPreviewSizeListener {
    private final BadgedAppIconLoader iconLoader;
    private final ImageView iconView;
    private Job job;
    private final RecentTaskLabelLoader labelLoader;
    private final ViewGroup root;
    private final CoroutineScope scope;
    private final TaskPreviewSizeProvider taskViewSizeProvider;
    private final RecentTaskThumbnailLoader thumbnailLoader;
    private final MediaProjectionTaskView thumbnailView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RecentTaskViewHolder create(ViewGroup viewGroup);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.appselector.view.RecentTaskViewHolder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ RecentTask $task;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RecentTaskViewHolder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.mediaprojection.appselector.view.RecentTaskViewHolder$bind$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ RecentTask $task;
            int label;
            final /* synthetic */ RecentTaskViewHolder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(RecentTask recentTask, RecentTaskViewHolder recentTaskViewHolder, Continuation continuation) {
                super(2, continuation);
                this.this$0 = recentTaskViewHolder;
                this.$task = recentTask;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$task, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RecentTaskThumbnailLoader recentTaskThumbnailLoader = this.this$0.thumbnailLoader;
                    int taskId = this.$task.getTaskId();
                    this.label = 1;
                    obj = recentTaskThumbnailLoader.loadThumbnail(taskId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.getThumbnailView().bindTask(this.$task, (ThumbnailData) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecentTask recentTask, RecentTaskViewHolder recentTaskViewHolder, Continuation continuation) {
            super(2, continuation);
            this.$task = recentTask;
            this.this$0 = recentTaskViewHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$task, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ComponentName baseIntentComponent = this.$task.getBaseIntentComponent();
            if (baseIntentComponent != null) {
                RecentTaskViewHolder recentTaskViewHolder = this.this$0;
                RecentTask recentTask = this.$task;
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new RecentTaskViewHolder$bind$1$1$1(recentTaskViewHolder, recentTask, baseIntentComponent, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new RecentTaskViewHolder$bind$1$1$2(recentTaskViewHolder, recentTask, baseIntentComponent, null), 7);
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$task, this.this$0, null), 7);
            return Unit.INSTANCE;
        }
    }

    public RecentTaskViewHolder(ViewGroup viewGroup, BadgedAppIconLoader badgedAppIconLoader, RecentTaskThumbnailLoader recentTaskThumbnailLoader, RecentTaskLabelLoader recentTaskLabelLoader, TaskPreviewSizeProvider taskPreviewSizeProvider, CoroutineScope coroutineScope) {
        super(viewGroup);
        this.root = viewGroup;
        this.iconLoader = badgedAppIconLoader;
        this.thumbnailLoader = recentTaskThumbnailLoader;
        this.labelLoader = recentTaskLabelLoader;
        this.taskViewSizeProvider = taskPreviewSizeProvider;
        this.scope = coroutineScope;
        this.thumbnailView = (MediaProjectionTaskView) viewGroup.requireViewById(R.id.task_thumbnail);
        this.iconView = (ImageView) viewGroup.requireViewById(R.id.task_icon);
        updateThumbnailSize();
    }

    public final void bind(RecentTask recentTask, Function1 function1) {
        this.taskViewSizeProvider.addCallback((TaskPreviewSizeProvider.TaskPreviewSizeListener) this);
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.job = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(recentTask, this, null), 7);
        ViewGroup viewGroup = this.root;
        RecentTaskViewHolder$sam$android_view_View_OnClickListener$0 recentTaskViewHolder$sam$android_view_View_OnClickListener$0 = new RecentTaskViewHolder$sam$android_view_View_OnClickListener$0();
        recentTaskViewHolder$sam$android_view_View_OnClickListener$0.function = function1;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(recentTaskViewHolder$sam$android_view_View_OnClickListener$0);
    }

    public final MediaProjectionTaskView getThumbnailView() {
        return this.thumbnailView;
    }

    public final void onRecycled() {
        this.taskViewSizeProvider.removeCallback((TaskPreviewSizeProvider.TaskPreviewSizeListener) this);
        this.iconView.setImageDrawable(null);
        this.thumbnailView.bindTask(null, null);
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.job = null;
    }

    @Override // com.android.systemui.mediaprojection.appselector.view.TaskPreviewSizeProvider.TaskPreviewSizeListener
    public void onTaskSizeChanged(Rect rect) {
        updateThumbnailSize();
    }

    public final void updateThumbnailSize() {
        MediaProjectionTaskView mediaProjectionTaskView = this.thumbnailView;
        ViewGroup.LayoutParams layoutParams = mediaProjectionTaskView.getLayoutParams();
        layoutParams.width = this.taskViewSizeProvider.getSize().width();
        layoutParams.height = this.taskViewSizeProvider.getSize().height();
        mediaProjectionTaskView.setLayoutParams(layoutParams);
    }
}

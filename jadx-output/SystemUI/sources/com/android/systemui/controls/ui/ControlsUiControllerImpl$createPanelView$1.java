package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewFactory;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$createPanelView$1 implements Runnable {
    public /* synthetic */ Object $container;
    public /* synthetic */ Object $pendingIntent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$createPanelView$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ FrameLayout $container;
        public /* synthetic */ PendingIntent $pendingIntent;
        public /* synthetic */ ControlsUiControllerImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$createPanelView$1$1$1, reason: invalid class name and collision with other inner class name */
        final /* synthetic */ class C01691 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ((Runnable) this.receiver).run();
                return Unit.INSTANCE;
            }
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            Runnable runnable;
            TaskView taskView = (TaskView) obj;
            ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
            Context context = controlsUiControllerImpl.activityContext;
            if (context == null) {
                context = null;
                runnable = null;
            } else {
                runnable = null;
            }
            DelayableExecutor uiExecutor = controlsUiControllerImpl.getUiExecutor();
            Runnable runnable2 = runnable;
            PendingIntent pendingIntent = this.$pendingIntent;
            pendingIntent.getClass();
            taskView.getClass();
            Runnable runnable3 = this.this$0.onDismiss;
            PanelTaskViewController panelTaskViewController = new PanelTaskViewController(context, uiExecutor, pendingIntent, taskView, new C01691(0, runnable3 == null ? runnable2 : runnable3, Runnable.class, "run", "run()V", 0));
            this.$container.addView(taskView);
            panelTaskViewController.launchTaskView();
            controlsUiControllerImpl.taskViewController = panelTaskViewController;
        }
    }

    public /* synthetic */ ControlsUiControllerImpl$createPanelView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TaskViewFactory taskViewFactory = (TaskViewFactory) this.this$0.taskViewFactory.get();
                ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
                Context context = controlsUiControllerImpl.activityContext;
                Context context2 = context != null ? context : null;
                Executor uiExecutor = controlsUiControllerImpl.getUiExecutor();
                ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
                PendingIntent pendingIntent = (PendingIntent) this.$pendingIntent;
                FrameLayout frameLayout = (FrameLayout) this.$container;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = controlsUiControllerImpl2;
                anonymousClass1.$pendingIntent = pendingIntent;
                anonymousClass1.$container = frameLayout;
                VarHandle.storeStoreFence();
                taskViewFactory.create(context2, uiExecutor, anonymousClass1);
                break;
            default:
                ViewGroup viewGroup = this.this$0.parent;
                (viewGroup != null ? viewGroup : null).removeAllViews();
                if (((ArrayList) ((List) this.$pendingIntent)).size() > 0) {
                    ((Function1) this.$container).invoke((List) this.$pendingIntent);
                    break;
                }
                break;
        }
    }
}

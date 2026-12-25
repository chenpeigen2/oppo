package com.android.systemui.controls.ui;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.taskview.TaskView;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DetailDialog extends Dialog {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_USE_PANEL = "controls.DISPLAY_IN_PANEL";
    private final Context activityContext;
    private final ActivityStarter activityStarter;
    private final BroadcastSender broadcastSender;
    private final ControlViewHolder cvh;
    private final Intent fillInIntent;
    private final KeyguardStateController keyguardStateController;
    private final PendingIntent pendingIntent;
    private final TaskView.Listener stateCallback;
    private final TaskView taskView;
    public final View taskViewContainer;
    public final float taskWidthPercentWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.DetailDialog$5, reason: invalid class name */
    public final class AnonymousClass5 implements View.OnApplyWindowInsetsListener {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            view.setPadding(paddingLeft, insets.top, paddingRight, insets.bottom);
            return WindowInsets.CONSUMED;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DetailDialog(Context context, BroadcastSender broadcastSender, TaskView taskView, PendingIntent pendingIntent, ControlViewHolder controlViewHolder, KeyguardStateController keyguardStateController, ActivityStarter activityStarter) {
        super(context, R.style.Theme_SystemUI_Dialog_Control_DetailPanel);
        this.activityContext = context;
        this.broadcastSender = broadcastSender;
        this.taskView = taskView;
        this.pendingIntent = pendingIntent;
        this.cvh = controlViewHolder;
        this.keyguardStateController = keyguardStateController;
        this.activityStarter = activityStarter;
        this.taskWidthPercentWidth = context.getResources().getFloat(R.dimen.controls_task_view_width_percentage);
        Intent intent = new Intent();
        int i = 1;
        intent.putExtra(EXTRA_USE_PANEL, true);
        intent.addFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        intent.addFlags(134217728);
        this.fillInIntent = intent;
        DetailDialog$4$1$action$1 detailDialog$4$1$action$1 = new DetailDialog$4$1$action$1();
        detailDialog$4$1$action$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateCallback = detailDialog$4$1$action$1;
        Window window = getWindow();
        if (window != null) {
            window.addFlags(32);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addPrivateFlags(536870912);
        }
        setContentView(R.layout.controls_detail_dialog);
        this.taskViewContainer = requireViewById(R.id.control_task_view_container);
        View viewRequireViewById = requireViewById(R.id.control_detail_root);
        DetailDialog$1$1 detailDialog$1$1 = new DetailDialog$1$1(0);
        detailDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(detailDialog$1$1);
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_activity_view);
        viewGroup.addView(taskView);
        viewGroup.setAlpha(0.0f);
        ImageView imageView = (ImageView) requireViewById(R.id.control_detail_close);
        DetailDialog$1$1 detailDialog$1$12 = new DetailDialog$1$1(i);
        detailDialog$1$12.this$0 = this;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(detailDialog$1$12);
        ImageView imageView2 = (ImageView) requireViewById(R.id.control_detail_open_in_app);
        DetailDialog$1$1 detailDialog$1$13 = new DetailDialog$1$1(2);
        detailDialog$1$13.this$0 = this;
        VarHandle.storeStoreFence();
        imageView2.setOnClickListener(detailDialog$1$13);
        Window window3 = getWindow();
        if (window3 == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            throw null;
        }
        window3.getDecorView().setOnApplyWindowInsetsListener(AnonymousClass5.INSTANCE);
        if (ScreenDecorationsUtils.supportsRoundedCornersOnWindows(getContext().getResources())) {
            taskView.setCornerRadius(getContext().getResources().getDimensionPixelSize(R.dimen.controls_activity_view_corner_radius));
        }
        taskView.setListener(controlViewHolder.getUiExecutor(), detailDialog$4$1$action$1);
    }

    public static /* synthetic */ void getStateCallback$annotations() {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (isShowing()) {
            this.taskView.removeTask();
            Context context = this.activityContext;
            Boolean boolValueOf = null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                boolValueOf = Boolean.valueOf(activity.isFinishing() || activity.isDestroyed());
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return;
            }
            super.dismiss();
        }
    }

    public final Context getActivityContext() {
        return this.activityContext;
    }

    public final ActivityStarter getActivityStarter() {
        return this.activityStarter;
    }

    public final BroadcastSender getBroadcastSender() {
        return this.broadcastSender;
    }

    public final ControlViewHolder getCvh() {
        return this.cvh;
    }

    public final KeyguardStateController getKeyguardStateController() {
        return this.keyguardStateController;
    }

    public final PendingIntent getPendingIntent() {
        return this.pendingIntent;
    }

    public final TaskView.Listener getStateCallback() {
        return this.stateCallback;
    }

    public final TaskView getTaskView() {
        return this.taskView;
    }
}

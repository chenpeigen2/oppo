package com.android.systemui.screencapture.record.smallscreen.ui;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.view.Display;
import android.view.Window;
import androidx.compose.material3.SnackbarData;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screencapture.record.shared.model.ScreenRecordEvent;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.PostRecordSnackbarKt;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PostRecordSnackbarDialogs {
    private final ActivityStarter activityStarter;
    private final Context context;
    private final SystemUIDialogFactory dialogFactory;
    private final DrawableLoaderViewModel drawableViewModel;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;
    private final ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor;
    private final UiEventLogger uiEventLogger;

    /* renamed from: $r8$lambda$Pg-9_Po7BsXeVvvFJukFlt_1NDU, reason: not valid java name */
    public static Unit m6609$r8$lambda$Pg9_Po7BsXeVvvFJukFlt_1NDU(PostRecordSnackbarDialogs postRecordSnackbarDialogs, SnackbarData snackbarData, Composer composer, int i) {
        if ((i & 6) == 0) {
            i |= composer.changed(snackbarData) ? 4 : 2;
        }
        if (composer.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(337625381, i, -1, "com.android.systemui.screencapture.record.smallscreen.ui.PostRecordSnackbarDialogs.showSnackbar.<anonymous>.<anonymous>.<anonymous> (PostRecordSnackbarDialogs.kt:159)");
            }
            PostRecordSnackbarKt.PostRecordSnackbar(postRecordSnackbarDialogs.drawableViewModel, snackbarData, null, composer, (i << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$_iQsX4BsRU64xEqOd2w_99qeFlY(PostRecordSnackbarDialogs postRecordSnackbarDialogs, Uri uri, int i) {
        if (!postRecordSnackbarDialogs.screenCaptureRecordFeaturesInteractor.isLargeScreenScreencaptureEnabled()) {
            postRecordSnackbarDialogs.activityStarter.startActivity(SmallScreenPostRecordingActivity.Companion.showRecording(postRecordSnackbarDialogs.context, uri, i), true);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$wVjBB46nrsnY4542zayj9IYka4Q(PostRecordSnackbarDialogs postRecordSnackbarDialogs, Uri uri, int i) {
        postRecordSnackbarDialogs.context.getContentResolver().delete(uri, null);
        postRecordSnackbarDialogs.screenRecordingServiceNotificationInteractor.cancel(i);
        postRecordSnackbarDialogs.uiEventLogger.log(ScreenRecordEvent.SCREEN_RECORD_POST_RECORDING_DELETE);
        return Unit.INSTANCE;
    }

    public PostRecordSnackbarDialogs(Context context, SystemUIDialogFactory systemUIDialogFactory, DrawableLoaderViewModel drawableLoaderViewModel, ActivityStarter activityStarter, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor, UiEventLogger uiEventLogger) {
        this.context = context;
        this.dialogFactory = systemUIDialogFactory;
        this.drawableViewModel = drawableLoaderViewModel;
        this.activityStarter = activityStarter;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        this.screenRecordingServiceNotificationInteractor = screenRecordingServiceNotificationInteractor;
        this.uiEventLogger = uiEventLogger;
    }

    public final void showSnackbar(SnackbarVisualsWithIcon snackbarVisualsWithIcon, PostRecordSnackbarDialogs$$ExternalSyntheticLambda0 postRecordSnackbarDialogs$$ExternalSyntheticLambda0, PostRecordSnackbarDialogs$$ExternalSyntheticLambda0 postRecordSnackbarDialogs$$ExternalSyntheticLambda02, Display display) {
        ActionHandler actionHandler = new ActionHandler(postRecordSnackbarDialogs$$ExternalSyntheticLambda0, postRecordSnackbarDialogs$$ExternalSyntheticLambda02);
        Context contextCreateWindowContext = this.context;
        if (display != null) {
            contextCreateWindowContext = contextCreateWindowContext.createWindowContext(display, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT, null);
            contextCreateWindowContext.getClass();
        }
        Context context = contextCreateWindowContext;
        SystemUIDialogFactory systemUIDialogFactory = this.dialogFactory;
        ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor = this.screenCaptureRecordFeaturesInteractor;
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda2 postRecordSnackbarDialogs$$ExternalSyntheticLambda2 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda2();
        postRecordSnackbarDialogs$$ExternalSyntheticLambda2.f$0 = actionHandler;
        VarHandle.storeStoreFence();
        SnackbarDialogDelegate snackbarDialogDelegate = new SnackbarDialogDelegate(screenCaptureRecordFeaturesInteractor, postRecordSnackbarDialogs$$ExternalSyntheticLambda2);
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda3 postRecordSnackbarDialogs$$ExternalSyntheticLambda3 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda3();
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$0 = snackbarVisualsWithIcon;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$1 = postRecordSnackbarDialogs$$ExternalSyntheticLambda0;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$2 = actionHandler;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda3.f$3 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, R.style.ScreenCapture_PostRecord_SnackbarDialog, false, null, snackbarDialogDelegate, false, ComposableLambdaKt.composableLambdaInstance(216057170, true, postRecordSnackbarDialogs$$ExternalSyntheticLambda3), 92);
        Window window = componentSystemUIDialogCreate$default.getWindow();
        if (window != null) {
            window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        }
        componentSystemUIDialogCreate$default.show();
    }

    public final void showVideoDeleted(Uri uri, int i, Display display, Icon icon) {
        SnackbarVisualsWithIcon snackbarVisualsWithIcon = new SnackbarVisualsWithIcon(this.context.getString(R.string.screen_record_video_deleted), R.drawable.ic_screenshot_delete, this.context.getString(R.string.screen_record_undo), 24);
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda0 postRecordSnackbarDialogs$$ExternalSyntheticLambda0 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda0(0);
        postRecordSnackbarDialogs$$ExternalSyntheticLambda0.f$0 = this;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda0.f$1 = uri;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda0 postRecordSnackbarDialogs$$ExternalSyntheticLambda02 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda0(1);
        postRecordSnackbarDialogs$$ExternalSyntheticLambda02.f$0 = this;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda02.f$1 = uri;
        postRecordSnackbarDialogs$$ExternalSyntheticLambda02.f$2 = i;
        VarHandle.storeStoreFence();
        showSnackbar(snackbarVisualsWithIcon, postRecordSnackbarDialogs$$ExternalSyntheticLambda0, postRecordSnackbarDialogs$$ExternalSyntheticLambda02, display);
    }

    public final void showVideoSaved() {
        showSnackbar(new SnackbarVisualsWithIcon(this.context.getString(R.string.screen_record_video_saved), R.drawable.ic_sync_saved_locally, null, 28), null, null, null);
    }
}

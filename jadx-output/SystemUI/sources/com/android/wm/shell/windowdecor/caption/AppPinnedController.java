package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Trace;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowContainerTransaction;
import com.android.app.tracing.TraceUtilsKt;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecoration2;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.viewholder.AppPinnedViewHolder;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppPinnedController extends CaptionController<WindowDecorLinearLayout> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AppPinnedController";
    private final CaptionController.CaptionType captionType;
    private final Context decorWindowContext;
    private final DisplayController displayController;
    private final List<OccludingElement> occludingElements;
    private final View.OnGenericMotionListener onGenericMotionEventListener;
    private final View.OnTouchListener onTouchListener;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private AppPinnedViewHolder viewHolder;
    private final WindowDecorationActions windowDecorationActions;

    public AppPinnedController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, Context context, DisplayController displayController, View.OnTouchListener onTouchListener, View.OnGenericMotionListener onGenericMotionListener, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, ShellTaskOrganizer shellTaskOrganizer, @ShellBackgroundThread CoroutineScope coroutineScope) {
        super(runningTaskInfo, windowDecorViewHostSupplier, shellTaskOrganizer, coroutineScope);
        this.decorWindowContext = context;
        this.displayController = displayController;
        this.onTouchListener = onTouchListener;
        this.onGenericMotionEventListener = onGenericMotionListener;
        this.windowDecorationActions = windowDecorationActions;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.captionType = CaptionController.CaptionType.APP_PINNED;
        this.occludingElements = CollectionsKt__CollectionsKt.arrayListOf(new OccludingElement(context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_pinned_header_margin_start), OccludingElement.Alignment.START), new OccludingElement(context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_pinned_header_margin_end), OccludingElement.Alignment.END));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createCaptionView$lambda$1$lambda$0(AppPinnedController appPinnedController, CharSequence charSequence, Bitmap bitmap) {
        AppPinnedViewHolder appPinnedViewHolder = appPinnedController.viewHolder;
        if (appPinnedViewHolder == null) {
            appPinnedViewHolder = null;
        }
        appPinnedViewHolder.setAppName(charSequence);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent getSettingsIntent() {
        ComponentName componentName = getTaskInfo().baseActivity;
        String packageName = componentName != null ? componentName.getPackageName() : null;
        if (packageName == null) {
            Log.e(TAG, "Unable to find package name for the current window!");
            return null;
        }
        Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
        intent.setData(Uri.fromParts("package", packageName, null));
        intent.setFlags(268435456);
        return intent;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public Rect calculateValidDragArea() {
        Rect bounds = getTaskInfo().configuration.windowConfiguration.getBounds();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(getTaskInfo().displayId);
        if (displayLayout == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        return new Rect(0, rect.top, rect.right - bounds.width(), rect.bottom - bounds.height());
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public WindowDecorationViewHolder<?> createCaptionView() {
        View viewInflate = LayoutInflater.from(this.decorWindowContext).inflate(R.layout.desktop_mode_app_pinned, (ViewGroup) null);
        viewInflate.getClass();
        AppPinnedViewHolder appPinnedViewHolder = new AppPinnedViewHolder(viewInflate, this.onTouchListener, this.onGenericMotionEventListener, new View.OnClickListener() { // from class: com.android.wm.shell.windowdecor.caption.AppPinnedController.createCaptionView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Intent settingsIntent = AppPinnedController.this.getSettingsIntent();
                if (settingsIntent != null) {
                    AppPinnedController appPinnedController = AppPinnedController.this;
                    appPinnedController.windowDecorationActions.onOpenIntent(appPinnedController.getTaskInfo().taskId, settingsIntent);
                }
            }
        }, new View.OnClickListener() { // from class: com.android.wm.shell.windowdecor.caption.AppPinnedController.createCaptionView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppPinnedController.this.windowDecorationActions.onClose(AppPinnedController.this.getTaskInfo());
            }
        });
        this.viewHolder = appPinnedViewHolder;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
        AppPinnedController$$ExternalSyntheticLambda0 appPinnedController$$ExternalSyntheticLambda0 = new AppPinnedController$$ExternalSyntheticLambda0();
        appPinnedController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        windowDecorTaskResourceLoader.getNameAndHeaderIcon(taskInfo, appPinnedController$$ExternalSyntheticLambda0);
        return appPinnedViewHolder;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionHeight() throws Resources.NotFoundException {
        return getCaptionTopPadding() + this.decorWindowContext.getResources().getDimensionPixelSize(R.dimen.desktop_mode_pinned_header_height);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public CaptionController.CaptionType getCaptionType() {
        return this.captionType;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionWidth() {
        return getTaskInfo().getConfiguration().windowConfiguration.getBounds().width();
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public List<OccludingElement> getOccludingElements() {
        return this.occludingElements;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public CaptionController.CaptionRelayoutResult relayout(WindowDecoration2.RelayoutParams relayoutParams, SurfaceControl surfaceControl, Display display, Context context, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction) {
        AppPinnedViewHolder appPinnedViewHolder = null;
        String str = Trace.isTagEnabled(32L) ? "AppPinnedController#relayout" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            CaptionController.CaptionRelayoutResult captionRelayoutResultRelayout = super.relayout(relayoutParams, surfaceControl, display, context, transaction, transaction2, windowContainerTransaction);
            AppPinnedViewHolder appPinnedViewHolder2 = this.viewHolder;
            if (appPinnedViewHolder2 == null) {
                appPinnedViewHolder2 = null;
            }
            appPinnedViewHolder2.bindData(new AppPinnedViewHolder.AppPinnedData(getTaskInfo(), relayoutParams.getHasGlobalFocus()));
            AppPinnedViewHolder appPinnedViewHolder3 = this.viewHolder;
            if (appPinnedViewHolder3 != null) {
                appPinnedViewHolder = appPinnedViewHolder3;
            }
            appPinnedViewHolder.setTaskFocusState(relayoutParams.getHasGlobalFocus());
            if (z) {
                Trace.traceEnd(32L);
            }
            return captionRelayoutResultRelayout;
        } finally {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

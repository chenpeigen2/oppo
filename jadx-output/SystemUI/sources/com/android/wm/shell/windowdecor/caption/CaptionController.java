package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;
import android.os.Binder;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import android.window.WindowContainerTransaction;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.windowdecor.HandleMenuController;
import com.android.wm.shell.windowdecor.LayoutMenuController;
import com.android.wm.shell.windowdecor.ManageWindowsMenuController;
import com.android.wm.shell.windowdecor.TaskFocusStateConsumer;
import com.android.wm.shell.windowdecor.WindowDecoration2;
import com.android.wm.shell.windowdecor.WindowDecorationInsets;
import com.android.wm.shell.windowdecor.common.CaptionRegionHelper;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.AnyKt;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class CaptionController<T extends View & TaskFocusStateConsumer> {
    private static final int CAPTION_LAYER_Z_ORDER = -1;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "CaptionController";

    @ShellBackgroundThread
    private final CoroutineScope bgScope;
    private WindowDecorationInsets captionInsets;
    protected CaptionRelayoutResult captionLayoutResult;
    private WindowDecorViewHost captionViewHost;
    private Context decorWindowContext;
    protected Display display;
    private final HandleMenuController handleMenuController;
    private boolean hasGlobalFocus;
    private boolean injectingGestureOfInterest;
    private final Binder insetsOwner = new Binder();
    private boolean isCaptionVisible;
    private boolean isDragging;
    private final LayoutMenuController layoutMenuController;
    private final ManageWindowsMenuController manageWindowsMenuController;
    private Job setExcludeLayerJob;
    private ActivityManager.RunningTaskInfo taskInfo;
    private final ShellTaskOrganizer taskOrganizer;
    private final WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier;
    private WindowDecorationInsets windowDecorationInsets;
    private WindowDecorationViewHolder<?> windowDecorationViewHolder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CaptionRelayoutResult {
        private final int captionHeight;
        private final int captionTopPadding;
        private final int captionWidth;
        private final int captionX;
        private final int captionY;
        private final Region customizableCaptionRegion;

        public CaptionRelayoutResult(int i, int i2, int i3, int i4, int i5, Region region) {
            this.captionHeight = i;
            this.captionWidth = i2;
            this.captionX = i3;
            this.captionY = i4;
            this.captionTopPadding = i5;
            this.customizableCaptionRegion = region;
        }

        public static /* synthetic */ CaptionRelayoutResult copy$default(CaptionRelayoutResult captionRelayoutResult, int i, int i2, int i3, int i4, int i5, Region region, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i = captionRelayoutResult.captionHeight;
            }
            if ((i6 & 2) != 0) {
                i2 = captionRelayoutResult.captionWidth;
            }
            if ((i6 & 4) != 0) {
                i3 = captionRelayoutResult.captionX;
            }
            if ((i6 & 8) != 0) {
                i4 = captionRelayoutResult.captionY;
            }
            if ((i6 & 16) != 0) {
                i5 = captionRelayoutResult.captionTopPadding;
            }
            if ((i6 & 32) != 0) {
                region = captionRelayoutResult.customizableCaptionRegion;
            }
            int i7 = i5;
            Region region2 = region;
            return captionRelayoutResult.copy(i, i2, i3, i4, i7, region2);
        }

        public final int component1() {
            return this.captionHeight;
        }

        public final int component2() {
            return this.captionWidth;
        }

        public final int component3() {
            return this.captionX;
        }

        public final int component4() {
            return this.captionY;
        }

        public final int component5() {
            return this.captionTopPadding;
        }

        public final Region component6() {
            return this.customizableCaptionRegion;
        }

        public final CaptionRelayoutResult copy(int i, int i2, int i3, int i4, int i5, Region region) {
            return new CaptionRelayoutResult(i, i2, i3, i4, i5, region);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CaptionRelayoutResult)) {
                return false;
            }
            CaptionRelayoutResult captionRelayoutResult = (CaptionRelayoutResult) obj;
            return this.captionHeight == captionRelayoutResult.captionHeight && this.captionWidth == captionRelayoutResult.captionWidth && this.captionX == captionRelayoutResult.captionX && this.captionY == captionRelayoutResult.captionY && this.captionTopPadding == captionRelayoutResult.captionTopPadding && Intrinsics.areEqual(this.customizableCaptionRegion, captionRelayoutResult.customizableCaptionRegion);
        }

        public final int getCaptionHeight() {
            return this.captionHeight;
        }

        public final int getCaptionTopPadding() {
            return this.captionTopPadding;
        }

        public final int getCaptionWidth() {
            return this.captionWidth;
        }

        public final int getCaptionX() {
            return this.captionX;
        }

        public final int getCaptionY() {
            return this.captionY;
        }

        public final Region getCustomizableCaptionRegion() {
            return this.customizableCaptionRegion;
        }

        public int hashCode() {
            return this.customizableCaptionRegion.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.captionTopPadding, MonoSpline$$ExternalSyntheticOutline0.m(this.captionY, MonoSpline$$ExternalSyntheticOutline0.m(this.captionX, MonoSpline$$ExternalSyntheticOutline0.m(this.captionWidth, Integer.hashCode(this.captionHeight) * 31, 31), 31), 31), 31);
        }

        public String toString() {
            int i = this.captionHeight;
            int i2 = this.captionWidth;
            int i3 = this.captionX;
            int i4 = this.captionY;
            int i5 = this.captionTopPadding;
            Region region = this.customizableCaptionRegion;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CaptionRelayoutResult(captionHeight=", i, i2, ", captionWidth=", ", captionX=");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, ", captionY=", ", captionTopPadding=", sbM);
            sbM.append(i5);
            sbM.append(", customizableCaptionRegion=");
            sbM.append(region);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CaptionType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CaptionType[] $VALUES;
        public static final CaptionType APP_HANDLE = new CaptionType("APP_HANDLE", 0);
        public static final CaptionType APP_HEADER = new CaptionType("APP_HEADER", 1);
        public static final CaptionType APP_PINNED = new CaptionType("APP_PINNED", 2);
        public static final CaptionType FULLSCREEN_HEADER = new CaptionType("FULLSCREEN_HEADER", 3);
        public static final CaptionType NO_CAPTION = new CaptionType("NO_CAPTION", 4);

        private static final /* synthetic */ CaptionType[] $values() {
            return new CaptionType[]{APP_HANDLE, APP_HEADER, APP_PINNED, FULLSCREEN_HEADER, NO_CAPTION};
        }

        static {
            CaptionType[] captionTypeArr$values = $values();
            $VALUES = captionTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(captionTypeArr$values);
        }

        private CaptionType(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CaptionType valueOf(String str) {
            return (CaptionType) Enum.valueOf(CaptionType.class, str);
        }

        public static CaptionType[] values() {
            return (CaptionType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.caption.CaptionController$updateCaptionContainerSurface$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SurfaceControl[] $layers;
        int label;
        final /* synthetic */ CaptionController<View> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CaptionController<View> captionController, SurfaceControl[] surfaceControlArr, Continuation continuation) {
            super(2, continuation);
            this.this$0 = captionController;
            this.$layers = surfaceControlArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$layers, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ShellTaskOrganizer taskOrganizer = this.this$0.getTaskOrganizer();
            SurfaceControl[] surfaceControlArr = this.$layers;
            CaptionController<View> captionController = this.this$0;
            synchronized (taskOrganizer) {
                SurfaceControl surfaceControl = surfaceControlArr[0];
                if (surfaceControl != null && surfaceControl.isValid()) {
                    captionController.getTaskOrganizer().setExcludeLayersFromTaskSnapshot(captionController.getTaskInfo().token, surfaceControlArr);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public CaptionController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, ShellTaskOrganizer shellTaskOrganizer, CoroutineScope coroutineScope) {
        this.taskInfo = runningTaskInfo;
        this.windowDecorViewHostSupplier = windowDecorViewHostSupplier;
        this.taskOrganizer = shellTaskOrganizer;
        this.bgScope = coroutineScope;
    }

    private final void clearExcludeLayerJob() {
        Job job = this.setExcludeLayerJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.setExcludeLayerJob = null;
    }

    private final WindowDecorationViewHolder<?> getOrCreateViewHolder() {
        WindowDecorationViewHolder<?> windowDecorationViewHolder = this.windowDecorationViewHolder;
        if (windowDecorationViewHolder != null) {
            return windowDecorationViewHolder;
        }
        WindowDecorationViewHolder<?> windowDecorationViewHolderCreateCaptionView = createCaptionView();
        logD("getOrCreateViewHolder() created new caption view: %s", windowDecorationViewHolderCreateCaptionView);
        this.windowDecorationViewHolder = windowDecorationViewHolderCreateCaptionView;
        return windowDecorationViewHolderCreateCaptionView;
    }

    private final WindowDecorViewHost getOrCreateViewHost(Context context, Display display) {
        String str = Trace.isTagEnabled(32L) ? "CaptionController#getOrCreateViewHost" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            WindowDecorViewHost windowDecorViewHost = this.captionViewHost;
            if (windowDecorViewHost != null) {
                return windowDecorViewHost;
            }
            WindowDecorViewHost windowDecorViewHostAcquire = this.windowDecorViewHostSupplier.acquire(context, display);
            logD("getOrCreateViewHost() acquired viewHost: %s", windowDecorViewHostAcquire);
            this.captionViewHost = windowDecorViewHostAcquire;
            if (z) {
                Trace.traceEnd(32L);
            }
            return windowDecorViewHostAcquire;
        } finally {
            if (z) {
                Trace.traceEnd(32L);
            }
        }
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final String toReadableString(Region region) {
        RegionIterator regionIterator = new RegionIterator(region);
        Rect rect = new Rect();
        StringBuilder sb = new StringBuilder("Region[");
        boolean z = true;
        while (regionIterator.next(rect)) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(rect.toShortString());
            z = false;
        }
        sb.append("]");
        return sb.toString();
    }

    private final void updateCaptionContainerSurface(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i, int i2, int i3) {
        SurfaceControl surfaceControl2;
        WindowDecorViewHost windowDecorViewHost = this.captionViewHost;
        if (windowDecorViewHost == null || (surfaceControl2 = windowDecorViewHost.getSurfaceControl()) == null) {
            return;
        }
        transaction.reparent(surfaceControl2, surfaceControl).setWindowCrop(surfaceControl2, i, i2).setPosition(surfaceControl2, i3, 0.0f).setLayer(surfaceControl2, -1).show(surfaceControl2);
        clearExcludeLayerJob();
        this.setExcludeLayerJob = BuildersKt.launch$default(this.bgScope, null, null, new AnonymousClass1(this, new SurfaceControl[]{surfaceControl2}, null), 3);
    }

    private final void updateCaptionInsets(WindowDecoration2.RelayoutParams relayoutParams, List<OccludingElement> list, Context context, WindowContainerTransaction windowContainerTransaction, int i, Rect rect, Rect rect2) {
        if (!this.isCaptionVisible || !relayoutParams.isInsetSource()) {
            WindowDecorationInsets windowDecorationInsets = this.captionInsets;
            if (windowDecorationInsets != null) {
                windowDecorationInsets.remove(windowContainerTransaction);
            }
            this.captionInsets = null;
        }
        Rect rect3 = new Rect(rect);
        rect3.bottom = rect3.top + i;
        WindowDecorationInsets windowDecorationInsets2 = new WindowDecorationInsets(this.taskInfo.token, this.insetsOwner, rect3, rect, CaptionRegionHelper.calculateBoundingRectsInsets(context, rect2, list), CollectionsKt__CollectionsKt.emptyList(), relayoutParams.getInsetSourceFlags(), relayoutParams.isInsetSource(), relayoutParams.getShouldSetAppBounds());
        if (windowDecorationInsets2.equals(this.captionInsets)) {
            return;
        }
        this.captionInsets = windowDecorationInsets2;
        windowDecorationInsets2.update(windowContainerTransaction);
    }

    private final void updateViewHierarchy(WindowDecoration2.RelayoutParams relayoutParams, WindowDecorViewHost windowDecorViewHost, View view, int i, int i2, SurfaceControl.Transaction transaction, Region region) {
        String str = Trace.isTagEnabled(32L) ? "CaptionController#updateViewHierarchy" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            int i3 = this.taskInfo.taskId;
            logD("updateViewHierarchy of taskId=%d size=%dx%d touchableRegion=%s view=%s viewParent=%s viewHost=%s", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2), region, HexExtensionsKt.toHexString(AnyKt.getIdentityHashCode(view), HexFormat.Companion.getDefault()), HexExtensionsKt.toHexString(AnyKt.getIdentityHashCode(view.getParent()), HexFormat.Companion.getDefault()), windowDecorViewHost);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 1006, this.isCaptionVisible ? 8 : 24, -2);
            layoutParams.setTitle("Caption of Task=" + i3);
            layoutParams.setTrustedOverlay();
            layoutParams.inputFeatures = relayoutParams.getInputFeatures();
            if (!relayoutParams.getAsyncViewHost()) {
                windowDecorViewHost.updateView(view, layoutParams, this.taskInfo.configuration, region, relayoutParams.getApplyStartTransactionOnDraw() ? transaction : null);
            } else {
                if (relayoutParams.getApplyStartTransactionOnDraw()) {
                    throw new IllegalArgumentException("Cannot use sync draw tx with async relayout");
                }
                windowDecorViewHost.updateViewAsync(view, layoutParams, this.taskInfo.configuration, region);
            }
            if (z) {
                Trace.traceEnd(32L);
            }
        } finally {
        }
    }

    public final void addCaptionInset(WindowContainerTransaction windowContainerTransaction) {
        int captionHeight = getCaptionHeight();
        if (captionHeight == 0 || !this.isCaptionVisible) {
            return;
        }
        WindowDecorationInsets windowDecorationInsets = new WindowDecorationInsets(this.taskInfo.token, this.insetsOwner, new Rect(0, 0, 0, captionHeight), null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 0, true, false);
        if (windowDecorationInsets.equals(this.windowDecorationInsets)) {
            return;
        }
        windowDecorationInsets.update(windowContainerTransaction);
        this.windowDecorationInsets = windowDecorationInsets;
    }

    public Rect calculateValidDragArea() {
        return null;
    }

    public final boolean checkTouchEventInCustomizableRegion(MotionEvent motionEvent) {
        return getCaptionLayoutResult().getCustomizableCaptionRegion().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public boolean close(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        String str = Trace.isTagEnabled(32L) ? "CaptionController#releaseViews" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            WindowDecorationInsets windowDecorationInsets = this.captionInsets;
            if (windowDecorationInsets != null) {
                windowDecorationInsets.remove(windowContainerTransaction);
            }
            this.captionInsets = null;
            this.windowDecorationViewHolder = null;
            WindowDecorViewHost windowDecorViewHost = this.captionViewHost;
            if (windowDecorViewHost == null) {
                if (z) {
                    Trace.traceEnd(32L);
                }
                return false;
            }
            clearExcludeLayerJob();
            synchronized (this.taskOrganizer) {
                this.windowDecorViewHostSupplier.release(windowDecorViewHost, transaction);
            }
            this.captionViewHost = null;
            BuildersKt.launch$default(this.bgScope, null, null, new CaptionController$close$1$2(this, null), 3);
            if (z) {
                Trace.traceEnd(32L);
            }
            return true;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public abstract WindowDecorationViewHolder<?> createCaptionView();

    public final CoroutineScope getBgScope() {
        return this.bgScope;
    }

    public abstract int getCaptionHeight();

    public final CaptionRelayoutResult getCaptionLayoutResult() {
        CaptionRelayoutResult captionRelayoutResult = this.captionLayoutResult;
        if (captionRelayoutResult != null) {
            return captionRelayoutResult;
        }
        return null;
    }

    public int getCaptionTopPadding() {
        return 0;
    }

    public abstract CaptionType getCaptionType();

    public abstract int getCaptionWidth();

    public final Display getDisplay() {
        Display display = this.display;
        if (display != null) {
            return display;
        }
        return null;
    }

    public HandleMenuController getHandleMenuController() {
        return this.handleMenuController;
    }

    public final boolean getHasGlobalFocus() {
        return this.hasGlobalFocus;
    }

    public LayoutMenuController getLayoutMenuController() {
        return this.layoutMenuController;
    }

    public ManageWindowsMenuController getManageWindowsMenuController() {
        return this.manageWindowsMenuController;
    }

    public abstract List<OccludingElement> getOccludingElements();

    public final Job getSetExcludeLayerJob() {
        return this.setExcludeLayerJob;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final ShellTaskOrganizer getTaskOrganizer() {
        return this.taskOrganizer;
    }

    public final void injectMotionEvent(MotionEvent motionEvent) {
        View rootView;
        WindowDecorationViewHolder<?> windowDecorationViewHolder = this.windowDecorationViewHolder;
        if (windowDecorationViewHolder == null || (rootView = windowDecorationViewHolder.getRootView()) == null) {
            return;
        }
        boolean z = motionEvent.getAction() == 0;
        boolean z2 = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
        float left = rootView.getLeft();
        float top = rootView.getTop();
        motionEvent.offsetLocation(left, top);
        if (z) {
            this.injectingGestureOfInterest = motionEvent.getX() >= 0.0f && motionEvent.getY() >= 0.0f && motionEvent.getX() < ((float) rootView.getWidth()) && motionEvent.getY() < ((float) rootView.getHeight());
        }
        if (this.injectingGestureOfInterest) {
            rootView.dispatchTouchEvent(motionEvent);
        }
        if (z2) {
            this.injectingGestureOfInterest = false;
        }
        motionEvent.offsetLocation(-left, -top);
    }

    public final boolean isCaptionVisible() {
        return this.isCaptionVisible;
    }

    public final boolean isDragging() {
        return this.isDragging;
    }

    public void onAnimatingTaskRepositioningOrResize(boolean z) {
    }

    public CaptionRelayoutResult relayout(WindowDecoration2.RelayoutParams relayoutParams, SurfaceControl surfaceControl, Display display, Context context, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction) {
        String str = Trace.isTagEnabled(32L) ? "CaptionController#relayout" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            setDisplay(display);
            this.taskInfo = relayoutParams.getRunningTaskInfo();
            this.hasGlobalFocus = relayoutParams.getHasGlobalFocus();
            this.decorWindowContext = context;
            WindowDecorationViewHolder<?> orCreateViewHolder = getOrCreateViewHolder();
            this.isCaptionVisible = this.taskInfo.isVisible && relayoutParams.isCaptionVisible();
            WindowDecorViewHost orCreateViewHost = getOrCreateViewHost(context, display);
            Rect bounds = this.taskInfo.getConfiguration().windowConfiguration.getBounds();
            int captionTopPadding = getCaptionTopPadding();
            int captionHeight = getCaptionHeight();
            int captionWidth = getCaptionWidth();
            int iWidth = (bounds.width() - captionWidth) / 2;
            List<OccludingElement> occludingElements = getOccludingElements();
            Rect rect = new Rect(iWidth, 0, iWidth + captionWidth, captionHeight);
            Region regionCalculateCustomizableRegion = CaptionRegionHelper.calculateCustomizableRegion(context, this.taskInfo, occludingElements, rect);
            Region regionCalculateLimitedTouchableRegion = CaptionRegionHelper.calculateLimitedTouchableRegion(context, this.taskInfo, relayoutParams.getDisplayExclusionRegion(), occludingElements, rect);
            logD("relayout with taskBounds=%s captionSize=%dx%d captionTopPadding=%d captionX=%d captionY=0 elements=%s customizableCaptionRegion=%s touchableRegion=%s", bounds, Integer.valueOf(captionHeight), Integer.valueOf(captionWidth), Integer.valueOf(captionTopPadding), Integer.valueOf(iWidth), occludingElements, toReadableString(regionCalculateCustomizableRegion), regionCalculateLimitedTouchableRegion);
            updateCaptionContainerSurface(surfaceControl, transaction, captionWidth, captionHeight, iWidth);
            updateCaptionInsets(relayoutParams, occludingElements, context, windowContainerTransaction, captionHeight, bounds, rect);
            String str2 = "CaptionController#relayout-updateViewHost";
            if (!Trace.isTagEnabled(32L)) {
                str2 = null;
            }
            z = str2 != null;
            if (z) {
                TraceUtilsKt.beginSlice(32L, str2);
            }
            try {
                orCreateViewHolder.setTopPadding(captionTopPadding);
                orCreateViewHolder.setTaskFocusState(relayoutParams.getHasGlobalFocus());
                updateViewHierarchy(relayoutParams, orCreateViewHost, orCreateViewHolder.getRootView(), captionWidth, captionHeight, transaction, regionCalculateLimitedTouchableRegion);
                if (z) {
                    Trace.traceEnd(32L);
                }
                setCaptionLayoutResult(new CaptionRelayoutResult(captionHeight, captionWidth, iWidth, 0, captionTopPadding, regionCalculateCustomizableRegion));
                return getCaptionLayoutResult();
            } finally {
                if (z) {
                    Trace.traceEnd(32L);
                }
            }
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(32L);
            }
            throw th;
        }
    }

    public final void setCaptionLayoutResult(CaptionRelayoutResult captionRelayoutResult) {
        this.captionLayoutResult = captionRelayoutResult;
    }

    public final void setCaptionVisible(boolean z) {
        this.isCaptionVisible = z;
    }

    public final void setDisplay(Display display) {
        this.display = display;
    }

    public final void setDragging(boolean z) {
        this.isDragging = z;
    }

    public final void setHasGlobalFocus(boolean z) {
        this.hasGlobalFocus = z;
    }

    public final void setSetExcludeLayerJob(Job job) {
        this.setExcludeLayerJob = job;
    }

    public final void setTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.taskInfo = runningTaskInfo;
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

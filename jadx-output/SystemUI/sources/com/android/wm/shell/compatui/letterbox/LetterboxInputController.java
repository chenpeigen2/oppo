package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.suppliers.WindowSessionSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxUtils;
import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListener;
import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListenerFactory;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class LetterboxInputController implements LetterboxController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "LetterboxInputController";
    private final Context context;
    private final Handler handler;
    private final Map<Integer, LetterboxInputItems> inputDetectorMap = new LinkedHashMap();
    private final LetterboxInputSurfaceBuilder inputSurfaceBuilder;
    private final ReachabilityGestureListenerFactory listenerFactory;
    private final WindowSessionSupplier windowSessionSupplier;

    public LetterboxInputController(Context context, @ShellMainThread Handler handler, LetterboxInputSurfaceBuilder letterboxInputSurfaceBuilder, ReachabilityGestureListenerFactory reachabilityGestureListenerFactory, WindowSessionSupplier windowSessionSupplier) {
        this.context = context;
        this.handler = handler;
        this.inputSurfaceBuilder = letterboxInputSurfaceBuilder;
        this.listenerFactory = reachabilityGestureListenerFactory;
        this.windowSessionSupplier = windowSessionSupplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLetterboxSurface$lambda$1(LetterboxInputController letterboxInputController, LetterboxKey letterboxKey, WindowContainerToken windowContainerToken, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, Map map) {
        ReachabilityGestureListener reachabilityGestureListenerCreateReachabilityGestureListener = letterboxInputController.listenerFactory.createReachabilityGestureListener(letterboxKey.getTaskId(), windowContainerToken);
        LetterboxInputDetector letterboxInputDetector = new LetterboxInputDetector(letterboxInputController.context, letterboxInputController.handler, reachabilityGestureListenerCreateReachabilityGestureListener, letterboxInputController.inputSurfaceBuilder, letterboxInputController.windowSessionSupplier);
        letterboxInputDetector.start(transaction, surfaceControl, letterboxKey);
        map.put(Integer.valueOf(i), new LetterboxInputItems(letterboxInputDetector, reachabilityGestureListenerCreateReachabilityGestureListener));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit destroyLetterboxSurface$lambda$3$lambda$2(SurfaceControl.Transaction transaction, LetterboxInputItems letterboxInputItems) {
        letterboxInputItems.getInputDetector().stop(transaction);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceBounds$lambda$6(SurfaceControl.Transaction transaction, Rect rect, Rect rect2, LetterboxInputItems letterboxInputItems) {
        letterboxInputItems.getInputDetector().updateTouchableRegion(transaction, new Region(rect));
        letterboxInputItems.getGestureListener().updateActivityBounds(rect2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceVisibility$lambda$5$lambda$4(SurfaceControl.Transaction transaction, boolean z, LetterboxInputItems letterboxInputItems) {
        letterboxInputItems.getInputDetector().updateVisibility(transaction, z);
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void createLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, LetterboxInputItems> map = this.inputDetectorMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        LetterboxInputController$$ExternalSyntheticLambda2 letterboxInputController$$ExternalSyntheticLambda2 = new LetterboxInputController$$ExternalSyntheticLambda2();
        letterboxInputController$$ExternalSyntheticLambda2.f$0 = this;
        letterboxInputController$$ExternalSyntheticLambda2.f$1 = letterboxKey;
        letterboxInputController$$ExternalSyntheticLambda2.f$2 = windowContainerToken;
        letterboxInputController$$ExternalSyntheticLambda2.f$3 = transaction;
        letterboxInputController$$ExternalSyntheticLambda2.f$4 = surfaceControl;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, null, letterboxInputController$$ExternalSyntheticLambda2, 2, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        Map<Integer, LetterboxInputItems> map = this.inputDetectorMap;
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        LetterboxInputController$$ExternalSyntheticLambda1 letterboxInputController$$ExternalSyntheticLambda1 = new LetterboxInputController$$ExternalSyntheticLambda1();
        letterboxInputController$$ExternalSyntheticLambda1.f$0 = transaction;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, letterboxInputController$$ExternalSyntheticLambda1, null, 4, null);
        map.remove(Integer.valueOf(letterboxKey.getTaskId()));
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, ": %s"), new Object[]{this.inputDetectorMap.keySet()});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, LetterboxInputItems> map = this.inputDetectorMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        LetterboxInputController$$ExternalSyntheticLambda0 letterboxInputController$$ExternalSyntheticLambda0 = new LetterboxInputController$$ExternalSyntheticLambda0();
        letterboxInputController$$ExternalSyntheticLambda0.f$0 = transaction;
        letterboxInputController$$ExternalSyntheticLambda0.f$1 = rect;
        letterboxInputController$$ExternalSyntheticLambda0.f$2 = rect2;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, letterboxInputController$$ExternalSyntheticLambda0, null, 4, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        Map<Integer, LetterboxInputItems> map = this.inputDetectorMap;
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        LetterboxInputController$$ExternalSyntheticLambda3 letterboxInputController$$ExternalSyntheticLambda3 = new LetterboxInputController$$ExternalSyntheticLambda3();
        letterboxInputController$$ExternalSyntheticLambda3.f$0 = transaction;
        letterboxInputController$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, letterboxInputController$$ExternalSyntheticLambda3, null, 4, null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getTAG$annotations() {
        }

        private Companion() {
        }
    }
}

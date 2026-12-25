package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.compatui.letterbox.LetterboxUtils;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class SingleSurfaceLetterboxController implements LetterboxController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SingleSurfaceLetterboxController";
    private final LetterboxSurfaceBuilder letterboxBuilder;
    private final Map<Integer, SurfaceControl> letterboxMap = new LinkedHashMap();

    public SingleSurfaceLetterboxController(LetterboxSurfaceBuilder letterboxSurfaceBuilder) {
        this.letterboxBuilder = letterboxSurfaceBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLetterboxSurface$lambda$0(SingleSurfaceLetterboxController singleSurfaceLetterboxController, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, LetterboxKey letterboxKey, int i, Map map) {
        map.put(Integer.valueOf(i), LetterboxSurfaceBuilder.createSurface$default(singleSurfaceLetterboxController.letterboxBuilder, transaction, surfaceControl, "ShellLetterboxSurface-" + letterboxKey, "LetterboxController-createLetterboxSurface", null, 16, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit destroyLetterboxSurface$lambda$2(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        transaction.remove(surfaceControl);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceBounds$lambda$6(SurfaceControl.Transaction transaction, Rect rect, SurfaceControl surfaceControl) {
        LetterboxUtils.Transactions.INSTANCE.moveAndCrop(transaction, surfaceControl, rect);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceVisibility$lambda$4(SurfaceControl.Transaction transaction, boolean z, SurfaceControl surfaceControl) {
        transaction.setVisibility(surfaceControl, z);
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void createLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, SurfaceControl> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        SingleSurfaceLetterboxController$$ExternalSyntheticLambda0 singleSurfaceLetterboxController$$ExternalSyntheticLambda0 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda0();
        singleSurfaceLetterboxController$$ExternalSyntheticLambda0.f$0 = this;
        singleSurfaceLetterboxController$$ExternalSyntheticLambda0.f$1 = transaction;
        singleSurfaceLetterboxController$$ExternalSyntheticLambda0.f$2 = surfaceControl;
        singleSurfaceLetterboxController$$ExternalSyntheticLambda0.f$3 = letterboxKey;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, null, singleSurfaceLetterboxController$$ExternalSyntheticLambda0, 2, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, SurfaceControl> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        SingleSurfaceLetterboxController$$ExternalSyntheticLambda2 singleSurfaceLetterboxController$$ExternalSyntheticLambda2 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda2();
        singleSurfaceLetterboxController$$ExternalSyntheticLambda2.f$0 = transaction;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, singleSurfaceLetterboxController$$ExternalSyntheticLambda2, null, 4, null);
        this.letterboxMap.remove(Integer.valueOf(letterboxKey.getTaskId()));
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, ": %s"), new Object[]{this.letterboxMap.keySet()});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, SurfaceControl> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        SingleSurfaceLetterboxController$$ExternalSyntheticLambda1 singleSurfaceLetterboxController$$ExternalSyntheticLambda1 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda1();
        singleSurfaceLetterboxController$$ExternalSyntheticLambda1.f$0 = transaction;
        singleSurfaceLetterboxController$$ExternalSyntheticLambda1.f$1 = rect;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, singleSurfaceLetterboxController$$ExternalSyntheticLambda1, null, 4, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, SurfaceControl> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        SingleSurfaceLetterboxController$$ExternalSyntheticLambda3 singleSurfaceLetterboxController$$ExternalSyntheticLambda3 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda3();
        singleSurfaceLetterboxController$$ExternalSyntheticLambda3.f$0 = transaction;
        singleSurfaceLetterboxController$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, singleSurfaceLetterboxController$$ExternalSyntheticLambda3, null, 4, null);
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

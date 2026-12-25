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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class MultiSurfaceLetterboxController implements LetterboxController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "MultiSurfaceLetterboxController";
    private final LetterboxSurfaceBuilder letterboxBuilder;
    private final Map<Integer, LetterboxSurfaces> letterboxMap = new LinkedHashMap();

    public MultiSurfaceLetterboxController(LetterboxSurfaceBuilder letterboxSurfaceBuilder) {
        this.letterboxBuilder = letterboxSurfaceBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl createLetterboxSurface$lambda$0(MultiSurfaceLetterboxController multiSurfaceLetterboxController, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, LetterboxKey letterboxKey, String str) {
        return LetterboxSurfaceBuilder.createSurface$default(multiSurfaceLetterboxController.letterboxBuilder, transaction, surfaceControl, "ShellLetterboxSurface-" + letterboxKey + "-" + str, "MultiSurfaceLetterboxController#createLetterboxSurface", null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLetterboxSurface$lambda$1(Function1 function1, int i, Map map) {
        map.put(Integer.valueOf(i), new LetterboxSurfaces((SurfaceControl) function1.invoke("Left"), (SurfaceControl) function1.invoke("Top"), (SurfaceControl) function1.invoke("Right"), (SurfaceControl) function1.invoke("Bottom")));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit destroyLetterboxSurface$lambda$3(MultiSurfaceLetterboxController multiSurfaceLetterboxController, SurfaceControl.Transaction transaction, LetterboxSurfaces letterboxSurfaces) {
        Iterator<SurfaceControl> it = letterboxSurfaces.iterator();
        while (it.hasNext()) {
            multiSurfaceLetterboxController.remove(it.next(), transaction);
        }
        return Unit.INSTANCE;
    }

    private final SurfaceControl.Transaction remove(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        if (surfaceControl != null) {
            return transaction.remove(surfaceControl);
        }
        return null;
    }

    private final SurfaceControl.Transaction setVisibility(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, boolean z) {
        if (surfaceControl != null) {
            return transaction.setVisibility(surfaceControl, z);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceBounds$lambda$6(MultiSurfaceLetterboxController multiSurfaceLetterboxController, SurfaceControl.Transaction transaction, Rect rect, Rect rect2, LetterboxSurfaces letterboxSurfaces) {
        multiSurfaceLetterboxController.updateSurfacesBounds(letterboxSurfaces, transaction, rect, rect2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceVisibility$lambda$5(MultiSurfaceLetterboxController multiSurfaceLetterboxController, SurfaceControl.Transaction transaction, boolean z, LetterboxSurfaces letterboxSurfaces) {
        Iterator<SurfaceControl> it = letterboxSurfaces.iterator();
        while (it.hasNext()) {
            multiSurfaceLetterboxController.setVisibility(it.next(), transaction, z);
        }
        return Unit.INSTANCE;
    }

    private final void updateSurfacesBounds(LetterboxSurfaces letterboxSurfaces, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        SurfaceControl leftSurface = letterboxSurfaces.getLeftSurface();
        if (leftSurface != null) {
            LetterboxUtils.Transactions.INSTANCE.moveAndCrop(transaction, leftSurface, new Rect(rect.left, rect.top, rect2.left, rect.bottom));
        }
        SurfaceControl rightSurface = letterboxSurfaces.getRightSurface();
        if (rightSurface != null) {
            LetterboxUtils.Transactions.INSTANCE.moveAndCrop(transaction, rightSurface, new Rect(rect2.right, rect.top, rect.right, rect.bottom));
        }
        SurfaceControl topSurface = letterboxSurfaces.getTopSurface();
        if (topSurface != null) {
            LetterboxUtils.Transactions.INSTANCE.moveAndCrop(transaction, topSurface, new Rect(rect.left, rect.top, rect.right, rect2.top));
        }
        SurfaceControl bottomSurface = letterboxSurfaces.getBottomSurface();
        if (bottomSurface != null) {
            LetterboxUtils.Transactions.INSTANCE.moveAndCrop(transaction, bottomSurface, new Rect(rect.left, rect2.bottom, rect.right, rect.bottom));
        }
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void createLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken) {
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda1 multiSurfaceLetterboxController$$ExternalSyntheticLambda1 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda1(0);
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$0 = this;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$1 = transaction;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$2 = surfaceControl;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$3 = letterboxKey;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, LetterboxSurfaces> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda2 multiSurfaceLetterboxController$$ExternalSyntheticLambda2 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda2();
        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$0 = multiSurfaceLetterboxController$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, null, multiSurfaceLetterboxController$$ExternalSyntheticLambda2, 2, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, LetterboxSurfaces> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda3 multiSurfaceLetterboxController$$ExternalSyntheticLambda3 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda3();
        multiSurfaceLetterboxController$$ExternalSyntheticLambda3.f$0 = this;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda3.f$1 = transaction;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, multiSurfaceLetterboxController$$ExternalSyntheticLambda3, null, 4, null);
        this.letterboxMap.remove(Integer.valueOf(letterboxKey.getTaskId()));
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, ": %s"), new Object[]{this.letterboxMap.keySet()});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, LetterboxSurfaces> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda1 multiSurfaceLetterboxController$$ExternalSyntheticLambda1 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda1(1);
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$0 = this;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$1 = transaction;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$2 = rect;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda1.f$3 = rect2;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, multiSurfaceLetterboxController$$ExternalSyntheticLambda1, null, 4, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, LetterboxSurfaces> map = this.letterboxMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        MultiSurfaceLetterboxController$$ExternalSyntheticLambda0 multiSurfaceLetterboxController$$ExternalSyntheticLambda0 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda0();
        multiSurfaceLetterboxController$$ExternalSyntheticLambda0.f$0 = this;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda0.f$1 = transaction;
        multiSurfaceLetterboxController$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, multiSurfaceLetterboxController$$ExternalSyntheticLambda0, null, 4, null);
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

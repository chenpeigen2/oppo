package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.letterbox.LetterboxController;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;
import com.android.wm.shell.compatui.letterbox.LetterboxUtils;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoState;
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
public final class RoundedCornersLetterboxController implements LetterboxController {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "RoundedCornersLetterboxController";
    private final ShellExecutor animExecutor;
    private final Map<Integer, RoundedCornersSurface> roundedCornersMap = new LinkedHashMap();
    private final RoundedCornersSurfaceBuilder roundedCornersSurfaceBuilder;
    private final LetterboxTaskInfoRepository taskRepository;

    public RoundedCornersLetterboxController(@ShellMainThread ShellExecutor shellExecutor, RoundedCornersSurfaceBuilder roundedCornersSurfaceBuilder, LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        this.animExecutor = shellExecutor;
        this.roundedCornersSurfaceBuilder = roundedCornersSurfaceBuilder;
        this.taskRepository = letterboxTaskInfoRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLetterboxSurface$lambda$1(RoundedCornersLetterboxController roundedCornersLetterboxController, LetterboxKey letterboxKey, SurfaceControl surfaceControl, int i, Map map) {
        LetterboxTaskInfoState letterboxTaskInfoStateFind = roundedCornersLetterboxController.taskRepository.find(letterboxKey.getTaskId());
        if (letterboxTaskInfoStateFind != null) {
            map.put(Integer.valueOf(i), roundedCornersLetterboxController.roundedCornersSurfaceBuilder.create(letterboxTaskInfoStateFind.getConfiguration(), surfaceControl));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit destroyLetterboxSurface$lambda$2(RoundedCornersSurface roundedCornersSurface) {
        roundedCornersSurface.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceBounds$lambda$4(Rect rect, RoundedCornersSurface roundedCornersSurface) {
        roundedCornersSurface.updateSurfaceBounds(rect);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateLetterboxSurfaceVisibility$lambda$3(RoundedCornersLetterboxController roundedCornersLetterboxController, boolean z, RoundedCornersSurface roundedCornersSurface) {
        roundedCornersSurface.setCornersVisibility(roundedCornersLetterboxController.animExecutor, z, true);
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void createLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, RoundedCornersSurface> map = this.roundedCornersMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        RoundedCornersLetterboxController$$ExternalSyntheticLambda3 roundedCornersLetterboxController$$ExternalSyntheticLambda3 = new RoundedCornersLetterboxController$$ExternalSyntheticLambda3();
        roundedCornersLetterboxController$$ExternalSyntheticLambda3.f$0 = this;
        roundedCornersLetterboxController$$ExternalSyntheticLambda3.f$1 = letterboxKey;
        roundedCornersLetterboxController$$ExternalSyntheticLambda3.f$2 = surfaceControl;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, null, roundedCornersLetterboxController$$ExternalSyntheticLambda3, 2, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        LetterboxUtils.Maps.runOnItem$default(LetterboxUtils.Maps.INSTANCE, this.roundedCornersMap, Integer.valueOf(letterboxKey.getTaskId()), new RoundedCornersLetterboxController$$ExternalSyntheticLambda1(), null, 4, null);
        this.roundedCornersMap.remove(Integer.valueOf(letterboxKey.getTaskId()));
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, ": %s"), new Object[]{this.roundedCornersMap});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, RoundedCornersSurface> map = this.roundedCornersMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        RoundedCornersLetterboxController$$ExternalSyntheticLambda0 roundedCornersLetterboxController$$ExternalSyntheticLambda0 = new RoundedCornersLetterboxController$$ExternalSyntheticLambda0();
        roundedCornersLetterboxController$$ExternalSyntheticLambda0.f$0 = rect2;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, roundedCornersLetterboxController$$ExternalSyntheticLambda0, null, 4, null);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        LetterboxUtils.Maps maps = LetterboxUtils.Maps.INSTANCE;
        Map<Integer, RoundedCornersSurface> map = this.roundedCornersMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.getTaskId());
        RoundedCornersLetterboxController$$ExternalSyntheticLambda2 roundedCornersLetterboxController$$ExternalSyntheticLambda2 = new RoundedCornersLetterboxController$$ExternalSyntheticLambda2();
        roundedCornersLetterboxController$$ExternalSyntheticLambda2.f$0 = this;
        roundedCornersLetterboxController$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils.Maps.runOnItem$default(maps, map, numValueOf, roundedCornersLetterboxController$$ExternalSyntheticLambda2, null, 4, null);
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

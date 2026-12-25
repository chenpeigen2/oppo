package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import com.android.wm.shell.compatui.letterbox.LetterboxControllerStrategy;
import com.android.wm.shell.compatui.letterbox.roundedcorners.RoundedCornersLetterboxController;
import com.android.wm.shell.dagger.WMSingleton;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class MixedLetterboxController implements LetterboxController {
    private final /* synthetic */ LetterboxController $$delegate_0;
    private final LetterboxControllerStrategy controllerStrategy;
    private final LetterboxInputController inputController;
    private final LetterboxConfiguration letterboxConfiguration;
    private final MultiSurfaceLetterboxController multipleSurfaceController;
    private final RoundedCornersLetterboxController roundedCornersController;
    private final SingleSurfaceLetterboxController singleSurfaceController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LetterboxControllerStrategy.LetterboxMode.values().length];
            try {
                iArr[LetterboxControllerStrategy.LetterboxMode.SINGLE_SURFACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LetterboxControllerStrategy.LetterboxMode.MULTIPLE_SURFACES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MixedLetterboxController(LetterboxConfiguration letterboxConfiguration, SingleSurfaceLetterboxController singleSurfaceLetterboxController, MultiSurfaceLetterboxController multiSurfaceLetterboxController, LetterboxControllerStrategy letterboxControllerStrategy, LetterboxInputController letterboxInputController, RoundedCornersLetterboxController roundedCornersLetterboxController) {
        this.$$delegate_0 = LetterboxUtilsKt.append(LetterboxUtilsKt.append(LetterboxUtilsKt.append(singleSurfaceLetterboxController, multiSurfaceLetterboxController), letterboxInputController), roundedCornersLetterboxController);
        this.letterboxConfiguration = letterboxConfiguration;
        this.singleSurfaceController = singleSurfaceLetterboxController;
        this.multipleSurfaceController = multiSurfaceLetterboxController;
        this.controllerStrategy = letterboxControllerStrategy;
        this.inputController = letterboxInputController;
        this.roundedCornersController = roundedCornersLetterboxController;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void createLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.controllerStrategy.getLetterboxImplementationMode().ordinal()];
        if (i == 1) {
            this.multipleSurfaceController.destroyLetterboxSurface(letterboxKey, transaction);
            this.singleSurfaceController.createLetterboxSurface(letterboxKey, transaction, surfaceControl, windowContainerToken);
        } else if (i != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        } else {
            this.singleSurfaceController.destroyLetterboxSurface(letterboxKey, transaction);
            this.multipleSurfaceController.createLetterboxSurface(letterboxKey, transaction, surfaceControl, windowContainerToken);
        }
        boolean zShouldSupportInputSurface = this.controllerStrategy.shouldSupportInputSurface();
        LetterboxInputController letterboxInputController = this.inputController;
        if (zShouldSupportInputSurface) {
            letterboxInputController.createLetterboxSurface(letterboxKey, transaction, surfaceControl, windowContainerToken);
        } else {
            letterboxInputController.destroyLetterboxSurface(letterboxKey, transaction);
        }
        boolean zShouldSupportShellRoundedCorners = this.controllerStrategy.shouldSupportShellRoundedCorners();
        RoundedCornersLetterboxController roundedCornersLetterboxController = this.roundedCornersController;
        if (zShouldSupportShellRoundedCorners) {
            roundedCornersLetterboxController.createLetterboxSurface(letterboxKey, transaction, surfaceControl, windowContainerToken);
        } else {
            roundedCornersLetterboxController.destroyLetterboxSurface(letterboxKey, transaction);
        }
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        this.$$delegate_0.destroyLetterboxSurface(letterboxKey, transaction);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void dump() {
        this.$$delegate_0.dump();
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        this.$$delegate_0.updateLetterboxSurfaceBounds(letterboxKey, transaction, rect, rect2);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        this.$$delegate_0.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
    }
}

package com.android.systemui.statusbar;

import android.content.Context;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenShadeKeyguardTransitionController extends AbstractLockscreenShadeTransitionController {
    public float alpha;
    public float alphaProgress;
    public int alphaTransitionDistance;
    private final CoroutineScope backgroundScope;
    private final MediaHierarchyManager mediaHierarchyManager;
    private final ShadeLockscreenInteractor shadeLockscreenInteractor;
    public float statusBarAlpha;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        LockscreenShadeKeyguardTransitionController create(ShadeLockscreenInteractor shadeLockscreenInteractor);
    }

    public LockscreenShadeKeyguardTransitionController(MediaHierarchyManager mediaHierarchyManager, ShadeLockscreenInteractor shadeLockscreenInteractor, Context context, ConfigurationController configurationController, DumpManager dumpManager, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, CoroutineScope coroutineScope) {
        super(context, configurationController, dumpManager, splitShadeStateController, shadeModeInteractor, coroutineScope);
        this.mediaHierarchyManager = mediaHierarchyManager;
        this.shadeLockscreenInteractor = shadeLockscreenInteractor;
        this.backgroundScope = coroutineScope;
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public void dump(IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.println("LockscreenShadeKeyguardTransitionController:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("Resources:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("alphaTransitionDistance: " + this.alphaTransitionDistance);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println("State:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("dragDownAmount: " + getDragDownAmount());
        indentingPrintWriter.println("alpha: " + this.alpha);
        indentingPrintWriter.println("alphaProgress: " + this.alphaProgress);
        indentingPrintWriter.println("statusBarAlpha: " + this.statusBarAlpha);
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void onDragDownAmountChanged(float f) {
        if (this.shadeLockscreenInteractor.enableKeyguardClockDragAnim()) {
            this.shadeLockscreenInteractor.setEmptyDragAmount(f);
            return;
        }
        float fSaturate = MathUtils.saturate(f / this.alphaTransitionDistance);
        this.alphaProgress = fSaturate;
        this.alpha = 1.0f - fSaturate;
        float f2 = getUseSplitShade() ? this.alpha : -1.0f;
        this.statusBarAlpha = f2;
        this.shadeLockscreenInteractor.setKeyguardStatusBarAlpha(f2);
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void updateResources() {
        this.alphaTransitionDistance = getContext().getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_npvc_keyguard_content_alpha_transition_distance);
    }
}

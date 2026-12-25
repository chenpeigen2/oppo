package com.oplus.systemui.qs.anim;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.qs.OplusQSTransitionAnimatorController;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSDialogTransitionAnimatorController extends OplusQSTransitionAnimatorController {
    private final CoroutineScope scope;
    private final ShadeInteractor shadeInteractor;
    private final View view;

    public OplusQSDialogTransitionAnimatorController(View view, ShadeControllerImpl shadeControllerImpl, boolean z, ShadeInteractor shadeInteractor, CoroutineScope coroutineScope) {
        super(view, z, shadeControllerImpl, shadeInteractor, coroutineScope, 32);
        this.view = view;
        this.shadeInteractor = shadeInteractor;
        this.scope = coroutineScope;
    }

    @Override // com.android.systemui.qs.OplusQSTransitionAnimatorController
    public Drawable createAnimatorBackground() {
        Drawable drawableNewDrawable;
        Drawable.ConstantState constantState = this.view.getBackground().getConstantState();
        if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null) {
            return null;
        }
        return drawableNewDrawable.mutate();
    }

    @Override // com.android.systemui.qs.OplusQSTransitionAnimatorController
    public Drawable getOriginBackground() {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable background = this.view.getBackground();
        if (background == null || (constantState = background.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null) {
            return null;
        }
        return drawableNewDrawable.mutate();
    }
}

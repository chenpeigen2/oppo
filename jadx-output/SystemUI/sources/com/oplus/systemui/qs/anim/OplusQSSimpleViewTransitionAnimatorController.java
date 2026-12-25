package com.oplus.systemui.qs.anim;

import android.util.Log;
import android.view.View;
import android.view.ViewRootImpl;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.qs.OplusQSTileAnimatorUtils;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.oplus.systemui.qs.anim.OplusQSSimpleViewTransitionAnimatorController$createController$1;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSSimpleViewTransitionAnimatorController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSSimpleViewTransitionAnimatorController";
    private final CoroutineScope scope;
    private final ShadeControllerImpl shadeControllerImpl;
    private final ShadeInteractor shadeInteractor;
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ OplusQSSimpleViewTransitionAnimatorController(View view, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor, int i) {
        this(view, (i & 2) != 0 ? null : shadeControllerImpl, (i & 4) != 0 ? null : shadeInteractor, (CoroutineScope) null);
    }

    public final ActivityTransitionAnimator.Controller getActivityTransitionAnimator() {
        View view = this.view;
        OplusQSSimpleViewTransitionAnimatorController$createController$1 oplusQSSimpleViewTransitionAnimatorController$createController$1 = new OplusQSSimpleViewTransitionAnimatorController$createController$1();
        oplusQSSimpleViewTransitionAnimatorController$createController$1.$this_createController = view;
        oplusQSSimpleViewTransitionAnimatorController$createController$1.this$0 = this;
        float cornerRadius = OplusQSTileAnimatorUtils.getCornerRadius(view.getContext(), 16.0f);
        oplusQSSimpleViewTransitionAnimatorController$createController$1.cornerRadiusPx = cornerRadius;
        CoroutineScope coroutineScope = this.scope;
        oplusQSSimpleViewTransitionAnimatorController$createController$1.launchJob = coroutineScope != null ? BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new OplusQSSimpleViewTransitionAnimatorController$createController$1.AnonymousClass1(this, oplusQSSimpleViewTransitionAnimatorController$createController$1, null), 2) : null;
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        oplusQSSimpleViewTransitionAnimatorController$createController$1.setShadeSurfaceControl(viewRootImpl != null ? viewRootImpl.getSurfaceControl() : null);
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
            VarHandle.storeStoreFence();
            return oplusQSSimpleViewTransitionAnimatorController$createController$1;
        }
        Log.d("SystemUi--QuickSettings", "OplusQSSimpleViewTransitionAnimatorController-->".concat("createController view=" + OplusQSSimpleViewTransitionAnimatorController$createController$1.class.getSimpleName() + ", cornerRadius=" + cornerRadius));
        VarHandle.storeStoreFence();
        return oplusQSSimpleViewTransitionAnimatorController$createController$1;
    }

    public OplusQSSimpleViewTransitionAnimatorController(View view, ShadeControllerImpl shadeControllerImpl) {
        this(view, shadeControllerImpl, (ShadeInteractor) null, 12);
    }

    public OplusQSSimpleViewTransitionAnimatorController(View view, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor) {
        this(view, shadeControllerImpl, shadeInteractor, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusQSSimpleViewTransitionAnimatorController(View view) {
        this(view, (ShadeControllerImpl) null, (ShadeInteractor) (0 == true ? 1 : 0), 14);
    }

    public OplusQSSimpleViewTransitionAnimatorController(View view, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor, CoroutineScope coroutineScope) {
        this.view = view;
        this.shadeControllerImpl = shadeControllerImpl;
        this.shadeInteractor = shadeInteractor;
        this.scope = coroutineScope;
    }
}

package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ScrimManager {
    public final ScrimController mBouncerScrimController;
    public final ScrimController mBouncerlessScrimController;
    public final HashSet mCallbacks;
    public ScrimController mCurrentController;
    public final Executor mExecutor;
    public final AnonymousClass1 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final int mTouchSurface;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.touch.scrim.ScrimManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ ScrimManager this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            Executor executor = this.this$0.mExecutor;
            ScrimManager$1$$ExternalSyntheticLambda0 scrimManager$1$$ExternalSyntheticLambda0 = new ScrimManager$1$$ExternalSyntheticLambda0();
            scrimManager$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(scrimManager$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    public ScrimManager(Executor executor, ScrimController scrimController, ScrimController scrimController2, int i, KeyguardStateController keyguardStateController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass1;
        this.mExecutor = executor;
        this.mCallbacks = new HashSet();
        this.mBouncerlessScrimController = scrimController2;
        this.mBouncerScrimController = scrimController;
        this.mKeyguardStateController = keyguardStateController;
        this.mTouchSurface = i;
    }

    public final void updateController() {
        ScrimController scrimController = this.mCurrentController;
        ScrimController scrimController2 = (this.mTouchSurface == 0 || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mCanDismissLockScreen) ? this.mBouncerlessScrimController : this.mBouncerScrimController;
        this.mCurrentController = scrimController2;
        if (scrimController == scrimController2) {
            return;
        }
        HashSet hashSet = this.mCallbacks;
        ScrimManager$$ExternalSyntheticLambda1 scrimManager$$ExternalSyntheticLambda1 = new ScrimManager$$ExternalSyntheticLambda1();
        scrimManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        hashSet.forEach(scrimManager$$ExternalSyntheticLambda1);
    }
}

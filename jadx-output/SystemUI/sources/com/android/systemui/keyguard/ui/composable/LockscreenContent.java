package com.android.systemui.keyguard.ui.composable;

import android.view.View;
import androidx.compose.runtime.MutableFloatState;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenElements;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenBehindScrimViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenFrontScrimViewModel;
import com.android.systemui.keyguard.ui.viewmodel.ViewStateAccessor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.DisposableHandle;
import platform.test.motion.compose.values.MotionTestValueKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenContent {
    private final KeyguardClockInteractor clockInteractor;
    private final InteractionJankMonitor interactionJankMonitor;
    private final LockscreenBehindScrimViewModel.Factory lockscreenBehindScrimViewModelFactory;
    private final LockscreenElements lockscreenElements;
    private final LockscreenFrontScrimViewModel.Factory lockscreenFrontScrimViewModelFactory;
    private final LockscreenContentViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LockscreenContentMotionTestKeys {
        public static final LockscreenContentMotionTestKeys INSTANCE = new LockscreenContentMotionTestKeys();
        private static final MotionTestValueKey Alpha = new MotionTestValueKey("lockscreenContentAlpha");

        private LockscreenContentMotionTestKeys() {
        }

        public final MotionTestValueKey getAlpha() {
            return Alpha;
        }
    }

    public static LockscreenContent$Content$lambda$21$lambda$20$$inlined$onDispose$1 $r8$lambda$XqbWaf9S0XiK5MPxokqho40ja4s(LockscreenContent lockscreenContent, View view) {
        DisposableHandle disposableHandleBind = lockscreenContent.clockInteractor.getClockEventController().bind(view);
        LockscreenContent$Content$lambda$21$lambda$20$$inlined$onDispose$1 lockscreenContent$Content$lambda$21$lambda$20$$inlined$onDispose$1 = new LockscreenContent$Content$lambda$21$lambda$20$$inlined$onDispose$1();
        lockscreenContent$Content$lambda$21$lambda$20$$inlined$onDispose$1.$handle$inlined = disposableHandleBind;
        VarHandle.storeStoreFence();
        return lockscreenContent$Content$lambda$21$lambda$20$$inlined$onDispose$1;
    }

    /* renamed from: $r8$lambda$eWsDzDZ-l8mZPw_Ev1djnNHcatU, reason: not valid java name */
    public static LockscreenContentViewModel m6030$r8$lambda$eWsDzDZl8mZPw_Ev1djnNHcatU(LockscreenContent lockscreenContent, View view, MutableFloatState mutableFloatState) {
        LockscreenContentViewModel.Factory factory = lockscreenContent.viewModelFactory;
        KeyguardTransitionAnimationCallbackImpl keyguardTransitionAnimationCallbackImpl = new KeyguardTransitionAnimationCallbackImpl(view, lockscreenContent.interactionJankMonitor, lockscreenContent.clockInteractor);
        LockscreenContent$$ExternalSyntheticLambda7 lockscreenContent$$ExternalSyntheticLambda7 = new LockscreenContent$$ExternalSyntheticLambda7(0);
        lockscreenContent$$ExternalSyntheticLambda7.f$0 = mutableFloatState;
        VarHandle.storeStoreFence();
        return factory.create(keyguardTransitionAnimationCallbackImpl, new ViewStateAccessor(lockscreenContent$$ExternalSyntheticLambda7));
    }

    public LockscreenContent(LockscreenContentViewModel.Factory factory, LockscreenFrontScrimViewModel.Factory factory2, LockscreenBehindScrimViewModel.Factory factory3, LockscreenElements lockscreenElements, KeyguardClockInteractor keyguardClockInteractor, InteractionJankMonitor interactionJankMonitor) {
        this.viewModelFactory = factory;
        this.lockscreenFrontScrimViewModelFactory = factory2;
        this.lockscreenBehindScrimViewModelFactory = factory3;
        this.lockscreenElements = lockscreenElements;
        this.clockInteractor = keyguardClockInteractor;
        this.interactionJankMonitor = interactionJankMonitor;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Content(com.android.compose.animation.scene.ContentScope r29, androidx.compose.ui.Modifier r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.LockscreenContent.Content(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}

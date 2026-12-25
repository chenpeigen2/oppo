package com.oplus.systemui.notification.lockscreen.seedling;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.anim.AnimListener;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl;
import com.oplus.systemui.statusbar.notification.customcard.guidetips.CustomCardGuideTipsViewController;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenSeedingInteractor {
    public static final Companion Companion = new Companion();
    private static final String KEY_IMMERSIVE_CARD_TYPE = "immersiveCardType";
    private static final String TAG = "LockScreenSeedingInteractor";
    private final CustomCardGuideTipsViewController guideTipsController;
    private final CoroutineScope mainScope;
    private final Lazy notificationCapsuleContainerController;
    private final SeedlingPluginManager seedlingPluginManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        public static void onMethodState(CustomRowEntry customRowEntry, boolean z, int i, int i2, int i3, int i4, boolean z2) {
            SeedlingPlugin.ChangeListener changeListener;
            String str = i != 1 ? i != 2 ? i != 3 ? "unknown" : "onChangeEnd" : "onChangeStart" : "onPreChange";
            ILockScreenExtStateController.Companion.getClass();
            int i5 = i2 == 3 ? 0 : i2;
            int i6 = i3 != 3 ? i3 : 0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("onMethodState(isBG=", i2, "):", "(", z);
                RectList$$ExternalSyntheticOutline0.m(i5, i3, ")->", "(", sbM);
                ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i6, ") animate = ", " ,type = ", sbM, z2);
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "LockScreenSeedingInteractor-->", "SystemUi--Notification", sbM);
            }
            Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m("method", "immersiveStateChange");
            bundleM.putInt("cardSize", z ? 3 : 1);
            bundleM.putInt("fromState", i5);
            bundleM.putInt("toState", i6);
            bundleM.putInt("reason", i4);
            bundleM.putBoolean("animate", z2);
            if (i == 1) {
                changeListener = customRowEntry instanceof SeedlingPlugin.ChangeListener ? (SeedlingPlugin.ChangeListener) customRowEntry : null;
                if (changeListener != null) {
                    changeListener.onPreChange(bundleM);
                    return;
                }
                return;
            }
            if (i == 2) {
                changeListener = customRowEntry instanceof SeedlingPlugin.ChangeListener ? (SeedlingPlugin.ChangeListener) customRowEntry : null;
                if (changeListener != null) {
                    changeListener.onChangeStart(bundleM);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            changeListener = customRowEntry instanceof SeedlingPlugin.ChangeListener ? (SeedlingPlugin.ChangeListener) customRowEntry : null;
            if (changeListener != null) {
                changeListener.onChangeEnd(bundleM);
            }
        }

        public final int getBgType(CustomRowEntry customRowEntry) {
            return customRowEntry.getExtras().getInt("immersiveCardType", -1);
        }

        public final SpringAnimWrapper getImmersiverBgAnimator(CustomRowEntry customRowEntry, int i, int i2, int i3, Rect rect, Rect rect2) {
            Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(1, "animType");
            ILockScreenExtStateController.Companion.getClass();
            bundleM.putInt("fromState", i2 == 3 ? 0 : i2);
            bundleM.putInt("toState", i3 != 3 ? i3 : 0);
            bundleM.putInt("cardSize", i);
            if (rect != null) {
                bundleM.putParcelable("cardBounds", rect);
            }
            if (rect2 != null) {
                bundleM.putParcelable("capsuleBounds", rect2);
            }
            SpringAnimWrapper springAnimator = customRowEntry.getSpringAnimator(bundleM);
            if (springAnimator == null) {
                LogUtil.e$default(LogUtil.TAG_NOTIFICATION, LockScreenSeedingInteractor.TAG, "getImmersiverAnimator is empty", null, 8);
                return new FakeAnimator();
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getImmersiverAnimator(", i, i2, ") ", "->");
                sbM.append(i3);
                sbM.append(",size = ");
                sbM.append(springAnimator);
                sbM.append(",capsuleBounds = ");
                sbM.append(rect2);
                sbM.append(",stackBounds = ");
                sbM.append(rect);
                Log.d("SystemUi--Notification", "LockScreenSeedingInteractor-->".concat(sbM.toString()));
            }
            return springAnimator;
        }

        public final void hideSurface(CustomRowEntry customRowEntry) {
            Bundle bundle = new Bundle();
            bundle.putString("method", "hideSurface");
            customRowEntry.updateBundle(bundle);
        }

        public final void onChangeEnd(CustomRowEntry customRowEntry, boolean z, int i, int i2, int i3, boolean z2) {
            onMethodState(customRowEntry, z, 3, i, i2, i3, z2);
        }

        public final void onChangeStart(CustomRowEntry customRowEntry, boolean z, int i, int i2, int i3, boolean z2) {
            onMethodState(customRowEntry, z, 2, i, i2, i3, z2);
        }

        public final void onPreChange(CustomRowEntry customRowEntry, boolean z, int i, int i2, int i3, boolean z2) {
            onMethodState(customRowEntry, z, 1, i, i2, i3, z2);
        }

        public final void updateContentRectForBg(CustomRowEntry customRowEntry, Rect rect) {
            Bundle bundle = new Bundle();
            bundle.putString("method", "updateContentRect");
            bundle.putParcelable("rect", rect);
            customRowEntry.updateBundle(bundle);
        }

        public final void updateSurfaceViewAlpha(CustomRowEntry customRowEntry, float f) {
            Bundle bundle = new Bundle();
            bundle.putString("method", "updateSurfaceViewAlpha");
            bundle.putFloat("alpha", f);
            customRowEntry.updateBundle(bundle);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class FakeAnimator extends AnimatorListenerAdapter implements SpringAnimWrapper {
        public static final Companion Companion = new Companion();
        private final HashSet<AnimListener> animListenerSet;
        public final ValueAnimator animator;
        public boolean isCancelled;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public FakeAnimator() {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(50L);
            valueAnimatorOfFloat.addListener(this);
            this.animator = valueAnimatorOfFloat;
            this.animListenerSet = new HashSet<>();
        }

        @Override // com.android.systemui.plugins.anim.SpringAnimWrapper
        public SpringAnimWrapper addListener(AnimListener animListener) {
            this.animListenerSet.add(animListener);
            return this;
        }

        @Override // com.android.systemui.plugins.anim.SpringAnimWrapper
        public final void cancel() {
            this.animator.cancel();
        }

        @Override // com.android.systemui.plugins.anim.SpringAnimWrapper
        public final boolean isRunning() {
            return this.animator.isRunning();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.isCancelled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Iterator<T> it = this.animListenerSet.iterator();
            while (it.hasNext()) {
                ((AnimListener) it.next()).onAnimationEnd(this, this.isCancelled, 1.0f, 0.0f);
            }
        }

        @Override // com.android.systemui.plugins.anim.SpringAnimWrapper
        public void removeListener(AnimListener animListener) {
            this.animListenerSet.remove(animListener);
        }

        @Override // com.android.systemui.plugins.anim.SpringAnimWrapper
        public final void start() {
            this.animator.start();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.seedling.LockScreenSeedingInteractor$start$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.notification.lockscreen.seedling.LockScreenSeedingInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final /* synthetic */ class C07681 implements FlowCollector, FunctionAdapter {
            public /* synthetic */ LockScreenSeedingInteractor $tmp0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.$tmp0.onColorChanged(((Boolean) obj).booleanValue());
                Unit unit = Unit.INSTANCE;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                return unit;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.$tmp0, LockScreenSeedingInteractor.class, "onColorChanged", "onColorChanged(Z)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LockScreenSeedingInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardLightColor = ((NotificationCapsuleContainerControllerImpl) LockScreenSeedingInteractor.this.notificationCapsuleContainerController.get()).isKeyguardLightColor();
                LockScreenSeedingInteractor lockScreenSeedingInteractor = LockScreenSeedingInteractor.this;
                C07681 c07681 = new C07681();
                c07681.$tmp0 = lockScreenSeedingInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsKeyguardLightColor.collect(c07681, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public LockScreenSeedingInteractor(CoroutineScope coroutineScope, SeedlingPluginManager seedlingPluginManager, Lazy lazy, CustomCardGuideTipsViewController customCardGuideTipsViewController) {
        this.mainScope = coroutineScope;
        this.seedlingPluginManager = seedlingPluginManager;
        this.notificationCapsuleContainerController = lazy;
        this.guideTipsController = customCardGuideTipsViewController;
    }

    public final void notifyColorChanged() {
        onColorChanged(((Boolean) ((NotificationCapsuleContainerControllerImpl) this.notificationCapsuleContainerController.get()).isKeyguardLightColor().getValue()).booleanValue());
    }

    public final void notifyExtAnimationStateChanged(boolean z) {
        SeedlingPlugin seedlingPlugin = this.seedlingPluginManager.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("notifyExtAnimationStateChanged:", "LockScreenSeedingInteractor-->", "SystemUi--Notification", z);
            }
            Bundle bundle = new Bundle();
            bundle.putString("method", "onLockNtfAnimationStateChanged");
            bundle.putBoolean("isAnimationRunning", z);
            seedlingPlugin.call(bundle);
        }
    }

    public final void notifyExtStateChanged(int i, String str, int i2, String str2) {
        SeedlingPlugin seedlingPlugin = this.seedlingPluginManager.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "LockScreenSeedingInteractor-->seedlingPlugin call onLockNtfModeChange");
            }
            Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m("method", "onLockNtfModeChanged");
            ILockScreenExtStateController.Companion.getClass();
            bundleM.putInt("lockNtfMode", i == 3 ? 0 : i);
            bundleM.putInt("reason", i2);
            bundleM.putString("from", str);
            bundleM.putStringArray("curItem", new String[]{str2});
            seedlingPlugin.call(bundleM);
        }
        this.guideTipsController.setImmersiveGuideTimes(i, str, i2, str2);
    }

    public final void notifyUnlockAnimationStarted(String str) {
        SeedlingPlugin seedlingPlugin = this.seedlingPluginManager.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "LockScreenSeedingInteractor-->seedlingPlugin call onUnlockAnimationStarted");
            }
            Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m("method", "onUnlockAnimationStarted");
            bundleM.putStringArray("curItem", new String[]{str});
            seedlingPlugin.call(bundleM);
        }
    }

    public final void onColorChanged(boolean z) {
        SeedlingPlugin seedlingPlugin = this.seedlingPluginManager.getSeedlingPlugin();
        if (seedlingPlugin != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "LockScreenSeedingInteractor-->seedlingPlugin call onLockCapsuleColorChanged");
            }
            Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m("method", "onLockCapsuleColorChanged");
            bundleM.putBoolean("lockCapsuleMode", !z);
            seedlingPlugin.call(bundleM);
        }
    }

    public final void start() {
        BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(null), 3);
    }
}

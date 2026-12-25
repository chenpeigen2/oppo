package com.oplus.systemui.plugins.qs.animator;

import android.view.Choreographer;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSPanelExpandFraction {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QSPanelExpandFraction";
    public static boolean screenShotClick;
    public boolean beingSkipToEnd;
    private final Lazy blurFractionAnimation$delegate;
    public float blurRawFraction;
    public float curCalcFinalPosition;
    private final Function0 defaultSettingEngine;
    private final Set<ElementVisibleChangeListener> elementVisibleChangeListeners;
    private final Lazy fractionAnimation$delegate;
    private final Set<ExpandedFractionChangeListener> fractionChangeListeners;
    public boolean isFirstElementVisible;
    public boolean isFixedElementVisible;
    public boolean isOnFling;
    public boolean isSecondElementVisible;
    public final float maxFastBlurResponse;
    public final float maxFastResponse;
    public boolean panelClosedOnDown;
    public float rawFraction;
    private final OplusSeparateQSPlugin.IStub stub;
    public boolean suppressBlurFractionNotify;
    public boolean toExpand;
    public float yVelocity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final float getRawHideResponse() {
            return getScreenShotClick() ? 0.2f : 0.3f;
        }

        public final boolean getScreenShotClick() {
            return QSPanelExpandFraction.screenShotClick;
        }

        public final void setScreenShotClick(boolean z) {
            QSPanelExpandFraction.screenShotClick = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ElementEndListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ElementVisibleChangeListener {
        void onFirstElementVisibleChanged(boolean z, boolean z2);

        void onFixedElementVisibleChanged(boolean z, boolean z2);

        void onSecondElementVisibleChanged(boolean z, boolean z2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ExpandedFractionChangeListener {
        void onBlurFractionChange(float f);

        void onBlurFractionEnd(boolean z);

        void onFractionChanged(float f);

        void onFractionEnd(boolean z);
    }

    public QSPanelExpandFraction(OplusSeparateQSPlugin.IStub iStub, Function0 function0) {
        this.stub = iStub;
        this.defaultSettingEngine = function0;
        QSPanelExpandFraction$$ExternalSyntheticLambda1 qSPanelExpandFraction$$ExternalSyntheticLambda1 = new QSPanelExpandFraction$$ExternalSyntheticLambda1(0);
        qSPanelExpandFraction$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.fractionAnimation$delegate = LazyKt__LazyJVMKt.lazy(qSPanelExpandFraction$$ExternalSyntheticLambda1);
        QSPanelExpandFraction$$ExternalSyntheticLambda1 qSPanelExpandFraction$$ExternalSyntheticLambda12 = new QSPanelExpandFraction$$ExternalSyntheticLambda1(1);
        qSPanelExpandFraction$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.blurFractionAnimation$delegate = LazyKt__LazyJVMKt.lazy(qSPanelExpandFraction$$ExternalSyntheticLambda12);
        this.panelClosedOnDown = true;
        this.elementVisibleChangeListeners = new LinkedHashSet();
        this.fractionChangeListeners = new LinkedHashSet();
        this.maxFastResponse = 0.35f;
        this.maxFastBlurResponse = 0.45f;
    }

    public static final void access$skipToEndForBlurAnimation(QSPanelExpandFraction qSPanelExpandFraction, boolean z) {
        if (!z) {
            qSPanelExpandFraction.setBlurRawFraction(0.0f);
        }
        if (qSPanelExpandFraction.getBlurFractionAnimation().mRunning && qSPanelExpandFraction.getBlurFractionAnimation().canSkipToEnd()) {
            qSPanelExpandFraction.getBlurFractionAnimation().skipToEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUISpringAnimation getBlurFractionAnimation() {
        return (COUISpringAnimation) this.blurFractionAnimation$delegate.getValue();
    }

    private final COUISpringAnimation getFractionAnimation() {
        return (COUISpringAnimation) this.fractionAnimation$delegate.getValue();
    }

    public static void resetTo(COUISpringAnimation cOUISpringAnimation, float f) {
        cOUISpringAnimation.setStartValue(f);
        cOUISpringAnimation.animateToFinalPosition(f);
        cOUISpringAnimation.skipToEnd();
        cOUISpringAnimation.doAnimationFrame((Choreographer.getInstance().getLastFrameTimeNanos() == Long.MIN_VALUE ? Choreographer.getInstance().getLastFrameTimeNanos() : System.nanoTime()) / 1000000);
        cOUISpringAnimation.doAnimationFrame(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBlurRawFraction(float f) {
        if (this.blurRawFraction == f) {
            return;
        }
        this.blurRawFraction = f;
        if (this.suppressBlurFractionNotify || getFractionAnimation().mRunning) {
            return;
        }
        synchronized (this.fractionChangeListeners) {
            Iterator<T> it = this.fractionChangeListeners.iterator();
            while (it.hasNext()) {
                ((ExpandedFractionChangeListener) it.next()).onBlurFractionChange(getBlurFraction());
            }
        }
    }

    private final void setFirstElementVisible(boolean z) {
        if (this.isFirstElementVisible != z) {
            float f = this.yVelocity;
            float rawFraction = getRawFraction();
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("[setIsFirstElementVisible] ", z, " yVelocity=", f, " rawFraction=");
            sbM.append(rawFraction);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
            this.isFirstElementVisible = z;
            synchronized (this.elementVisibleChangeListeners) {
                Iterator<T> it = this.elementVisibleChangeListeners.iterator();
                while (it.hasNext()) {
                    ((ElementVisibleChangeListener) it.next()).onFirstElementVisibleChanged(z, this.beingSkipToEnd);
                }
            }
        }
    }

    private final void setFixedElementVisible(boolean z) {
        if (this.isFixedElementVisible != z) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("[setIsFixedElementVisible] ", z), null, 8);
            this.isFixedElementVisible = z;
            synchronized (this.elementVisibleChangeListeners) {
                Iterator<T> it = this.elementVisibleChangeListeners.iterator();
                while (it.hasNext()) {
                    ((ElementVisibleChangeListener) it.next()).onFixedElementVisibleChanged(z, this.beingSkipToEnd);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRawFraction(float f) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (this.rawFraction == fCoerceIn) {
            return;
        }
        this.rawFraction = fCoerceIn;
        onFractionChanged(fCoerceIn);
        QSPanelExpandFraction$$ExternalSyntheticLambda0 qSPanelExpandFraction$$ExternalSyntheticLambda0 = new QSPanelExpandFraction$$ExternalSyntheticLambda0(0);
        qSPanelExpandFraction$$ExternalSyntheticLambda0.f$0 = fCoerceIn;
        VarHandle.storeStoreFence();
        notifyFractionChangeCallback(qSPanelExpandFraction$$ExternalSyntheticLambda0);
    }

    private final void setSecondElementVisible(boolean z) {
        if (this.isSecondElementVisible != z) {
            float f = this.yVelocity;
            float rawFraction = getRawFraction();
            float f2 = this.curCalcFinalPosition;
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("[setIsSecondElementVisible] ", z, " yVelocity=", f, " rawFraction=");
            sbM.append(rawFraction);
            sbM.append(" curCalculateFinalPosition=");
            sbM.append(f2);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
            this.isSecondElementVisible = z;
            synchronized (this.elementVisibleChangeListeners) {
                Iterator<T> it = this.elementVisibleChangeListeners.iterator();
                while (it.hasNext()) {
                    ((ElementVisibleChangeListener) it.next()).onSecondElementVisibleChanged(z, this.beingSkipToEnd);
                }
            }
        }
    }

    public final void addCallback(ExpandedFractionChangeListener expandedFractionChangeListener) {
        synchronized (this.fractionChangeListeners) {
            this.fractionChangeListeners.add(expandedFractionChangeListener);
        }
        expandedFractionChangeListener.onFractionChanged(getRawFraction());
    }

    public final void cancel() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[cancel]", null, 8);
        getBlurFractionAnimation().cancelComplete();
        getFractionAnimation().cancelComplete();
    }

    public final void forceSyncBlurFraction(float f) {
        if (getBlurFractionAnimation().mRunning && getBlurFractionAnimation().canSkipToEnd()) {
            resetTo(getBlurFractionAnimation(), f);
        }
        setBlurRawFraction(f);
        getBlurFractionAnimation().setStartValue(this.blurRawFraction);
        synchronized (this.fractionChangeListeners) {
            Iterator<T> it = this.fractionChangeListeners.iterator();
            while (it.hasNext()) {
                ((ExpandedFractionChangeListener) it.next()).onBlurFractionChange(getBlurFraction());
            }
        }
    }

    public final float getBlurFraction() {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(this.blurRawFraction / 0.86f, 0.0f, 1.0f);
        if (this.stub.getUseMotionBlur() || fCoerceIn >= 0.02f) {
            return fCoerceIn;
        }
        return 0.0f;
    }

    public final float getGetCurCalculateFinalPosition() {
        return this.curCalcFinalPosition;
    }

    public final float getRawFraction() {
        return RangesKt___RangesKt.coerceIn(this.rawFraction, 0.0f, 1.0f);
    }

    public final boolean isBlurFractionAnimationRunning() {
        return getBlurFractionAnimation().mRunning;
    }

    public final boolean isFractionAnimationRunning() {
        return getFractionAnimation().mRunning;
    }

    public final void notifyFractionChangeCallback(Function1 function1) {
        synchronized (this.fractionChangeListeners) {
            Iterator<T> it = this.fractionChangeListeners.iterator();
            while (it.hasNext()) {
                function1.invoke((ExpandedFractionChangeListener) it.next());
            }
        }
    }

    public final void onFling(float f, boolean z) {
        this.isOnFling = true;
        this.toExpand = z;
        if (f > 0.0f) {
            this.yVelocity = f;
        }
        float rawHideResponse = z ? 0.2f : Companion.getRawHideResponse();
        float f2 = z ? 1.0f : 0.0f;
        float f3 = 0.35f;
        if (!z) {
            this.panelClosedOnDown = false;
            if (!this.stub.getUseMotionBlur()) {
                f3 = 0.45f;
            }
        }
        if (z && this.panelClosedOnDown && this.yVelocity > 1000.0f) {
            rawHideResponse = this.maxFastBlurResponse;
            f3 = rawHideResponse;
        }
        AnimatorUtils.tryUpdateStiffness(getBlurFractionAnimation(), AnimatorUtils.responseToStiffness(f3));
        AnimatorUtils.tryUpdateStiffness(getFractionAnimation(), AnimatorUtils.responseToStiffness(rawHideResponse));
        tryAnimateToFinalPosition(f2);
        this.curCalcFinalPosition = f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFractionChanged(float r8) {
        /*
            r7 = this;
            float r0 = r7.yVelocity
            r1 = 1148846080(0x447a0000, float:1000.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 1063004406(0x3f5c28f6, float:0.86)
            r2 = 0
            r3 = 1
            if (r0 <= 0) goto L15
            float r0 = r7.curCalcFinalPosition
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L15
            r0 = r3
            goto L16
        L15:
            r0 = r2
        L16:
            r4 = 1028443341(0x3d4ccccd, float:0.05)
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 <= 0) goto L1f
            r4 = r3
            goto L20
        L1f:
            r4 = r2
        L20:
            r7.setFixedElementVisible(r4)
            boolean r4 = r7.panelClosedOnDown
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1045220557(0x3e4ccccd, float:0.2)
            if (r4 == 0) goto L37
            if (r0 == 0) goto L2f
            r5 = r6
        L2f:
            int r4 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r4 < 0) goto L35
        L33:
            r4 = r3
            goto L3f
        L35:
            r4 = r2
            goto L3f
        L37:
            if (r0 == 0) goto L3a
            r5 = r6
        L3a:
            int r4 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r4 < 0) goto L35
            goto L33
        L3f:
            r7.setFirstElementVisible(r4)
            if (r0 == 0) goto L45
            r1 = r6
        L45:
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 < 0) goto L4a
            r2 = r3
        L4a:
            r7.setSecondElementVisible(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.animator.QSPanelExpandFraction.onFractionChanged(float):void");
    }

    public final void onMove(float f, float f2, boolean z) {
        float fM;
        this.panelClosedOnDown = z;
        this.yVelocity = f2;
        boolean z2 = false;
        this.toExpand = false;
        this.isOnFling = false;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f / ((Number) this.defaultSettingEngine.invoke()).floatValue(), 1.0E-5f, 1.0f);
        if (z && this.yVelocity > 1000.0f) {
            z2 = true;
        }
        if (z2) {
            float fCoerceIn2 = RangesKt___RangesKt.coerceIn(getRawFraction() / 0.2f, 0.0f, 1.0f);
            float f3 = this.maxFastResponse;
            fM = MonoSpline$$ExternalSyntheticOutline0.m(f3, 0.2f, fCoerceIn2, f3);
        } else {
            fM = 0.2f;
        }
        AnimatorUtils.tryUpdateStiffness(getFractionAnimation(), AnimatorUtils.responseToStiffness(fM));
        float fM2 = 0.35f;
        if (z2) {
            float fCoerceIn3 = RangesKt___RangesKt.coerceIn(this.blurRawFraction / 0.2f, 0.0f, 1.0f);
            float f4 = this.maxFastBlurResponse;
            fM2 = MonoSpline$$ExternalSyntheticOutline0.m(f4, 0.35f, fCoerceIn3, f4);
        } else if (fCoerceIn == 1.0E-5f && getRawFraction() < 0.015f) {
            fM2 = 0.1f;
        }
        AnimatorUtils.tryUpdateStiffness(getBlurFractionAnimation(), AnimatorUtils.responseToStiffness(fM2));
        tryAnimateToFinalPosition(fCoerceIn);
        this.curCalcFinalPosition = fCoerceIn;
    }

    public final void removeCallback(ExpandedFractionChangeListener expandedFractionChangeListener) {
        synchronized (this.fractionChangeListeners) {
            this.fractionChangeListeners.remove(expandedFractionChangeListener);
        }
    }

    public final void setAnimationStartValue(float f) {
        setRawFraction(f);
        setBlurRawFraction(f);
        getFractionAnimation().setStartValue(f);
        getBlurFractionAnimation().setStartValue(f);
        onFractionChanged(f);
        QSPanelExpandFraction$$ExternalSyntheticLambda0 qSPanelExpandFraction$$ExternalSyntheticLambda0 = new QSPanelExpandFraction$$ExternalSyntheticLambda0(1);
        qSPanelExpandFraction$$ExternalSyntheticLambda0.f$0 = f;
        VarHandle.storeStoreFence();
        notifyFractionChangeCallback(qSPanelExpandFraction$$ExternalSyntheticLambda0);
    }

    public final void skipToEnd(boolean z) {
        float f = z ? 1.0f : 0.0f;
        float f2 = this.blurRawFraction;
        if (f != f2) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, Protection$$ExternalSyntheticOutline0.m(f2, "[skipToEnd] blurFractionAnimation skipToEnd blurRawFraction="), null, 8);
            this.stub.cancelBrightnessMirrorFadeAnimation();
            getBlurFractionAnimation().animateToFinalPosition(f);
            if (getBlurFractionAnimation().canSkipToEnd()) {
                resetTo(getBlurFractionAnimation(), f);
            }
        }
        if (f == getRawFraction()) {
            return;
        }
        this.beingSkipToEnd = true;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "[skipToEnd] fractionAnimation skipToEnd", null, 8);
        getFractionAnimation().animateToFinalPosition(f);
        if (getFractionAnimation().canSkipToEnd()) {
            resetTo(getFractionAnimation(), f);
        }
    }

    public final boolean syncBlurFractionFromExternal(float f) {
        if (getBlurFractionAnimation().mRunning) {
            return false;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f) * 0.86f;
        if (this.blurRawFraction == fCoerceIn) {
            return true;
        }
        this.suppressBlurFractionNotify = true;
        setBlurRawFraction(fCoerceIn);
        this.suppressBlurFractionNotify = false;
        getBlurFractionAnimation().setStartValue(this.blurRawFraction);
        return true;
    }

    public final void tryAnimateToFinalPosition(float f) {
        if (f != getRawFraction() || getFractionAnimation().mRunning) {
            getFractionAnimation().animateToFinalPosition(f);
        }
        if (f != this.blurRawFraction || getBlurFractionAnimation().mRunning) {
            this.stub.cancelBrightnessMirrorFadeAnimation();
            getBlurFractionAnimation().animateToFinalPosition(f);
        }
    }

    public final void removeCallback(ElementVisibleChangeListener elementVisibleChangeListener) {
        synchronized (this.elementVisibleChangeListeners) {
            this.elementVisibleChangeListeners.remove(elementVisibleChangeListener);
        }
    }

    public final void addCallback(ElementVisibleChangeListener elementVisibleChangeListener) {
        synchronized (this.elementVisibleChangeListeners) {
            this.elementVisibleChangeListeners.add(elementVisibleChangeListener);
        }
    }
}

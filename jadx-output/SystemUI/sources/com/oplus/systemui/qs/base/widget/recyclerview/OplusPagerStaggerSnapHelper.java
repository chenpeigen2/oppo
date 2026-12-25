package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPagerStaggerSnapHelper extends RecyclerView.OnFlingListener implements IPagerSnap {
    private static final String TAG = "OplusPagerStaggerSnapHelper";
    private RecyclerView attachedRecyclerView;
    public int offsetX;
    private final Lazy offsetXSpringAnimation$delegate;
    public int offsetY;
    private final Lazy offsetYSpringAnimation$delegate;
    private final RecyclerView.OnScrollListener scrollListener;
    public static final Companion Companion = new Companion();
    private static final Lazy springConfig$delegate = LazyKt__LazyJVMKt.lazy(new OplusPagerStaggerSnapHelper$$ExternalSyntheticLambda2());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final Spring getSpringConfig() {
            return (Spring) OplusPagerStaggerSnapHelper.springConfig$delegate.getValue();
        }
    }

    public OplusPagerStaggerSnapHelper() {
        OplusPagerStaggerSnapHelper$$ExternalSyntheticLambda0 oplusPagerStaggerSnapHelper$$ExternalSyntheticLambda0 = new OplusPagerStaggerSnapHelper$$ExternalSyntheticLambda0(0);
        oplusPagerStaggerSnapHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.offsetXSpringAnimation$delegate = LazyKt__LazyJVMKt.lazy(oplusPagerStaggerSnapHelper$$ExternalSyntheticLambda0);
        OplusPagerStaggerSnapHelper$$ExternalSyntheticLambda0 oplusPagerStaggerSnapHelper$$ExternalSyntheticLambda02 = new OplusPagerStaggerSnapHelper$$ExternalSyntheticLambda0(1);
        oplusPagerStaggerSnapHelper$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.offsetYSpringAnimation$delegate = LazyKt__LazyJVMKt.lazy(oplusPagerStaggerSnapHelper$$ExternalSyntheticLambda02);
        OplusPagerStaggerSnapHelper$scrollListener$1 oplusPagerStaggerSnapHelper$scrollListener$1 = new OplusPagerStaggerSnapHelper$scrollListener$1();
        oplusPagerStaggerSnapHelper$scrollListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrollListener = oplusPagerStaggerSnapHelper$scrollListener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUISpringAnimation getOffsetXSpringAnimation() {
        return (COUISpringAnimation) this.offsetXSpringAnimation$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUISpringAnimation getOffsetYSpringAnimation() {
        return (COUISpringAnimation) this.offsetYSpringAnimation$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrollState(int i) throws NoSuchMethodException, SecurityException {
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView == null) {
            return;
        }
        ReflectionUtils.methodInvoke(recyclerView, COUIRecyclerView.class, "setScrollState", new Class[]{Integer.TYPE}, Integer.valueOf(i));
    }

    public final void attachToRecyclerView(RecyclerView recyclerView) {
        if (Intrinsics.areEqual(this.attachedRecyclerView, recyclerView)) {
            return;
        }
        RecyclerView recyclerView2 = this.attachedRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this.scrollListener);
            recyclerView2.setOnFlingListener(null);
        }
        this.attachedRecyclerView = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("An instance of OnFlingListener already set.");
                return;
            } else {
                recyclerView.addOnScrollListener(this.scrollListener);
                recyclerView.setOnFlingListener(this);
            }
        }
        scrollToCurrPageCenter();
    }

    public final void cancelFlingAnimation() {
        getOffsetXSpringAnimation().cancel();
        getOffsetYSpringAnimation().cancel();
    }

    public final void endFlingAnimation() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("[endFlingAnimation] skipToEnd isRunning=", "OplusPagerStaggerSnapHelper-->", "SystemUi--QuickSettings", isFlingAnimationRunning());
        }
        if (isFlingAnimationRunning()) {
            getOffsetXSpringAnimation().skipToEnd();
            getOffsetYSpringAnimation().skipToEnd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnap
    public boolean flingByOffset(RecyclerView.LayoutManager layoutManager, int i, int i2, int[] iArr) throws NoSuchMethodException, SecurityException {
        this.offsetX = 0;
        this.offsetY = 0;
        if (layoutManager instanceof IPagerSnapCallback) {
            if (iArr[0] == 0 && iArr[1] == 0) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusPagerStaggerSnapHelper-->[flingToPosition] return, offset = 0");
                }
                setScrollState(0);
                return false;
            }
            ((IPagerSnapCallback) layoutManager).setCurrPageIndex(iArr);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusPagerStaggerSnapHelper-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("[flingToPosition] offset = [", iArr[0], iArr[1], ", ", "]")));
            }
            if (layoutManager.canScrollHorizontally()) {
                COUISpringAnimation cOUISpringAnimation = (COUISpringAnimation) ((COUISpringAnimation) getOffsetXSpringAnimation().setStartVelocity(RangesKt___RangesKt.coerceIn(i, -8000, 8000))).setStartValue(0.0f);
                COUISpringForce spring = cOUISpringAnimation.getSpring();
                Companion companion = Companion;
                spring.setBounce(companion.getSpringConfig().bounce());
                cOUISpringAnimation.getSpring().setResponse(companion.getSpringConfig().response());
                cOUISpringAnimation.animateToFinalPosition(iArr[0]);
                setScrollState(2);
                return true;
            }
            if (layoutManager.canScrollVertically()) {
                COUISpringAnimation cOUISpringAnimation2 = (COUISpringAnimation) ((COUISpringAnimation) getOffsetYSpringAnimation().setStartVelocity(RangesKt___RangesKt.coerceIn(i2, -8000, 8000))).setStartValue(0.0f);
                COUISpringForce spring2 = cOUISpringAnimation2.getSpring();
                Companion companion2 = Companion;
                spring2.setBounce(companion2.getSpringConfig().bounce());
                cOUISpringAnimation2.getSpring().setResponse(companion2.getSpringConfig().response());
                cOUISpringAnimation2.animateToFinalPosition(iArr[1]);
                setScrollState(2);
                return true;
            }
        }
        return false;
    }

    public final boolean isFlingAnimationRunning() {
        return getOffsetXSpringAnimation().mRunning || getOffsetYSpringAnimation().mRunning;
    }

    public final boolean isSlowScrolling() {
        if (isFlingAnimationRunning()) {
            float fFloatValue = ((Float) ReflectionUtils.getValue(COUIDynamicAnimation.class, getOffsetXSpringAnimation(), "mVelocity")).floatValue();
            float fFloatValue2 = ((Float) ReflectionUtils.getValue(COUIDynamicAnimation.class, getOffsetYSpringAnimation(), "mVelocity")).floatValue();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("[isSlowScrolling] currVelX=", fFloatValue, ", currVelY=", fFloatValue2, "OplusPagerStaggerSnapHelper-->"));
            }
            if (Math.abs(fFloatValue) > 0.0f && Math.abs(fFloatValue) < 2500.0f) {
                return true;
            }
            if (Math.abs(fFloatValue2) > 0.0f && Math.abs(fFloatValue2) < 2500.0f) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onFling(int r13, int r14) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r12 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            java.lang.String r1 = "OplusPagerStaggerSnapHelper-->"
            java.lang.String r2 = ", velocityY="
            java.lang.String r3 = "SystemUi--QuickSettings"
            java.lang.String r4 = "QuickSettings"
            if (r0 == 0) goto L1d
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
            if (r0 == 0) goto L1d
            java.lang.String r0 = "[onFling] velocityX="
            java.lang.String r0 = com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(r0, r13, r14, r2, r1)
            android.util.Log.d(r3, r0)
        L1d:
            androidx.recyclerview.widget.RecyclerView r0 = r12.attachedRecyclerView
            r5 = 0
            if (r0 != 0) goto L23
            return r5
        L23:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r0.getLayoutManager()
            if (r6 != 0) goto L2a
            return r5
        L2a:
            androidx.recyclerview.widget.RecyclerView$Adapter r7 = r0.getAdapter()
            if (r7 != 0) goto L31
            return r5
        L31:
            android.content.Context r0 = r0.getContext()
            r7 = 1112014848(0x42480000, float:50.0)
            int r0 = com.oplus.systemui.qs.base.util.DeviceUtil.dp2px(r0, r7)
            int r7 = r6.getLayoutDirection()
            r8 = 1
            if (r7 != r8) goto L44
            int r7 = -r13
            goto L45
        L44:
            r7 = r13
        L45:
            r9 = 2
            int[] r9 = new int[r9]
            boolean r10 = r6 instanceof com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback
            if (r10 == 0) goto L82
            boolean r11 = r6.canScrollHorizontally()
            if (r11 == 0) goto L67
            if (r7 <= r0) goto L5c
            r0 = r6
            com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback r0 = (com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback) r0
            int[] r0 = r0.findNextPageOffset()
            goto L83
        L5c:
            int r0 = -r0
            if (r7 >= r0) goto L82
            r0 = r6
            com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback r0 = (com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback) r0
            int[] r0 = r0.findPrePageOffset()
            goto L83
        L67:
            boolean r7 = r6.canScrollVertically()
            if (r7 == 0) goto L82
            if (r14 <= r0) goto L77
            r0 = r6
            com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback r0 = (com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback) r0
            int[] r0 = r0.findNextPageOffset()
            goto L83
        L77:
            int r0 = -r0
            if (r14 >= r0) goto L82
            r0 = r6
            com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback r0 = (com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback) r0
            int[] r0 = r0.findPrePageOffset()
            goto L83
        L82:
            r0 = r9
        L83:
            boolean r7 = java.util.Arrays.equals(r0, r9)
            if (r7 == 0) goto L9a
            if (r10 == 0) goto L8f
            r7 = r6
            com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback r7 = (com.oplus.systemui.qs.base.widget.recyclerview.IPagerSnapCallback) r7
            goto L90
        L8f:
            r7 = 0
        L90:
            if (r7 == 0) goto L9a
            int[] r7 = r7.currPageOffset()
            if (r7 != 0) goto L99
            goto L9a
        L99:
            r0 = r7
        L9a:
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto Lbb
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
            if (r4 == 0) goto Lbb
            r4 = r0[r5]
            r5 = r0[r8]
            java.lang.String r7 = ", "
            java.lang.String r9 = "], velocityX="
            java.lang.String r10 = "[onFling] targetOffset=["
            java.lang.StringBuilder r4 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r10, r4, r5, r7, r9)
            java.lang.String r1 = com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0.m(r13, r14, r2, r1, r4)
            android.util.Log.d(r3, r1)
        Lbb:
            r12.flingByOffset(r6, r13, r14, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.widget.recyclerview.OplusPagerStaggerSnapHelper.onFling(int, int):boolean");
    }

    public final void scrollToCurrPageCenter() {
        Object layoutManager;
        int[] iArrCurrPageOffset;
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.attachedRecyclerView;
        if (recyclerView2 == null || (layoutManager = recyclerView2.getLayoutManager()) == null) {
            return;
        }
        cancelFlingAnimation();
        boolean z = layoutManager instanceof IPagerSnapCallback;
        IPagerSnapCallback iPagerSnapCallback = z ? (IPagerSnapCallback) layoutManager : null;
        if (iPagerSnapCallback == null || (iArrCurrPageOffset = iPagerSnapCallback.currPageOffset()) == null) {
            iArrCurrPageOffset = new int[2];
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusPagerStaggerSnapHelper-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("[scrollToCurrPageCenter],offset = [", iArrCurrPageOffset[0], iArrCurrPageOffset[1], ", ", "]")));
        }
        IPagerSnapCallback iPagerSnapCallback2 = z ? (IPagerSnapCallback) layoutManager : null;
        if (iPagerSnapCallback2 != null) {
            iPagerSnapCallback2.setCurrPageIndex(iArrCurrPageOffset);
        }
        int i = iArrCurrPageOffset[0];
        if ((i == 0 && iArrCurrPageOffset[1] == 0) || (recyclerView = this.attachedRecyclerView) == null) {
            return;
        }
        recyclerView.smoothScrollBy(i, iArrCurrPageOffset[1]);
    }
}

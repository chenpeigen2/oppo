package com.android.systemui.qs;

import android.util.FloatProperty;
import android.util.MathUtils;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TouchAnimator {
    public static final AnonymousClass1 POSITION = new AnonymousClass1(ItemInfo.KEY_POSITION);
    public Interpolator mInterpolator;
    public FloatKeyframeSet[] mKeyframeSets;
    public float mLastT;
    public Listener mListener;
    public float mSpan;
    public float mStartDelay;
    public Object[] mTargets;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.TouchAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((TouchAnimator) obj).mLastT);
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((TouchAnimator) obj).setPosition(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public float mEndDelay;
        public Interpolator mInterpolator;
        public Listener mListener;
        public float mStartDelay;
        public final List mTargets = new ArrayList();
        public final List mValues = new ArrayList();

        /* JADX WARN: Removed duplicated region for block: B:54:0x00a0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void addFloat(java.lang.Object r5, java.lang.String r6, float... r7) {
            /*
                Method dump skipped, instructions count: 278
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.TouchAnimator.Builder.addFloat(java.lang.Object, java.lang.String, float[]):void");
        }

        public final TouchAnimator build() {
            List list = this.mTargets;
            Object[] array = list.toArray(new Object[((ArrayList) list).size()]);
            List list2 = this.mValues;
            FloatKeyframeSet[] floatKeyframeSetArr = (FloatKeyframeSet[]) list2.toArray(new FloatKeyframeSet[((ArrayList) list2).size()]);
            float f = this.mStartDelay;
            float f2 = this.mEndDelay;
            Interpolator interpolator = this.mInterpolator;
            Listener listener = this.mListener;
            TouchAnimator touchAnimator = new TouchAnimator();
            touchAnimator.mLastT = -1.0f;
            touchAnimator.mTargets = array;
            touchAnimator.mKeyframeSets = floatKeyframeSetArr;
            touchAnimator.mStartDelay = f;
            touchAnimator.mSpan = (1.0f - f2) - f;
            touchAnimator.mInterpolator = interpolator;
            touchAnimator.mListener = listener;
            VarHandle.storeStoreFence();
            return touchAnimator;
        }

        public Builder setEndDelay(float f) {
            this.mEndDelay = f;
            return this;
        }

        public Builder setInterpolator(Interpolator interpolator) {
            this.mInterpolator = interpolator;
            return this;
        }

        public Builder setListener(Listener listener) {
            this.mListener = listener;
            return this;
        }

        public Builder setStartDelay(float f) {
            this.mStartDelay = f;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FloatKeyframeSet {
        public float mFrameWidth;
        public Property mProperty;
        public int mSize;
        public float[] mValues;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onAnimationAtEnd();

        void onAnimationAtStart();

        void onAnimationStarted();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ListenerAdapter implements Listener {
        @Override // com.android.systemui.qs.TouchAnimator.Listener
        public void onAnimationAtEnd() {
        }

        @Override // com.android.systemui.qs.TouchAnimator.Listener
        public void onAnimationStarted() {
        }
    }

    public void setPosition(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        float fConstrain = MathUtils.constrain((f - this.mStartDelay) / this.mSpan, 0.0f, 1.0f);
        Interpolator interpolator = this.mInterpolator;
        if (interpolator != null) {
            fConstrain = interpolator.getInterpolation(fConstrain);
        }
        float f2 = this.mLastT;
        if (fConstrain == f2) {
            return;
        }
        Listener listener = this.mListener;
        if (listener != null) {
            if (fConstrain == 1.0f) {
                listener.onAnimationAtEnd();
            } else if (fConstrain == 0.0f) {
                listener.onAnimationAtStart();
            } else if (f2 <= 0.0f || f2 == 1.0f) {
                listener.onAnimationStarted();
            }
            this.mLastT = fConstrain;
        }
        int i = 0;
        while (true) {
            Object[] objArr = this.mTargets;
            if (i >= objArr.length) {
                return;
            }
            FloatKeyframeSet floatKeyframeSet = this.mKeyframeSets[i];
            Object obj = objArr[i];
            float f3 = floatKeyframeSet.mFrameWidth;
            int iConstrain = MathUtils.constrain((int) Math.ceil(fConstrain / f3), 1, floatKeyframeSet.mSize - 1);
            int i2 = iConstrain - 1;
            float fM = KeylinesKt$$ExternalSyntheticOutline0.m(f3, i2, fConstrain, f3);
            float[] fArr = floatKeyframeSet.mValues;
            float f4 = fArr[i2];
            floatKeyframeSet.mProperty.set(obj, Float.valueOf(((fArr[iConstrain] - f4) * fM) + f4));
            i++;
        }
    }
}

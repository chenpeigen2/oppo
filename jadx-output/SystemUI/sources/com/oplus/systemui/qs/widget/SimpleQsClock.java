package com.oplus.systemui.qs.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.util.DeviceUtil;
import com.oplus.systemui.statusbar.util.StatusbarDetector;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SimpleQsClock extends OplusQSClock {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SimpleQsClock";
    public final float clockScaleFactor;
    public boolean downOnClock;
    private final Lazy longPressDetector$delegate;
    public final float systemFontScale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public SimpleQsClock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.clockScaleFactor = context.getResources().getFloat(R.dimen.oplus_simple_qs_clock_scale_factor);
        this.systemFontScale = Resources.getSystem().getConfiguration().fontScale;
        SimpleQsClock$$ExternalSyntheticLambda0 simpleQsClock$$ExternalSyntheticLambda0 = new SimpleQsClock$$ExternalSyntheticLambda0();
        simpleQsClock$$ExternalSyntheticLambda0.f$0 = context;
        simpleQsClock$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.longPressDetector$delegate = LazyKt__LazyJVMKt.lazy(simpleQsClock$$ExternalSyntheticLambda0);
        setLongClickable(false);
        setOnLongClickListener(null);
    }

    public static int getAbsoluteX(View view) {
        if (!(view.getParent() instanceof View)) {
            return view.getLeft();
        }
        return view.getLeft() + getAbsoluteX((View) view.getParent());
    }

    private final StatusbarDetector getLongPressDetector() {
        return (StatusbarDetector) this.longPressDetector$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public final int computeSecondsFixedLayoutWidth() {
        float f = (this.clockScaleFactor + this.systemFontScale) - 1.0f;
        float fComputeSecondsTextMaxWidth = computeSecondsTextMaxWidth();
        int i = this.mPaddingEnd;
        int i2 = ((int) fComputeSecondsTextMaxWidth) + ((int) (f * fComputeSecondsTextMaxWidth)) + i;
        float f2 = this.systemFontScale;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("seconds scaledWidth:", i2, i, ", mPaddingEnd ", ", systemFontScale ");
        sbM.append(f2);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        return i2;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        setPivotX(DeviceUtil.isRtl() ? getWidth() : 0.0f);
        setPivotY(getBaseline());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", NotificationPanelViewController$$ExternalSyntheticOutline0.m(getWidth(), getHeight(), ",height: ", "SimpleQsClock-->", MonoSpline$$ExternalSyntheticOutline0.m("onSizeChanged updateClockPivot, pivotX: ", getPivotX(), ", pivotY: ", getPivotY(), ",width: ")));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Pair pair;
        boolean z;
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        int absoluteX = getAbsoluteX(this);
        if (getLayoutDirection() == 1) {
            pair = new Pair(Integer.valueOf(absoluteX), Integer.valueOf(getWidth() + absoluteX));
        } else {
            int paddingStart = getPaddingStart() + absoluteX;
            pair = new Pair(Integer.valueOf(paddingStart), Integer.valueOf(getWidth() + paddingStart));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        float f = iIntValue;
        float f2 = iIntValue2;
        float rawX = motionEvent.getRawX();
        boolean z2 = f <= rawX && rawX <= f2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.downOnClock = z2;
            if (z2) {
                getLongPressDetector().onTouchEvent(motionEvent);
            }
        } else if ((actionMasked == 1 || actionMasked == 2 || actionMasked == 3 || actionMasked == 5) && this.downOnClock) {
            getLongPressDetector().onTouchEvent(motionEvent);
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                this.downOnClock = false;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String str = getLayoutDirection() == 1 ? "RTL" : "LTR";
            int absoluteX2 = getAbsoluteX(this);
            int width = getWidth();
            int paddingStart2 = getPaddingStart();
            int paddingEnd = getPaddingEnd();
            float rawX2 = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            z = true;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(absoluteX2, "\n            Optimized touch event:\n            - Layout direction: ", str, "\n            - View location: ", "\n            - View width: ");
            RectList$$ExternalSyntheticOutline0.m(width, paddingStart2, "\n            - Padding: start=", ", end=", sbM4621m);
            RectList$$ExternalSyntheticOutline0.m(paddingEnd, iIntValue, "\n            - Click bounds: [", ", ", sbM4621m);
            IconProvider$$ExternalSyntheticOutline0.m(rawX2, iIntValue2, "]\n            - Raw coordinates: (", ", ", sbM4621m);
            sbM4621m.append(rawY);
            sbM4621m.append(")\n        ");
            String strTrimIndent = StringsKt__IndentKt.trimIndent(sbM4621m.toString());
            if (strTrimIndent == null) {
                strTrimIndent = "";
            }
            Log.d("SystemUi--Notification", "SimpleQsClock-->".concat(strTrimIndent));
        } else {
            z = true;
        }
        if (z2 && super.onTouchEvent(motionEvent)) {
            return z;
        }
        return false;
    }

    @Override // com.oplus.systemui.qs.widget.OplusQSClock
    public final void updateMinWidth() throws Resources.NotFoundException {
        if (this.mShowSeconds) {
            return;
        }
        int iCalculateMinutesTextWidth = (int) (calculateMinutesTextWidth() + ((int) (((this.clockScaleFactor + this.systemFontScale) - 1.0f) * r0)) + this.mPaddingEnd);
        if (getMinimumWidth() != iCalculateMinutesTextWidth) {
            setMinimumWidth(iCalculateMinutesTextWidth);
        }
    }

    public SimpleQsClock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SimpleQsClock(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public SimpleQsClock(Context context) {
        this(context, null, 0, 6, null);
    }
}

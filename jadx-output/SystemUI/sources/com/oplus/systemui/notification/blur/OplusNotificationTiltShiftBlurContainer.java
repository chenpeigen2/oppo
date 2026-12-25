package com.oplus.systemui.notification.blur;

import android.content.Context;
import android.graphics.RenderEffect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.graphics.OplusRenderEffect;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationTiltShiftBlurContainer extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationTiltShiftBlurContainer";
    private RenderEffect blurRenderEffect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public /* synthetic */ OplusNotificationTiltShiftBlurContainer(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final void resetMaterialBlur() {
        Object objM10817constructorimpl;
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, this);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "resetMaterialBlur", null, 8);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("resetMaterialBlur fail=", thM10818exceptionOrNullimpl), null, 8);
        }
    }

    public final void setMaterialBlur() {
        Object objM10817constructorimpl;
        try {
            if (this.blurRenderEffect == null) {
                this.blurRenderEffect = OplusRenderEffect.createGradientBlurEffect(50.0f, 0.0f, true, 4.0f, 1, 0, 0);
            }
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(this.blurRenderEffect, this);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "setMaterialBlur " + this.blurRenderEffect + " " + this, null, 8);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("setMaterialBlur fail=", thM10818exceptionOrNullimpl), null, 8);
        }
    }

    public final void updateTiltShiftBlurtSize(int i, int i2) {
        Object objM10817constructorimpl;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        try {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = i;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i2;
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
            setLayoutParams(layoutParams2);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("updateTiltShiftBlurtSize fail=", thM10818exceptionOrNullimpl), null, 8);
        }
    }

    public OplusNotificationTiltShiftBlurContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusNotificationTiltShiftBlurContainer(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusNotificationTiltShiftBlurContainer(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OplusNotificationTiltShiftBlurContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}

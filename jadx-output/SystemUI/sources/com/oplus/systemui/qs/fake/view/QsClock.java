package com.oplus.systemui.qs.fake.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.helper.OplusQSFontHelper;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QsClock extends OplusQSClock {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QsClock";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ QsClock(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final float getFontScale() {
        return (OplusQSFontHelper.Companion.getInstance(((TextView) this).mContext).getAdapterTextSizeSp(2) / 13.0f) - 1.0f;
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public final int computeSecondsFixedLayoutWidth() {
        float f = Resources.getSystem().getConfiguration().fontScale;
        float fontScale = (getFontScale() + f) - 1.0f;
        float fComputeSecondsTextMaxWidth = computeSecondsTextMaxWidth();
        int i = this.mPaddingEnd;
        int i2 = ((int) fComputeSecondsTextMaxWidth) + ((int) (fontScale * fComputeSecondsTextMaxWidth)) + i;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("seconds scaledWidth:", i2, i, ", mPaddingEnd ", ", systemFontScale ");
        sbM.append(f);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, sbM.toString(), null, 8);
        return i2;
    }

    @Override // com.oplus.systemui.qs.widget.OplusQSClock
    public final void updateMinWidth() throws Resources.NotFoundException {
        if (this.mShowSeconds) {
            return;
        }
        int iCalculateMinutesTextWidth = (int) (calculateMinutesTextWidth() + ((int) (((getFontScale() + Resources.getSystem().getConfiguration().fontScale) - 1.0f) * r0)) + this.mPaddingEnd);
        if (getMinimumWidth() != iCalculateMinutesTextWidth) {
            setMinimumWidth(iCalculateMinutesTextWidth);
        }
    }

    public QsClock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public QsClock(Context context) {
        this(context, null, 0, 6, null);
    }

    public QsClock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

package com.oplusos.systemui.common.inline;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.sysuiinlineview.host.view.SysUiInlineHostView;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsInlineHostView extends SysUiInlineHostView {
    public int expectedHeight;
    private OnAnalyzeSysInlineRequestListener onIntentParsedListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnAnalyzeSysInlineRequestListener {
        void onAnalyzeSysInlineRequest(Bundle bundle);
    }

    public /* synthetic */ OplusQsInlineHostView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.oplus.sysuiinlineview.host.view.SysUiInlineHostView
    public void onInlineViewRequest(Bundle bundle) {
        OnAnalyzeSysInlineRequestListener onAnalyzeSysInlineRequestListener = this.onIntentParsedListener;
        if (onAnalyzeSysInlineRequestListener != null) {
            onAnalyzeSysInlineRequestListener.onAnalyzeSysInlineRequest(bundle);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        if (size > 0 && (i3 = this.expectedHeight) > 0) {
            if (i3 > size) {
                i3 = size;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        String tag = getTAG();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(size, "onMeasure: atMostHeight = ", ", measureHeight = ");
            sbM.append(getMeasuredHeight());
            sbM.append(", expectedHeight = ");
            sbM.append(this.expectedHeight);
            sbM16m.append(sbM.toString());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
    }

    public final void setExpectedHeight(int i) {
        this.expectedHeight = i;
    }

    public final void setSysInlineRequestListener(OnAnalyzeSysInlineRequestListener onAnalyzeSysInlineRequestListener) {
        this.onIntentParsedListener = onAnalyzeSysInlineRequestListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusQsInlineHostView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public OplusQsInlineHostView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.expectedHeight = -1;
    }
}

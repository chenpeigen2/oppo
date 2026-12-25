package com.oplus.systemui.plugins.qs.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsVolumeIconView extends com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusQsSepVolumeIconView";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusQsVolumeIconView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView
    public int getUnMuteIconColor() {
        return QsColorfulConfigUtil.INSTANCE.getEnableColorfulConfig() ? QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_BLUE_COLOR : super.getUnMuteIconColor();
    }

    public /* synthetic */ OplusQsVolumeIconView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusQsVolumeIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

package com.android.systemui.statusbar.notification.shelf;

import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.DrawableDumpKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationShelfBackgroundView extends NotificationBackgroundView {
    public boolean alignToEnd;

    public /* synthetic */ NotificationShelfBackgroundView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final boolean getAlignToEnd() {
        return this.alignToEnd;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationBackgroundView
    public boolean isAlignedToRight() {
        return isLayoutRtl() ^ this.alignToEnd;
    }

    public final void setAlignToEnd(boolean z) {
        this.alignToEnd = z;
    }

    public String toDumpString() {
        return ("<NotificationBackgroundView tintColor=" + ColorUtilKt.hexColorString(Integer.valueOf(this.mTintColor)) + " rippleColor=" + ColorUtilKt.hexColorString(this.mRippleColor) + " bgColor=" + DrawableDumpKt.getSolidColor(this.mBackground) + " blurEnabled=false>") + " alignToEnd=" + this.alignToEnd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationShelfBackgroundView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public NotificationShelfBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

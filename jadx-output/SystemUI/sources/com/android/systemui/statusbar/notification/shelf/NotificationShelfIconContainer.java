package com.android.systemui.statusbar.notification.shelf;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationShelfIconContainer extends NotificationIconContainer {
    public boolean alignToEnd;

    public /* synthetic */ NotificationShelfIconContainer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @VisibleForTesting
    public static /* synthetic */ void isAlignedToRight$annotations() {
    }

    public final boolean getAlignToEnd() {
        return this.alignToEnd;
    }

    @Override // com.android.systemui.statusbar.phone.NotificationIconContainer
    public float getLeftBound() {
        if (!(this.alignToEnd ^ isLayoutRtl())) {
            return getActualPaddingStart();
        }
        return getActualPaddingStart() + Math.max(getWidth() - getActualWidth(), 0);
    }

    @Override // com.android.systemui.statusbar.phone.NotificationIconContainer
    @VisibleForTesting
    public float getRightBound() {
        float actualWidth;
        float actualPaddingEnd;
        if (this.alignToEnd ^ isLayoutRtl()) {
            actualWidth = getWidth();
            actualPaddingEnd = getActualPaddingEnd();
        } else {
            actualWidth = getActualWidth();
            actualPaddingEnd = getActualPaddingEnd();
        }
        return actualWidth - actualPaddingEnd;
    }

    @Override // com.android.systemui.statusbar.phone.NotificationIconContainer
    public float getRtlIconTranslationX(NotificationIconContainer.IconState iconState, View view) {
        float actualWidth;
        int width;
        if (!isLayoutRtl()) {
            return iconState.getXTranslation();
        }
        if (this.alignToEnd ^ isLayoutRtl()) {
            actualWidth = ((getWidth() * 2) - getActualWidth()) - iconState.getXTranslation();
            width = view.getWidth();
        } else {
            actualWidth = getActualWidth() - iconState.getXTranslation();
            width = view.getWidth();
        }
        return actualWidth - width;
    }

    public final void setAlignToEnd(boolean z) {
        this.alignToEnd = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationShelfIconContainer(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public NotificationShelfIconContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

package com.oplus.systemui.volume.subDisplay;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeDialogViewSubDisplay extends FrameLayout {
    private OnCancelListener onCancelListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnCancelListener {
    }

    public /* synthetic */ VolumeDialogViewSubDisplay(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        OnCancelListener onCancelListener = this.onCancelListener;
        if (onCancelListener == null) {
            return true;
        }
        ((VolumeDialogImplSubDisplay$$ExternalSyntheticLambda7) onCancelListener).f$0.dismissH$1(0);
        return true;
    }

    public final void setOnCancelListener(OnCancelListener onCancelListener) {
        this.onCancelListener = onCancelListener;
    }

    public VolumeDialogViewSubDisplay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public VolumeDialogViewSubDisplay(Context context) {
        this(context, null, 0, 6, null);
    }

    public VolumeDialogViewSubDisplay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

package com.android.systemui.volume;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.keyguard.AlphaOptimizedImageButton;
import com.android.systemui.R;
import com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class CaptionsToggleImageButton extends AlphaOptimizedImageButton {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mCaptionsEnabled;
    public VolumeDialogCaptionsButtonViewBinder.AnonymousClass4 mConfirmedTapListener;
    public GestureDetector mGestureDetector;
    public final AnonymousClass1 mGestureListener;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.volume.CaptionsToggleImageButton$1] */
    public CaptionsToggleImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCaptionsEnabled = false;
        this.mGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.volume.CaptionsToggleImageButton.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                CaptionsToggleImageButton captionsToggleImageButton = CaptionsToggleImageButton.this;
                int i = CaptionsToggleImageButton.$r8$clinit;
                VolumeDialogCaptionsButtonViewBinder.AnonymousClass4 anonymousClass4 = captionsToggleImageButton.mConfirmedTapListener;
                if (anonymousClass4 == null) {
                    return false;
                }
                anonymousClass4.this$0.viewModel.onButtonClicked();
                Events.writeEvent(21, new Object[0]);
                return true;
            }
        };
        setContentDescription(getContext().getString(R.string.volume_odi_captions_content_description));
    }

    public boolean getCaptionsEnabled() {
        return this.mCaptionsEnabled;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return super.onCreateDrawableState(i + 1);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.mGestureDetector;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public Runnable setCaptionsEnabled(boolean z) {
        this.mCaptionsEnabled = z;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
        String string = z ? getContext().getString(R.string.volume_odi_captions_hint_disable) : getContext().getString(R.string.volume_odi_captions_hint_enable);
        CaptionsToggleImageButton$$ExternalSyntheticLambda0 captionsToggleImageButton$$ExternalSyntheticLambda0 = new CaptionsToggleImageButton$$ExternalSyntheticLambda0();
        captionsToggleImageButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ViewCompat.replaceAccessibilityAction(this, accessibilityActionCompat, string, captionsToggleImageButton$$ExternalSyntheticLambda0);
        return setImageResourceAsync(this.mCaptionsEnabled ? R.drawable.ic_volume_odi_captions : R.drawable.ic_volume_odi_captions_disabled);
    }
}

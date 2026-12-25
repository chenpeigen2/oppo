package com.oplus.systemui.volume;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.android.keyguard.AlphaOptimizedImageButton;
import com.android.systemui.R;
import com.android.systemui.volume.Events;
import com.oplus.systemui.volume.eximpl.OplusVolumeControllerExImpl;
import com.oplus.systemui.volume.view.OplusVolumeDialogView$initODICaptionsH$1;
import com.oplus.systemui.volume.view.OplusVolumeSideAccessoryButton;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusCaptionsToggleImageButton extends AlphaOptimizedImageButton {
    public boolean captionsEnabled;
    private ConfirmedTapListener confirmedTapListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ConfirmedTapListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.OplusCaptionsToggleImageButton$setCaptionsEnabled$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements AccessibilityViewCommand {
        public /* synthetic */ OplusCaptionsToggleImageButton this$0;

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            return OplusCaptionsToggleImageButton.access$tryToSendTapConfirmedEvent(this.this$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.OplusCaptionsToggleImageButton$setCaptionsEnabled$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Runnable $loadIcon;
        public /* synthetic */ OplusCaptionsToggleImageButton this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = this.$loadIcon;
            if (runnable != null) {
                runnable.run();
            }
            ViewParent parent = this.this$0.getParent();
            OplusVolumeSideAccessoryButton oplusVolumeSideAccessoryButton = parent instanceof OplusVolumeSideAccessoryButton ? (OplusVolumeSideAccessoryButton) parent : null;
            if (oplusVolumeSideAccessoryButton != null) {
                oplusVolumeSideAccessoryButton.refreshIconTintForPlatformBlur();
            }
        }
    }

    public OplusCaptionsToggleImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setContentDescription(getContext().getString(R.string.volume_panel_captioning_title));
    }

    public static final boolean access$tryToSendTapConfirmedEvent(OplusCaptionsToggleImageButton oplusCaptionsToggleImageButton) {
        ConfirmedTapListener confirmedTapListener = oplusCaptionsToggleImageButton.confirmedTapListener;
        if (confirmedTapListener == null) {
            return false;
        }
        OplusVolumeDialogImpl volumeInteractor = ((OplusVolumeDialogView$initODICaptionsH$1) confirmedTapListener).this$0.getVolumeInteractor();
        volumeInteractor.mOplusVolumeController.setCaptionsEnabled(!((OplusVolumeControllerExImpl) r1).areCaptionsEnabled());
        volumeInteractor.mOplusVolumeDialogView.updateCaptionsIcon(0);
        Events.writeEvent(21, new Object[0]);
        return true;
    }

    public final boolean getCaptionsEnabled() {
        return this.captionsEnabled;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        return super.onCreateDrawableState(i + 1);
    }

    public final Runnable setCaptionsEnabled(boolean z) {
        this.captionsEnabled = z;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
        String string = z ? getContext().getString(R.string.volume_odi_captions_hint_disable) : getContext().getString(R.string.volume_odi_captions_hint_enable);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ViewCompat.replaceAccessibilityAction(this, accessibilityActionCompat, string, anonymousClass1);
        announceForAccessibility(this.captionsEnabled ? getContext().getString(R.string.volume_odi_captions_hint_enable) : getContext().getString(R.string.volume_odi_captions_hint_disable));
        Runnable imageResourceAsync = setImageResourceAsync(this.captionsEnabled ? R.drawable.systemui_icon_volume_odi_captions : R.drawable.systemui_icon_volume_odi_captions_disabled);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$loadIcon = imageResourceAsync;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public final void setOnConfirmedTapListener(ConfirmedTapListener confirmedTapListener) {
        this.confirmedTapListener = confirmedTapListener;
    }
}

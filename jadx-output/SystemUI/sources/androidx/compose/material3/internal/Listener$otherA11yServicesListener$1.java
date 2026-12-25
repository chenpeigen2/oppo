package androidx.compose.material3.internal;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.MutableState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Listener$otherA11yServicesListener$1 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public MutableState switchAccessEnabled$delegate;
    public /* synthetic */ Listener this$0;
    public MutableState voiceAccessEnabled$delegate;

    public final boolean getSwitchAccessEnabled() {
        return ((Boolean) this.switchAccessEnabled$delegate.getValue()).booleanValue();
    }

    public final boolean getVoiceAccessEnabled() {
        return ((Boolean) this.voiceAccessEnabled$delegate.getValue()).booleanValue();
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        setSwitchAccessEnabled(Listener.getSwitchAccessEnabled(accessibilityManager));
        setVoiceAccessEnabled(Listener.getVoiceAccessEnabled(accessibilityManager));
    }

    public final void setSwitchAccessEnabled(boolean z) {
        this.switchAccessEnabled$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setVoiceAccessEnabled(boolean z) {
        this.voiceAccessEnabled$delegate.setValue(Boolean.valueOf(z));
    }
}

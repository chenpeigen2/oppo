package androidx.compose.material3.internal;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Listener implements AccessibilityManager.AccessibilityStateChangeListener, State {
    private final MutableState accessibilityEnabled$delegate;
    public final boolean listenToSwitchAccessState;
    public final boolean listenToVoiceAccessState;
    private final Listener$otherA11yServicesListener$1 otherA11yServicesListener;
    private final Listener$touchExplorationListener$1 touchExplorationListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Api33Impl {
        public static final Api33Impl INSTANCE = new Api33Impl();

        public static final void addAccessibilityServicesStateChangeListener(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityServicesStateChangeListener accessibilityServicesStateChangeListener) {
            accessibilityManager.addAccessibilityServicesStateChangeListener(accessibilityServicesStateChangeListener);
        }

        public static final void removeAccessibilityServicesStateChangeListener(AccessibilityManager accessibilityManager, AccessibilityManager.AccessibilityServicesStateChangeListener accessibilityServicesStateChangeListener) {
            accessibilityManager.removeAccessibilityServicesStateChangeListener(accessibilityServicesStateChangeListener);
        }
    }

    public Listener(boolean z, boolean z2, boolean z3) {
        Listener$touchExplorationListener$1 listener$touchExplorationListener$1;
        this.listenToSwitchAccessState = z2;
        this.listenToVoiceAccessState = z3;
        Boolean bool = Boolean.FALSE;
        this.accessibilityEnabled$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        Listener$otherA11yServicesListener$1 listener$otherA11yServicesListener$1 = null;
        if (z) {
            listener$touchExplorationListener$1 = new Listener$touchExplorationListener$1();
            listener$touchExplorationListener$1.enabled$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
            VarHandle.storeStoreFence();
        } else {
            listener$touchExplorationListener$1 = null;
        }
        this.touchExplorationListener = listener$touchExplorationListener$1;
        if (z2 || z3) {
            listener$otherA11yServicesListener$1 = new Listener$otherA11yServicesListener$1();
            listener$otherA11yServicesListener$1.this$0 = this;
            listener$otherA11yServicesListener$1.switchAccessEnabled$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
            listener$otherA11yServicesListener$1.voiceAccessEnabled$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
            VarHandle.storeStoreFence();
        }
        this.otherA11yServicesListener = listener$otherA11yServicesListener$1;
    }

    private final boolean getAccessibilityEnabled() {
        return ((Boolean) this.accessibilityEnabled$delegate.getValue()).booleanValue();
    }

    public static boolean getSwitchAccessEnabled(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && StringsKt__StringsKt.contains((CharSequence) settingsActivityName, (CharSequence) "SwitchAccess", true)) {
                return true;
            }
        }
        return false;
    }

    public static boolean getVoiceAccessEnabled(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && StringsKt__StringsKt.contains((CharSequence) settingsActivityName, (CharSequence) "VoiceAccess", true)) {
                return true;
            }
        }
        return false;
    }

    private final void setAccessibilityEnabled(boolean z) {
        this.accessibilityEnabled$delegate.setValue(Boolean.valueOf(z));
    }

    public final boolean getListenToSwitchAccessState() {
        return this.listenToSwitchAccessState;
    }

    public final boolean getListenToVoiceAccessState() {
        return this.listenToVoiceAccessState;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0030  */
    @Override // androidx.compose.runtime.State
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean getValue() {
        /*
            r2 = this;
            boolean r0 = r2.getAccessibilityEnabled()
            if (r0 == 0) goto L30
            androidx.compose.material3.internal.Listener$touchExplorationListener$1 r0 = r2.touchExplorationListener
            r1 = 1
            if (r0 == 0) goto L12
            boolean r0 = r0.getEnabled()
            if (r0 != r1) goto L12
            goto L31
        L12:
            boolean r0 = r2.listenToSwitchAccessState
            if (r0 == 0) goto L21
            androidx.compose.material3.internal.Listener$otherA11yServicesListener$1 r0 = r2.otherA11yServicesListener
            if (r0 == 0) goto L21
            boolean r0 = r0.getSwitchAccessEnabled()
            if (r0 != r1) goto L21
            goto L31
        L21:
            boolean r0 = r2.listenToVoiceAccessState
            if (r0 == 0) goto L30
            androidx.compose.material3.internal.Listener$otherA11yServicesListener$1 r2 = r2.otherA11yServicesListener
            if (r2 == 0) goto L30
            boolean r2 = r2.getVoiceAccessEnabled()
            if (r2 != r1) goto L30
            goto L31
        L30:
            r1 = 0
        L31:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.Listener.getValue():java.lang.Boolean");
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        setAccessibilityEnabled(z);
    }

    public final void register(AccessibilityManager accessibilityManager) {
        setAccessibilityEnabled(accessibilityManager.isEnabled());
        accessibilityManager.addAccessibilityStateChangeListener(this);
        Listener$touchExplorationListener$1 listener$touchExplorationListener$1 = this.touchExplorationListener;
        if (listener$touchExplorationListener$1 != null) {
            listener$touchExplorationListener$1.setEnabled(accessibilityManager.isTouchExplorationEnabled());
            accessibilityManager.addTouchExplorationStateChangeListener(listener$touchExplorationListener$1);
        }
        Listener$otherA11yServicesListener$1 listener$otherA11yServicesListener$1 = this.otherA11yServicesListener;
        if (listener$otherA11yServicesListener$1 != null) {
            listener$otherA11yServicesListener$1.setSwitchAccessEnabled(getSwitchAccessEnabled(accessibilityManager));
            listener$otherA11yServicesListener$1.setVoiceAccessEnabled(getVoiceAccessEnabled(accessibilityManager));
            Api33Impl.addAccessibilityServicesStateChangeListener(accessibilityManager, listener$otherA11yServicesListener$1);
        }
    }

    public final void unregister(AccessibilityManager accessibilityManager) {
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        Listener$touchExplorationListener$1 listener$touchExplorationListener$1 = this.touchExplorationListener;
        if (listener$touchExplorationListener$1 != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(listener$touchExplorationListener$1);
        }
        Listener$otherA11yServicesListener$1 listener$otherA11yServicesListener$1 = this.otherA11yServicesListener;
        if (listener$otherA11yServicesListener$1 != null) {
            Api33Impl.removeAccessibilityServicesStateChangeListener(accessibilityManager, listener$otherA11yServicesListener$1);
        }
    }
}

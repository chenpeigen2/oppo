package com.oplus.systemui.keyguard.presentation.wrapper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.google.android.collect.Lists;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplus.systemui.keyguard.presentation.wrapper.PresentationLockoutManager;
import com.oplus.systemui.keyguard.view.PcPresentation;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class KeyguardSecurityModelWrapper extends KeyguardUpdateMonitorCallback implements OlockStateUtil.IOlockStateChangedCallback, PresentationLockoutManager.PresentationLockoutObserver {
    public static final Companion Companion = new Companion();
    public static final String OPLUS_COMPONENT_SAFE_PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    public static final String TAG = "KeyguardSecurityModelWrapper";
    private final BroadcastDispatcher broadcastDispatcher;
    private final BroadcastReceiver broadcastReceiver;
    private final Context context;
    private final String findPhoneLockKeyguardAction;
    private final KeyguardSecurityModel keyguardSecurityModel;
    private final KeyguardStateController keyguardStateController;
    private final SelectedUserInteractor selectedUserInteractor;
    private final KeyguardUpdateMonitor updateMonitor;
    private final ArrayList<ISecurityModeChangeCallback> callbacks = Lists.newArrayList();
    private PresentationSecurityMode lastSecurityMode = PresentationSecurityMode.Default;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ISecurityModeChangeCallback {
        void onSecurityModeChanged(PresentationSecurityMode presentationSecurityMode, PresentationSecurityMode presentationSecurityMode2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PresentationSecurityMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PresentationSecurityMode[] $VALUES;
        public static final PresentationSecurityMode Default;
        public static final PresentationSecurityMode None;
        public static final PresentationSecurityMode PIN;
        public static final PresentationSecurityMode PINFour;
        public static final PresentationSecurityMode PINSix;
        public static final PresentationSecurityMode Password;
        public static final PresentationSecurityMode Pattern;
        public static final PresentationSecurityMode SimPin;
        public static final PresentationSecurityMode SimPuk;
        private final KeyguardSecurityModel.SecurityMode value;

        static {
            PresentationSecurityMode presentationSecurityMode = new PresentationSecurityMode("Default", 0, KeyguardSecurityModel.SecurityMode.Invalid);
            Default = presentationSecurityMode;
            PresentationSecurityMode presentationSecurityMode2 = new PresentationSecurityMode("None", 1, KeyguardSecurityModel.SecurityMode.None);
            None = presentationSecurityMode2;
            PresentationSecurityMode presentationSecurityMode3 = new PresentationSecurityMode("Pattern", 2, KeyguardSecurityModel.SecurityMode.Pattern);
            Pattern = presentationSecurityMode3;
            PresentationSecurityMode presentationSecurityMode4 = new PresentationSecurityMode("Password", 3, KeyguardSecurityModel.SecurityMode.Password);
            Password = presentationSecurityMode4;
            PresentationSecurityMode presentationSecurityMode5 = new PresentationSecurityMode("PIN", 4, KeyguardSecurityModel.SecurityMode.PIN);
            PIN = presentationSecurityMode5;
            PresentationSecurityMode presentationSecurityMode6 = new PresentationSecurityMode("PINFour", 5, KeyguardSecurityModel.SecurityMode.PINFour);
            PINFour = presentationSecurityMode6;
            PresentationSecurityMode presentationSecurityMode7 = new PresentationSecurityMode("PINSix", 6, KeyguardSecurityModel.SecurityMode.PINSix);
            PINSix = presentationSecurityMode7;
            PresentationSecurityMode presentationSecurityMode8 = new PresentationSecurityMode("SimPin", 7, KeyguardSecurityModel.SecurityMode.SimPin);
            SimPin = presentationSecurityMode8;
            PresentationSecurityMode presentationSecurityMode9 = new PresentationSecurityMode("SimPuk", 8, KeyguardSecurityModel.SecurityMode.SimPuk);
            SimPuk = presentationSecurityMode9;
            PresentationSecurityMode[] presentationSecurityModeArr = {presentationSecurityMode, presentationSecurityMode2, presentationSecurityMode3, presentationSecurityMode4, presentationSecurityMode5, presentationSecurityMode6, presentationSecurityMode7, presentationSecurityMode8, presentationSecurityMode9};
            $VALUES = presentationSecurityModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(presentationSecurityModeArr);
        }

        public PresentationSecurityMode(String str, int i, KeyguardSecurityModel.SecurityMode securityMode) {
            this.value = securityMode;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PresentationSecurityMode valueOf(String str) {
            return (PresentationSecurityMode) Enum.valueOf(PresentationSecurityMode.class, str);
        }

        public static PresentationSecurityMode[] values() {
            return (PresentationSecurityMode[]) $VALUES.clone();
        }

        public final KeyguardSecurityModel.SecurityMode getValue() {
            return this.value;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyguardSecurityModel.SecurityMode.values().length];
            try {
                iArr[8] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[7] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[3] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[5] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[6] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public KeyguardSecurityModelWrapper(Context context, KeyguardSecurityModel keyguardSecurityModel, SelectedUserInteractor selectedUserInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, BroadcastDispatcher broadcastDispatcher) {
        this.context = context;
        this.keyguardSecurityModel = keyguardSecurityModel;
        this.selectedUserInteractor = selectedUserInteractor;
        this.updateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.broadcastDispatcher = broadcastDispatcher;
        this.findPhoneLockKeyguardAction = context.getString(R.string.findphone_lock_keyguard_action);
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (Intrinsics.areEqual(this.this$0.findPhoneLockKeyguardAction, intent.getAction())) {
                    KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode = this.this$0.lastSecurityMode;
                    KeyguardSecurityModelWrapper.PresentationSecurityMode securityMode = this.this$0.getSecurityMode();
                    KgdLogUtil.i(KeyguardSecurityModelWrapper.TAG, "onReceive: " + this.this$0.findPhoneLockKeyguardAction + ", oldSecurityMode=" + presentationSecurityMode + ", newSecurityMode=" + securityMode);
                    if (presentationSecurityMode != securityMode) {
                        this.this$0.notifySecurityModeChanged(presentationSecurityMode, securityMode);
                    }
                }
            }
        };
        this.broadcastReceiver = broadcastReceiver;
        keyguardUpdateMonitor.registerCallback(this);
        OlockStateUtil.registerCallback(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(context.getString(R.string.findphone_lock_keyguard_action));
        broadcastDispatcher.registerReceiver(broadcastReceiver, intentFilter, null, null, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
        PresentationLockoutManager.INSTANCE.addPresentationLockoutCallback(this);
    }

    public PresentationSecurityMode getSecurityMode() {
        PresentationSecurityMode presentationSecurityMode;
        int selectedUserId = this.selectedUserInteractor.getSelectedUserId();
        KeyguardSecurityModel.SecurityMode securityMode = this.keyguardSecurityModel.getSecurityMode(selectedUserId);
        boolean userHasTrust = this.updateMonitor.getUserHasTrust(selectedUserId);
        boolean z = ((KeyguardStateControllerImpl) this.keyguardStateController).mCanDismissLockScreen;
        boolean z2 = 1 == Settings.Secure.getInt(this.context.getContentResolver(), LockDeadUtil.LOCK_DEAD_STATE, 0);
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() || z2) {
            PresentationSecurityMode presentationSecurityMode2 = PresentationSecurityMode.Default;
            this.lastSecurityMode = presentationSecurityMode2;
            return presentationSecurityMode2;
        }
        if (userHasTrust || z) {
            PresentationSecurityMode presentationSecurityMode3 = PresentationSecurityMode.None;
            this.lastSecurityMode = presentationSecurityMode3;
            return presentationSecurityMode3;
        }
        switch (securityMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[securityMode.ordinal()]) {
            case 1:
                presentationSecurityMode = PresentationSecurityMode.PINSix;
                break;
            case 2:
                presentationSecurityMode = PresentationSecurityMode.PINFour;
                break;
            case 3:
                presentationSecurityMode = PresentationSecurityMode.None;
                break;
            case 4:
                presentationSecurityMode = PresentationSecurityMode.Pattern;
                break;
            case 5:
                presentationSecurityMode = PresentationSecurityMode.PIN;
                break;
            case 6:
                presentationSecurityMode = PresentationSecurityMode.Password;
                break;
            case 7:
                presentationSecurityMode = PresentationSecurityMode.SimPin;
                break;
            case 8:
                presentationSecurityMode = PresentationSecurityMode.SimPuk;
                break;
            default:
                presentationSecurityMode = PresentationSecurityMode.Default;
                break;
        }
        this.lastSecurityMode = presentationSecurityMode;
        return presentationSecurityMode;
    }

    public final void notifySecurityModeChanged(PresentationSecurityMode presentationSecurityMode, PresentationSecurityMode presentationSecurityMode2) {
        KgdLogUtil.i(TAG, "notifySecurityModeChanged: oldSecurityMode=" + presentationSecurityMode + ", newSecurityMode=" + presentationSecurityMode2);
        Iterator<ISecurityModeChangeCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            it.next().onSecurityModeChanged(presentationSecurityMode, presentationSecurityMode2);
        }
    }

    @Override // com.android.systemui.statusbar.OlockStateUtil.IOlockStateChangedCallback
    public final void onOlockStateChanged(boolean z) {
        final PresentationSecurityMode presentationSecurityMode = this.lastSecurityMode;
        final PresentationSecurityMode securityMode = getSecurityMode();
        KgdLogUtil.i(TAG, "onOlockStateChanged: safeModeEnable=" + OlockStateUtil.INSTANCE.getSafeModeEnable() + ", oldSecurityMode=" + presentationSecurityMode + ", newSecurityMode=" + securityMode);
        if (presentationSecurityMode != securityMode) {
            SystemUIThreadUtil.runOnUiThread(new Runnable() { // from class: com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper.onOlockStateChanged.1
                @Override // java.lang.Runnable
                public final void run() {
                    KeyguardSecurityModelWrapper.this.notifySecurityModeChanged(presentationSecurityMode, securityMode);
                }
            });
        }
    }

    public final void onPresentationLockout() {
        KgdLogUtil.i(TAG, "onPresentationLockout");
        ArrayList<ISecurityModeChangeCallback> arrayList = this.callbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ISecurityModeChangeCallback iSecurityModeChangeCallback = arrayList.get(i);
            i++;
            ((PcPresentation) iSecurityModeChangeCallback).onLockout();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSimStateChanged(int i, int i2, int i3) {
        PresentationSecurityMode presentationSecurityMode;
        PresentationSecurityMode securityMode;
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(i3, TAG, FloatList$$ExternalSyntheticOutline0.m("onSimStateChanged: subId=", i, i2, ", slotId=", ", simState="));
        if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 5) && (presentationSecurityMode = this.lastSecurityMode) != (securityMode = getSecurityMode())) {
            notifySecurityModeChanged(presentationSecurityMode, securityMode);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTrustChanged(int i) {
        if (this.selectedUserInteractor.getSelectedUserId() != i) {
            return;
        }
        boolean userHasTrust = this.updateMonitor.getUserHasTrust(i);
        boolean z = ((KeyguardStateControllerImpl) this.keyguardStateController).mCanDismissLockScreen;
        PresentationSecurityMode presentationSecurityMode = this.lastSecurityMode;
        PresentationSecurityMode securityMode = getSecurityMode();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onTrustChanged: userId=", i, ", trusted=", ", canDismissLockScreen=", userHasTrust);
        sbM.append(z);
        sbM.append(", oldSecurityMode=");
        sbM.append(presentationSecurityMode);
        sbM.append(", newSecurityMode=");
        sbM.append(securityMode);
        KgdLogUtil.i(TAG, sbM.toString());
        if (presentationSecurityMode != securityMode) {
            notifySecurityModeChanged(presentationSecurityMode, securityMode);
        }
    }

    public final void registerCallback(ISecurityModeChangeCallback iSecurityModeChangeCallback) {
        this.callbacks.add(iSecurityModeChangeCallback);
    }

    public final void unRegisterCallback(ISecurityModeChangeCallback iSecurityModeChangeCallback) {
        if (this.callbacks.contains(iSecurityModeChangeCallback)) {
            this.callbacks.remove(iSecurityModeChangeCallback);
        }
    }
}

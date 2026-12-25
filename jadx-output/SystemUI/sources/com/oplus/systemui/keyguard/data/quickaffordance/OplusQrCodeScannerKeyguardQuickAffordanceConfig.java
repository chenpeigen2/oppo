package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.qrcodescanner.controller.QRCodeScannerController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import dagger.Lazy;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQrCodeScannerKeyguardQuickAffordanceConfig extends OplusStartButtonAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQrCodeScannerKeyguardQuickAffordanceConfig";
    private final Lazy controller;
    private final String key;
    private final Flow lockScreenState;
    public final int pickerIconResourceId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusQrCodeScannerKeyguardQuickAffordanceConfig(Context context, Lazy lazy) {
        super(context);
        this.controller = lazy;
        this.key = "qr_code_scanner";
        this.pickerIconResourceId = R.drawable.affordance_scanner_new;
        this.lockScreenState = FlowConflatedKt.conflatedCallbackFlow(new OplusQrCodeScannerKeyguardQuickAffordanceConfig$lockScreenState$1(this, null));
    }

    public static final KeyguardQuickAffordanceConfig.LockScreenState access$state(OplusQrCodeScannerKeyguardQuickAffordanceConfig oplusQrCodeScannerKeyguardQuickAffordanceConfig) {
        QRCodeScannerController qRCodeScannerController = (QRCodeScannerController) oplusQrCodeScannerKeyguardQuickAffordanceConfig.controller.get();
        return (qRCodeScannerController.isAbleToLaunchScannerActivity() && qRCodeScannerController.mConfigEnableLockScreenButton && KeyguardSettingUtil.Companion.getQrScannerAvailable(oplusQrCodeScannerKeyguardQuickAffordanceConfig.getContext())) ? new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_scanner_new, new ContentDescription.Resource(R.string.oplus_qr_code_scanner_title))) : KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return this.key;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return this.pickerIconResourceId;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        return (((QRCodeScannerController) this.controller.get()).isAbleToLaunchScannerActivity() && ((QRCodeScannerController) this.controller.get()).mConfigEnableLockScreenButton) ? new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null) : KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity(((QRCodeScannerController) this.controller.get()).getIntent(), true);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.oplus_qr_code_scanner_title);
    }
}

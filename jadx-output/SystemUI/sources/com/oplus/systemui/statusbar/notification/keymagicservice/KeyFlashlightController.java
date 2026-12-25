package com.oplus.systemui.statusbar.notification.keymagicservice;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.oplus.systemui.statusbar.notification.flashlight.seeding.FlashlightSeedling;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyFlashlightController extends KeyBaseController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyFlashlightController";
    private final Context context;
    public boolean flashlightAvailable;
    private final KeyFlashlightController$flashlightAvailableListener$1 flashlightAvailableListener;
    private final FlashlightController flashlightController;
    private final FlashlightSeedling flashlightSeedling;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy shadeController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public KeyFlashlightController(Context context, FlashlightController flashlightController, FlashlightSeedling flashlightSeedling, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy) {
        super(context, keyguardUpdateMonitor, lazy);
        this.context = context;
        this.flashlightController = flashlightController;
        this.flashlightSeedling = flashlightSeedling;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.shadeController = lazy;
        this.flashlightAvailable = ((FlashlightControllerImpl) flashlightController).isAvailable();
        KeyFlashlightController$flashlightAvailableListener$1 keyFlashlightController$flashlightAvailableListener$1 = new KeyFlashlightController$flashlightAvailableListener$1();
        keyFlashlightController$flashlightAvailableListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.flashlightAvailableListener = keyFlashlightController$flashlightAvailableListener$1;
    }

    public final void closeFlashlight(int i) {
        if (!((FlashlightControllerImpl) this.flashlightController).isEnabled()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "flashlight already close", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "close flashlight", null, 8);
        this.flashlightController.setFlashlightFromUser(false);
        this.flashlightSeedling.updateFlashlightSeeding(this.context, i, 1);
        dissmissNotificationCenter();
    }

    @Override // com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController
    public Message handleActionButtonClick() {
        boolean zIsOnKeyGuard = isOnKeyGuard();
        boolean zIsEnabled = ((FlashlightControllerImpl) this.flashlightController).isEnabled();
        boolean zIsScreenOn = isScreenOn();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("handleActionButtonClick, isOnKeyguard=", ", isEnabled=", ", isScreenOn=", zIsOnKeyGuard, zIsEnabled);
        sbM.append(zIsScreenOn);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        if (isOnKeyGuard() && !isScreenOn()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "ButtonClick on keyguard and screen is off. Ignore!", null, 8);
            return null;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        Bundle bundle = new Bundle();
        if (this.flashlightAvailable) {
            boolean zIsEnabled2 = ((FlashlightControllerImpl) this.flashlightController).isEnabled();
            Context context = this.context;
            if (zIsEnabled2) {
                bundle.putString(KeyBaseController.MAGIC_KEY_FLUID_CLOUD_TEXT, context.getString(R.string.magic_key_state_on));
                bundle.putInt(KeyBaseController.MAGIC_KEY_RES_ID, R.drawable.magic_key_flashlight_off_icon);
                bundle.putString(KeyBaseController.MAGIC_KEY_RES_NAME, this.context.getResources().getResourceEntryName(R.drawable.magic_key_flashlight_off_icon));
                bundle.putString(KeyBaseController.MAGIC_KEY_SIDE_TEXT, this.context.getString(R.string.magic_key_flashlight_long_press_off));
            } else {
                bundle.putString(KeyBaseController.MAGIC_KEY_FLUID_CLOUD_TEXT, context.getString(R.string.magic_key_state_off));
                bundle.putInt(KeyBaseController.MAGIC_KEY_RES_ID, R.drawable.magic_key_flashlight_off_icon);
                bundle.putString(KeyBaseController.MAGIC_KEY_RES_NAME, this.context.getResources().getResourceEntryName(R.drawable.magic_key_flashlight_off_icon));
                bundle.putString(KeyBaseController.MAGIC_KEY_SIDE_TEXT, this.context.getString(R.string.magic_key_flashlight_long_press_on));
            }
        } else {
            bundle.putString(KeyBaseController.MAGIC_KEY_FLUID_CLOUD_TEXT, this.context.getString(R.string.magic_key_state_Unavailable));
            bundle.putInt(KeyBaseController.MAGIC_KEY_RES_ID, R.drawable.magic_key_flashlight_unavailable_icon);
            bundle.putString(KeyBaseController.MAGIC_KEY_RES_NAME, this.context.getResources().getResourceEntryName(R.drawable.magic_key_flashlight_unavailable_icon));
            bundle.putString(KeyBaseController.MAGIC_KEY_SIDE_TEXT, this.context.getString(R.string.magic_key_flashlight_long_press_on));
        }
        if (this.flashlightSeedling.getFlashlightCardState()) {
            bundle.putString(KeyBaseController.MAGIC_KEY_ONLY_SHOE_SIDE_ANIM, "true");
        }
        bundle.putString(KeyBaseController.MAGIC_KEY_APP_NAME, "com.android.systemui");
        messageObtain.setData(bundle);
        return messageObtain;
    }

    @Override // com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController
    public Message handleActionButtonLongPress() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("handleActionButtonLongPress, isOnKeyguard=", ", isEnabled=", isOnKeyGuard(), ((FlashlightControllerImpl) this.flashlightController).isEnabled()), null, 8);
        if (!this.flashlightAvailable) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "ButtonLongPress flashlightAvailable is false", null, 8);
            return setBundleButtonLongPressValue();
        }
        if (((FlashlightControllerImpl) this.flashlightController).isEnabled()) {
            closeFlashlight(3);
        } else if (((FlashlightControllerImpl) this.flashlightController).isEnabled()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "flashlight already open", null, 8);
        } else {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "open flashlight", null, 8);
            this.flashlightSeedling.setTriggerFlashlightOnFromMagicKey(true);
            this.flashlightController.setFlashlightFromUser(true);
            dissmissNotificationCenter();
        }
        if (isOnKeyGuard()) {
            return setBundleButtonLongPressValue();
        }
        return null;
    }

    @Override // com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController
    public final void onCrate() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "init call back", null, 8);
        ((FlashlightControllerImpl) this.flashlightController).addCallback(this.flashlightAvailableListener);
        this.flashlightAvailable = ((FlashlightControllerImpl) this.flashlightController).isAvailable();
        super.onCrate();
    }

    @Override // com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController
    public final void onDestroy() {
        ((FlashlightControllerImpl) this.flashlightController).removeCallback(this.flashlightAvailableListener);
    }

    public final Message setBundleButtonLongPressValue() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        Bundle bundle = new Bundle();
        if (this.flashlightAvailable) {
            bundle.putString(KeyBaseController.MAGIC_KEY_START_RESULT, KeyBaseController.VALUE_START_RESULT_CLOSE);
        } else {
            bundle.putString(KeyBaseController.MAGIC_KEY_LONG_PRESS_ERR_TEXT, this.context.getString(R.string.magic_key_state_Unavailable));
            bundle.putInt(KeyBaseController.MAGIC_KEY_RES_ID, R.drawable.magic_key_flashlight_unavailable_icon);
            bundle.putString(KeyBaseController.MAGIC_KEY_RES_NAME, this.context.getResources().getResourceEntryName(R.drawable.magic_key_flashlight_unavailable_icon));
            bundle.putString(KeyBaseController.MAGIC_KEY_START_RESULT, KeyBaseController.VALUE_START_RESULT_ERROR);
            bundle.putString(KeyBaseController.MAGIC_KEY_APP_NAME, "com.android.systemui");
        }
        messageObtain.setData(bundle);
        return messageObtain;
    }
}

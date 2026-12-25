package com.oplus.deviceplugin.sdk.utils;

import com.oplus.deviceplugin.sdk.entity.DeviceType;
import com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ViewExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceType.values().length];
            try {
                iArr[DeviceType.TV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceType.WATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceType.E_BADGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceType.WRISTBAND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeviceType.HEADSET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeviceType.LAMP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DeviceType.AIR_CONDITIONER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DeviceType.SMART_AIR_CONDITIONER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DeviceType.SMART_WASH_MACHINE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[DeviceType.SMART_WATER_HEATER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[DeviceType.SMART_ELECTRIC_FAN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[DeviceType.COMPUTER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[DeviceType.MACBOOK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[DeviceType.IMAC.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[DeviceType.PAD.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[DeviceType.CAR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[DeviceType.PENCIL.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[DeviceType.PHONE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[DeviceType.IPHONE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[DeviceType.CAMERA.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[DeviceType.KEYBOARD.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[DeviceType.BTDEVICE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[DeviceType.BT_AIRPODS.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[DeviceType.NAS_FEINIU.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[DeviceType.BT_SONY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[DeviceType.BT_EDIFIER.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[DeviceType.BT_BASEUS.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[DeviceType.BT_CLEER.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void bindBackGround(BatteryCircularProgressLayout batteryCircularProgressLayout) {
        batteryCircularProgressLayout.d.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0129, code lost:
    
        if (com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.isOnlyRightBattery(r11) != false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0430, code lost:
    
        if (com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.isOnlyRightBattery(r11) != false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0432, code lost:
    
        r10.setDeviceIconWithAnimation(com.android.systemui.R.drawable.icon_headset_right);
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0436, code lost:
    
        r10.setDeviceIconWithAnimation(com.android.systemui.R.drawable.icon_headset_without_box);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.isOnlyRightBattery(r11) != false) goto L348;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bindDeviceIcon(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r10, com.oplus.deviceplugin.sdk.entity.PanelDevice r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.utils.ViewExtKt.bindDeviceIcon(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout, com.oplus.deviceplugin.sdk.entity.PanelDevice, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0144, code lost:
    
        if (com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.isOnlyRightBattery(r12) != false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0148, code lost:
    
        if (r0 != false) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x04a0, code lost:
    
        if (com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.isOnlyRightBattery(r12) != false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x04a2, code lost:
    
        r11.setDeviceIconWithAnimation(com.android.systemui.R.drawable.icon_headset_right);
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x04a6, code lost:
    
        if (r0 != false) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x04a8, code lost:
    
        r12 = com.android.systemui.R.drawable.icon_headset_without_box_unusable_blur;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c1, code lost:
    
        if (com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.isOnlyRightBattery(r12) != false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c5, code lost:
    
        if (r0 != false) goto L422;
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0426  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bindDeviceIconBlurDisable(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r11, com.oplus.deviceplugin.sdk.entity.PanelDevice r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 1350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.utils.ViewExtKt.bindDeviceIconBlurDisable(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout, com.oplus.deviceplugin.sdk.entity.PanelDevice, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0449  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bindDeviceIconGlobalTheme(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r10, com.oplus.deviceplugin.sdk.entity.PanelDevice r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.utils.ViewExtKt.bindDeviceIconGlobalTheme(com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout, com.oplus.deviceplugin.sdk.entity.PanelDevice, boolean):void");
    }
}

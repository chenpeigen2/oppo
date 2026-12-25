package com.oplus.systemui.usb;

import android.app.NotificationManager;
import android.os.Handler;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.usb.UsbService;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UsbService$$ExternalSyntheticLambda15 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UsbService f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ UsbService$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        Handler handler2;
        String str;
        switch (this.$r8$classId) {
            case 0:
                UsbService usbService = this.f$0;
                int i = this.f$1;
                int i2 = UsbService.$r8$clinit;
                if (!usbService.isZQVersionUsbEnable()) {
                    usbService.mCurrentSelectType = i;
                    if (i != 0) {
                        if (i != 1) {
                            if (2 != i) {
                                if (3 != i) {
                                    if (4 != i) {
                                        if (5 == i) {
                                            FeatureOption.INSTANCE.getClass();
                                            if (FeatureOption.isSupportReverseCharging()) {
                                                usbService.mNeedShowUsbDialog = false;
                                                usbService.mUsbManager.setCurrentFunction(PersonalityData.NONE_LIVE_CLOCK, true);
                                                LogUtil.d(LogUtil.TAG_COMMON, "UsbService", "setCurrentFunction reverseCharge  mCurrentPowerRole:" + usbService.mCurrentPowerRole + " ,mNotificationManager:" + usbService.mNotificationManager + " ,mBgHandler:" + usbService.mBgHandler);
                                                if (usbService.mCurrentPowerRole == 1) {
                                                    usbService.saveSelectTypeIfNeeded(5);
                                                    usbService.updateUsbNotification(5, usbService.mContext);
                                                    break;
                                                } else {
                                                    NotificationManager notificationManager = usbService.mNotificationManager;
                                                    if (notificationManager != null && (handler = usbService.mBgHandler) != null) {
                                                        handler.post(new UsbService.CancelNotificationHandler(notificationManager, 10004));
                                                        usbService.mBgHandler.post(new UsbService.CancelNotificationHandler(usbService.mNotificationManager, 10005));
                                                    }
                                                    usbService.mOperate = 2;
                                                    OplusUsbBackend.getInstance(usbService.mContext).setPowerRole(1);
                                                    usbService.mMyHandler.sendEmptyMessageDelayed(4, 4000L);
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        usbService.mUsbManager.setCurrentFunction("midi", true);
                                        LogUtil.d(LogUtil.TAG_COMMON, "UsbService", "setCurrentFunction midi");
                                        break;
                                    }
                                } else {
                                    usbService.mUsbManager.setCurrentFunction("rndis", true);
                                    LogUtil.d(LogUtil.TAG_COMMON, "UsbService", "setCurrentFunction usb tethering");
                                    break;
                                }
                            } else {
                                usbService.mUsbManager.setCurrentFunction("ptp", true);
                                LogUtil.d(LogUtil.TAG_COMMON, "UsbService", "setCurrentFunction_ptp when image");
                                break;
                            }
                        } else {
                            FeatureOption.INSTANCE.getClass();
                            FeatureOption.isPlatformMTK();
                            usbService.mUsbManager.setCurrentFunction("mtp", true);
                            LogUtil.d(LogUtil.TAG_COMMON, "UsbService", "setCurrentFunction mtp when file");
                            break;
                        }
                    } else {
                        usbService.mUsbManager.setCurrentFunction(PersonalityData.NONE_LIVE_CLOCK, true);
                        LogUtil.d(LogUtil.TAG_COMMON, "UsbService", "setCurrentFunction when only charge  mCurrentPowerRole:" + usbService.mCurrentPowerRole + " ,mNotificationManager:" + usbService.mNotificationManager + " ,mBgHandler:" + usbService.mBgHandler);
                        FeatureOption.INSTANCE.getClass();
                        if (FeatureOption.isSupportReverseCharging()) {
                            usbService.mNeedShowUsbDialog = false;
                            if (usbService.mCurrentPowerRole == 2) {
                                usbService.saveSelectTypeIfNeeded(0);
                                usbService.updateUsbNotification(0, usbService.mContext);
                                break;
                            } else {
                                NotificationManager notificationManager2 = usbService.mNotificationManager;
                                if (notificationManager2 != null && (handler2 = usbService.mBgHandler) != null) {
                                    handler2.post(new UsbService.CancelNotificationHandler(notificationManager2, 10005));
                                }
                                usbService.mOperate = 1;
                                OplusUsbBackend.getInstance(usbService.mContext).setPowerRole(2);
                                usbService.mMyHandler.sendEmptyMessageDelayed(3, 4000L);
                                break;
                            }
                        }
                    }
                } else {
                    usbService.mUsbManager.setCurrentFunction(usbService.mOnlyChargeFunction, false);
                    usbService.mCurrentSelectType = 4;
                    LogUtil.d(LogUtil.TAG_COMMON, "UsbService", "isUsbTransferAllowed = setCurrentFunction only charge in ZQ version.");
                    break;
                }
                break;
            default:
                UsbService usbService2 = this.f$0;
                int i3 = this.f$1;
                if (usbService2.mUsbSelectDialog != null) {
                    if (usbService2.mUsbSelectDialog.isShowing()) {
                        str = "showing";
                    } else {
                        str = "not showing, usb connected = " + usbService2.mUsbConnected;
                    }
                    LogUtil.i(LogUtil.TAG_COMMON, "UsbService", "authentication failed when change usb mode, usb dialog ".concat(str));
                    if (!usbService2.mUsbSelectDialog.isShowing()) {
                        usbService2.reshowDialog(false);
                        break;
                    } else {
                        int choiceListCheckedIndex = usbService2.getChoiceListCheckedIndex(i3);
                        if (choiceListCheckedIndex != -1 && usbService2.mUsbSelectDialog.getListView() != null) {
                            usbService2.mUsbSelectDialog.getListView().setItemChecked(choiceListCheckedIndex, true);
                            break;
                        }
                    }
                } else {
                    LogUtil.w(LogUtil.TAG_COMMON, "UsbService", "authentication failed usb select dialog is null");
                    break;
                }
                break;
        }
    }
}

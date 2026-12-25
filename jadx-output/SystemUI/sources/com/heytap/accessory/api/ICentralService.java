package com.heytap.accessory.api;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.accessory.api.IDirectPairCallback;
import com.heytap.accessory.api.IDisPairCallback;
import com.heytap.accessory.api.IDisScanCallback;
import com.heytap.accessory.api.ILanCacheIpServiceCallback;
import com.heytap.accessory.api.INsdDevicesCallback;
import com.heytap.accessory.api.IPermissionCallback;
import com.heytap.accessory.api.IQRCodeContentCallback;
import com.heytap.accessory.bean.DeviceInfo;
import com.heytap.accessory.bean.DirectPairInfo;
import com.heytap.accessory.bean.Message;
import com.heytap.accessory.bean.PairSetting;
import com.heytap.accessory.bean.ScanSetting;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ICentralService extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.accessory.api.ICentralService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ICentralService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void cancelPair(DeviceInfo deviceInfo) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void cancelScan() {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void cancelScanV2(int i) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public boolean checkDiscoverability(int i) {
            return false;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void checkLocationIsAvailable(IPermissionCallback iPermissionCallback) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public int directPair(DirectPairInfo directPairInfo, IDirectPairCallback iDirectPairCallback) {
            return 0;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public int earlyPair(DeviceInfo deviceInfo) {
            return 0;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public boolean enableBlackScreenSenselessScan(boolean z) {
            return false;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void enableDiscoverability(int i, boolean z) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public int enableOnetScan(boolean z, IDisScanCallback iDisScanCallback) {
            return 0;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void findPairedLanDevices(INsdDevicesCallback iNsdDevicesCallback) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void getLanCacheIp(String str, ILanCacheIpServiceCallback iLanCacheIpServiceCallback) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void getQRCodeContent(Bundle bundle, IQRCodeContentCallback iQRCodeContentCallback) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public void saveParameters(Bundle bundle) {
        }

        @Override // com.heytap.accessory.api.ICentralService
        public int startInnerScan() {
            return 0;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public int startPair(PairSetting pairSetting, DeviceInfo deviceInfo, IDisPairCallback iDisPairCallback) {
            return 0;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public int startScan(ScanSetting scanSetting, Bundle bundle, IDisScanCallback iDisScanCallback) {
            return 0;
        }

        @Override // com.heytap.accessory.api.ICentralService
        public Message startScanV2(ScanSetting scanSetting, Bundle bundle, IDisScanCallback iDisScanCallback) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ICentralService {
        static final int TRANSACTION_cancelPair = 4;
        static final int TRANSACTION_cancelScan = 2;
        static final int TRANSACTION_cancelScanV2 = 17;
        static final int TRANSACTION_checkDiscoverability = 7;
        static final int TRANSACTION_checkLocationIsAvailable = 9;
        static final int TRANSACTION_directPair = 8;
        static final int TRANSACTION_earlyPair = 6;
        static final int TRANSACTION_enableBlackScreenSenselessScan = 18;
        static final int TRANSACTION_enableDiscoverability = 5;
        static final int TRANSACTION_enableOnetScan = 13;
        static final int TRANSACTION_findPairedLanDevices = 11;
        static final int TRANSACTION_getLanCacheIp = 10;
        static final int TRANSACTION_getQRCodeContent = 15;
        static final int TRANSACTION_saveParameters = 12;
        static final int TRANSACTION_startInnerScan = 14;
        static final int TRANSACTION_startPair = 3;
        static final int TRANSACTION_startScan = 1;
        static final int TRANSACTION_startScanV2 = 16;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements ICentralService {
            public static ICentralService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void cancelPair(DeviceInfo deviceInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (deviceInfo != null) {
                        parcelObtain.writeInt(1);
                        deviceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().cancelPair(deviceInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        if (parcelObtain2.readInt() != 0) {
                            deviceInfo.readFromParcel(parcelObtain2);
                        }
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void cancelScan() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cancelScan();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void cancelScanV2(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cancelScanV2(i);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public boolean checkDiscoverability(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkDiscoverability(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void checkLocationIsAvailable(IPermissionCallback iPermissionCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iPermissionCallback != null ? iPermissionCallback.asBinder() : null);
                    if (this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().checkLocationIsAvailable(iPermissionCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public int directPair(DirectPairInfo directPairInfo, IDirectPairCallback iDirectPairCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (directPairInfo != null) {
                        parcelObtain.writeInt(1);
                        directPairInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iDirectPairCallback != null ? iDirectPairCallback.asBinder() : null);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        int iDirectPair = Stub.getDefaultImpl().directPair(directPairInfo, iDirectPairCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iDirectPair;
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public int earlyPair(DeviceInfo deviceInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (deviceInfo != null) {
                        parcelObtain.writeInt(1);
                        deviceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        int iEarlyPair = Stub.getDefaultImpl().earlyPair(deviceInfo);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iEarlyPair;
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    if (parcelObtain2.readInt() != 0) {
                        deviceInfo.readFromParcel(parcelObtain2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public boolean enableBlackScreenSenselessScan(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().enableBlackScreenSenselessScan(z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void enableDiscoverability(int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().enableDiscoverability(i, z);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public int enableOnetScan(boolean z, IDisScanCallback iDisScanCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongBinder(iDisScanCallback != null ? iDisScanCallback.asBinder() : null);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        int iEnableOnetScan = Stub.getDefaultImpl().enableOnetScan(z, iDisScanCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iEnableOnetScan;
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void findPairedLanDevices(INsdDevicesCallback iNsdDevicesCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iNsdDevicesCallback != null ? iNsdDevicesCallback.asBinder() : null);
                    if (this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().findPairedLanDevices(iNsdDevicesCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return ICentralService.DESCRIPTOR;
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void getLanCacheIp(String str, ILanCacheIpServiceCallback iLanCacheIpServiceCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iLanCacheIpServiceCallback != null ? iLanCacheIpServiceCallback.asBinder() : null);
                    if (this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().getLanCacheIp(str, iLanCacheIpServiceCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void getQRCodeContent(Bundle bundle, IQRCodeContentCallback iQRCodeContentCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iQRCodeContentCallback != null ? iQRCodeContentCallback.asBinder() : null);
                    if (this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().getQRCodeContent(bundle, iQRCodeContentCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public void saveParameters(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().saveParameters(bundle);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public int startInnerScan() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().startInnerScan();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public int startPair(PairSetting pairSetting, DeviceInfo deviceInfo, IDisPairCallback iDisPairCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (pairSetting != null) {
                        parcelObtain.writeInt(1);
                        pairSetting.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (deviceInfo != null) {
                        parcelObtain.writeInt(1);
                        deviceInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iDisPairCallback != null ? iDisPairCallback.asBinder() : null);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        int iStartPair = Stub.getDefaultImpl().startPair(pairSetting, deviceInfo, iDisPairCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iStartPair;
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    if (parcelObtain2.readInt() != 0) {
                        deviceInfo.readFromParcel(parcelObtain2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public int startScan(ScanSetting scanSetting, Bundle bundle, IDisScanCallback iDisScanCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (scanSetting != null) {
                        parcelObtain.writeInt(1);
                        scanSetting.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iDisScanCallback != null ? iDisScanCallback.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        int iStartScan = Stub.getDefaultImpl().startScan(scanSetting, bundle, iDisScanCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iStartScan;
                    }
                    parcelObtain2.readException();
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.ICentralService
            public Message startScanV2(ScanSetting scanSetting, Bundle bundle, IDisScanCallback iDisScanCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICentralService.DESCRIPTOR);
                    if (scanSetting != null) {
                        parcelObtain.writeInt(1);
                        scanSetting.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iDisScanCallback != null ? iDisScanCallback.asBinder() : null);
                    if (!this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Message messageStartScanV2 = Stub.getDefaultImpl().startScanV2(scanSetting, bundle, iDisScanCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return messageStartScanV2;
                    }
                    parcelObtain2.readException();
                    Message messageCreateFromParcel = parcelObtain2.readInt() != 0 ? Message.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return messageCreateFromParcel;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, ICentralService.DESCRIPTOR);
        }

        public static ICentralService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ICentralService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICentralService)) ? new Proxy(iBinder) : (ICentralService) iInterfaceQueryLocalInterface;
        }

        public static ICentralService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICentralService iCentralService) {
            if (Proxy.sDefaultImpl != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (iCentralService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCentralService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(ICentralService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    int iStartScan = startScan(parcel.readInt() != 0 ? ScanSetting.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, IDisScanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartScan);
                    return true;
                case 2:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    cancelScan();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    PairSetting pairSettingCreateFromParcel = parcel.readInt() != 0 ? PairSetting.CREATOR.createFromParcel(parcel) : null;
                    DeviceInfo deviceInfoCreateFromParcel = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                    int iStartPair = startPair(pairSettingCreateFromParcel, deviceInfoCreateFromParcel, IDisPairCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartPair);
                    if (deviceInfoCreateFromParcel != null) {
                        parcel2.writeInt(1);
                        deviceInfoCreateFromParcel.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 4:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    DeviceInfo deviceInfoCreateFromParcel2 = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                    cancelPair(deviceInfoCreateFromParcel2);
                    parcel2.writeNoException();
                    if (deviceInfoCreateFromParcel2 != null) {
                        parcel2.writeInt(1);
                        deviceInfoCreateFromParcel2.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 5:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    enableDiscoverability(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    DeviceInfo deviceInfoCreateFromParcel3 = parcel.readInt() != 0 ? DeviceInfo.CREATOR.createFromParcel(parcel) : null;
                    int iEarlyPair = earlyPair(deviceInfoCreateFromParcel3);
                    parcel2.writeNoException();
                    parcel2.writeInt(iEarlyPair);
                    if (deviceInfoCreateFromParcel3 != null) {
                        parcel2.writeInt(1);
                        deviceInfoCreateFromParcel3.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 7:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    boolean zCheckDiscoverability = checkDiscoverability(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckDiscoverability ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    int iDirectPair = directPair(parcel.readInt() != 0 ? DirectPairInfo.CREATOR.createFromParcel(parcel) : null, IDirectPairCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iDirectPair);
                    return true;
                case 9:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    checkLocationIsAvailable(IPermissionCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    getLanCacheIp(parcel.readString(), ILanCacheIpServiceCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    findPairedLanDevices(INsdDevicesCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    saveParameters(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    int iEnableOnetScan = enableOnetScan(parcel.readInt() != 0, IDisScanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iEnableOnetScan);
                    return true;
                case 14:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    int iStartInnerScan = startInnerScan();
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartInnerScan);
                    return true;
                case 15:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    getQRCodeContent(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, IQRCodeContentCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    Message messageStartScanV2 = startScanV2(parcel.readInt() != 0 ? ScanSetting.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, IDisScanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (messageStartScanV2 != null) {
                        parcel2.writeInt(1);
                        messageStartScanV2.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 17:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    cancelScanV2(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface(ICentralService.DESCRIPTOR);
                    boolean zEnableBlackScreenSenselessScan = enableBlackScreenSenselessScan(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    parcel2.writeInt(zEnableBlackScreenSenselessScan ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void cancelPair(DeviceInfo deviceInfo);

    void cancelScan();

    void cancelScanV2(int i);

    boolean checkDiscoverability(int i);

    void checkLocationIsAvailable(IPermissionCallback iPermissionCallback);

    int directPair(DirectPairInfo directPairInfo, IDirectPairCallback iDirectPairCallback);

    int earlyPair(DeviceInfo deviceInfo);

    boolean enableBlackScreenSenselessScan(boolean z);

    void enableDiscoverability(int i, boolean z);

    int enableOnetScan(boolean z, IDisScanCallback iDisScanCallback);

    void findPairedLanDevices(INsdDevicesCallback iNsdDevicesCallback);

    void getLanCacheIp(String str, ILanCacheIpServiceCallback iLanCacheIpServiceCallback);

    void getQRCodeContent(Bundle bundle, IQRCodeContentCallback iQRCodeContentCallback);

    void saveParameters(Bundle bundle);

    int startInnerScan();

    int startPair(PairSetting pairSetting, DeviceInfo deviceInfo, IDisPairCallback iDisPairCallback);

    int startScan(ScanSetting scanSetting, Bundle bundle, IDisScanCallback iDisScanCallback);

    Message startScanV2(ScanSetting scanSetting, Bundle bundle, IDisScanCallback iDisScanCallback);
}

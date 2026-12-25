package com.oplus.systemui.qs.tileimpl;

import com.android.systemui.plugins.qs.QSFactory;
import dagger.Lazy;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSFactoryImpl implements QSFactory {
    private static final String CTS_TILE_PKG = "android.app.stubs";
    public static final Companion Companion = new Companion();
    private static final String TAG = "QSFactory";
    private final Provider mAirplaneModeTileProvider;
    private final Provider mAliPayTileProvider;
    private final Provider mAliScanTileProvider;
    private final Provider mAutoBrightnessProvider;
    private final Provider mBatterySaverTileProvider;
    private final Provider mBedtimeModeTileProvider;
    private final Provider mBluetoothTileProvider;
    private final Provider mBreathingLightTileProvider;
    private final Provider mCalculatorTileProvider;
    private final Provider mCameraToggleTileProvider;
    private final Provider mCellularTileProvider;
    private final Provider mCleanTileProvider;
    private final Provider mCustomTileBuilderProvider;
    private final Provider mDarkModeTileProvider;
    private final Provider mDataSaverTileProvider;
    private final Provider mDeviceControlsTileProvider;
    private final Provider mDndTileProvider;
    private final Provider mDolbyTileProvider;
    private final Provider mEnvelopeTileProvider;
    private final Provider mFlashlightTileProvider;
    private final Provider mFlavorOneOtgTileProvider;
    private final Provider mFlavorTwoVPNTileProvider;
    private final Provider mGoogleNowTileProvider;
    private final Provider mHotspotTileProvider;
    private final Provider mInputMethodTileProvider;
    private final Provider mIris5TileProvider;
    private final Provider mLocationTileProvider;
    private final Provider mLockTileProvider;
    private final Provider mMicrophoneToggleTileProvider;
    private final Provider mMultiSystemTileProvider;
    private final Provider mNfcTileProvider;
    private final Provider mNodisturbTileProvider;
    private final Provider mNotesTileProvider;
    private final Provider mOplusShutDownTile;
    private final Provider mOsieTileProvider;
    private final Provider mPhoneAntiTheftTileProvider;
    private final Provider mQRCodeScannerTileProvider;
    private final Lazy mQsHostLazy;
    private final Provider mQuickAccessWalletTileProvider;
    private final Provider mRotationLockTileProvider;
    private final Provider mScreensRecorderProvider;
    private final Provider mScreenshotTileProvider;
    private final Provider mSmallScreenTileProvider;
    private final Provider mSuperPowerSaveModeTileProvider;
    private final Provider mTemperatureTileProvider;
    private final Provider mThreeStageRingerModeTileProvider;
    private final Provider mVibrationModeTileProvider;
    private final Provider mWechatPayTileProvider;
    private final Provider mWechatScanTileProvider;
    private final Provider mWifiTileProvider;
    private final Provider mWorkModeTileProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusQSFactoryImpl(Lazy lazy, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21, Provider provider22, Provider provider23, Provider provider24, Provider provider25, Provider provider26, Provider provider27, Provider provider28, Provider provider29, Provider provider30, Provider provider31, Provider provider32, Provider provider33, Provider provider34, Provider provider35, Provider provider36, Provider provider37, Provider provider38, Provider provider39, Provider provider40, Provider provider41, Provider provider42, Provider provider43, Provider provider44, Provider provider45, Provider provider46, Provider provider47, Provider provider48, Provider provider49, Provider provider50) {
        this.mQsHostLazy = lazy;
        this.mCustomTileBuilderProvider = provider;
        this.mDataSaverTileProvider = provider2;
        this.mQuickAccessWalletTileProvider = provider3;
        this.mBluetoothTileProvider = provider4;
        this.mDndTileProvider = provider5;
        this.mAirplaneModeTileProvider = provider6;
        this.mWorkModeTileProvider = provider7;
        this.mRotationLockTileProvider = provider8;
        this.mFlashlightTileProvider = provider9;
        this.mLocationTileProvider = provider10;
        this.mHotspotTileProvider = provider11;
        this.mBatterySaverTileProvider = provider12;
        this.mNfcTileProvider = provider13;
        this.mDeviceControlsTileProvider = provider14;
        this.mQRCodeScannerTileProvider = provider15;
        this.mCameraToggleTileProvider = provider16;
        this.mMicrophoneToggleTileProvider = provider17;
        this.mWifiTileProvider = provider18;
        this.mCellularTileProvider = provider19;
        this.mLockTileProvider = provider20;
        this.mAliPayTileProvider = provider21;
        this.mAliScanTileProvider = provider22;
        this.mWechatPayTileProvider = provider23;
        this.mWechatScanTileProvider = provider24;
        this.mCleanTileProvider = provider25;
        this.mSmallScreenTileProvider = provider26;
        this.mCalculatorTileProvider = provider27;
        this.mThreeStageRingerModeTileProvider = provider28;
        this.mGoogleNowTileProvider = provider29;
        this.mNodisturbTileProvider = provider30;
        this.mAutoBrightnessProvider = provider31;
        this.mSuperPowerSaveModeTileProvider = provider32;
        this.mMultiSystemTileProvider = provider33;
        this.mScreenshotTileProvider = provider34;
        this.mEnvelopeTileProvider = provider35;
        this.mScreensRecorderProvider = provider36;
        this.mVibrationModeTileProvider = provider37;
        this.mIris5TileProvider = provider38;
        this.mOsieTileProvider = provider39;
        this.mDarkModeTileProvider = provider40;
        this.mTemperatureTileProvider = provider41;
        this.mDolbyTileProvider = provider42;
        this.mInputMethodTileProvider = provider43;
        this.mOplusShutDownTile = provider44;
        this.mBreathingLightTileProvider = provider45;
        this.mPhoneAntiTheftTileProvider = provider46;
        this.mFlavorOneOtgTileProvider = provider47;
        this.mFlavorTwoVPNTileProvider = provider48;
        this.mBedtimeModeTileProvider = provider49;
        this.mNotesTileProvider = provider50;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0456  */
    @Override // com.android.systemui.plugins.qs.QSFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.systemui.plugins.qs.QSTile createTile(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 1432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.tileimpl.OplusQSFactoryImpl.createTile(java.lang.String):com.android.systemui.plugins.qs.QSTile");
    }
}

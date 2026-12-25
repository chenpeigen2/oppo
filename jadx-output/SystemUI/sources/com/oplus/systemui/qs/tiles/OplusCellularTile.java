package com.oplus.systemui.qs.tiles;

import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.OplusOSTelephonyManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.lifecycle.Lifecycle;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.net.DataUsageController;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.biometrics.BiometricNotificationDialogFactory$$ExternalSyntheticLambda1;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.data.utils.QSFlowExKt;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.telephony.domain.interactor.TelephonyInteractor;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingObserver;
import com.android.systemui.util.settings.SystemSettings;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.qs.OplusDataUsageController;
import com.oplus.systemui.qs.base.dialog.OplusQSDetailItems;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;
import com.oplus.systemui.qs.detail.adapter.QSTileInlineDetailAdapter;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.qs.tiles.CellularTile;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.inline.SystemUIInlineViewHelper;
import com.oplusos.systemui.common.inline.SystemUIInlineViewHelper$configCellularDetailView$1;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusCellularTile extends CellularTile implements TelephonyCallback.ActiveDataSubscriptionIdListener {
    public int mActiveDataSlot;
    public final AirplaneModeRepository mAirplaneModeRepository;
    public final CoroutineContext mBgCoroutineContext;
    public KeyguardUpdateMonitorCallback mCallback;
    public final CharSequence[] mCarrierDataUsage;
    public final int[] mCarrierIcon;
    public final CharSequence[] mCarrierLineNumber;
    public final CharSequence[] mCarrierPhoneNumber;
    public final AnonymousClass4 mDataPrimaryObserver;
    public final AnonymousClass3 mDateUsageSetting;
    public final DetailAdapter mDetailAdapter;
    public final OplusQSDetailInteractor mDetailInteractor;
    public final CharSequence[] mDisplayName;
    public boolean mHasHint;
    public volatile boolean mIsDetailValid;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public volatile boolean mLockSimState;
    public final Handler mMainLooperHandler;
    public AnonymousClass6 mMobileDataObserver;
    public final OplusDataUsageController mOplusDataUsageController;
    public final SatellitePolicy mOplusSatellitePolicy;
    public final OplusSeparateNotificationAndQSState mOplusSeparateNotificationAndQSState;
    public final PanelInteractor mPanelInteractor;
    public final AnonymousClass1 mSatellitePolicyCallback;
    public final int[] mSimState;
    public final ArrayList mSubIdList;
    public final TelephonyInteractor mTelephonyInteractor;
    public final TelephonyListenerManager mTelephonyListenerManager;
    public final TelephonyManager mTelephonyManager;
    public final AnonymousClass4 mVirtualVersionSetting;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusCellularTile$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements SatellitePolicy.IConnectionCallback {
        public /* synthetic */ OplusCellularTile this$0;

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public /* bridge */ /* synthetic */ void onCarrierNameChanged(String str) {
            super.onCarrierNameChanged(str);
        }

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onSatelliteConnected() {
            this.this$0.refreshState(null);
        }

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onSatelliteDisConnected() {
            this.this$0.refreshState(null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusCellularTile$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OplusCellularTile this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshCarrierInfo() {
            OplusCellularTile$2$$ExternalSyntheticLambda0 oplusCellularTile$2$$ExternalSyntheticLambda0 = new OplusCellularTile$2$$ExternalSyntheticLambda0(0);
            oplusCellularTile$2$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnWorkThread(oplusCellularTile$2$$ExternalSyntheticLambda0);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            if (!CustomizeFeatureOption.checkSlotIdValid(i2) ? false : CustomizeFeatureOption.sIsSupportShowLineNumberCust[i2]) {
                String str = this.this$0.TAG;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onSimStateChanged(subId=", i, i2, ", slotId=", ",state=");
                sbM.append(i3);
                sbM.append(")");
                LogUtil.i(LogUtil.TAG_QS, str, sbM.toString());
                OplusCellularTile$2$$ExternalSyntheticLambda1 oplusCellularTile$2$$ExternalSyntheticLambda1 = new OplusCellularTile$2$$ExternalSyntheticLambda1();
                oplusCellularTile$2$$ExternalSyntheticLambda1.f$0 = this;
                oplusCellularTile$2$$ExternalSyntheticLambda1.f$1 = i;
                oplusCellularTile$2$$ExternalSyntheticLambda1.f$2 = i2;
                VarHandle.storeStoreFence();
                KeyguardThreadUtil.runOnWorkThread(oplusCellularTile$2$$ExternalSyntheticLambda1);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusCellularTile$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 extends UserSettingObserver {
        @Override // com.android.systemui.qs.UserSettingObserver
        public final void handleValueChanged(int i, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class CellularDetailAdapter implements DetailAdapter, OplusQSDetailItems.Callback {
        public OplusQSDetailItems mItems;
        public /* synthetic */ OplusCellularTile this$0;

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            OplusQSDetailItems oplusQSDetailItemsConvertOrInflate = OplusQSDetailItems.convertOrInflate(context, viewGroup, z);
            this.mItems = oplusQSDetailItemsConvertOrInflate;
            oplusQSDetailItemsConvertOrInflate.setTagSuffix("cellular");
            this.mItems.setTag("cellular");
            this.mItems.setCallback(this);
            updateItem$1();
            return this.mItems;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public DetailAdapter.DetailHeightType getDetailHeightType() {
            return DetailAdapter.DetailHeightType.CHANGE;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return AFConstants.ACTION_DEVICE_DETACHED;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            return OplusCellularTile.getCellularSettingIntent();
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return "cell";
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            return this.this$0.mContext.getString(R.string.quick_settings_cellular_detail_title);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            DataUsageController dataUsageController = this.this$0.mDataController;
            return Boolean.valueOf(dataUsageController.isMobileDataSupported() && dataUsageController.getTelephonyManager().isDataEnabled());
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return DeviceUtil.isLandscape(this.this$0.mContext);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasHint() {
            updateItem$1();
            return this.this$0.mHasHint;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public final void onDetailItemClick(OplusQSDetailItems.Item item) {
            Object obj;
            if (item == null || (obj = item.tag) == null || !(obj instanceof Integer)) {
                return;
            }
            this.this$0.setPrimarySlotId(((Integer) obj).intValue());
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.Callback
        public final void onDetailItemDisconnect(OplusQSDetailItems.Item item) {
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final void onDismiss() {
            this.this$0.setDetailListening(false);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final void onShow() {
            this.this$0.setDetailListening(true);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            OplusCellularTile.m10445$$Nest$monDetailAdapterSetToggleState(this.this$0, z);
        }

        public final void updateItem$1() {
            OplusCellularTile oplusCellularTile = this.this$0;
            if (this.mItems == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int primarySlotId = oplusCellularTile.getPrimarySlotId();
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(primarySlotId, "updateItem: defaultDataSlotId=", LogUtil.TAG_QS, oplusCellularTile.TAG);
            }
            int i = 0;
            while (true) {
                CharSequence[] charSequenceArr = oplusCellularTile.mDisplayName;
                if (i >= charSequenceArr.length) {
                    break;
                }
                CharSequence charSequence = charSequenceArr[i];
                if (!TextUtils.isEmpty(charSequence)) {
                    OplusQSDetailItems.Item item = new OplusQSDetailItems.Item();
                    item.line1 = charSequence;
                    if (TextUtils.isEmpty(oplusCellularTile.mCarrierPhoneNumber[i])) {
                        item.line2 = oplusCellularTile.mContext.getResources().getString(R.string.qs_sim_card_phonenumber_empty_hint);
                    } else {
                        item.line2 = oplusCellularTile.mCarrierPhoneNumber[i];
                    }
                    item.iconResId = oplusCellularTile.mCarrierIcon[i];
                    item.line3 = oplusCellularTile.mCarrierDataUsage[i];
                    item.viewType = 5;
                    item.active = primarySlotId == i;
                    item.tag = Integer.valueOf(i);
                    item.select = true;
                    arrayList.add(item);
                }
                i++;
            }
            oplusCellularTile.mHasHint = arrayList.size() >= 2;
            if (!DeviceUtil.isLandscape(oplusCellularTile.mContext) || !oplusCellularTile.mHasHint) {
                this.mItems.setListItems(0, arrayList, false);
                return;
            }
            oplusCellularTile.mHasHint = false;
            OplusQSDetailItems.Item item2 = new OplusQSDetailItems.Item();
            item2.viewType = 9;
            item2.tintText = oplusCellularTile.mContext.getResources().getString(R.string.qs_sim_card_net_data_usage_hint);
            arrayList.add(item2);
            this.mItems.setListItems(0, arrayList, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class CellularInlineDetailAdapter implements DetailAdapter {
        public QSTileInlineDetailAdapter mDelegate;
        public /* synthetic */ OplusCellularTile this$0;

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            return this.mDelegate.createDetailView(context, viewGroup, z);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public DetailAdapter.DetailHeightType getDetailHeightType() {
            return DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            return OplusCellularTile.getCellularSettingIntent();
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return "cell";
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            return this.this$0.mContext.getString(R.string.quick_settings_cellular_detail_title);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            DataUsageController dataUsageController = this.this$0.mDataController;
            return Boolean.valueOf(dataUsageController.isMobileDataSupported() && dataUsageController.getTelephonyManager().isDataEnabled());
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return DeviceUtil.isLandscape(this.this$0.mContext);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            OplusCellularTile.m10445$$Nest$monDetailAdapterSetToggleState(this.this$0, z);
        }
    }

    /* renamed from: -$$Nest$monDetailAdapterSetToggleState, reason: not valid java name */
    public static void m10445$$Nest$monDetailAdapterSetToggleState(OplusCellularTile oplusCellularTile, boolean z) {
        MetricsLogger.action(oplusCellularTile.mContext, 155, z);
        if (z) {
            int primarySlotId = oplusCellularTile.getPrimarySlotId();
            if (!CustomizeFeatureOption.checkSlotIdValid(primarySlotId) ? false : CustomizeFeatureOption.sIsSupportShowDataPrompting[primarySlotId]) {
                oplusCellularTile.maybeShowEnableDialog();
                oplusCellularTile.refreshState(null);
                PanelInteractor panelInteractor = oplusCellularTile.mPanelInteractor;
                if (panelInteractor != null) {
                    ((PanelInteractorImpl) panelInteractor).collapsePanels();
                    return;
                }
                return;
            }
        }
        oplusCellularTile.onDetailToggle(Boolean.valueOf(z));
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [com.oplus.systemui.qs.tiles.OplusCellularTile$4] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.systemui.qs.tiles.OplusCellularTile$4] */
    public OplusCellularTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, NetworkController networkController, KeyguardStateController keyguardStateController, PanelInteractor panelInteractor, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, SatellitePolicy satellitePolicy, SystemSettings systemSettings, GlobalSettings globalSettings, KeyguardUpdateMonitor keyguardUpdateMonitor, TelephonyListenerManager telephonyListenerManager, AirplaneModeRepository airplaneModeRepository, CoroutineContext coroutineContext, TelephonyInteractor telephonyInteractor, OplusQSDetailInteractor.Factory factory, QSTileInlineDetailAdapter.Factory factory2) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, networkController, keyguardStateController);
        this.mSubIdList = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatellitePolicyCallback = anonymousClass1;
        int i = 0;
        this.mLockSimState = false;
        this.mIsDetailValid = false;
        int i2 = 1;
        this.mHasHint = true;
        this.mActiveDataSlot = -1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass2;
        this.mOplusDataUsageController = new OplusDataUsageController(this.mContext, networkController);
        this.mTelephonyListenerManager = telephonyListenerManager;
        if (SystemUIInlineViewHelper.isSupportCellularDetail(this.mContext)) {
            SystemUIInlineViewHelper.setComponentProvider("oplus.inlineui.category.QS_DETAIL_SIM_SETTINGS", SystemUIInlineViewHelper$configCellularDetailView$1.INSTANCE);
            SystemUIInlineViewHelper.setViewFactory$default("oplus.inlineui.category.QS_DETAIL_SIM_SETTINGS");
            QSTileInlineDetailAdapter qSTileInlineDetailAdapterCreate = factory2.create("cell", getCellularSettingIntent());
            CellularInlineDetailAdapter cellularInlineDetailAdapter = new CellularInlineDetailAdapter();
            cellularInlineDetailAdapter.this$0 = this;
            cellularInlineDetailAdapter.mDelegate = qSTileInlineDetailAdapterCreate;
            VarHandle.storeStoreFence();
            this.mDetailAdapter = cellularInlineDetailAdapter;
        } else {
            CellularDetailAdapter cellularDetailAdapter = new CellularDetailAdapter();
            cellularDetailAdapter.this$0 = this;
            VarHandle.storeStoreFence();
            this.mDetailAdapter = cellularDetailAdapter;
        }
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mMainLooperHandler = new Handler(Looper.getMainLooper());
        this.mDisplayName = new CharSequence[2];
        this.mCarrierPhoneNumber = new CharSequence[2];
        this.mCarrierLineNumber = new CharSequence[2];
        this.mCarrierDataUsage = new CharSequence[2];
        this.mCarrierIcon = new int[2];
        this.mSimState = new int[2];
        this.mTelephonyManager = TelephonyManager.from(this.mContext);
        this.mPanelInteractor = panelInteractor;
        this.mOplusSeparateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.mOplusSatellitePolicy = satellitePolicy;
        this.mDateUsageSetting = new AnonymousClass3(systemSettings, this.mHandler, QsSettingsValueProxy.KEY_DISPLAY_DATA_USAGE, qSHost.getUserContext().getUserId(), 0);
        this.mDataPrimaryObserver = new SettingObserver(this, globalSettings, this.mHandler, i) { // from class: com.oplus.systemui.qs.tiles.OplusCellularTile.4
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ OplusCellularTile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(globalSettings, handler, QsSettingsValueProxy.KEY_MULTI_SIM_NETWORK_PRIMARY_SLOT, 0);
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super(globalSettings, handler, QsSettingsValueProxy.KEY_VIRTUAL_DATA_REMOTE_VERSION, 0);
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // com.android.systemui.util.settings.SettingObserver
            public final void handleValueChanged(int i3, boolean z) {
                switch (this.$r8$classId) {
                    case 0:
                        if (LogUtil.getNormalDebug()) {
                            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "PrimarySlotId changed:value=", LogUtil.TAG_QS, this.this$0.TAG);
                            break;
                        }
                        break;
                    default:
                        if (LogUtil.getNormalDebug()) {
                            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "VirtualVersion changed: value = ", LogUtil.TAG_QS, this.this$0.TAG);
                        }
                        this.this$0.refreshState(null);
                        break;
                }
            }
        };
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet()) {
            this.mVirtualVersionSetting = new SettingObserver(this, globalSettings, this.mHandler, i2) { // from class: com.oplus.systemui.qs.tiles.OplusCellularTile.4
                public final /* synthetic */ int $r8$classId;
                public final /* synthetic */ OplusCellularTile this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(globalSettings, handler, QsSettingsValueProxy.KEY_MULTI_SIM_NETWORK_PRIMARY_SLOT, 0);
                    this.$r8$classId = i2;
                    switch (i2) {
                        case 1:
                            this.this$0 = this;
                            super(globalSettings, handler, QsSettingsValueProxy.KEY_VIRTUAL_DATA_REMOTE_VERSION, 0);
                            break;
                        default:
                            this.this$0 = this;
                            break;
                    }
                }

                @Override // com.android.systemui.util.settings.SettingObserver
                public final void handleValueChanged(int i3, boolean z) {
                    switch (this.$r8$classId) {
                        case 0:
                            if (LogUtil.getNormalDebug()) {
                                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "PrimarySlotId changed:value=", LogUtil.TAG_QS, this.this$0.TAG);
                                break;
                            }
                            break;
                        default:
                            if (LogUtil.getNormalDebug()) {
                                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "VirtualVersion changed: value = ", LogUtil.TAG_QS, this.this$0.TAG);
                            }
                            this.this$0.refreshState(null);
                            break;
                    }
                }
            };
        }
        this.mAirplaneModeRepository = airplaneModeRepository;
        this.mBgCoroutineContext = coroutineContext;
        this.mTelephonyInteractor = telephonyInteractor;
        this.mDetailInteractor = factory.create(this.mDetailAdapter);
    }

    public static Intent getCellularSettingIntent() {
        Intent intent = new Intent("android.settings.NETWORK_OPERATOR_SETTINGS");
        if (SubscriptionManager.getDefaultDataSubscriptionId() != -1) {
            intent.putExtra("android.provider.extra.SUB_ID", SubscriptionManager.getDefaultDataSubscriptionId());
        }
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getPrimarySlotId() {
        return getValue();
    }

    private boolean getShowLabelDesc() {
        return ((Boolean) this.mOplusSeparateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue() && this.mDateUsageSetting.getValue() == 1;
    }

    public static Intent getSoftSimCardSettingIntent() {
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri uri = Uri.parse("redtearoaming://home/mainPage?import_s=CONTROL_CENTER");
        intent.addFlags(268435456);
        intent.setData(uri);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrimarySlotId(int i) {
        if (SubscriptionManager.isValidSlotIndex(i)) {
            setValue(i);
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, this.TAG, "setPrimarySlotId error slotId = slotIndex");
        }
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile
    public final CharSequence appendMobileDataType(CharSequence charSequence, CharSequence charSequence2) {
        return TextUtils.isEmpty(charSequence2) ? charSequence : TextUtils.isEmpty(charSequence) ? charSequence2 : this.mContext.getString(R.string.status_bar_qs_mobile_carrier_text_format, charSequence, charSequence2);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        printWriter.println("OplusCellularTile Data:");
        printWriter.println("  - dialog data ------");
        for (CharSequence charSequence : this.mDisplayName) {
            printWriter.println("    mDisplayName：" + ((Object) charSequence));
        }
        for (CharSequence charSequence2 : this.mCarrierPhoneNumber) {
            printWriter.println("    mCarrierPhoneNumber：" + ((Object) charSequence2));
        }
        for (CharSequence charSequence3 : this.mCarrierDataUsage) {
            printWriter.println("    mCarrierDataUsage：" + ((Object) charSequence3));
        }
        for (int i : this.mCarrierIcon) {
            printWriter.println("    mCarrierIcon：" + i);
        }
        for (int i2 : this.mSimState) {
            printWriter.println("    mSimState：" + i2);
        }
        printWriter.println("    mSimSlot：" + getValue());
        if (this.mVirtualVersionSetting != null) {
            printWriter.println("    virtualVersion：" + getValue());
        }
    }

    public final void executeMobileDataToggle() {
        DataUsageController dataUsageController = this.mDataController;
        if (dataUsageController.getTelephonyManager().isDataEnabled()) {
            dataUsageController.setMobileDataEnabled(false);
            return;
        }
        int primarySlotId = getPrimarySlotId();
        if (CustomizeFeatureOption.checkSlotIdValid(primarySlotId) ? CustomizeFeatureOption.sIsSupportShowDataPrompting[primarySlotId] : false) {
            maybeShowEnableDialog();
        } else {
            dataUsageController.setMobileDataEnabled(true);
            refreshState(QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_data_inactive);
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return getCellularSettingIntent();
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile
    public final CharSequence getMobileDataContentName(CellularTile.CallbackInfo callbackInfo) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, this.TAG, "cb.roaming=" + callbackInfo.roaming + " cb.dataContentDescription=" + ((Object) callbackInfo.dataContentDescription));
        }
        StatusBarFeatureOption.INSTANCE.getClass();
        if (!callbackInfo.roaming || TextUtils.isEmpty(callbackInfo.dataContentDescription)) {
            return callbackInfo.roaming ? this.mContext.getString(R.string.data_connection_roaming) : callbackInfo.dataContentDescription;
        }
        return this.mContext.getString(R.string.mobile_data_text_format, this.mContext.getString(R.string.data_connection_roaming), callbackInfo.dataContentDescription.toString());
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_netdata);
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_CELLULAR)) {
            return;
        }
        if (((QSTile.BooleanState) getState()).state == 1 && OplusOSTelephonyManager.getDefault(this.mContext).isOplusHasSoftSimCard()) {
            getTileEx().postStartActivityDismissingKeyguard(expandable, getSoftSimCardSettingIntent(), false);
            return;
        }
        if (((QSTile.BooleanState) getState()).state == 0) {
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                OplusCellularTile$$ExternalSyntheticLambda0 oplusCellularTile$$ExternalSyntheticLambda0 = new OplusCellularTile$$ExternalSyntheticLambda0(1);
                oplusCellularTile$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.mActivityStarter.postQSRunnableDismissingKeyguard(oplusCellularTile$$ExternalSyntheticLambda0);
                return;
            }
        }
        executeMobileDataToggle();
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        Handler handler = this.mMainLooperHandler;
        OplusCellularTile$$ExternalSyntheticLambda0 oplusCellularTile$$ExternalSyntheticLambda0 = new OplusCellularTile$$ExternalSyntheticLambda0(2);
        oplusCellularTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(oplusCellularTile$$ExternalSyntheticLambda0);
        if (this.mMobileDataObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mMobileDataObserver);
        }
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.remove(this);
        telephonyListenerManager.updateListening();
        setListening(false);
        this.mDateUsageSetting.setListening(false);
        AnonymousClass4 anonymousClass4 = this.mVirtualVersionSetting;
        if (anonymousClass4 != null) {
            anonymousClass4.setListening(false);
        }
        this.mOplusSatellitePolicy.removeCallback((SatellitePolicy.IConnectionCallback) this.mSatellitePolicyCallback);
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        super.handleInitialize();
        Handler handler = this.mMainLooperHandler;
        OplusCellularTile$$ExternalSyntheticLambda0 oplusCellularTile$$ExternalSyntheticLambda0 = new OplusCellularTile$$ExternalSyntheticLambda0(0);
        oplusCellularTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(oplusCellularTile$$ExternalSyntheticLambda0);
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.add(this);
        telephonyListenerManager.updateListening();
        this.mDateUsageSetting.setListening(true);
        setListening(true);
        AnonymousClass4 anonymousClass4 = this.mVirtualVersionSetting;
        if (anonymousClass4 != null) {
            anonymousClass4.setListening(true);
        }
        this.mOplusSatellitePolicy.addCallback((SatellitePolicy.IConnectionCallback) this.mSatellitePolicyCallback);
        Lifecycle lifecycle = getLifecycle();
        StateFlow stateFlowIsAirplaneMode = this.mAirplaneModeRepository.isAirplaneMode();
        CoroutineContext coroutineContext = this.mBgCoroutineContext;
        OplusCellularTile$$ExternalSyntheticLambda1 oplusCellularTile$$ExternalSyntheticLambda1 = new OplusCellularTile$$ExternalSyntheticLambda1();
        oplusCellularTile$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        QSFlowExKt.alwaysCollectFlow(lifecycle, stateFlowIsAirplaneMode, coroutineContext, oplusCellularTile$$ExternalSyntheticLambda1);
        QSFlowExKt.alwaysCollectFlow(getLifecycle(), this.mTelephonyInteractor.isInCall(), this.mBgCoroutineContext);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
        if (this.mIsDetailValid && this.mDataController.isMobileDataSupported()) {
            this.mCallback.onRefreshCarrierInfo();
        }
        super.handleLongClick(expandable);
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                OplusCellularTile$$ExternalSyntheticLambda3 oplusCellularTile$$ExternalSyntheticLambda3 = new OplusCellularTile$$ExternalSyntheticLambda3(0);
                oplusCellularTile$$ExternalSyntheticLambda3.f$0 = this;
                oplusCellularTile$$ExternalSyntheticLambda3.f$1 = expandable;
                VarHandle.storeStoreFence();
                this.mActivityStarter.postQSRunnableDismissingKeyguard(oplusCellularTile$$ExternalSyntheticLambda3);
                return;
            }
        }
        updateLockSimState();
        showDetail(expandable);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0201  */
    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleUpdateState(com.android.systemui.plugins.qs.QSTile.BooleanState r19, java.lang.Object r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.tiles.OplusCellularTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$BooleanState, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean handleUserOperation(Object obj) {
        LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleUserOperation: operation=" + obj);
        this.mDataController.setMobileDataEnabled(Boolean.TRUE.equals(obj));
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        super.handleUserSwitch(i);
        this.mDateUsageSetting.setUserId(i);
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return ((NetworkControllerImpl) this.mController).mHasMobileDataFeature;
    }

    public final void maybeShowEnableDialog() {
        try {
            COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(this.mContext).setTitle(R.string.oplusos_customize_cellular_dialog_msg);
            OplusCellularTile$$ExternalSyntheticLambda7 oplusCellularTile$$ExternalSyntheticLambda7 = new OplusCellularTile$$ExternalSyntheticLambda7();
            oplusCellularTile$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            title.m8901setPositiveButton(R.string.oplusos_customize_cellular_dialog_on, (DialogInterface.OnClickListener) oplusCellularTile$$ExternalSyntheticLambda7);
            title.m8897setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) new BiometricNotificationDialogFactory$$ExternalSyntheticLambda1());
            AlertDialog alertDialogCreate = title.create();
            alertDialogCreate.getWindow().setType(2009);
            SystemUIDialog.setShowForAllUsers(alertDialogCreate, true);
            SystemUIDialog.registerDismissListener(alertDialogCreate, null);
            SystemUIDialog.setWindowOnTop(alertDialogCreate, ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing);
            alertDialogCreate.show();
        } catch (Exception e) {
            LogUtil.w(LogUtil.TAG_QS, this.TAG, "Fail to show data alert dialog: " + e.getMessage());
        }
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = "qs_cellular_lottie";
        booleanState.lottieSupport = 17;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_GREEN_COLOR;
        return booleanState;
    }

    @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
    public final void onActiveDataSubscriptionIdChanged(int i) {
        this.mActiveDataSlot = SubscriptionManager.getSlotIndex(i);
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mActiveDataSlot, LogUtil.TAG_QS, this.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onActiveDataSubscriptionIdChanged:subId=", ",mActiveDataSlot="));
        }
        refreshState(null);
    }

    public final void showDetail(Expandable expandable) {
        if (!this.mIsDetailValid || !this.mDataController.isMobileDataSupported() || this.mLockSimState) {
            this.mActivityStarter.postStartActivityDismissingKeyguard(getCellularSettingIntent(), 0);
        } else {
            updateCarrierText$1(true);
            this.mDetailInteractor.show(expandable != null ? expandable.getView() : null);
        }
    }

    @Override // com.oplus.systemui.qs.tiles.CellularTile
    public final void toggleMobileDataEnabled(boolean z) {
        this.mDetailInteractor.updateSwitchState(z);
    }

    /* JADX WARN: Type inference failed for: r6v14, types: [com.oplus.systemui.qs.tiles.OplusCellularTile$6] */
    public final void updateCarrierText$1(boolean z) {
        if (!z && !this.mDetailInteractor.isShowing()) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "updateCarrierText: dialog not showing, ignore");
            return;
        }
        List<SubscriptionInfo> filteredSubscriptionInfo = this.mKeyguardUpdateMonitor.getFilteredSubscriptionInfo();
        int size = filteredSubscriptionInfo.size();
        int i = 0;
        while (true) {
            CharSequence[] charSequenceArr = this.mDisplayName;
            if (i >= charSequenceArr.length) {
                break;
            }
            charSequenceArr[i] = "";
            this.mCarrierPhoneNumber[i] = "";
            this.mCarrierDataUsage[i] = "";
            this.mCarrierIcon[i] = 0;
            this.mSimState[i] = -1;
            i++;
        }
        for (int i2 = 0; i2 < size; i2++) {
            int subscriptionId = filteredSubscriptionInfo.get(i2).getSubscriptionId();
            int simStateForSlotId = this.mKeyguardUpdateMonitor.getSimStateForSlotId(filteredSubscriptionInfo.get(i2).getSimSlotIndex());
            if (!this.mSubIdList.contains(Integer.valueOf(subscriptionId))) {
                this.mSubIdList.add(Integer.valueOf(subscriptionId));
                if (this.mMobileDataObserver == null) {
                    this.mMobileDataObserver = new ContentObserver(this.mHandler) { // from class: com.oplus.systemui.qs.tiles.OplusCellularTile.6
                        @Override // android.database.ContentObserver
                        public final void onChange(boolean z2) {
                            OplusCellularTile.this.refreshState(null);
                        }
                    };
                }
                ContentResolver contentResolver = this.mContext.getContentResolver();
                String strM = "mobile_data";
                if (TelephonyManager.from(this.mContext).getSimCount() > 1 && SubscriptionManager.isValidSubscriptionId(subscriptionId)) {
                    strM = ListPopupWindow$$ExternalSyntheticOutline0.m(subscriptionId, "mobile_data");
                }
                contentResolver.registerContentObserver(Settings.Global.getUriFor(strM), false, this.mMobileDataObserver);
            }
            CharSequence displayName = filteredSubscriptionInfo.get(i2).getDisplayName();
            int simSlotIndex = filteredSubscriptionInfo.get(i2).getSimSlotIndex();
            this.mSimState[simSlotIndex] = simStateForSlotId;
            if (!TextUtils.isEmpty(displayName) && simStateForSlotId == 5 && SubscriptionManager.isValidSlotIndex(simSlotIndex)) {
                this.mDisplayName[simSlotIndex] = displayName;
                this.mCarrierPhoneNumber[simSlotIndex] = filteredSubscriptionInfo.get(i2).getNumber();
                this.mCarrierDataUsage[simSlotIndex] = this.mOplusDataUsageController.getDataUsageInfo(subscriptionId);
                this.mCarrierIcon[simSlotIndex] = simSlotIndex == 0 ? R.drawable.qs_icon_sim_1 : R.drawable.qs_icon_sim_2;
                if (!CustomizeFeatureOption.checkSlotIdValid(simSlotIndex) ? false : CustomizeFeatureOption.sIsSupportShowLineNumberCust[simSlotIndex]) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_QS, this.TAG, "support show line number");
                    }
                    if (TextUtils.isEmpty(this.mCarrierPhoneNumber[simSlotIndex]) && !TextUtils.isEmpty(this.mCarrierLineNumber[simSlotIndex])) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_QS, this.TAG, "set line number");
                        }
                        this.mCarrierPhoneNumber[simSlotIndex] = this.mCarrierLineNumber[simSlotIndex];
                    }
                }
            }
        }
        DetailAdapter detailAdapter = this.mDetailAdapter;
        if (detailAdapter instanceof CellularDetailAdapter) {
            ((CellularDetailAdapter) detailAdapter).updateItem$1();
        }
        Handler handler = this.mMainLooperHandler;
        OplusCellularTile$$ExternalSyntheticLambda5 oplusCellularTile$$ExternalSyntheticLambda5 = new OplusCellularTile$$ExternalSyntheticLambda5();
        oplusCellularTile$$ExternalSyntheticLambda5.f$0 = this;
        oplusCellularTile$$ExternalSyntheticLambda5.f$1 = size;
        VarHandle.storeStoreFence();
        handler.post(oplusCellularTile$$ExternalSyntheticLambda5);
    }

    public final void updateLockSimState() {
        SimStateHelper simStateHelper = SimStateHelper.getInstance(this.mContext);
        boolean z = true;
        if (!simStateHelper.isLockRestrictOperator()) {
            int lockState = simStateHelper.getLockState(0);
            int lockState2 = simStateHelper.getLockState(1);
            ExifInterface$$ExternalSyntheticOutline1.m("needDisableMenu: slot1State=", lockState, lockState2, "; slot2State=", "SimStateHelper");
            boolean z2 = 2 == lockState || 2 == lockState2;
            BluetoothUtils$$ExternalSyntheticOutline0.m("needDisableMenu:", "SimStateHelper", z2);
            if (!z2 || !simStateHelper.isLockOperator() || simStateHelper.isFeatureValid(9) || simStateHelper.isFeatureValid(10)) {
                z = false;
            }
        }
        this.mLockSimState = z;
    }
}

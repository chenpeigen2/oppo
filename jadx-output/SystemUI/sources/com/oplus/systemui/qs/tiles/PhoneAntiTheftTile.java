package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.list.COUIListView;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PhoneAntiTheftTile extends QSTileImpl {
    private static final String PHONE_ANTI_THEFT_ALARM_KEY = "phone_anti_theft_alarm_key";
    private static final String PHONE_ANTI_THEFT_CHARGING_KEY = "phone_anti_theft_charging_key";
    private static final String PHONE_ANTI_THEFT_EARPHONE_UNPLUG_KEY = "phone_anti_theft_earphone_unplug_key";
    private static final String PHONE_ANTI_THEFT_SIM_KEY = "phone_anti_theft_sim_key";
    private static final String SETTINGS_PACKAGE_NAME = "com.android.settings";
    private static final String SETTINGS_PHONE_ANTI_THEFT_ACTION = "oplus.intent.action.settings.PHONE_ANTI_THEFT_SETTINGS_ACTION";
    private static final String SETTINGS_PHONE_ANTI_THEFT_NOTIFICATION_CHANGE = "oplus.intent.action.settings.PHONE_ANTI_THEFT_SETTINGS_NOTIFICATION_CHANGE";
    private static final String SETTINGS_PHONE_ANTI_THEFT_RLOCK_ACTION = "oplus.intent.action.settings.PHONE_ANTI_THEFT_SETTINGS_RLOCK_ACTION";
    private static final String SETTINGS_PHONE_ANTI_THEFT_VERIRY_ACTION = "oplus.intent.action.settings.PHONE_ANTI_THEFT_FRAGMENT";
    public static final String TILE_SPEC = "phoneantitheft";
    public int alarmValue;
    private final BroadcastSender broadcastSender;
    public int chargingValue;
    private final PhoneAntiTheftDetailAdapter detailAdapter;
    private final OplusQSDetailInteractor detailInteractor;
    public boolean isLockVerify;
    public boolean isObserverRegistered;
    private ItemAdapter mAdapter;
    private ContentObserver mAlarmObserver;
    private ContentObserver mCharingObserver;
    private KeyguardStateController mKeyguard;
    private ContentObserver mSimObserver;
    private ContentObserver mUnplugObserver;
    private View mVisible;
    private PanelInteractor panelInteractor;
    public int simValue;
    public int unplugValue;
    public static final Companion Companion = new Companion();
    private static final int[] itemRes = {R.string.qs_phone_anti_theft_charging, R.string.qs_phone_anti_theft_earphone_unplug, R.string.qs_phone_anti_theft_sim};
    private static final int[] itemSummaryRes = {R.string.qs_phone_anti_theft_charging_summary, R.string.qs_phone_anti_theft_earphone_summary, R.string.qs_phone_anti_theft_sim_summary};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ItemAdapter extends BaseAdapter {
        private final Context context;
        private OnItemClickListener mItemClickListener;

        public ItemAdapter(Context context) {
            this.context = context;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return PhoneAntiTheftTile.itemRes.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
            ViewHolder viewHolder;
            if (view == null) {
                ViewHolder viewHolder2 = new ViewHolder();
                View viewInflate = LayoutInflater.from(PhoneAntiTheftTile.this.detailInteractor.getThemeContext()).inflate(R.layout.oplus_qs_phone_anti_theft_detail_item, viewGroup, false);
                viewHolder2.setItemTitle(viewInflate != null ? (TextView) viewInflate.findViewById(R.id.phone_anti_theft_item_title) : null);
                viewHolder2.setItemSummary(viewInflate != null ? (TextView) viewInflate.findViewById(R.id.phone_anti_theft_item_summary) : null);
                viewHolder2.setItemSwitch(viewInflate != null ? (COUISwitch) viewInflate.findViewById(R.id.phone_anti_theft_item_switch) : null);
                viewHolder2.setDividerLine(viewInflate != null ? viewInflate.findViewById(R.id.divider_line) : null);
                if (viewInflate != null) {
                    viewInflate.setTag(viewHolder2);
                }
                viewHolder = viewHolder2;
                view = viewInflate;
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            if (view != null) {
                PhoneAntiTheftTile$ItemAdapter$getView$1 phoneAntiTheftTile$ItemAdapter$getView$1 = new PhoneAntiTheftTile$ItemAdapter$getView$1();
                phoneAntiTheftTile$ItemAdapter$getView$1.this$0 = this;
                phoneAntiTheftTile$ItemAdapter$getView$1.$position = i;
                VarHandle.storeStoreFence();
                view.setOnClickListener(phoneAntiTheftTile$ItemAdapter$getView$1);
            }
            if (i == PhoneAntiTheftTile.itemRes.length - 1) {
                View dividerLine = viewHolder.getDividerLine();
                if (dividerLine != null) {
                    dividerLine.setVisibility(8);
                }
            } else {
                View dividerLine2 = viewHolder.getDividerLine();
                if (dividerLine2 != null) {
                    dividerLine2.setVisibility(0);
                }
            }
            TextView itemTitle = viewHolder.getItemTitle();
            if (itemTitle != null) {
                itemTitle.setText(PhoneAntiTheftTile.itemRes[i]);
            }
            TextView itemSummary = viewHolder.getItemSummary();
            if (itemSummary != null) {
                itemSummary.setText(PhoneAntiTheftTile.itemSummaryRes[i]);
            }
            COUISwitch itemSwitch = viewHolder.getItemSwitch();
            if (itemSwitch != null) {
                itemSwitch.setChecked(PhoneAntiTheftTile.this.isItemChecked(i));
            }
            COUISwitch itemSwitch2 = viewHolder.getItemSwitch();
            if (itemSwitch2 != null) {
                itemSwitch2.setEnabled(((QSTile.BooleanState) PhoneAntiTheftTile.this.mState).value);
            }
            COUICardListHelper.setItemCardBackground(COUICardListHelper.getPositionInGroup(getCount(), i), view);
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_breathlight_padding_start);
            int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_breathlight_padding_end);
            int paddingTop = view != null ? view.getPaddingTop() : 0;
            int paddingBottom = view != null ? view.getPaddingBottom() : 0;
            if (view != null) {
                view.setPadding(dimensionPixelSize, paddingTop, dimensionPixelSize2, paddingBottom);
            }
            updateViewColor(viewHolder);
            return view;
        }

        public final void setOnItemClickListener(OnItemClickListener onItemClickListener) {
            this.mItemClickListener = onItemClickListener;
        }

        public final void updateViewColor(ViewHolder viewHolder) {
            if (PhoneAntiTheftTile.this.detailInteractor.isDarkTheme()) {
                TextView itemTitle = viewHolder.getItemTitle();
                if (itemTitle != null) {
                    itemTitle.setTextColor(PhoneAntiTheftTile.this.mContext.getColor(R.color.status_bar_qs_phone_anti_theft_separate_tile_text_color));
                }
                TextView itemSummary = viewHolder.getItemSummary();
                if (itemSummary != null) {
                    itemSummary.setTextColor(PhoneAntiTheftTile.this.mContext.getColor(R.color.status_bar_qs_phone_anti_theft_seperate_summary_text_color));
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OnItemClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PhoneAntiTheftDetailAdapter implements DetailAdapter {
        private final Context mainContext;

        public PhoneAntiTheftDetailAdapter(Context context) {
            this.mainContext = context;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.oplus_qs_phone_anti_theft_detail, viewGroup, z);
            COUIListView cOUIListView = viewInflate != null ? (COUIListView) viewInflate.findViewById(R.id.phone_anti_theft_option_list) : null;
            PhoneAntiTheftTile phoneAntiTheftTile = PhoneAntiTheftTile.this;
            phoneAntiTheftTile.mAdapter = phoneAntiTheftTile.new ItemAdapter(context);
            ItemAdapter itemAdapter = phoneAntiTheftTile.mAdapter;
            if (itemAdapter != null) {
                PhoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1 phoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1 = new PhoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1();
                phoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1.this$0 = phoneAntiTheftTile;
                phoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1.$context = context;
                VarHandle.storeStoreFence();
                itemAdapter.setOnItemClickListener(phoneAntiTheftTile$PhoneAntiTheftDetailAdapter$createDetailView$1);
            }
            if (cOUIListView != null) {
                cOUIListView.setAdapter((ListAdapter) phoneAntiTheftTile.mAdapter);
            }
            phoneAntiTheftTile.mVisible = viewInflate != null ? viewInflate.findViewById(R.id.phone_anti_theft_visible) : null;
            updatePanel();
            return viewInflate;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public DetailAdapter.DetailHeightType getDetailHeightType() {
            return DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return AFConstants.ACTION_DEVICE_ERROR;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            PhoneAntiTheftTile.this.getClass();
            return PhoneAntiTheftTile.intentToSettings();
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return PhoneAntiTheftTile.TILE_SPEC;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            return this.mainContext.getString(R.string.qs_phone_anti_theft_alarm);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            PhoneAntiTheftTile phoneAntiTheftTile = PhoneAntiTheftTile.this;
            LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("getToggleState =", ((QSTile.BooleanState) phoneAntiTheftTile.mState).value), null, 8);
            return Boolean.valueOf(((QSTile.BooleanState) phoneAntiTheftTile.mState).value);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return DeviceUtil.isLandscape(PhoneAntiTheftTile.this.mContext);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            PhoneAntiTheftTile.this.onDetailToggle(Boolean.valueOf(z));
        }

        public final void updatePanel() {
            ItemAdapter itemAdapter = PhoneAntiTheftTile.this.mAdapter;
            if (itemAdapter != null) {
                itemAdapter.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ViewHolder {
        private View dividerLine;
        private TextView itemSummary;
        private COUISwitch itemSwitch;
        private TextView itemTitle;

        public final View getDividerLine() {
            return this.dividerLine;
        }

        public final TextView getItemSummary() {
            return this.itemSummary;
        }

        public final COUISwitch getItemSwitch() {
            return this.itemSwitch;
        }

        public final TextView getItemTitle() {
            return this.itemTitle;
        }

        public final void setDividerLine(View view) {
            this.dividerLine = view;
        }

        public final void setItemSummary(TextView textView) {
            this.itemSummary = textView;
        }

        public final void setItemSwitch(COUISwitch cOUISwitch) {
            this.itemSwitch = cOUISwitch;
        }

        public final void setItemTitle(TextView textView) {
            this.itemTitle = textView;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.PhoneAntiTheftTile$handleClick$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ int $state;
        public /* synthetic */ PhoneAntiTheftTile this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    AbsSettingsValueProxy.Companion.setGlobalIntValue(this.this$0.mContext, PhoneAntiTheftTile.PHONE_ANTI_THEFT_ALARM_KEY, this.$state);
                    this.this$0.sendNotificatonBroadcast$1();
                    break;
                default:
                    ((PanelInteractorImpl) this.this$0.panelInteractor).forceCollapsePanels();
                    this.this$0.intentToSettings(this.$state, PhoneAntiTheftTile.PHONE_ANTI_THEFT_ALARM_KEY);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.PhoneAntiTheftTile$handleSecondaryClick$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC22341 implements Runnable {
        public /* synthetic */ Expandable $expandable;
        public /* synthetic */ PhoneAntiTheftTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusQSDetailInteractor oplusQSDetailInteractor = this.this$0.detailInteractor;
            Expandable expandable = this.$expandable;
            oplusQSDetailInteractor.show(expandable != null ? expandable.getView() : null);
            this.this$0.isLockVerify = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.PhoneAntiTheftTile$setClickAction$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PhoneAntiTheftTile this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.m10448intentToSettings();
                    break;
                case 1:
                    this.this$0.m10448intentToSettings();
                    break;
                default:
                    this.this$0.mActivityStarter.startActivity(PhoneAntiTheftTile.intentToSettings(), true);
                    break;
            }
        }
    }

    public PhoneAntiTheftTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, PanelInteractor panelInteractor, BroadcastSender broadcastSender, OplusQSDetailInteractor.Factory factory, KeyguardStateController keyguardStateController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.panelInteractor = panelInteractor;
        this.broadcastSender = broadcastSender;
        this.mKeyguard = keyguardStateController;
        getSaveValue();
        final Handler handler2 = new Handler();
        final int i = 0;
        this.mAlarmObserver = new ContentObserver(this, handler2) { // from class: com.oplus.systemui.qs.tiles.PhoneAntiTheftTile$initObserver$1
            public final /* synthetic */ PhoneAntiTheftTile this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        PhoneAntiTheftTile phoneAntiTheftTile = this.this$0;
                        phoneAntiTheftTile.alarmValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile.mContext, "phone_anti_theft_alarm_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile2 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile2.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile2.alarmValue, " onChange alarmValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        this.this$0.refreshState(null);
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 1:
                        PhoneAntiTheftTile phoneAntiTheftTile3 = this.this$0;
                        phoneAntiTheftTile3.chargingValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile3.mContext, "phone_anti_theft_charging_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile4 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile4.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile4.chargingValue, " onChange chargingValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 2:
                        PhoneAntiTheftTile phoneAntiTheftTile5 = this.this$0;
                        phoneAntiTheftTile5.unplugValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile5.mContext, "phone_anti_theft_earphone_unplug_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile6 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile6.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile6.unplugValue, " onChange unplugValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    default:
                        PhoneAntiTheftTile phoneAntiTheftTile7 = this.this$0;
                        phoneAntiTheftTile7.simValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile7.mContext, "phone_anti_theft_sim_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile8 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile8.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile8.simValue, " onChange simValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                }
            }
        };
        final Handler handler3 = new Handler();
        final int i2 = 1;
        this.mCharingObserver = new ContentObserver(this, handler3) { // from class: com.oplus.systemui.qs.tiles.PhoneAntiTheftTile$initObserver$1
            public final /* synthetic */ PhoneAntiTheftTile this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        PhoneAntiTheftTile phoneAntiTheftTile = this.this$0;
                        phoneAntiTheftTile.alarmValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile.mContext, "phone_anti_theft_alarm_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile2 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile2.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile2.alarmValue, " onChange alarmValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        this.this$0.refreshState(null);
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 1:
                        PhoneAntiTheftTile phoneAntiTheftTile3 = this.this$0;
                        phoneAntiTheftTile3.chargingValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile3.mContext, "phone_anti_theft_charging_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile4 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile4.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile4.chargingValue, " onChange chargingValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 2:
                        PhoneAntiTheftTile phoneAntiTheftTile5 = this.this$0;
                        phoneAntiTheftTile5.unplugValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile5.mContext, "phone_anti_theft_earphone_unplug_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile6 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile6.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile6.unplugValue, " onChange unplugValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    default:
                        PhoneAntiTheftTile phoneAntiTheftTile7 = this.this$0;
                        phoneAntiTheftTile7.simValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile7.mContext, "phone_anti_theft_sim_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile8 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile8.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile8.simValue, " onChange simValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                }
            }
        };
        final Handler handler4 = new Handler();
        final int i3 = 2;
        this.mUnplugObserver = new ContentObserver(this, handler4) { // from class: com.oplus.systemui.qs.tiles.PhoneAntiTheftTile$initObserver$1
            public final /* synthetic */ PhoneAntiTheftTile this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i3) {
                    case 0:
                        PhoneAntiTheftTile phoneAntiTheftTile = this.this$0;
                        phoneAntiTheftTile.alarmValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile.mContext, "phone_anti_theft_alarm_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile2 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile2.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile2.alarmValue, " onChange alarmValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        this.this$0.refreshState(null);
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 1:
                        PhoneAntiTheftTile phoneAntiTheftTile3 = this.this$0;
                        phoneAntiTheftTile3.chargingValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile3.mContext, "phone_anti_theft_charging_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile4 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile4.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile4.chargingValue, " onChange chargingValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 2:
                        PhoneAntiTheftTile phoneAntiTheftTile5 = this.this$0;
                        phoneAntiTheftTile5.unplugValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile5.mContext, "phone_anti_theft_earphone_unplug_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile6 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile6.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile6.unplugValue, " onChange unplugValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    default:
                        PhoneAntiTheftTile phoneAntiTheftTile7 = this.this$0;
                        phoneAntiTheftTile7.simValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile7.mContext, "phone_anti_theft_sim_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile8 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile8.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile8.simValue, " onChange simValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                }
            }
        };
        final Handler handler5 = new Handler();
        final int i4 = 3;
        this.mSimObserver = new ContentObserver(this, handler5) { // from class: com.oplus.systemui.qs.tiles.PhoneAntiTheftTile$initObserver$1
            public final /* synthetic */ PhoneAntiTheftTile this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i4) {
                    case 0:
                        PhoneAntiTheftTile phoneAntiTheftTile = this.this$0;
                        phoneAntiTheftTile.alarmValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile.mContext, "phone_anti_theft_alarm_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile2 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile2.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile2.alarmValue, " onChange alarmValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        this.this$0.refreshState(null);
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 1:
                        PhoneAntiTheftTile phoneAntiTheftTile3 = this.this$0;
                        phoneAntiTheftTile3.chargingValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile3.mContext, "phone_anti_theft_charging_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile4 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile4.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile4.chargingValue, " onChange chargingValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    case 2:
                        PhoneAntiTheftTile phoneAntiTheftTile5 = this.this$0;
                        phoneAntiTheftTile5.unplugValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile5.mContext, "phone_anti_theft_earphone_unplug_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile6 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile6.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile6.unplugValue, " onChange unplugValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                    default:
                        PhoneAntiTheftTile phoneAntiTheftTile7 = this.this$0;
                        phoneAntiTheftTile7.simValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(phoneAntiTheftTile7.mContext, "phone_anti_theft_sim_key", 0);
                        PhoneAntiTheftTile phoneAntiTheftTile8 = this.this$0;
                        LogUtil.i$default(LogUtil.TAG_QS, phoneAntiTheftTile8.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(phoneAntiTheftTile8.simValue, " onChange simValue = "), null, 8);
                        this.this$0.getSecondaryLabelText();
                        if (this.this$0.isShowingDetail()) {
                            this.this$0.detailAdapter.updatePanel();
                            break;
                        }
                        break;
                }
            }
        };
        if (!this.isObserverRegistered) {
            this.isObserverRegistered = true;
            ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor(PHONE_ANTI_THEFT_ALARM_KEY), this.mAlarmObserver);
            ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor(PHONE_ANTI_THEFT_CHARGING_KEY), this.mCharingObserver);
            ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor(PHONE_ANTI_THEFT_EARPHONE_UNPLUG_KEY), this.mUnplugObserver);
            ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor(PHONE_ANTI_THEFT_SIM_KEY), this.mSimObserver);
        }
        PhoneAntiTheftDetailAdapter phoneAntiTheftDetailAdapter = new PhoneAntiTheftDetailAdapter(this.mContext);
        this.detailAdapter = phoneAntiTheftDetailAdapter;
        this.detailInteractor = factory.create(phoneAntiTheftDetailAdapter);
    }

    public static final void access$itemClick(PhoneAntiTheftTile phoneAntiTheftTile, int i, int i2) {
        if (!((KeyguardStateControllerImpl) phoneAntiTheftTile.mKeyguard).mSecure) {
            phoneAntiTheftTile.mActivityStarter.startActivity(intentToSettings(), true);
            return;
        }
        int i3 = itemRes[i];
        if (i3 == R.string.qs_phone_anti_theft_charging) {
            if (phoneAntiTheftTile.isLockVerify) {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(phoneAntiTheftTile.mContext, PHONE_ANTI_THEFT_CHARGING_KEY, i2);
                phoneAntiTheftTile.sendNotificatonBroadcast$1();
                return;
            } else if (i2 != 1) {
                phoneAntiTheftTile.intentToSettings(i2, PHONE_ANTI_THEFT_CHARGING_KEY);
                return;
            } else {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(phoneAntiTheftTile.mContext, PHONE_ANTI_THEFT_CHARGING_KEY, i2);
                phoneAntiTheftTile.sendNotificatonBroadcast$1();
                return;
            }
        }
        if (i3 == R.string.qs_phone_anti_theft_earphone_unplug) {
            if (phoneAntiTheftTile.isLockVerify) {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(phoneAntiTheftTile.mContext, PHONE_ANTI_THEFT_EARPHONE_UNPLUG_KEY, i2);
                phoneAntiTheftTile.sendNotificatonBroadcast$1();
                return;
            } else if (i2 != 1) {
                phoneAntiTheftTile.intentToSettings(i2, PHONE_ANTI_THEFT_EARPHONE_UNPLUG_KEY);
                return;
            } else {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(phoneAntiTheftTile.mContext, PHONE_ANTI_THEFT_EARPHONE_UNPLUG_KEY, i2);
                phoneAntiTheftTile.sendNotificatonBroadcast$1();
                return;
            }
        }
        if (i3 == R.string.qs_phone_anti_theft_sim) {
            if (phoneAntiTheftTile.isLockVerify) {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(phoneAntiTheftTile.mContext, PHONE_ANTI_THEFT_SIM_KEY, i2);
                phoneAntiTheftTile.sendNotificatonBroadcast$1();
            } else if (i2 != 1) {
                phoneAntiTheftTile.intentToSettings(i2, PHONE_ANTI_THEFT_SIM_KEY);
            } else {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(phoneAntiTheftTile.mContext, PHONE_ANTI_THEFT_SIM_KEY, i2);
                phoneAntiTheftTile.sendNotificatonBroadcast$1();
            }
        }
    }

    private final void getSaveValue() {
        AbsSettingsValueProxy.Companion companion = AbsSettingsValueProxy.Companion;
        this.alarmValue = companion.getGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_ALARM_KEY, 0);
        this.chargingValue = companion.getGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_CHARGING_KEY, 0);
        this.unplugValue = companion.getGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_EARPHONE_UNPLUG_KEY, 0);
        this.simValue = companion.getGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_SIM_KEY, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSecondaryLabelText() {
        if (this.alarmValue == 0) {
            return "";
        }
        String strM = this.chargingValue == 1 ? FileProvider$$ExternalSyntheticOutline0.m("", this.mContext.getString(itemRes[0])) : "";
        if (this.unplugValue == 1) {
            strM = Bundler$$ExternalSyntheticOutline0.m(strM, this.mContext.getString(itemRes[1]));
        }
        return this.simValue == 1 ? Bundler$$ExternalSyntheticOutline0.m(strM, this.mContext.getString(itemRes[2])) : strM;
    }

    private final void setClickAction(int i) {
        boolean z = ((KeyguardStateControllerImpl) this.mKeyguard).mSecure;
        Handler handler = this.mUiHandler;
        if (!z) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass2);
            return;
        }
        int i2 = 1;
        if (i == 0) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
            anonymousClass1.this$0 = this;
            anonymousClass1.$state = i;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
            return;
        }
        if (this.chargingValue == 1 || this.unplugValue == 1 || this.simValue == 1) {
            AbsSettingsValueProxy.Companion.setGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_ALARM_KEY, i);
            sendNotificatonBroadcast$1();
        } else {
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(0);
            anonymousClass22.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass22);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_phone_anti_theft_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.qs_phone_anti_theft_alarm);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        int i = !((QSTile.BooleanState) this.mState).value ? 1 : 0;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
        if (!keyguardStateControllerImpl.mSecure || !keyguardStateControllerImpl.mShowing) {
            setClickAction(i);
            return;
        }
        if (i == 1) {
            AbsSettingsValueProxy.Companion.setGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_ALARM_KEY, i);
            sendNotificatonBroadcast$1();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$state = i;
        VarHandle.storeStoreFence();
        this.mActivityStarter.postQSRunnableDismissingKeyguard(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "handleDestroy", null, 8);
        if (this.isObserverRegistered) {
            ObserverDispatcher.getInstance().unregisterObserver(this.mAlarmObserver);
            ObserverDispatcher.getInstance().unregisterObserver(this.mCharingObserver);
            ObserverDispatcher.getInstance().unregisterObserver(this.mUnplugObserver);
            ObserverDispatcher.getInstance().unregisterObserver(this.mSimObserver);
            this.isObserverRegistered = false;
        }
        super.handleDestroy();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(anonymousClass2);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "handleSecondaryClick()", null, 8);
        this.isLockVerify = false;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguard;
        if (!keyguardStateControllerImpl.mSecure || !keyguardStateControllerImpl.mShowing) {
            this.detailInteractor.show(expandable != null ? expandable.getView() : null);
            return;
        }
        RunnableC22341 runnableC22341 = new RunnableC22341();
        runnableC22341.this$0 = this;
        runnableC22341.$expandable = expandable;
        VarHandle.storeStoreFence();
        this.mActivityStarter.postQSRunnableDismissingKeyguard(runnableC22341);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        boolean z = this.alarmValue == 1;
        boolean z2 = booleanState.value != z;
        booleanState.label = this.mContext.getString(R.string.qs_phone_anti_theft_alarm);
        booleanState.value = z;
        booleanState.dualTarget = true;
        booleanState.secondaryLabel = getSecondaryLabelText();
        booleanState.state = z ? 2 : 1;
        booleanState.icon = QSTileImpl.ResourceIcon.get(booleanState.value ? R.drawable.status_bar_phone_anti_theft_active : R.drawable.status_bar_phone_anti_theft_inactive);
        if (z2) {
            this.detailInteractor.updateSwitchState(booleanState.value);
        }
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("handleUpdateState:", this.alarmValue, " stateEnable:", z), null, 8);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public boolean handleUserOperation(Object obj) {
        boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, OpaqueKey$$ExternalSyntheticOutline0.m(obj, " handleUserOperation: operation ="), null, 8);
        if (this.isLockVerify) {
            AbsSettingsValueProxy.Companion.setGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_ALARM_KEY, zAreEqual ? 1 : 0);
            sendNotificatonBroadcast$1();
            return true;
        }
        if (!((KeyguardStateControllerImpl) this.mKeyguard).mSecure) {
            m10448intentToSettings();
            return false;
        }
        if (!zAreEqual) {
            intentToSettings(zAreEqual ? 1 : 0, PHONE_ANTI_THEFT_ALARM_KEY);
            return false;
        }
        AbsSettingsValueProxy.Companion.setGlobalIntValue(this.mContext, PHONE_ANTI_THEFT_ALARM_KEY, zAreEqual ? 1 : 0);
        sendNotificatonBroadcast$1();
        return true;
    }

    public final void intentToSettings(int i, String str) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorOneDevice = FlavorOneFeatureOption.isFlavorOneDevice();
        String str2 = SETTINGS_PHONE_ANTI_THEFT_VERIRY_ACTION;
        if (zIsFlavorOneDevice && FlavorOneFeatureOption.sIsAntiTheftRlockSupport && SETTINGS_PHONE_ANTI_THEFT_VERIRY_ACTION.equals(SETTINGS_PHONE_ANTI_THEFT_VERIRY_ACTION)) {
            str2 = SETTINGS_PHONE_ANTI_THEFT_RLOCK_ACTION;
        }
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "intentToSettingsEx = ".concat(str2), null, 8);
        Intent intent = new Intent();
        intent.putExtra(str, i);
        intent.setAction(str2);
        intent.setFlags(268468224);
        this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return false;
    }

    public final boolean isItemChecked(int i) {
        int i2 = itemRes[i];
        return i2 == R.string.qs_phone_anti_theft_charging ? this.chargingValue == 1 : i2 == R.string.qs_phone_anti_theft_earphone_unplug ? this.unplugValue == 1 : i2 == R.string.qs_phone_anti_theft_sim && this.simValue == 1;
    }

    public final boolean isShowingDetail() {
        return this.detailInteractor.isShowing();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }

    public final void sendNotificatonBroadcast$1() {
        Intent intent = new Intent();
        intent.setAction(SETTINGS_PHONE_ANTI_THEFT_NOTIFICATION_CHANGE);
        intent.setPackage("com.android.settings");
        this.broadcastSender.sendBroadcast(intent);
    }

    /* renamed from: intentToSettings, reason: collision with other method in class */
    public final void m10448intentToSettings() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorOneDevice = FlavorOneFeatureOption.isFlavorOneDevice();
        String str = SETTINGS_PHONE_ANTI_THEFT_VERIRY_ACTION;
        if (zIsFlavorOneDevice && FlavorOneFeatureOption.sIsAntiTheftRlockSupport && SETTINGS_PHONE_ANTI_THEFT_VERIRY_ACTION.equals(SETTINGS_PHONE_ANTI_THEFT_VERIRY_ACTION)) {
            str = SETTINGS_PHONE_ANTI_THEFT_RLOCK_ACTION;
        }
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, "intentToSettings = ".concat(str), null, 8);
        Intent intent = new Intent();
        intent.setAction(str);
        intent.setFlags(268468224);
        this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
    }

    public static Intent intentToSettings() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice() && FlavorOneFeatureOption.sIsAntiTheftRlockSupport) {
            Intent intent = new Intent();
            intent.setAction(SETTINGS_PHONE_ANTI_THEFT_RLOCK_ACTION);
            intent.setFlags(268468224);
            return intent;
        }
        Intent intent2 = new Intent();
        intent2.setAction(SETTINGS_PHONE_ANTI_THEFT_ACTION);
        intent2.setFlags(268468224);
        return intent2;
    }
}

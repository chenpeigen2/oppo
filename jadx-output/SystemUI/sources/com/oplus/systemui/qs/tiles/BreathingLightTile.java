package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.OplusPowerManager;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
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
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.grid.COUIPercentWidthListView;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BreathingLightTile extends QSTileImpl {
    private static final String BREATHING_LIGHT_ALWAYS_ON = "customize_breath_light_always_on";
    private static final String BREATHING_LIGHT_INCOMING_CALL = "customize_breath_light_incoming_call";
    private static final String BREATHING_LIGHT_MMS = "customize_breath_light_mms";
    private static final String BREATHING_LIGHT_MUSIC_REMINDER = "customize_breath_light_music_reminder";
    private static final String BREATHING_LIGHT_MUSIC_REMINDER_LAST_STATUS = "breathing_light_multi_led_music_status";
    private static final String BREATHING_LIGHT_SWITCH = "customize_breath_light_master_switch";
    private static final String BREATHING_OFF_ACTION = "oplus.intent.action.settings.BREATHING_LIGHT_SETTINGS_OFF";
    private static final String BREATHING_ON_ACTION = "oplus.intent.action.settings.BREATHING_LIGHT_SETTINGS_ON";
    private static final String SETTINGS_BREATHING_LIGHT_ACTION = "oplus.intent.action.settings.BREATHING_LIGHT_SETTINGS_MULTI_LED";
    private static final String SETTINGS_BREATHING_LIGHT_ACTION_NEW = "oplus.intent.action.settings.BREATHING_LIGHT_SINGLE_NEW";
    private static final String SETTINGS_BREATHING_LIGHT_ON_OFF_ACTION = "oplus.intent.action.settings.BREATHING_LIGHT_SETTINGS_MASTER_ON_OFF";
    private static final String SETTINGS_PACKAGE_NAME = "com.android.settings";
    public static final String TILE_SPEC = "breathinglight";
    private final Runnable breathFlashCloseRunable;
    private final BroadcastSender broadcastSender;
    private final BreathingLightDetailAdapter detailAdapter;
    private final OplusQSDetailInteractor detailInteractor;
    private ItemAdapter mAdapter;
    private View mEmpty;
    private ImageView mEmptyIcon;
    public boolean mListening;
    private final ContentObserver mObserver;
    private View mVisible;
    private final Lazy powerManager$delegate;
    public static final Companion Companion = new Companion();
    private static int[] itemRes = {R.string.qs_center_breathing_light_incall, R.string.qs_center_breathing_light_notification, R.string.qs_center_breathing_light_music, R.string.multi_led_always_on};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BreathingLightDetailAdapter implements DetailAdapter {
        private final Context mainContext;

        public BreathingLightDetailAdapter(Context context) {
            this.mainContext = context;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.oplus_qs_breathlight_detail, viewGroup, z);
            COUIPercentWidthListView cOUIPercentWidthListView = viewInflate != null ? (COUIPercentWidthListView) viewInflate.findViewById(R.id.breathlight_option_list) : null;
            BreathingLightTile breathingLightTile = BreathingLightTile.this;
            breathingLightTile.mAdapter = breathingLightTile.new ItemAdapter(context);
            ItemAdapter itemAdapter = breathingLightTile.mAdapter;
            if (itemAdapter != null) {
                BreathingLightTile$BreathingLightDetailAdapter$createDetailView$1 breathingLightTile$BreathingLightDetailAdapter$createDetailView$1 = new BreathingLightTile$BreathingLightDetailAdapter$createDetailView$1();
                breathingLightTile$BreathingLightDetailAdapter$createDetailView$1.this$0 = breathingLightTile;
                breathingLightTile$BreathingLightDetailAdapter$createDetailView$1.$context = context;
                VarHandle.storeStoreFence();
                itemAdapter.setOnItemClickListener(breathingLightTile$BreathingLightDetailAdapter$createDetailView$1);
            }
            if (cOUIPercentWidthListView != null) {
                cOUIPercentWidthListView.setAdapter((ListAdapter) breathingLightTile.mAdapter);
            }
            breathingLightTile.mEmpty = viewInflate != null ? viewInflate.findViewById(R.id.breathlight_empty) : null;
            breathingLightTile.mVisible = viewInflate != null ? viewInflate.findViewById(R.id.breathlight_visible) : null;
            breathingLightTile.mEmptyIcon = viewInflate != null ? (ImageView) viewInflate.findViewById(R.id.breathlight_icon) : null;
            ImageView imageView = breathingLightTile.mEmptyIcon;
            if (imageView != null) {
                imageView.setImageResource(OplusDarkModeUtil.isNightMode(breathingLightTile.mContext) ? R.drawable.oplus_qs_breathlight_detail_dark : R.drawable.oplus_qs_breathlight_detail_light);
            }
            updatePanel();
            return viewInflate;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return AFConstants.ACTION_DEVICE_ERROR;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isShutdownBreathLightZondaSupport()) {
                Intent intent = new Intent();
                intent.setAction(BreathingLightTile.SETTINGS_BREATHING_LIGHT_ACTION);
                intent.setFlags(268468224);
                return intent;
            }
            Intent intent2 = new Intent();
            intent2.setAction(BreathingLightTile.SETTINGS_BREATHING_LIGHT_ACTION_NEW);
            intent2.setFlags(268468224);
            return intent2;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return BreathingLightTile.TILE_SPEC;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            return this.mainContext.getString(R.string.state_button_breathing_light);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            return Boolean.valueOf(((QSTile.BooleanState) BreathingLightTile.this.mState).value);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            return DeviceUtil.isLandscape(BreathingLightTile.this.mContext);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            BreathingLightTile.this.onDetailToggle(Boolean.valueOf(z));
        }

        public final void updatePanel() {
            AbsSettingsValueProxy.Companion companion = AbsSettingsValueProxy.Companion;
            BreathingLightTile breathingLightTile = BreathingLightTile.this;
            if (companion.getGlobalIntValue(breathingLightTile.mContext, BreathingLightTile.BREATHING_LIGHT_SWITCH, 1) != 1) {
                View view = breathingLightTile.mVisible;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = breathingLightTile.mEmpty;
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            ItemAdapter itemAdapter = breathingLightTile.mAdapter;
            if (itemAdapter != null) {
                itemAdapter.notifyDataSetChanged();
            }
            View view3 = breathingLightTile.mEmpty;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = breathingLightTile.mVisible;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
    }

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
            return BreathingLightTile.itemRes.length;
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
                View viewInflate = LayoutInflater.from(BreathingLightTile.this.detailInteractor.getThemeContext()).inflate(R.layout.oplus_qs_breathinglight_detail_item, viewGroup, false);
                viewHolder2.setItemTitle(viewInflate != null ? (TextView) viewInflate.findViewById(R.id.breathlight_item_title) : null);
                viewHolder2.setItemSwitch(viewInflate != null ? (COUISwitch) viewInflate.findViewById(R.id.breathlight_item_switch) : null);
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
                BreathingLightTile$ItemAdapter$getView$1 breathingLightTile$ItemAdapter$getView$1 = new BreathingLightTile$ItemAdapter$getView$1();
                breathingLightTile$ItemAdapter$getView$1.this$0 = this;
                breathingLightTile$ItemAdapter$getView$1.$position = i;
                VarHandle.storeStoreFence();
                view.setOnClickListener(breathingLightTile$ItemAdapter$getView$1);
            }
            if (i == BreathingLightTile.itemRes.length - 1) {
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
                itemTitle.setText(BreathingLightTile.itemRes[i]);
            }
            COUISwitch itemSwitch = viewHolder.getItemSwitch();
            if (itemSwitch != null) {
                itemSwitch.setChecked(BreathingLightTile.this.isItemChecked(i));
            }
            COUICardListHelper.setItemCardBackground(COUICardListHelper.getPositionInGroup(getCount(), i), view);
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_breathlight_padding_start);
            int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.qs_detail_breathlight_padding_end);
            int paddingTop = view != null ? view.getPaddingTop() : 0;
            int paddingBottom = view != null ? view.getPaddingBottom() : 0;
            if (view != null) {
                view.setPadding(dimensionPixelSize, paddingTop, dimensionPixelSize2, paddingBottom);
            }
            return view;
        }

        public final void setOnItemClickListener(OnItemClickListener onItemClickListener) {
            this.mItemClickListener = onItemClickListener;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OnItemClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ViewHolder {
        private View dividerLine;
        private COUISwitch itemSwitch;
        private TextView itemTitle;

        public final View getDividerLine() {
            return this.dividerLine;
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

        public final void setItemSwitch(COUISwitch cOUISwitch) {
            this.itemSwitch = cOUISwitch;
        }

        public final void setItemTitle(TextView textView) {
            this.itemTitle = textView;
        }
    }

    public BreathingLightTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, OplusQSDetailInteractor.Factory factory, BroadcastSender broadcastSender) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.broadcastSender = broadcastSender;
        final Handler handler2 = new Handler(Looper.getMainLooper());
        this.mObserver = new ContentObserver(handler2) { // from class: com.oplus.systemui.qs.tiles.BreathingLightTile$mObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.refreshState(null);
                if (this.this$0.detailInteractor.isShowing()) {
                    this.this$0.detailAdapter.updatePanel();
                }
            }
        };
        this.powerManager$delegate = LazyKt__LazyJVMKt.lazy(new BreathingLightTile$$ExternalSyntheticLambda0());
        BreathingLightDetailAdapter breathingLightDetailAdapter = new BreathingLightDetailAdapter(this.mContext);
        this.detailAdapter = breathingLightDetailAdapter;
        this.detailInteractor = factory.create(breathingLightDetailAdapter);
        BreathingLightTile$breathFlashCloseRunable$1 breathingLightTile$breathFlashCloseRunable$1 = new BreathingLightTile$breathFlashCloseRunable$1();
        breathingLightTile$breathFlashCloseRunable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.breathFlashCloseRunable = breathingLightTile$breathFlashCloseRunable$1;
    }

    private final OplusPowerManager getPowerManager() {
        return (OplusPowerManager) this.powerManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBreathLightFlash(boolean z) {
        OplusPowerManager powerManager;
        LogUtil.i$default(LogUtil.TAG_QS, this.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setBreathLightFlash  status  = ", z), null, 8);
        if (!z) {
            OplusPowerManager powerManager2 = getPowerManager();
            if (powerManager2 != null) {
                powerManager2.setFlashing(7, 0, 0, 0, 1);
                return;
            }
            return;
        }
        if (FlavorOneFeatureOption.INSTANCE.isFlavorOneOtherBreathLightSupport()) {
            OplusPowerManager powerManager3 = getPowerManager();
            if (powerManager3 != null) {
                powerManager3.setFlashing(7, 603947366, 0, 0, 1);
                return;
            }
            return;
        }
        if (!FlavorOneFeatureOption.isShutdownBreathLightDongFengSupport() || (powerManager = getPowerManager()) == null) {
            return;
        }
        powerManager.setFlashing(7, 1443105030, 0, 0, 1);
    }

    private final void setBreathLightFlashBg(boolean z) {
        SystemUIThreadUtil.getWorkHandler().removeCallbacks(this.breathFlashCloseRunable);
        if (!z) {
            setBreathLightFlash(false);
            return;
        }
        setBreathLightFlash(true);
        if (FlavorOneFeatureOption.INSTANCE.isFlavorOneOtherBreathLightSupport()) {
            SystemUIThreadUtil.getWorkHandler().postDelayed(this.breathFlashCloseRunable, 6400L);
        } else if (FlavorOneFeatureOption.isShutdownBreathLightDongFengSupport()) {
            SystemUIThreadUtil.getWorkHandler().postDelayed(this.breathFlashCloseRunable, 5000L);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_breathing_light_inactive);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_breathing_light);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        handleUserOperationInternal$3(!((QSTile.BooleanState) this.mState).value);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        FlavorOneFeatureOption flavorOneFeatureOption = FlavorOneFeatureOption.INSTANCE;
        flavorOneFeatureOption.getClass();
        if (FlavorOneFeatureOption.isShutdownBreathLightDongFengSupport() || flavorOneFeatureOption.isFlavorOneOtherBreathLightSupport()) {
            setBreathLightFlashBg(false);
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, this.TAG, "handleDestroy", null, 8);
        super.handleDestroy();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        this.detailInteractor.show(expandable != null ? expandable.getView() : null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        if (!z) {
            ObserverDispatcher.getInstance().unregisterObserver(this.mObserver);
        } else {
            ObserverDispatcher.getInstance().registerObserver(Settings.Global.getUriFor(BREATHING_LIGHT_SWITCH), this.mObserver);
            refreshState(null);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        int globalIntValue = AbsSettingsValueProxy.Companion.getGlobalIntValue(this.mContext, BREATHING_LIGHT_SWITCH, 1);
        boolean z = globalIntValue == 1;
        boolean z2 = booleanState.value != z;
        booleanState.label = this.mContext.getString(R.string.state_button_breathing_light);
        booleanState.value = z;
        booleanState.state = z ? 2 : 1;
        booleanState.icon = QSTileImpl.ResourceIcon.get(z ? R.drawable.status_bar_qs_breathing_light_active : R.drawable.status_bar_qs_breathing_light_inactive);
        if (z2) {
            this.detailInteractor.updateSwitchState(booleanState.value);
        }
        String str = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("breathingLightState:" + globalIntValue + " lightEnable:" + z);
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public boolean handleUserOperation(Object obj) {
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        handleUserOperationInternal$3(bool != null ? bool.booleanValue() : false);
        return true;
    }

    public final void handleUserOperationInternal$3(boolean z) {
        AbsSettingsValueProxy.Companion.setGlobalIntValue(this.mContext, BREATHING_LIGHT_SWITCH, z ? 1 : 0);
        FlavorOneFeatureOption flavorOneFeatureOption = FlavorOneFeatureOption.INSTANCE;
        flavorOneFeatureOption.getClass();
        if (FlavorOneFeatureOption.isShutdownBreathLightDongFengSupport() || flavorOneFeatureOption.isFlavorOneOtherBreathLightSupport()) {
            setBreathLightFlashBg(z);
        }
        Intent intent = new Intent();
        intent.setAction(SETTINGS_BREATHING_LIGHT_ON_OFF_ACTION);
        intent.setPackage("com.android.settings");
        this.broadcastSender.sendBroadcast(intent);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return FlavorOneFeatureOption.INSTANCE.isFlavorOneShutdownBreathLightSupport();
    }

    public final boolean isItemChecked(int i) {
        int i2 = itemRes[i];
        return i2 == R.string.qs_center_breathing_light_incall ? AbsSettingsValueProxy.Companion.getGlobalIntValue(this.mContext, BREATHING_LIGHT_INCOMING_CALL, 1) == 1 : i2 == R.string.qs_center_breathing_light_notification ? AbsSettingsValueProxy.Companion.getGlobalIntValue(this.mContext, BREATHING_LIGHT_MMS, 1) == 1 : i2 == R.string.qs_center_breathing_light_music ? AbsSettingsValueProxy.Companion.getGlobalIntValue(this.mContext, BREATHING_LIGHT_MUSIC_REMINDER, 0) != 0 : i2 == R.string.multi_led_always_on && AbsSettingsValueProxy.Companion.getGlobalIntValue(this.mContext, BREATHING_LIGHT_ALWAYS_ON, 0) == 1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        return booleanState;
    }
}

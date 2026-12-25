package com.oplus.systemui.qs.tiles;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.icu.text.NumberFormat;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.service.notification.ScheduleCalendar;
import android.service.notification.ZenModeConfig;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.deprecated.tileimpl.DndTile;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.oplus.systemui.qs.base.res.util.QSConstant;
import com.oplus.systemui.qs.base.util.QsColorfulConfigUtil;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.statusbar.notification.helper.DndAlertHelper;
import com.oplus.util.OplusContextUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.common.utils.DndInfoUtil;
import com.oplusos.systemui.common.utils.ValidRuleInfo;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusDndTile extends DndTile {
    public static final /* synthetic */ int $r8$clinit = 0;
    public Adapter mAdapter;
    public final ColorDndDetailAdapter mDetailAdapter;
    public final OplusQSDetailInteractor mDetailInteractor;
    public LinearLayout mDetailTitle;
    Lazy mDndAlertHelper;
    public ImageView mDndEmptyIcon;
    public COUIRecyclerView mDndList;
    public View mEmpty;
    public final Handler mHandler;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public View mVisible;
    public final AnonymousClass1 mZenModeCallback;
    public TextView mZenModeDuration;
    public final int[] mZenModeDurationTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.tiles.OplusDndTile$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ZenModeController.Callback {
        public /* synthetic */ OplusDndTile this$0;

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onConfigChanged(ZenModeConfig zenModeConfig) {
            OplusDndTile oplusDndTile = this.this$0;
            oplusDndTile.refreshState(null);
            if (oplusDndTile.mDetailInteractor.isShowing()) {
                oplusDndTile.mDetailAdapter.updatePanel();
            }
        }

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onZenChanged(int i) {
            OplusDndTile oplusDndTile = this.this$0;
            Integer numValueOf = Integer.valueOf(i);
            int i2 = OplusDndTile.$r8$clinit;
            oplusDndTile.refreshState(numValueOf);
            if (oplusDndTile.mDetailInteractor.isShowing()) {
                oplusDndTile.mDetailAdapter.updatePanel();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Adapter extends RecyclerView.Adapter {
        public OnItemClickListener mItemClickListener;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class HeaderViewHolder extends RecyclerView.ViewHolder {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ItemViewHolder extends RecyclerView.ViewHolder {
            public RadioButton mCheckedTextView;
            public View mDividerLine;
            public TextView mTitle;
        }

        public Adapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return OplusDndTile.this.mZenModeDurationTime.length + 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return i == 0 ? 0 : 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
            Uri uri;
            if (viewHolder instanceof ItemViewHolder) {
                int i2 = i - 1;
                ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
                OplusDndTile oplusDndTile = OplusDndTile.this;
                OplusQSDetailInteractor oplusQSDetailInteractor = oplusDndTile.mDetailInteractor;
                int[] iArr = oplusDndTile.mZenModeDurationTime;
                ZenModeController zenModeController = oplusDndTile.mController;
                Context themeContext = oplusQSDetailInteractor.getThemeContext();
                TextView textView = itemViewHolder.mTitle;
                Context context = oplusDndTile.mContext;
                if (i2 == 0) {
                    textView.setText(context.getString(R.string.keep_open_until_manual_close));
                    ZenModeConfig.ZenRule zenRule = zenModeController.getConfig() != null ? zenModeController.getConfig().manualRule : null;
                    if (zenRule == null || (uri = zenRule.conditionId) == null || Uri.EMPTY.equals(uri)) {
                        zenModeController.getZen();
                        String strM10447$$Nest$mgetSecondDialogTitle = OplusDndTile.m10447$$Nest$mgetSecondDialogTitle(oplusDndTile);
                        if (!TextUtils.isEmpty(strM10447$$Nest$mgetSecondDialogTitle)) {
                            oplusDndTile.mZenModeDuration.setText(strM10447$$Nest$mgetSecondDialogTitle);
                            itemViewHolder.mCheckedTextView.setChecked(false);
                            oplusDndTile.mDetailTitle.setVisibility(0);
                        } else if (TextUtils.isEmpty(strM10447$$Nest$mgetSecondDialogTitle) && zenModeController.getZen() != 0) {
                            itemViewHolder.mCheckedTextView.setChecked(true);
                            oplusDndTile.mDetailTitle.setVisibility(4);
                        }
                        Settings.Secure.putIntForUser(oplusDndTile.mContext.getContentResolver(), "zen_mode_duration_selected", i2, -2);
                    } else {
                        itemViewHolder.mCheckedTextView.setChecked(false);
                    }
                } else {
                    textView.setText(context.getString(R.string.zen_mode_duration_time, NumberFormat.getInstance(Locale.getDefault()).format(iArr[i - 2])));
                    int intForUser = Settings.Secure.getIntForUser(oplusDndTile.mContext.getContentResolver(), "zen_mode_duration_selected", 0, -2);
                    RadioButton radioButton = itemViewHolder.mCheckedTextView;
                    if (i2 == intForUser) {
                        radioButton.setChecked(true);
                        oplusDndTile.mDetailTitle.setVisibility(0);
                        TextView textView2 = oplusDndTile.mZenModeDuration;
                        zenModeController.getZen();
                        textView2.setText(OplusDndTile.m10447$$Nest$mgetSecondDialogTitle(oplusDndTile));
                    } else {
                        radioButton.setChecked(false);
                    }
                }
                int length = iArr.length;
                View view = itemViewHolder.mDividerLine;
                if (i2 == length) {
                    view.setVisibility(8);
                } else {
                    view.setVisibility(0);
                }
                View view2 = itemViewHolder.itemView;
                OplusDndTile$Adapter$$ExternalSyntheticLambda0 oplusDndTile$Adapter$$ExternalSyntheticLambda0 = new OplusDndTile$Adapter$$ExternalSyntheticLambda0();
                oplusDndTile$Adapter$$ExternalSyntheticLambda0.f$0 = this;
                oplusDndTile$Adapter$$ExternalSyntheticLambda0.f$1 = i2;
                VarHandle.storeStoreFence();
                view2.setOnClickListener(oplusDndTile$Adapter$$ExternalSyntheticLambda0);
                COUICardListHelper.setItemCardBackground(COUICardListHelper.getPositionInGroup(getItemCount() - 1, i2), itemViewHolder.itemView);
                int dimensionPixelSize = oplusDndTile.mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_dnd_padding_start);
                int dimensionPixelSize2 = oplusDndTile.mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_dnd_padding_end);
                View view3 = itemViewHolder.itemView;
                view3.setPadding(dimensionPixelSize, view3.getPaddingTop(), dimensionPixelSize2, itemViewHolder.itemView.getPaddingBottom());
                itemViewHolder.mTitle.setTextColor(OplusContextUtil.getAttrColor(themeContext, R.attr.couiColorLabelPrimary));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            OplusDndTile oplusDndTile = OplusDndTile.this;
            if (i == 0) {
                if (oplusDndTile.mDetailTitle.getParent() != null) {
                    ((ViewGroup) oplusDndTile.mDetailTitle.getParent()).removeView(oplusDndTile.mDetailTitle);
                }
                LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
                linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                linearLayout.addView(oplusDndTile.mDetailTitle);
                return new HeaderViewHolder(linearLayout);
            }
            View viewInflate = LayoutInflater.from(oplusDndTile.mDetailInteractor.getThemeContext()).inflate(R.layout.oplus_qs_dnd_detail_item, viewGroup, false);
            ItemViewHolder itemViewHolder = new ItemViewHolder(viewInflate);
            itemViewHolder.mTitle = (TextView) viewInflate.findViewById(R.id.dnd_item_title);
            itemViewHolder.mCheckedTextView = (RadioButton) viewInflate.findViewById(R.id.dnd_item_check_box);
            itemViewHolder.mDividerLine = viewInflate.findViewById(R.id.divider_line);
            return itemViewHolder;
        }

        public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
            this.mItemClickListener = onItemClickListener;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class ColorDndDetailAdapter implements DetailAdapter {
        public RelativeLayout mDetail;
        public /* synthetic */ OplusDndTile this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.tiles.OplusDndTile$ColorDndDetailAdapter$1, reason: invalid class name */
        /* loaded from: classes8.dex */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ ColorDndDetailAdapter this$1;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$1.this$0.mAdapter.notifyDataSetChanged();
            }
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final View createDetailView(Context context, ViewGroup viewGroup, boolean z) {
            this.mDetail = (RelativeLayout) LayoutInflater.from(context).inflate(R.layout.oplus_qs_dnd_detail, viewGroup, z);
            OplusDndTile oplusDndTile = this.this$0;
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.oplus_qs_dnd_detail_title, viewGroup, z);
            oplusDndTile.mDetailTitle = linearLayout;
            oplusDndTile.mZenModeDuration = (TextView) linearLayout.findViewById(R.id.zen_mode_duration);
            COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) this.mDetail.findViewById(R.id.dnd_list);
            oplusDndTile.mDndList = cOUIRecyclerView;
            cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(context));
            oplusDndTile.mDndList.setItemAnimator(null);
            Adapter adapter = oplusDndTile.new Adapter();
            oplusDndTile.mAdapter = adapter;
            oplusDndTile.mDndList.setAdapter(adapter);
            Adapter adapter2 = oplusDndTile.mAdapter;
            OplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0 oplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0 = new OplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0();
            oplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0.f$0 = this;
            oplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0.f$1 = context;
            VarHandle.storeStoreFence();
            adapter2.setOnItemClickListener(oplusDndTile$ColorDndDetailAdapter$$ExternalSyntheticLambda0);
            oplusDndTile.mEmpty = this.mDetail.findViewById(R.id.dnd_empty);
            ImageView imageView = (ImageView) this.mDetail.findViewById(R.id.dnd_icon);
            oplusDndTile.mDndEmptyIcon = imageView;
            imageView.setImageResource(OplusDarkModeUtil.isNightMode(context) ? R.drawable.oplus_qs_dnd_detail_dark : R.drawable.oplus_qs_dnd_detail_light);
            oplusDndTile.mVisible = this.mDetail.findViewById(R.id.dnd_visible);
            updatePanel();
            if (oplusDndTile.mDetailInteractor.isDarkTheme()) {
                oplusDndTile.mDndEmptyIcon.setImageResource(R.drawable.oplus_qs_dnd_detail_dark);
            }
            return this.mDetail;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public int getMetricsCategory() {
            return 149;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Intent getSettingsIntent() {
            int i = OplusDndTile.$r8$clinit;
            return DndTile.ZEN_SETTINGS;
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public String getTag() {
            return "dnd";
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public CharSequence getTitle() {
            OplusDndTile oplusDndTile = this.this$0;
            int i = OplusDndTile.$r8$clinit;
            return oplusDndTile.mContext.getString(R.string.state_button_holidaymode);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public Boolean getToggleState() {
            OplusDndTile oplusDndTile = this.this$0;
            int i = OplusDndTile.$r8$clinit;
            return Boolean.valueOf(((QSTile.BooleanState) oplusDndTile.mState).value);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public final boolean hasFooterDivider() {
            OplusDndTile oplusDndTile = this.this$0;
            int i = OplusDndTile.$r8$clinit;
            return DeviceUtil.isLandscape(oplusDndTile.mContext);
        }

        @Override // com.android.systemui.plugins.qs.DetailAdapter
        public void setToggleState(boolean z) {
            OplusDndTile oplusDndTile = this.this$0;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i = OplusDndTile.$r8$clinit;
            oplusDndTile.onDetailToggle(boolValueOf);
        }

        public final void updatePanel() {
            OplusDndTile oplusDndTile = this.this$0;
            int i = OplusDndTile.$r8$clinit;
            if (oplusDndTile.mController.getZen() == 0) {
                oplusDndTile.mVisible.setVisibility(4);
                oplusDndTile.mEmpty.setVisibility(0);
                oplusDndTile.mDetailTitle.setVisibility(4);
                return;
            }
            if (oplusDndTile.mAdapter != null) {
                Handler handler = oplusDndTile.mHandler;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$1 = this;
                VarHandle.storeStoreFence();
                handler.postDelayed(anonymousClass1, 100L);
            }
            oplusDndTile.mEmpty.setVisibility(8);
            oplusDndTile.mVisible.setVisibility(0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OnItemClickListener {
    }

    /* renamed from: -$$Nest$mgetSecondDialogTitle, reason: not valid java name */
    public static String m10447$$Nest$mgetSecondDialogTitle(OplusDndTile oplusDndTile) {
        ZenModeController zenModeController = oplusDndTile.mController;
        if (zenModeController == null) {
            return null;
        }
        ZenModeConfig.ZenRule zenRule = zenModeController.getConfig() != null ? zenModeController.getConfig().manualRule : null;
        String notificationContent = "";
        long jTryParseCountdownConditionId = -1;
        if (zenRule != null) {
            String str = zenRule.enabler;
            DndInfoUtil dndInfoUtil = DndInfoUtil.getInstance();
            ZenModeConfig config = zenModeController.getConfig();
            dndInfoUtil.getClass();
            ValidRuleInfo validRule = DndInfoUtil.getValidRule(config);
            if (TextUtils.isEmpty(str) || AppInfoUtil.BLACK_DND_PACKAGES.contains(str)) {
                Uri uri = zenRule.conditionId;
                if (uri != null && !Uri.EMPTY.equals(uri)) {
                    jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(zenRule.conditionId);
                    if (jTryParseCountdownConditionId > 0) {
                        notificationContent = oplusDndTile.getSummary();
                    }
                } else if (validRule != null && !"zen_mode_manual_duration".equals(zenRule.name)) {
                    notificationContent = ((DndAlertHelper) oplusDndTile.mDndAlertHelper.get()).formatRemainingTimeWithCalendar(validRule.endTime, validRule.name);
                }
            } else {
                String appNameByPkgName = AppInfoUtil.getAppNameByPkgName(oplusDndTile.mContext, str);
                if (!TextUtils.isEmpty(appNameByPkgName)) {
                    notificationContent = oplusDndTile.mContext.getString(R.string.zen_mode_by_app, appNameByPkgName);
                }
            }
        }
        if (zenModeController.getConfig() == null) {
            return notificationContent;
        }
        for (ZenModeConfig.ZenRule zenRule2 : zenModeController.getConfig().automaticRules.values()) {
            long automaticRuleEndTime = parseAutomaticRuleEndTime(oplusDndTile.mContext, zenRule2.conditionId);
            if (zenRule2.isActive() && automaticRuleEndTime > jTryParseCountdownConditionId && automaticRuleEndTime > 0) {
                notificationContent = ((DndAlertHelper) oplusDndTile.mDndAlertHelper.get()).getNotificationContent();
            }
        }
        return notificationContent;
    }

    public OplusDndTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ZenModeController zenModeController, SharedPreferences sharedPreferences, SecureSettings secureSettings, DialogTransitionAnimator dialogTransitionAnimator, OplusQSDetailInteractor.Factory factory, SelectedUserInteractor selectedUserInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger, zenModeController, sharedPreferences, secureSettings, dialogTransitionAnimator);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mZenModeCallback = anonymousClass1;
        this.mZenModeDurationTime = new int[]{1, 2, 8};
        this.mHandler = handler;
        ColorDndDetailAdapter colorDndDetailAdapter = new ColorDndDetailAdapter();
        colorDndDetailAdapter.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDetailAdapter = colorDndDetailAdapter;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mDetailInteractor = factory.create(colorDndDetailAdapter);
    }

    private String getSummary() {
        Uri uri;
        ZenModeController zenModeController = this.mController;
        ZenModeConfig.ZenRule zenRule = zenModeController.getConfig() != null ? zenModeController.getConfig().manualRule : null;
        if (zenRule == null || (uri = zenRule.conditionId) == null) {
            return "";
        }
        long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(uri);
        return jTryParseCountdownConditionId > 0 ? this.mContext.getString(R.string.zen_mode_close_time, DndInfoUtil.getInstance().getFormatEndTime(this.mContext, jTryParseCountdownConditionId)) : "";
    }

    public static long parseAutomaticRuleEndTime(Context context, Uri uri) {
        if (!ZenModeConfig.isValidScheduleConditionId(uri)) {
            return -1L;
        }
        ScheduleCalendar scheduleCalendar = ZenModeConfig.toScheduleCalendar(uri);
        long nextChangeTime = scheduleCalendar.getNextChangeTime(System.currentTimeMillis());
        if (scheduleCalendar.exitAtAlarm()) {
            AlarmManager.AlarmClockInfo nextAlarmClock = ((AlarmManager) context.getSystemService("alarm")).getNextAlarmClock(context.getUserId());
            long triggerTime = nextAlarmClock != null ? nextAlarmClock.getTriggerTime() : 0L;
            scheduleCalendar.maybeSetNextAlarm(System.currentTimeMillis(), triggerTime);
            if (scheduleCalendar.shouldExitForAlarm(nextChangeTime)) {
                return triggerTime;
            }
        }
        return nextChangeTime;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.Icon getDefaultIcon() {
        return QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_dnd_inactive);
    }

    @Override // com.android.systemui.qs.deprecated.tileimpl.DndTile, com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.state_button_holidaymode);
    }

    @Override // com.android.systemui.qs.deprecated.tileimpl.DndTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        ZenModeController zenModeController = this.mController;
        if (z) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleClick: setZenModeOff");
            ((ZenModeControllerImpl) zenModeController).setZen(this.TAG, null, 0);
            refreshState(null);
            return;
        }
        boolean z2 = this.mContext.getSharedPreferences(QsSettingsValueProxy.KEY_PREFERENCE_DND_FIRST_NOTICE, 0).getBoolean("key_donot_show_anymore", false);
        Context context = this.mContext;
        if (z2) {
            Settings.Secure.putIntForUser(context.getContentResolver(), QsSettingsValueProxy.KEY_PREFERENCE_DND_FIRST_NOTICE, 1, -2);
            this.mContext.getSharedPreferences(QsSettingsValueProxy.KEY_PREFERENCE_DND_FIRST_NOTICE, 0).edit().putBoolean("key_donot_show_anymore", false).apply();
        } else if (Settings.Secure.getIntForUser(context.getContentResolver(), QsSettingsValueProxy.KEY_PREFERENCE_DND_FIRST_NOTICE, 0, -2) != 0) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleClick: setZenModeOn");
            ((ZenModeControllerImpl) zenModeController).setZen(this.TAG, null, 1);
            refreshState(null);
            return;
        }
        LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleClick: showDndDialog");
        Intent intent = new Intent("android.settings.DND_SECURITY");
        intent.setPackage(this.mContext.getPackageName());
        intent.addFlags(268435456);
        this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0);
    }

    @Override // com.android.systemui.qs.deprecated.tileimpl.DndTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        ((ZenModeControllerImpl) this.mController).removeCallback(this.mZenModeCallback);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        ((ZenModeControllerImpl) this.mController).addCallback(this.mZenModeCallback);
    }

    @Override // com.android.systemui.qs.deprecated.tileimpl.DndTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        this.mDetailInteractor.show(expandable != null ? expandable.getView() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    @Override // com.android.systemui.qs.deprecated.tileimpl.DndTile, com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleUpdateState(com.android.systemui.plugins.qs.QSTile.BooleanState r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.tiles.OplusDndTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$BooleanState, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean handleUserOperation(Object obj) {
        LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleUserOperation: operation=" + obj);
        boolean zEquals = Boolean.TRUE.equals(obj);
        ZenModeController zenModeController = this.mController;
        if (zEquals) {
            ((ZenModeControllerImpl) zenModeController).setZen(this.TAG, null, 1);
        } else {
            ((ZenModeControllerImpl) zenModeController).setZen(this.TAG, null, 0);
        }
        return true;
    }

    @Override // com.android.systemui.qs.deprecated.tileimpl.DndTile, com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.lottiePrefix = QSConstant.DND_LOTTIE_PREFIX;
        booleanState.lottieSupport = 17;
        booleanState.toggleable = true;
        booleanState.colorfulConfig = QsColorfulConfigUtil.QS_COLORFUL_ICON_ACTIVE_VIOLET_COLOR;
        return booleanState;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void preloadForSecondaryClick(Expandable expandable) {
        this.mDetailInteractor.prepareDetailView();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final void releasePreloadedForSecondaryClick(Expandable expandable) {
        this.mDetailInteractor.releaseDetailView();
    }
}
